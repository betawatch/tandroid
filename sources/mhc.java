// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class mhc extends lhc {
    public v48[] a;
    public String b;
    public int c;

    public mhc(mhc mhcVar) {
        this.a = null;
        this.c = 0;
        this.b = mhcVar.b;
        this.a = zze.e(mhcVar.a);
    }

    public v48[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(v48[] v48VarArr) {
        if (!zze.a(this.a, v48VarArr)) {
            this.a = zze.e(v48VarArr);
            return;
        }
        v48[] v48VarArr2 = this.a;
        for (int i = 0; i < v48VarArr.length; i++) {
            v48VarArr2[i].a = v48VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = v48VarArr[i].b;
                if (i2 < fArr.length) {
                    v48VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public mhc() {
        this.a = null;
        this.c = 0;
    }
}
