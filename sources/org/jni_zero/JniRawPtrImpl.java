package org.jni_zero;

import org.jni_zero.JniPtrImplBase;
import org.jni_zero.JniTypeToken;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
class JniRawPtrImpl<T extends JniTypeToken> extends JniPtrImplBase<T> implements JniRawPtr<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final JniPtrImplBase.Tracker mTracker;

    public JniRawPtrImpl(long j, String str) {
        super(j);
        JniPtrImplBase.TrackerFactory trackerFactory = JniPtrImplBase.sTrackerFactory;
        this.mTracker = trackerFactory == null ? null : trackerFactory.create(this, str);
    }

    @Override // org.jni_zero.JniPtrImplBase
    public long getNativePtr() {
        long j = this.mNativePtr;
        if (j != 0) {
            return j;
        }
        dld.b("Safe JNI Pointer violation: Attempted to use a JniRawPtr after it has already been released.");
        return 0L;
    }

    public void release() {
        if (this.mNativePtr != 0) {
            JniPtrImplBase.Tracker tracker = this.mTracker;
            if (tracker != null) {
                tracker.destroy();
            }
            long j = this.mNativePtr;
            this.mNativePtr = 0L;
            JniPtrImplBase.RawPtrReleaser rawPtrReleaser = JniPtrImplBase.sRawPtrReleaser;
            if (rawPtrReleaser != null) {
                rawPtrReleaser.release(j);
            }
        }
    }

    public JniRawPtrImpl(long j) {
        this(j, null);
    }
}
