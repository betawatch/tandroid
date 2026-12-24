// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kj4 {
    public static final /* synthetic */ int c = 0;
    public final z6b a = z6b.g();
    public boolean b;

    static {
        new kj4(0);
    }

    public kj4(int i) {
        a();
        a();
    }

    public static void b(op2 op2Var, erd erdVar, int i, Object obj) {
        if (erdVar == erd.d) {
            op2Var.A(i, 3);
            ((p3) obj).b(op2Var);
            op2Var.A(i, 4);
        }
        op2Var.A(i, erdVar.b);
        switch (erdVar.ordinal()) {
            case 0:
                op2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                op2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                op2Var.E(((Long) obj).longValue());
                break;
            case 3:
                op2Var.E(((Long) obj).longValue());
                break;
            case 4:
                op2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                op2Var.t(((Long) obj).longValue());
                break;
            case 6:
                op2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                op2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof q81)) {
                    op2Var.z((String) obj);
                    break;
                } else {
                    op2Var.p((q81) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(op2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                op2Var.C(((h45) p3Var).a(null));
                p3Var.b(op2Var);
                break;
            case 11:
                if (!(obj instanceof q81)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    op2Var.C(length);
                    op2Var.m(bArr, 0, length);
                    break;
                } else {
                    op2Var.p((q81) obj);
                    break;
                }
            case 12:
                op2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                op2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                op2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                op2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                op2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                op2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        z6b z6bVar = this.a;
        int size = z6bVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = z6bVar.d(i);
            if (d.getValue() instanceof h45) {
                h45 h45Var = (h45) d.getValue();
                h45Var.getClass();
                ge9 ge9Var = ge9.c;
                ge9Var.getClass();
                ge9Var.a(h45Var.getClass()).c(h45Var);
                h45Var.h();
            }
        }
        if (!z6bVar.c) {
            if (z6bVar.a.size() > 0) {
                z6bVar.d(0).getKey().getClass();
                w5c.o();
                return;
            } else {
                Iterator it = z6bVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    w5c.o();
                    return;
                }
            }
        }
        if (!z6bVar.c) {
            z6bVar.b = z6bVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(z6bVar.b);
            z6bVar.e = z6bVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(z6bVar.e);
            z6bVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        kj4 kj4Var = new kj4();
        z6b z6bVar = this.a;
        if (z6bVar.a.size() > 0) {
            Map.Entry d = z6bVar.d(0);
            if (d.getKey() != null) {
                w5c.o();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = z6bVar.e().iterator();
        if (!it.hasNext()) {
            return kj4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            w5c.o();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kj4) {
            return this.a.equals(((kj4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public kj4() {
    }
}
