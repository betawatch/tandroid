// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class uic extends tic {
    public a68[] a;
    public String b;
    public int c;

    public uic(uic uicVar) {
        this.a = null;
        this.c = 0;
        this.b = uicVar.b;
        this.a = g1f.e(uicVar.a);
    }

    public a68[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(a68[] a68VarArr) {
        if (!g1f.a(this.a, a68VarArr)) {
            this.a = g1f.e(a68VarArr);
            return;
        }
        a68[] a68VarArr2 = this.a;
        for (int i = 0; i < a68VarArr.length; i++) {
            a68VarArr2[i].a = a68VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = a68VarArr[i].b;
                if (i2 < fArr.length) {
                    a68VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public uic() {
        this.a = null;
        this.c = 0;
    }
}
