// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
