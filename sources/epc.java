// default package

import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class epc {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[VideoFrame.TextureBuffer.Type.values().length];
        a = iArr;
        try {
            iArr[VideoFrame.TextureBuffer.Type.OES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[VideoFrame.TextureBuffer.Type.RGB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
