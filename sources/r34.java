// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        if (ux3.d(str)) {
            aab.G3.c(nic.t0, str, new ty1((Object) linkedHashSet, (Object) d24Var, (byte) 17));
        } else {
            d24Var.run();
        }
    }
}
