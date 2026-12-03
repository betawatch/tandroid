// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
