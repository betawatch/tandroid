// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class l44 implements Runnable {
    public final /* synthetic */ m44 a;

    public l44(m44 m44Var) {
        this.a = m44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        x24 x24Var = new x24(this, str, (byte) 3);
        if (oy3.d(str)) {
            ncb.H3.c(wkc.t0, str, new tx1((Object) linkedHashSet, (Object) x24Var, (byte) 18));
        } else {
            x24Var.run();
        }
    }
}
