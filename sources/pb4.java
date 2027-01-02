// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pb4 {
    public static final /* synthetic */ int c = 0;
    public final xla a = xla.g();
    public boolean b;

    static {
        new pb4(0);
    }

    public pb4(int i) {
        a();
        a();
    }

    public static void b(jk2 jk2Var, acg acgVar, int i, Object obj) {
        if (acgVar == acg.d) {
            jk2Var.A(i, 3);
            ((q3) obj).b(jk2Var);
            jk2Var.A(i, 4);
        }
        jk2Var.A(i, acgVar.b);
        switch (acgVar.ordinal()) {
            case 0:
                jk2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                jk2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                jk2Var.E(((Long) obj).longValue());
                break;
            case 3:
                jk2Var.E(((Long) obj).longValue());
                break;
            case 4:
                jk2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                jk2Var.t(((Long) obj).longValue());
                break;
            case 6:
                jk2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                jk2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof p61)) {
                    jk2Var.z((String) obj);
                    break;
                } else {
                    jk2Var.p((p61) obj);
                    break;
                }
            case 9:
                ((q3) obj).b(jk2Var);
                break;
            case 10:
                q3 q3Var = (q3) obj;
                jk2Var.C(((sv4) q3Var).a(null));
                q3Var.b(jk2Var);
                break;
            case 11:
                if (!(obj instanceof p61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    jk2Var.C(length);
                    jk2Var.m(bArr, 0, length);
                    break;
                } else {
                    jk2Var.p((p61) obj);
                    break;
                }
            case 12:
                jk2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                jk2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                jk2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                jk2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                jk2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                jk2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        xla xlaVar = this.a;
        int size = xlaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = xlaVar.d(i);
            if (d.getValue() instanceof sv4) {
                sv4 sv4Var = (sv4) d.getValue();
                sv4Var.getClass();
                hy8 hy8Var = hy8.c;
                hy8Var.getClass();
                hy8Var.a(sv4Var.getClass()).c(sv4Var);
                sv4Var.h();
            }
        }
        if (!xlaVar.c) {
            if (xlaVar.a.size() > 0) {
                xlaVar.d(0).getKey().getClass();
                o7f.e();
                return;
            } else {
                Iterator it = xlaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    o7f.e();
                    return;
                }
            }
        }
        if (!xlaVar.c) {
            xlaVar.b = xlaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(xlaVar.b);
            xlaVar.e = xlaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(xlaVar.e);
            xlaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        pb4 pb4Var = new pb4();
        xla xlaVar = this.a;
        if (xlaVar.a.size() > 0) {
            Map.Entry d = xlaVar.d(0);
            if (d.getKey() != null) {
                o7f.e();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = xlaVar.e().iterator();
        if (!it.hasNext()) {
            return pb4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            o7f.e();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pb4) {
            return this.a.equals(((pb4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public pb4() {
    }
}
