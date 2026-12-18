// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h74 implements Runnable {
    public final /* synthetic */ i74 a;

    public h74(i74 i74Var) {
        this.a = i74Var;
    }

    public final boolean a() {
        return this.a.J.c0.J;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        s34 s34Var = new s34(this, str, (byte) 5);
        if (m14.d(str)) {
            lkb.K3.c(ztc.w0, str, new py1((Object) linkedHashSet, (Object) s34Var, (byte) 18));
        } else {
            s34Var.run();
        }
    }
}
