// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
            rcb.H3.c(glc.t0, str, new ux1((Object) linkedHashSet, (Object) a34Var, (byte) 18));
        } else {
            a34Var.run();
        }
    }
}
