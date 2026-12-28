// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class nwh {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
        } else {
            iArr[1] = 0;
            iArr[2] = Math.round((i2 * yv7.A3) / 480.0f);
        }
    }

    public static i1d b(int i, int i2, int i3) {
        i1d i1dVar = new i1d();
        mlc mlcVar = new mlc();
        i1dVar.rect = mlcVar;
        mlcVar.x = i * 10;
        mlcVar.y = i2 * 10;
        int i4 = i3 * 10;
        mlcVar.w = i4;
        mlcVar.h = i4;
        return i1dVar;
    }
}
