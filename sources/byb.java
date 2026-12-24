// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class byb extends gyb {
    public final gyb c;
    public final double d;
    public final double[] e;
    public final gyb[] f;

    public byb(gyb gybVar, double d, double[] dArr, gyb[] gybVarArr) {
        this.c = gybVar;
        this.d = d;
        this.e = dArr;
        this.f = gybVarArr;
    }

    @Override // gyb
    public final Object c(s65 s65Var) {
        double[] dArr = this.e;
        ayb aybVar = null;
        if (dArr.length == 0) {
            return null;
        }
        double f = gyb.f(this.c.c(s65Var), 0.0f);
        double d = dArr[0];
        gyb[] gybVarArr = this.f;
        if (f <= d) {
            return gybVarArr[0].c(s65Var);
        }
        int length = dArr.length - 1;
        if (f >= dArr[length]) {
            return gybVarArr[length].c(s65Var);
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
        Object c = gybVarArr[i].c(s65Var);
        Object c2 = gybVarArr[i3].c(s65Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d8 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d8.doubleValue()) * d6) + d8.doubleValue());
        }
        ayb d9 = c instanceof ayb ? (ayb) c : c instanceof String ? gyb.d((String) c) : null;
        if (c2 instanceof ayb) {
            aybVar = (ayb) c2;
        } else if (c2 instanceof String) {
            aybVar = gyb.d((String) c2);
        }
        if (d9 != null && aybVar != null) {
            int i4 = d9.a;
            int i5 = aybVar.a;
            float f2 = (float) d6;
            return new ayb((Math.round((((i5 >>> 24) - r4) * f2) + (i4 >>> 24)) << 24) | (Math.round(((((i5 >> 16) & j38.d4) - r5) * f2) + ((i4 >> 16) & j38.d4)) << 16) | (Math.round(((((i5 >> 8) & j38.d4) - r6) * f2) + ((i4 >> 8) & j38.d4)) << 8) | Math.round((((i5 & j38.d4) - r1) * f2) + (i4 & j38.d4)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list = (List) c;
            if (list.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    arrayList.add(Double.valueOf(((gyb.f(r6.get(i6), 0.0f) - r1) * d6) + gyb.f(list.get(i6), 0.0f)));
                }
                return arrayList;
            }
        }
        return d6 < 0.5d ? c : c2;
    }
}
