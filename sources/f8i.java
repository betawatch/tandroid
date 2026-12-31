// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class f8i {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
        } else {
            iArr[1] = 0;
            iArr[2] = Math.round((i2 * ws7.A3) / 480.0f);
        }
    }

    public static uad b(int i, int i2, int i3) {
        uad uadVar = new uad();
        hrc hrcVar = new hrc();
        uadVar.rect = hrcVar;
        hrcVar.x = i * 10;
        hrcVar.y = i2 * 10;
        int i4 = i3 * 10;
        hrcVar.w = i4;
        hrcVar.h = i4;
        return uadVar;
    }
}
