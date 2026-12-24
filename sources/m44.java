// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class m44 implements Runnable {
    public final /* synthetic */ n44 a;

    public m44(n44 n44Var) {
        this.a = n44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        z24 z24Var = new z24(this, str, (byte) 3);
        if (sy3.d(str)) {
            neb.G3.c(znc.t0, str, new nx1(linkedHashSet, z24Var, (byte) 19));
        } else {
            z24Var.run();
        }
    }
}
