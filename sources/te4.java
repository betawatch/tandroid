// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class te4 {
    public static final /* synthetic */ int c = 0;
    public final exa a = exa.g();
    public boolean b;

    static {
        new te4(0);
    }

    public te4(int i) {
        a();
        a();
    }

    public static void b(jn2 jn2Var, ced cedVar, int i, Object obj) {
        if (cedVar == ced.d) {
            jn2Var.A(i, 3);
            ((p3) obj).b(jn2Var);
            jn2Var.A(i, 4);
        }
        jn2Var.A(i, cedVar.b);
        switch (cedVar.ordinal()) {
            case 0:
                jn2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                jn2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                jn2Var.E(((Long) obj).longValue());
                break;
            case 3:
                jn2Var.E(((Long) obj).longValue());
                break;
            case 4:
                jn2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                jn2Var.t(((Long) obj).longValue());
                break;
            case 6:
                jn2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                jn2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof z61)) {
                    jn2Var.z((String) obj);
                    break;
                } else {
                    jn2Var.p((z61) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(jn2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                jn2Var.C(((az4) p3Var).a(null));
                p3Var.b(jn2Var);
                break;
            case 11:
                if (!(obj instanceof z61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    jn2Var.C(length);
                    jn2Var.m(bArr, 0, length);
                    break;
                } else {
                    jn2Var.p((z61) obj);
                    break;
                }
            case 12:
                jn2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                jn2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                jn2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                jn2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                jn2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                jn2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        exa exaVar = this.a;
        int size = exaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = exaVar.d(i);
            if (d.getValue() instanceof az4) {
                az4 az4Var = (az4) d.getValue();
                az4Var.getClass();
                u59 u59Var = u59.c;
                u59Var.getClass();
                u59Var.a(az4Var.getClass()).c(az4Var);
                az4Var.h();
            }
        }
        if (!exaVar.c) {
            if (exaVar.a.size() > 0) {
                exaVar.d(0).getKey().getClass();
                pfc.e();
                return;
            } else {
                Iterator it = exaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    pfc.e();
                    return;
                }
            }
        }
        if (!exaVar.c) {
            exaVar.b = exaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(exaVar.b);
            exaVar.e = exaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(exaVar.e);
            exaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        te4 te4Var = new te4();
        exa exaVar = this.a;
        if (exaVar.a.size() > 0) {
            Map.Entry d = exaVar.d(0);
            if (d.getKey() != null) {
                pfc.e();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = exaVar.e().iterator();
        if (!it.hasNext()) {
            return te4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            pfc.e();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof te4) {
            return this.a.equals(((te4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public te4() {
    }
}
