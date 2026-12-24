// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qe4 {
    public static final /* synthetic */ int c = 0;
    public final fza a = fza.g();
    public boolean b;

    static {
        new qe4(0);
    }

    public qe4(int i) {
        a();
        a();
    }

    public static void b(hn2 hn2Var, ohd ohdVar, int i, Object obj) {
        if (ohdVar == ohd.d) {
            hn2Var.A(i, 3);
            ((p3) obj).b(hn2Var);
            hn2Var.A(i, 4);
        }
        hn2Var.A(i, ohdVar.b);
        switch (ohdVar.ordinal()) {
            case 0:
                hn2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                hn2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                hn2Var.E(((Long) obj).longValue());
                break;
            case 3:
                hn2Var.E(((Long) obj).longValue());
                break;
            case 4:
                hn2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                hn2Var.t(((Long) obj).longValue());
                break;
            case 6:
                hn2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                hn2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof w61)) {
                    hn2Var.z((String) obj);
                    break;
                } else {
                    hn2Var.p((w61) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(hn2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                hn2Var.C(((gz4) p3Var).a(null));
                p3Var.b(hn2Var);
                break;
            case 11:
                if (!(obj instanceof w61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    hn2Var.C(length);
                    hn2Var.m(bArr, 0, length);
                    break;
                } else {
                    hn2Var.p((w61) obj);
                    break;
                }
            case 12:
                hn2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                hn2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                hn2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                hn2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                hn2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                hn2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        fza fzaVar = this.a;
        int size = fzaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = fzaVar.d(i);
            if (d.getValue() instanceof gz4) {
                gz4 gz4Var = (gz4) d.getValue();
                gz4Var.getClass();
                q79 q79Var = q79.c;
                q79Var.getClass();
                q79Var.a(gz4Var.getClass()).c(gz4Var);
                gz4Var.h();
            }
        }
        if (!fzaVar.c) {
            if (fzaVar.a.size() > 0) {
                fzaVar.d(0).getKey().getClass();
                xhc.e();
                return;
            } else {
                Iterator it = fzaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    xhc.e();
                    return;
                }
            }
        }
        if (!fzaVar.c) {
            fzaVar.b = fzaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(fzaVar.b);
            fzaVar.e = fzaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(fzaVar.e);
            fzaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        qe4 qe4Var = new qe4();
        fza fzaVar = this.a;
        if (fzaVar.a.size() > 0) {
            Map.Entry d = fzaVar.d(0);
            if (d.getKey() != null) {
                xhc.e();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = fzaVar.e().iterator();
        if (!it.hasNext()) {
            return qe4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            xhc.e();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qe4) {
            return this.a.equals(((qe4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public qe4() {
    }
}
