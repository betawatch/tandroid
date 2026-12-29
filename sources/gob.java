// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class gob extends lob {
    public final lob c;
    public final double d;
    public final double[] e;
    public final lob[] f;

    public gob(lob lobVar, double d, double[] dArr, lob[] lobVarArr) {
        this.c = lobVar;
        this.d = d;
        this.e = dArr;
        this.f = lobVarArr;
    }

    @Override // lob
    public final Object c(m25 m25Var) {
        double[] dArr = this.e;
        fob fobVar = null;
        if (dArr.length == 0) {
            return null;
        }
        double f = lob.f(this.c.c(m25Var), 0.0f);
        double d = dArr[0];
        lob[] lobVarArr = this.f;
        if (f <= d) {
            return lobVarArr[0].c(m25Var);
        }
        int length = dArr.length - 1;
        if (f >= dArr[length]) {
            return lobVarArr[length].c(m25Var);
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
        Object c = lobVarArr[i].c(m25Var);
        Object c2 = lobVarArr[i3].c(m25Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d8 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d8.doubleValue()) * d6) + d8.doubleValue());
        }
        fob d9 = c instanceof fob ? (fob) c : c instanceof String ? lob.d((String) c) : null;
        if (c2 instanceof fob) {
            fobVar = (fob) c2;
        } else if (c2 instanceof String) {
            fobVar = lob.d((String) c2);
        }
        if (d9 != null && fobVar != null) {
            int i4 = d9.a;
            int i5 = fobVar.a;
            float f2 = (float) d6;
            return new fob((Math.round((((i5 >>> 24) - r4) * f2) + (i4 >>> 24)) << 24) | (Math.round(((((i5 >> 16) & ex7.d4) - r5) * f2) + ((i4 >> 16) & ex7.d4)) << 16) | (Math.round(((((i5 >> 8) & ex7.d4) - r6) * f2) + ((i4 >> 8) & ex7.d4)) << 8) | Math.round((((i5 & ex7.d4) - r1) * f2) + (i4 & ex7.d4)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list = (List) c;
            if (list.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    arrayList.add(Double.valueOf(((lob.f(r6.get(i6), 0.0f) - r1) * d6) + lob.f(list.get(i6), 0.0f)));
                }
                return arrayList;
            }
        }
        return d6 < 0.5d ? c : c2;
    }
}
