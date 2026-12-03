// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    public static void b(om2 om2Var, t9d t9dVar, int i, Object obj) {
        if (t9dVar == t9d.d) {
            om2Var.A(i, 3);
            ((p3) obj).b(om2Var);
            om2Var.A(i, 4);
        }
        om2Var.A(i, t9dVar.b);
        switch (t9dVar.ordinal()) {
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
                om2Var.C(((sx4) p3Var).a(null));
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
        hta htaVar = this.a;
        int size = htaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = htaVar.d(i);
            if (d.getValue() instanceof sx4) {
                sx4 sx4Var = (sx4) d.getValue();
                sx4Var.getClass();
                y19 y19Var = y19.c;
                y19Var.getClass();
                y19Var.a(sx4Var.getClass()).c(sx4Var);
                sx4Var.h();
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
