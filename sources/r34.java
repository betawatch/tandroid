// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r34 implements Runnable {
    public final /* synthetic */ s34 a;

    public r34(s34 s34Var) {
        this.a = s34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        d24 d24Var = new d24(this, str, (byte) 4);
        if (tx3.d(str)) {
            n8b.G3.c(ygc.t0, str, new uy1((Object) linkedHashSet, (Object) d24Var, (byte) 17));
        } else {
            d24Var.run();
        }
    }
}
