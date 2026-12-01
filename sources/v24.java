// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class v24 implements Runnable {
    public final /* synthetic */ w24 a;

    public v24(w24 w24Var) {
        this.a = w24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        h14 h14Var = new h14(this, str, (byte) 4);
        if (yw3.d(str)) {
            u7b.G3.c(dgc.t0, str, new gy1((Object) linkedHashSet, (Object) h14Var, (byte) 17));
        } else {
            h14Var.run();
        }
    }
}
