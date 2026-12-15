// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o44 implements Runnable {
    public final /* synthetic */ p44 a;

    public o44(p44 p44Var) {
        this.a = p44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        a34 a34Var = new a34(this, str, (byte) 3);
        if (ry3.d(str)) {
            tcb.H3.c(ilc.t0, str, new ux1((Object) linkedHashSet, (Object) a34Var, (byte) 18));
        } else {
            a34Var.run();
        }
    }
}
