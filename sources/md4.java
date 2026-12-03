// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class md4 {
    public static final /* synthetic */ int c = 0;
    public final hta a = hta.g();
    public boolean b;

    static {
        new md4(0);
    }

    public md4(int i) {
        a();
        a();
    }

    public static void b(pm2 pm2Var, s9d s9dVar, int i, Object obj) {
        if (s9dVar == s9d.d) {
            pm2Var.A(i, 3);
            ((p3) obj).b(pm2Var);
            pm2Var.A(i, 4);
        }
        pm2Var.A(i, s9dVar.b);
        switch (s9dVar.ordinal()) {
            case 0:
                pm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                pm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                pm2Var.E(((Long) obj).longValue());
                break;
            case 3:
                pm2Var.E(((Long) obj).longValue());
                break;
            case 4:
                pm2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                pm2Var.t(((Long) obj).longValue());
                break;
            case 6:
                pm2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                pm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof m61)) {
                    pm2Var.z((String) obj);
                    break;
                } else {
                    pm2Var.p((m61) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(pm2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                pm2Var.C(((tx4) p3Var).a(null));
                p3Var.b(pm2Var);
                break;
            case 11:
                if (!(obj instanceof m61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    pm2Var.C(length);
                    pm2Var.m(bArr, 0, length);
                    break;
                } else {
                    pm2Var.p((m61) obj);
                    break;
                }
            case 12:
                pm2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                pm2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                pm2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                pm2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                pm2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                pm2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        hta htaVar = this.a;
        int size = htaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = htaVar.d(i);
            if (d.getValue() instanceof tx4) {
                tx4 tx4Var = (tx4) d.getValue();
                tx4Var.getClass();
                y19 y19Var = y19.c;
                y19Var.getClass();
                y19Var.a(tx4Var.getClass()).c(tx4Var);
                tx4Var.h();
            }
        }
        if (!htaVar.c) {
            if (htaVar.a.size() > 0) {
                htaVar.d(0).getKey().getClass();
                rkc.c();
                return;
            } else {
                Iterator it = htaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    rkc.c();
                    return;
                }
            }
        }
        if (!htaVar.c) {
            htaVar.b = htaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(htaVar.b);
            htaVar.e = htaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(htaVar.e);
            htaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        md4 md4Var = new md4();
        hta htaVar = this.a;
        if (htaVar.a.size() > 0) {
            Map.Entry d = htaVar.d(0);
            if (d.getKey() != null) {
                rkc.c();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = htaVar.e().iterator();
        if (!it.hasNext()) {
            return md4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            rkc.c();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof md4) {
            return this.a.equals(((md4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public md4() {
    }
}
