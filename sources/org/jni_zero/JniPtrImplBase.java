package org.jni_zero;

import org.jni_zero.JniTypeToken;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
abstract class JniPtrImplBase<T extends JniTypeToken> implements JniPtr<T> {
    static RawPtrReleaser sRawPtrReleaser;
    static TrackerFactory sTrackerFactory;
    long mNativePtr;

    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    interface RawPtrReleaser {
        void release(long j);
    }

    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    interface Tracker {
        void destroy();
    }

    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    interface TrackerFactory {
        Tracker create(Object obj, String str);
    }

    public JniPtrImplBase(long j) {
        this.mNativePtr = j;
    }

    public boolean equals(Object obj) {
        return (obj instanceof JniPtrImplBase) && this.mNativePtr == ((JniPtrImplBase) obj).mNativePtr;
    }

    public abstract long getNativePtr();

    public int hashCode() {
        long j = this.mNativePtr;
        return (int) (j ^ (j >>> 32));
    }
}
