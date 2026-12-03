// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ld4 {
    public static final /* synthetic */ int c = 0;
    public final gta a = gta.g();
    public boolean b;

    static {
        new ld4(0);
    }

    public ld4(int i) {
        a();
        a();
    }

    public static void b(om2 om2Var, s9d s9dVar, int i, Object obj) {
        if (s9dVar == s9d.d) {
            om2Var.A(i, 3);
            ((p3) obj).b(om2Var);
            om2Var.A(i, 4);
        }
        om2Var.A(i, s9dVar.b);
        switch (s9dVar.ordinal()) {
            case 0:
                om2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                om2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                om2Var.E(((Long) obj).longValue());
                break;
            case 3:
                om2Var.E(((Long) obj).longValue());
                break;
            case 4:
                om2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                om2Var.t(((Long) obj).longValue());
                break;
            case 6:
                om2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                om2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof l61)) {
                    om2Var.z((String) obj);
                    break;
                } else {
                    om2Var.p((l61) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(om2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                om2Var.C(((rx4) p3Var).a(null));
                p3Var.b(om2Var);
                break;
            case 11:
                if (!(obj instanceof l61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    om2Var.C(length);
                    om2Var.m(bArr, 0, length);
                    break;
                } else {
                    om2Var.p((l61) obj);
                    break;
                }
            case 12:
                om2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                om2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                om2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                om2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                om2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                om2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        gta gtaVar = this.a;
        int size = gtaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = gtaVar.d(i);
            if (d.getValue() instanceof rx4) {
                rx4 rx4Var = (rx4) d.getValue();
                rx4Var.getClass();
                x19 x19Var = x19.c;
                x19Var.getClass();
                x19Var.a(rx4Var.getClass()).c(rx4Var);
                rx4Var.h();
            }
        }
        if (!gtaVar.c) {
            if (gtaVar.a.size() > 0) {
                gtaVar.d(0).getKey().getClass();
                qkc.c();
                return;
            } else {
                Iterator it = gtaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    qkc.c();
                    return;
                }
            }
        }
        if (!gtaVar.c) {
            gtaVar.b = gtaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(gtaVar.b);
            gtaVar.e = gtaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(gtaVar.e);
            gtaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        ld4 ld4Var = new ld4();
        gta gtaVar = this.a;
        if (gtaVar.a.size() > 0) {
            Map.Entry d = gtaVar.d(0);
            if (d.getKey() != null) {
                qkc.c();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = gtaVar.e().iterator();
        if (!it.hasNext()) {
            return ld4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            qkc.c();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ld4) {
            return this.a.equals(((ld4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ld4() {
    }
}
