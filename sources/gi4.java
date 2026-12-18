// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gi4 {
    public static final /* synthetic */ int c = 0;
    public final c5b a = c5b.g();
    public boolean b;

    static {
        new gi4(0);
    }

    public gi4(int i) {
        a();
        a();
    }

    public static void b(mo2 mo2Var, pod podVar, int i, Object obj) {
        if (podVar == pod.d) {
            mo2Var.A(i, 3);
            ((p3) obj).b(mo2Var);
            mo2Var.A(i, 4);
        }
        mo2Var.A(i, podVar.b);
        switch (podVar.ordinal()) {
            case 0:
                mo2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                mo2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                mo2Var.E(((Long) obj).longValue());
                break;
            case 3:
                mo2Var.E(((Long) obj).longValue());
                break;
            case 4:
                mo2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                mo2Var.t(((Long) obj).longValue());
                break;
            case 6:
                mo2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                mo2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof q71)) {
                    mo2Var.z((String) obj);
                    break;
                } else {
                    mo2Var.p((q71) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(mo2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                mo2Var.C(((d35) p3Var).a(null));
                p3Var.b(mo2Var);
                break;
            case 11:
                if (!(obj instanceof q71)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    mo2Var.C(length);
                    mo2Var.m(bArr, 0, length);
                    break;
                } else {
                    mo2Var.p((q71) obj);
                    break;
                }
            case 12:
                mo2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                mo2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                mo2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                mo2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                mo2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                mo2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        c5b c5bVar = this.a;
        int size = c5bVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = c5bVar.d(i);
            if (d.getValue() instanceof d35) {
                d35 d35Var = (d35) d.getValue();
                d35Var.getClass();
                oc9 oc9Var = oc9.c;
                oc9Var.getClass();
                oc9Var.a(d35Var.getClass()).c(d35Var);
                d35Var.h();
            }
        }
        if (!c5bVar.c) {
            if (c5bVar.a.size() > 0) {
                c5bVar.d(0).getKey().getClass();
                nhc.g();
                return;
            } else {
                Iterator it = c5bVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    nhc.g();
                    return;
                }
            }
        }
        if (!c5bVar.c) {
            c5bVar.b = c5bVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(c5bVar.b);
            c5bVar.e = c5bVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(c5bVar.e);
            c5bVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        gi4 gi4Var = new gi4();
        c5b c5bVar = this.a;
        if (c5bVar.a.size() > 0) {
            Map.Entry d = c5bVar.d(0);
            if (d.getKey() != null) {
                nhc.g();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = c5bVar.e().iterator();
        if (!it.hasNext()) {
            return gi4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            nhc.g();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gi4) {
            return this.a.equals(((gi4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public gi4() {
    }
}
