// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mf4 {
    public static final /* synthetic */ int c = 0;
    public final lxa a = lxa.g();
    public boolean b;

    static {
        new mf4(0);
    }

    public mf4(int i) {
        a();
        a();
    }

    public static void b(sm2 sm2Var, o4g o4gVar, int i, Object obj) {
        if (o4gVar == o4g.d) {
            sm2Var.A(i, 3);
            ((p3) obj).b(sm2Var);
            sm2Var.A(i, 4);
        }
        sm2Var.A(i, o4gVar.b);
        switch (o4gVar.ordinal()) {
            case 0:
                sm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                sm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                sm2Var.E(((Long) obj).longValue());
                break;
            case 3:
                sm2Var.E(((Long) obj).longValue());
                break;
            case 4:
                sm2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                sm2Var.t(((Long) obj).longValue());
                break;
            case 6:
                sm2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                sm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof h71)) {
                    sm2Var.z((String) obj);
                    break;
                } else {
                    sm2Var.p((h71) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(sm2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                sm2Var.C(((c05) p3Var).a(null));
                p3Var.b(sm2Var);
                break;
            case 11:
                if (!(obj instanceof h71)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    sm2Var.C(length);
                    sm2Var.m(bArr, 0, length);
                    break;
                } else {
                    sm2Var.p((h71) obj);
                    break;
                }
            case 12:
                sm2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                sm2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                sm2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                sm2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                sm2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                sm2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        lxa lxaVar = this.a;
        int size = lxaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = lxaVar.d(i);
            if (d.getValue() instanceof c05) {
                c05 c05Var = (c05) d.getValue();
                c05Var.getClass();
                x69 x69Var = x69.c;
                x69Var.getClass();
                x69Var.a(c05Var.getClass()).c(c05Var);
                c05Var.h();
            }
        }
        if (!lxaVar.c) {
            if (lxaVar.a.size() > 0) {
                lxaVar.d(0).getKey().getClass();
                cze.e();
                return;
            } else {
                Iterator it = lxaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    cze.e();
                    return;
                }
            }
        }
        if (!lxaVar.c) {
            lxaVar.b = lxaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(lxaVar.b);
            lxaVar.e = lxaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(lxaVar.e);
            lxaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        mf4 mf4Var = new mf4();
        lxa lxaVar = this.a;
        if (lxaVar.a.size() > 0) {
            Map.Entry d = lxaVar.d(0);
            if (d.getKey() != null) {
                cze.e();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = lxaVar.e().iterator();
        if (!it.hasNext()) {
            return mf4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            cze.e();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mf4) {
            return this.a.equals(((mf4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public mf4() {
    }
}
