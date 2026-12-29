// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class e0i {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
        } else {
            iArr[1] = 0;
            iArr[2] = Math.round((i2 * ex7.A3) / 480.0f);
        }
    }

    public static c4d b(int i, int i2, int i3) {
        c4d c4dVar = new c4d();
        eoc eocVar = new eoc();
        c4dVar.rect = eocVar;
        eocVar.x = i * 10;
        eocVar.y = i2 * 10;
        int i4 = i3 * 10;
        eocVar.w = i4;
        eocVar.h = i4;
        return c4dVar;
    }
}
