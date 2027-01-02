// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class q8i {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
        } else {
            iArr[1] = 0;
            iArr[2] = Math.round((i2 * jq7.A3) / 480.0f);
        }
    }

    public static yad b(int i, int i2, int i3) {
        yad yadVar = new yad();
        qqc qqcVar = new qqc();
        yadVar.rect = qqcVar;
        qqcVar.x = i * 10;
        qqcVar.y = i2 * 10;
        int i4 = i3 * 10;
        qqcVar.w = i4;
        qqcVar.h = i4;
        return yadVar;
    }
}
