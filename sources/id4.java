// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class id4 {
    public static final /* synthetic */ int c = 0;
    public final tqa a = tqa.g();
    public boolean b;

    static {
        new id4(0);
    }

    public id4(int i) {
        a();
        a();
    }

    public static void b(fl2 fl2Var, dcg dcgVar, int i, Object obj) {
        if (dcgVar == dcg.d) {
            fl2Var.A(i, 3);
            ((q3) obj).b(fl2Var);
            fl2Var.A(i, 4);
        }
        fl2Var.A(i, dcgVar.b);
        switch (dcgVar.ordinal()) {
            case 0:
                fl2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                fl2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                fl2Var.E(((Long) obj).longValue());
                break;
            case 3:
                fl2Var.E(((Long) obj).longValue());
                break;
            case 4:
                fl2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                fl2Var.t(((Long) obj).longValue());
                break;
            case 6:
                fl2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                fl2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof v61)) {
                    fl2Var.z((String) obj);
                    break;
                } else {
                    fl2Var.p((v61) obj);
                    break;
                }
            case 9:
                ((q3) obj).b(fl2Var);
                break;
            case 10:
                q3 q3Var = (q3) obj;
                fl2Var.C(((mx4) q3Var).a(null));
                q3Var.b(fl2Var);
                break;
            case 11:
                if (!(obj instanceof v61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    fl2Var.C(length);
                    fl2Var.m(bArr, 0, length);
                    break;
                } else {
                    fl2Var.p((v61) obj);
                    break;
                }
            case 12:
                fl2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                fl2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                fl2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                fl2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                fl2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                fl2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        tqa tqaVar = this.a;
        int size = tqaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = tqaVar.d(i);
            if (d.getValue() instanceof mx4) {
                mx4 mx4Var = (mx4) d.getValue();
                mx4Var.getClass();
                q19 q19Var = q19.c;
                q19Var.getClass();
                q19Var.a(mx4Var.getClass()).c(mx4Var);
                mx4Var.h();
            }
        }
        if (!tqaVar.c) {
            if (tqaVar.a.size() > 0) {
                tqaVar.d(0).getKey().getClass();
                v8f.e();
                return;
            } else {
                Iterator it = tqaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    v8f.e();
                    return;
                }
            }
        }
        if (!tqaVar.c) {
            tqaVar.b = tqaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(tqaVar.b);
            tqaVar.e = tqaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(tqaVar.e);
            tqaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        id4 id4Var = new id4();
        tqa tqaVar = this.a;
        if (tqaVar.a.size() > 0) {
            Map.Entry d = tqaVar.d(0);
            if (d.getKey() != null) {
                v8f.e();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = tqaVar.e().iterator();
        if (!it.hasNext()) {
            return id4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            v8f.e();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof id4) {
            return this.a.equals(((id4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public id4() {
    }
}
