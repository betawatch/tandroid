// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class obb extends tbb {
    public final tbb c;
    public final double d;
    public final double[] e;
    public final tbb[] f;

    public obb(tbb tbbVar, double d, double[] dArr, tbb[] tbbVarArr) {
        this.c = tbbVar;
        this.d = d;
        this.e = dArr;
        this.f = tbbVarArr;
    }

    @Override // tbb
    public final Object c(by4 by4Var) {
        double[] dArr = this.e;
        nbb nbbVar = null;
        if (dArr.length == 0) {
            return null;
        }
        double f = tbb.f(this.c.c(by4Var), 0.0f);
        double d = dArr[0];
        tbb[] tbbVarArr = this.f;
        if (f <= d) {
            return tbbVarArr[0].c(by4Var);
        }
        int length = dArr.length - 1;
        if (f >= dArr[length]) {
            return tbbVarArr[length].c(by4Var);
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
        Object c = tbbVarArr[i].c(by4Var);
        Object c2 = tbbVarArr[i3].c(by4Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d8 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d8.doubleValue()) * d6) + d8.doubleValue());
        }
        nbb d9 = c instanceof nbb ? (nbb) c : c instanceof String ? tbb.d((String) c) : null;
        if (c2 instanceof nbb) {
            nbbVar = (nbb) c2;
        } else if (c2 instanceof String) {
            nbbVar = tbb.d((String) c2);
        }
        if (d9 != null && nbbVar != null) {
            int i4 = d9.a;
            int i5 = nbbVar.a;
            float f2 = (float) d6;
            return new nbb((Math.round((((i5 >>> 24) - r4) * f2) + (i4 >>> 24)) << 24) | (Math.round(((((i5 >> 16) & jq7.d4) - r5) * f2) + ((i4 >> 16) & jq7.d4)) << 16) | (Math.round(((((i5 >> 8) & jq7.d4) - r6) * f2) + ((i4 >> 8) & jq7.d4)) << 8) | Math.round((((i5 & jq7.d4) - r1) * f2) + (i4 & jq7.d4)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list = (List) c;
            if (list.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    arrayList.add(Double.valueOf(((tbb.f(r6.get(i6), 0.0f) - r1) * d6) + tbb.f(list.get(i6), 0.0f)));
                }
                return arrayList;
            }
        }
        return d6 < 0.5d ? c : c2;
    }
}
