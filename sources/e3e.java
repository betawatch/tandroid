// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class e3e {
    public static yf3 a(wz2 wz2Var, ov4 ov4Var) {
        yf3 yf3Var = new yf3(jme.b(wz2Var, c54.a), true);
        yf3Var.R(zz2.a, yf3Var, ov4Var);
        return yf3Var;
    }

    public static iya b(wz2 wz2Var, ov4 ov4Var) {
        iya iyaVar = new iya(jme.b(wz2Var, c54.a), true);
        iyaVar.R(zz2.a, iyaVar, ov4Var);
        return iyaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(oz2 oz2Var, ov4 ov4Var, bz2 bz2Var) {
        Unsafe unsafe;
        long j;
        oz2 context = bz2Var.getContext();
        oz2 plus = !((Boolean) oz2Var.fold(Boolean.FALSE, new so2((byte) 2))).booleanValue() ? context.plus(oz2Var) : jme.a(context, oz2Var, false);
        xye.a(plus);
        if (plus == context) {
            l1a l1aVar = new l1a(bz2Var, plus);
            return uaf.a(l1aVar, l1aVar, ov4Var);
        }
        ll2 ll2Var = ll2.b;
        if (dw5.a(plus.get(ll2Var), context.get(ll2Var))) {
            ugc ugcVar = new ugc(bz2Var, plus);
            oz2 oz2Var2 = ugcVar.d;
            Object c = qqd.c(oz2Var2, null);
            try {
                return uaf.a(ugcVar, ugcVar, ov4Var);
            } finally {
                qqd.a(oz2Var2, c);
            }
        }
        gr3 gr3Var = new gr3(bz2Var, plus);
        try {
            nfc.c(lye.a(((tg0) ov4Var).create(gr3Var, gr3Var)), chc.a);
            do {
                unsafe = wx.a;
                j = gr3.f;
                int intVolatile = unsafe.getIntVolatile(gr3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        fpb.c("Already suspended");
                        return null;
                    }
                    Object a = qnd.a(gr3Var.v());
                    if (a instanceof tr2) {
                        throw ((tr2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(gr3Var, j, 0, 1));
            return xz2.a;
        } catch (Throwable th) {
            gr3Var.resumeWith(new il9(th));
            throw th;
        }
    }
}
