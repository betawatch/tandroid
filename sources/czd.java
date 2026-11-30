// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class czd {
    public static ee3 a(fy2 fy2Var, kt4 kt4Var) {
        ee3 ee3Var = new ee3(iie.b(fy2Var, g34.a), true);
        ee3Var.R(iy2.a, ee3Var, kt4Var);
        return ee3Var;
    }

    public static oua b(fy2 fy2Var, kt4 kt4Var) {
        oua ouaVar = new oua(iie.b(fy2Var, g34.a), true);
        ouaVar.R(iy2.a, ouaVar, kt4Var);
        return ouaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(xx2 xx2Var, kt4 kt4Var, kx2 kx2Var) {
        Unsafe unsafe;
        long j;
        xx2 context = kx2Var.getContext();
        xx2 plus = !((Boolean) xx2Var.fold(Boolean.FALSE, new hn2((byte) 2))).booleanValue() ? context.plus(xx2Var) : iie.a(context, xx2Var, false);
        yue.a(plus);
        if (plus == context) {
            ay9 ay9Var = new ay9(kx2Var, plus);
            return s6f.a(ay9Var, ay9Var, kt4Var);
        }
        ak2 ak2Var = ak2.b;
        if (xt5.a(plus.get(ak2Var), context.get(ak2Var))) {
            wcc wccVar = new wcc(kx2Var, plus);
            xx2 xx2Var2 = wccVar.d;
            Object c = smd.c(xx2Var2, null);
            try {
                return s6f.a(wccVar, wccVar, kt4Var);
            } finally {
                smd.a(xx2Var2, c);
            }
        }
        mp3 mp3Var = new mp3(kx2Var, plus);
        try {
            pbc.c(pue.a(((qf0) kt4Var).create(mp3Var, mp3Var)), edc.a);
            do {
                unsafe = ex.a;
                j = mp3.f;
                int intVolatile = unsafe.getIntVolatile(mp3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        llb.g("Already suspended");
                        return null;
                    }
                    Object a = sjd.a(mp3Var.v());
                    if (a instanceof iq2) {
                        throw ((iq2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(mp3Var, j, 0, 1));
            return gy2.a;
        } catch (Throwable th) {
            mp3Var.resumeWith(new xh9(th));
            throw th;
        }
    }
}
