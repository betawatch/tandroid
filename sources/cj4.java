// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cj4 {
    public static final /* synthetic */ int c = 0;
    public final t5b a = t5b.g();
    public boolean b;

    static {
        new cj4(0);
    }

    public cj4(int i) {
        a();
        a();
    }

    public static void b(fp2 fp2Var, u8f u8fVar, int i, Object obj) {
        if (u8fVar == u8f.d) {
            fp2Var.A(i, 3);
            ((p3) obj).b(fp2Var);
            fp2Var.A(i, 4);
        }
        fp2Var.A(i, u8fVar.b);
        switch (u8fVar.ordinal()) {
            case 0:
                fp2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                fp2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                fp2Var.E(((Long) obj).longValue());
                break;
            case 3:
                fp2Var.E(((Long) obj).longValue());
                break;
            case 4:
                fp2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                fp2Var.t(((Long) obj).longValue());
                break;
            case 6:
                fp2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                fp2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof j81)) {
                    fp2Var.z((String) obj);
                    break;
                } else {
                    fp2Var.p((j81) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(fp2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                fp2Var.C(((b45) p3Var).a(null));
                p3Var.b(fp2Var);
                break;
            case 11:
                if (!(obj instanceof j81)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    fp2Var.C(length);
                    fp2Var.m(bArr, 0, length);
                    break;
                } else {
                    fp2Var.p((j81) obj);
                    break;
                }
            case 12:
                fp2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                fp2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                fp2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                fp2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                fp2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                fp2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        t5b t5bVar = this.a;
        int size = t5bVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = t5bVar.d(i);
            if (d.getValue() instanceof b45) {
                b45 b45Var = (b45) d.getValue();
                b45Var.getClass();
                cd9 cd9Var = cd9.c;
                cd9Var.getClass();
                cd9Var.a(b45Var.getClass()).c(b45Var);
                b45Var.h();
            }
        }
        if (!t5bVar.c) {
            if (t5bVar.a.size() > 0) {
                t5bVar.d(0).getKey().getClass();
                mvd.f();
                return;
            } else {
                Iterator it = t5bVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    mvd.f();
                    return;
                }
            }
        }
        if (!t5bVar.c) {
            t5bVar.b = t5bVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(t5bVar.b);
            t5bVar.e = t5bVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(t5bVar.e);
            t5bVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        cj4 cj4Var = new cj4();
        t5b t5bVar = this.a;
        if (t5bVar.a.size() > 0) {
            Map.Entry d = t5bVar.d(0);
            if (d.getKey() != null) {
                mvd.f();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = t5bVar.e().iterator();
        if (!it.hasNext()) {
            return cj4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            mvd.f();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cj4) {
            return this.a.equals(((cj4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public cj4() {
    }
}
