// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class aoc extends znc {
    public ja8[] a;
    public String b;
    public int c;

    public aoc(aoc aocVar) {
        this.a = null;
        this.c = 0;
        this.b = aocVar.b;
        this.a = z6f.e(aocVar.a);
    }

    public ja8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ja8[] ja8VarArr) {
        if (!z6f.a(this.a, ja8VarArr)) {
            this.a = z6f.e(ja8VarArr);
            return;
        }
        ja8[] ja8VarArr2 = this.a;
        for (int i = 0; i < ja8VarArr.length; i++) {
            ja8VarArr2[i].a = ja8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = ja8VarArr[i].b;
                if (i2 < fArr.length) {
                    ja8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public aoc() {
        this.a = null;
        this.c = 0;
    }
}
