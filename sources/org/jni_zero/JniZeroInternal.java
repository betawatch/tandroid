package org.jni_zero;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class JniZeroInternal {
    private JniZeroInternal() {
    }

    public static JniRawPtr<?> createRawPtr(long j) {
        if (j == 0) {
            return null;
        }
        return new JniRawPtrImpl(j);
    }

    public static long getNativePtr(JniPtr<?> jniPtr) {
        if (jniPtr == null) {
            return 0L;
        }
        return ((JniPtrImplBase) jniPtr).getNativePtr();
    }
}
