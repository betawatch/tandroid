// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class k4h {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
        } else {
            iArr[1] = 0;
            iArr[2] = Math.round((i2 * q28.A3) / 480.0f);
        }
    }

    public static wec b(int i, int i2, int i3) {
        wec wecVar = new wec();
        d6c d6cVar = new d6c();
        wecVar.rect = d6cVar;
        d6cVar.x = i * 10;
        d6cVar.y = i2 * 10;
        int i4 = i3 * 10;
        d6cVar.w = i4;
        d6cVar.h = i4;
        return wecVar;
    }
}
