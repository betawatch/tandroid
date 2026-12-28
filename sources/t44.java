// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t44 implements Runnable {
    public final /* synthetic */ u44 a;

    public t44(u44 u44Var) {
        this.a = u44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        b04 b04Var = new b04(this, str, (byte) 6);
        if (nz3.d(str)) {
            tab.J3.c(b6f.w0, str, new av1(linkedHashSet, b04Var, (byte) 20));
        } else {
            b04Var.run();
        }
    }
}
