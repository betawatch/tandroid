// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ce4 {
    public static final /* synthetic */ int c = 0;
    public final sva a = sva.g();
    public boolean b;

    static {
        new ce4(0);
    }

    public ce4(int i) {
        a();
        a();
    }

    public static void b(xm2 xm2Var, ybd ybdVar, int i, Object obj) {
        if (ybdVar == ybd.d) {
            xm2Var.A(i, 3);
            ((p3) obj).b(xm2Var);
            xm2Var.A(i, 4);
        }
        xm2Var.A(i, ybdVar.b);
        switch (ybdVar.ordinal()) {
            case 0:
                xm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                xm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                xm2Var.E(((Long) obj).longValue());
                break;
            case 3:
                xm2Var.E(((Long) obj).longValue());
                break;
            case 4:
                xm2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                xm2Var.t(((Long) obj).longValue());
                break;
            case 6:
                xm2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                xm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof w61)) {
                    xm2Var.z((String) obj);
                    break;
                } else {
                    xm2Var.p((w61) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(xm2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                xm2Var.C(((jy4) p3Var).a(null));
                p3Var.b(xm2Var);
                break;
            case 11:
                if (!(obj instanceof w61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    xm2Var.C(length);
                    xm2Var.m(bArr, 0, length);
                    break;
                } else {
                    xm2Var.p((w61) obj);
                    break;
                }
            case 12:
                xm2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                xm2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                xm2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                xm2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                xm2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                xm2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        sva svaVar = this.a;
        int size = svaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = svaVar.d(i);
            if (d.getValue() instanceof jy4) {
                jy4 jy4Var = (jy4) d.getValue();
                jy4Var.getClass();
                o49 o49Var = o49.c;
                o49Var.getClass();
                o49Var.a(jy4Var.getClass()).c(jy4Var);
                jy4Var.h();
            }
        }
        if (!svaVar.c) {
            if (svaVar.a.size() > 0) {
                svaVar.d(0).getKey().getClass();
                odc.d();
                return;
            } else {
                Iterator it = svaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    odc.d();
                    return;
                }
            }
        }
        if (!svaVar.c) {
            svaVar.b = svaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(svaVar.b);
            svaVar.e = svaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(svaVar.e);
            svaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        ce4 ce4Var = new ce4();
        sva svaVar = this.a;
        if (svaVar.a.size() > 0) {
            Map.Entry d = svaVar.d(0);
            if (d.getKey() != null) {
                odc.d();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = svaVar.e().iterator();
        if (!it.hasNext()) {
            return ce4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            odc.d();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ce4) {
            return this.a.equals(((ce4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ce4() {
    }
}
