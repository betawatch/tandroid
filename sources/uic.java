// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
