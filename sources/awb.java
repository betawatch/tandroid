// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class awb extends fwb {
    public final fwb c;
    public final double d;
    public final double[] e;
    public final fwb[] f;

    public awb(fwb fwbVar, double d, double[] dArr, fwb[] fwbVarArr) {
        this.c = fwbVar;
        this.d = d;
        this.e = dArr;
        this.f = fwbVarArr;
    }

    @Override // fwb
    public final Object c(l55 l55Var) {
        double[] dArr = this.e;
        zvb zvbVar = null;
        if (dArr.length == 0) {
            return null;
        }
        double f = fwb.f(this.c.c(l55Var), 0.0f);
        double d = dArr[0];
        fwb[] fwbVarArr = this.f;
        if (f <= d) {
            return fwbVarArr[0].c(l55Var);
        }
        int length = dArr.length - 1;
        if (f >= dArr[length]) {
            return fwbVarArr[length].c(l55Var);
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
        Object c = fwbVarArr[i].c(l55Var);
        Object c2 = fwbVarArr[i3].c(l55Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d8 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d8.doubleValue()) * d6) + d8.doubleValue());
        }
        zvb d9 = c instanceof zvb ? (zvb) c : c instanceof String ? fwb.d((String) c) : null;
        if (c2 instanceof zvb) {
            zvbVar = (zvb) c2;
        } else if (c2 instanceof String) {
            zvbVar = fwb.d((String) c2);
        }
        if (d9 != null && zvbVar != null) {
            int i4 = d9.a;
            int i5 = zvbVar.a;
            float f2 = (float) d6;
            return new zvb((Math.round((((i5 >>> 24) - r4) * f2) + (i4 >>> 24)) << 24) | (Math.round(((((i5 >> 16) & v18.d4) - r5) * f2) + ((i4 >> 16) & v18.d4)) << 16) | (Math.round(((((i5 >> 8) & v18.d4) - r6) * f2) + ((i4 >> 8) & v18.d4)) << 8) | Math.round((((i5 & v18.d4) - r1) * f2) + (i4 & v18.d4)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list = (List) c;
            if (list.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    arrayList.add(Double.valueOf(((fwb.f(r6.get(i6), 0.0f) - r1) * d6) + fwb.f(list.get(i6), 0.0f)));
                }
                return arrayList;
            }
        }
        return d6 < 0.5d ? c : c2;
    }
}
