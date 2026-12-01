// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rc4 {
    public static final /* synthetic */ int c = 0;
    public final nsa a = nsa.g();
    public boolean b;

    static {
        new rc4(0);
    }

    public rc4(int i) {
        a();
        a();
    }

    public static void b(am2 am2Var, t8d t8dVar, int i, Object obj) {
        if (t8dVar == t8d.d) {
            am2Var.A(i, 3);
            ((p3) obj).b(am2Var);
            am2Var.A(i, 4);
        }
        am2Var.A(i, t8dVar.b);
        switch (t8dVar.ordinal()) {
            case 0:
                am2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                am2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                am2Var.E(((Long) obj).longValue());
                break;
            case 3:
                am2Var.E(((Long) obj).longValue());
                break;
            case 4:
                am2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                am2Var.t(((Long) obj).longValue());
                break;
            case 6:
                am2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                am2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof z51)) {
                    am2Var.z((String) obj);
                    break;
                } else {
                    am2Var.p((z51) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(am2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                am2Var.C(((yw4) p3Var).a(null));
                p3Var.b(am2Var);
                break;
            case 11:
                if (!(obj instanceof z51)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    am2Var.C(length);
                    am2Var.m(bArr, 0, length);
                    break;
                } else {
                    am2Var.p((z51) obj);
                    break;
                }
            case 12:
                am2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                am2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                am2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                am2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                am2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                am2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        nsa nsaVar = this.a;
        int size = nsaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = nsaVar.d(i);
            if (d.getValue() instanceof yw4) {
                yw4 yw4Var = (yw4) d.getValue();
                yw4Var.getClass();
                g19 g19Var = g19.c;
                g19Var.getClass();
                g19Var.a(yw4Var.getClass()).c(yw4Var);
                yw4Var.h();
            }
        }
        if (!nsaVar.c) {
            if (nsaVar.a.size() > 0) {
                nsaVar.d(0).getKey().getClass();
                kic.d();
                return;
            } else {
                Iterator it = nsaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    kic.d();
                    return;
                }
            }
        }
        if (!nsaVar.c) {
            nsaVar.b = nsaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(nsaVar.b);
            nsaVar.e = nsaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(nsaVar.e);
            nsaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        rc4 rc4Var = new rc4();
        nsa nsaVar = this.a;
        if (nsaVar.a.size() > 0) {
            Map.Entry d = nsaVar.d(0);
            if (d.getKey() != null) {
                kic.d();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = nsaVar.e().iterator();
        if (!it.hasNext()) {
            return rc4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            kic.d();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rc4) {
            return this.a.equals(((rc4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public rc4() {
    }
}
