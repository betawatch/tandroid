// default package

import org.telegram.tgnet.tl.TL_videomessage;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class p5a {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
        } else {
            iArr[1] = 0;
            iArr[2] = Math.round((i2 * j38.A3) / 480.0f);
        }
    }

    public static TL_videomessage.TL_videoMessageMappedTrack b(int i, int i2, int i3) {
        TL_videomessage.TL_videoMessageMappedTrack tL_videoMessageMappedTrack = new TL_videomessage.TL_videoMessageMappedTrack();
        TL_videomessage.TL_rect tL_rect = new TL_videomessage.TL_rect();
        tL_videoMessageMappedTrack.rect = tL_rect;
        tL_rect.x = i * 10;
        tL_rect.y = i2 * 10;
        int i4 = i3 * 10;
        tL_rect.w = i4;
        tL_rect.h = i4;
        return tL_videoMessageMappedTrack;
    }
}
