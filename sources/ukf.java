// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ukf extends tkf {
    public w48[] a;
    public String b;
    public int c;

    public ukf(ukf ukfVar) {
        this.a = null;
        this.c = 0;
        this.b = ukfVar.b;
        this.a = o6i.e(ukfVar.a);
    }

    public w48[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(w48[] w48VarArr) {
        if (!o6i.a(this.a, w48VarArr)) {
            this.a = o6i.e(w48VarArr);
            return;
        }
        w48[] w48VarArr2 = this.a;
        for (int i = 0; i < w48VarArr.length; i++) {
            w48VarArr2[i].a = w48VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = w48VarArr[i].b;
                if (i2 < fArr.length) {
                    w48VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public ukf() {
        this.a = null;
        this.c = 0;
    }
}
