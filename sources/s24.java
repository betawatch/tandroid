// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s24 implements Runnable {
    public final /* synthetic */ t24 a;

    public s24(t24 t24Var) {
        this.a = t24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        lx3 lx3Var = new lx3(this, str, (byte) 6);
        if (uw3.d(str)) {
            p5b.G3.c(aec.t0, str, new ox1((Object) linkedHashSet, (Object) lx3Var, (byte) 18));
        } else {
            lx3Var.run();
        }
    }
}
