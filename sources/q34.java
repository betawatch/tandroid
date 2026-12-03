// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q34 implements Runnable {
    public final /* synthetic */ r34 a;

    public q34(r34 r34Var) {
        this.a = r34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        c24 c24Var = new c24(this, str, (byte) 4);
        if (sx3.d(str)) {
            m8b.G3.c(xgc.t0, str, new ty1((Object) linkedHashSet, (Object) c24Var, (byte) 17));
        } else {
            c24Var.run();
        }
    }
}
