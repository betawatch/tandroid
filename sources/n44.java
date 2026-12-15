// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n44 implements Runnable {
    public final /* synthetic */ o44 a;

    public n44(o44 o44Var) {
        this.a = o44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        z24 z24Var = new z24(this, str, (byte) 3);
        if (qy3.d(str)) {
            qcb.H3.c(dlc.t0, str, new ux1((Object) linkedHashSet, (Object) z24Var, (byte) 18));
        } else {
            z24Var.run();
        }
    }
}
