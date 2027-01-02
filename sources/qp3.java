// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qp3 extends cu9 {
    public static final /* synthetic */ long f = iy.a.objectFieldOffset(qp3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // cu9, jx5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // cu9, jx5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = iy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    p18.b(f1i.a(this.e), pph.a(obj));
                    return;
                } else {
                    fce.b("Already resumed");
                    return;
                }
            }
            qp3 qp3Var = this;
            if (unsafe.compareAndSwapInt(qp3Var, j, 0, 2)) {
                return;
            } else {
                this = qp3Var;
            }
        }
    }
}
