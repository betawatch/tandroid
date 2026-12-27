// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class uxb extends zxb {
    public final zxb c;
    public final double d;
    public final double[] e;
    public final zxb[] f;

    public uxb(zxb zxbVar, double d, double[] dArr, zxb[] zxbVarArr) {
        this.c = zxbVar;
        this.d = d;
        this.e = dArr;
        this.f = zxbVarArr;
    }

    @Override // zxb
    public final Object c(m65 m65Var) {
        double[] dArr = this.e;
        txb txbVar = null;
        if (dArr.length == 0) {
            return null;
        }
        double f = zxb.f(this.c.c(m65Var), 0.0f);
        double d = dArr[0];
        zxb[] zxbVarArr = this.f;
        if (f <= d) {
            return zxbVarArr[0].c(m65Var);
        }
        int length = dArr.length - 1;
        if (f >= dArr[length]) {
            return zxbVarArr[length].c(m65Var);
        }
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (f < dArr[i2]) {
                break;
            }
            i = i2;
        }
        int i3 = i + 1;
        double d2 = dArr[i3];
        double d3 = dArr[i];
        double d4 = d2 - d3;
        double d5 = f - d3;
        double d6 = 0.0d;
        if (d4 != 0.0d) {
            double d7 = this.d;
            if (d7 != 1.0d) {
                d5 = Math.pow(d7, d5) - 1.0d;
                d4 = Math.pow(d7, d4) - 1.0d;
            }
            d6 = d5 / d4;
        }
        Object c = zxbVarArr[i].c(m65Var);
        Object c2 = zxbVarArr[i3].c(m65Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d8 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d8.doubleValue()) * d6) + d8.doubleValue());
        }
        txb d9 = c instanceof txb ? (txb) c : c instanceof String ? zxb.d((String) c) : null;
        if (c2 instanceof txb) {
            txbVar = (txb) c2;
        } else if (c2 instanceof String) {
            txbVar = zxb.d((String) c2);
        }
        if (d9 != null && txbVar != null) {
            int i4 = d9.a;
            int i5 = txbVar.a;
            float f2 = (float) d6;
            return new txb((Math.round((((i5 >>> 24) - r4) * f2) + (i4 >>> 24)) << 24) | (Math.round(((((i5 >> 16) & e38.d4) - r5) * f2) + ((i4 >> 16) & e38.d4)) << 16) | (Math.round(((((i5 >> 8) & e38.d4) - r6) * f2) + ((i4 >> 8) & e38.d4)) << 8) | Math.round((((i5 & e38.d4) - r1) * f2) + (i4 & e38.d4)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list = (List) c;
            if (list.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    arrayList.add(Double.valueOf(((zxb.f(r6.get(i6), 0.0f) - r1) * d6) + zxb.f(list.get(i6), 0.0f)));
                }
                return arrayList;
            }
        }
        return d6 < 0.5d ? c : c2;
    }
}
