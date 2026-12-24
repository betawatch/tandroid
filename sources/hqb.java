// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class hqb extends mqb {
    public final mqb c;
    public final double d;
    public final double[] e;
    public final mqb[] f;

    public hqb(mqb mqbVar, double d, double[] dArr, mqb[] mqbVarArr) {
        this.c = mqbVar;
        this.d = d;
        this.e = dArr;
        this.f = mqbVarArr;
    }

    @Override // mqb
    public final Object c(r15 r15Var) {
        double[] dArr = this.e;
        gqb gqbVar = null;
        if (dArr.length == 0) {
            return null;
        }
        double f = mqb.f(this.c.c(r15Var), 0.0f);
        double d = dArr[0];
        mqb[] mqbVarArr = this.f;
        if (f <= d) {
            return mqbVarArr[0].c(r15Var);
        }
        int length = dArr.length - 1;
        if (f >= dArr[length]) {
            return mqbVarArr[length].c(r15Var);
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
        Object c = mqbVarArr[i].c(r15Var);
        Object c2 = mqbVarArr[i3].c(r15Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d8 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d8.doubleValue()) * d6) + d8.doubleValue());
        }
        gqb d9 = c instanceof gqb ? (gqb) c : c instanceof String ? mqb.d((String) c) : null;
        if (c2 instanceof gqb) {
            gqbVar = (gqb) c2;
        } else if (c2 instanceof String) {
            gqbVar = mqb.d((String) c2);
        }
        if (d9 != null && gqbVar != null) {
            int i4 = d9.a;
            int i5 = gqbVar.a;
            float f2 = (float) d6;
            return new gqb((Math.round((((i5 >>> 24) - r4) * f2) + (i4 >>> 24)) << 24) | (Math.round(((((i5 >> 16) & xw7.d4) - r5) * f2) + ((i4 >> 16) & xw7.d4)) << 16) | (Math.round(((((i5 >> 8) & xw7.d4) - r6) * f2) + ((i4 >> 8) & xw7.d4)) << 8) | Math.round((((i5 & xw7.d4) - r1) * f2) + (i4 & xw7.d4)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list = (List) c;
            if (list.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    arrayList.add(Double.valueOf(((mqb.f(r6.get(i6), 0.0f) - r1) * d6) + mqb.f(list.get(i6), 0.0f)));
                }
                return arrayList;
            }
        }
        return d6 < 0.5d ? c : c2;
    }
}
