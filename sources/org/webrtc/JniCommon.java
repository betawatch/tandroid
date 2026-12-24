package org.webrtc;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class JniCommon {

    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
    interface Natives {
        void addRef(long j);

        ByteBuffer allocateByteBuffer(int i);

        void freeByteBuffer(ByteBuffer byteBuffer);

        void releaseRef(long j);
    }

    public static void nativeAddRef(long j) {
        JniCommonJni.get().addRef(j);
    }

    public static ByteBuffer nativeAllocateByteBuffer(int i) {
        return JniCommonJni.get().allocateByteBuffer(i);
    }

    public static void nativeFreeByteBuffer(ByteBuffer byteBuffer) {
        JniCommonJni.get().freeByteBuffer(byteBuffer);
    }

    public static void nativeReleaseRef(long j) {
        JniCommonJni.get().releaseRef(j);
    }
}
