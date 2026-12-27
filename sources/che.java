// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class che extends bhe {
    public hh8[] a;
    public String b;
    public int c;

    public che(che cheVar) {
        this.a = null;
        this.c = 0;
        this.b = cheVar.b;
        this.a = y1h.e(cheVar.a);
    }

    public hh8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(hh8[] hh8VarArr) {
        if (!y1h.a(this.a, hh8VarArr)) {
            this.a = y1h.e(hh8VarArr);
            return;
        }
        hh8[] hh8VarArr2 = this.a;
        for (int i = 0; i < hh8VarArr.length; i++) {
            hh8VarArr2[i].a = hh8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = hh8VarArr[i].b;
                if (i2 < fArr.length) {
                    hh8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public che() {
        this.a = null;
        this.c = 0;
    }
}
