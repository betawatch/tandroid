package org.jni_zero;

import org.jni_zero.JniTypeToken;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
class JniPtrImpl<T extends JniTypeToken> extends JniPtrImplBase<T> {
    public JniPtrImpl(long j) {
        super(j);
        if (j != 0) {
            return;
        }
        pf6.i("JNI Zero internal error: if the pointer is 0, it should be converted to null");
        throw null;
    }

    @Override // org.jni_zero.JniPtrImplBase
    public long getNativePtr() {
        long j = this.mNativePtr;
        if (j != 0) {
            return j;
        }
        knb.g("Safe JNI Pointer violation: Attempted to access a JniPtr after it was released.");
        return 0L;
    }

    public void release() {
        this.mNativePtr = 0L;
    }
}
