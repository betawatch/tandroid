// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h84 implements Runnable {
    public final /* synthetic */ i84 a;

    public h84(i84 i84Var) {
        this.a = i84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        d34 d34Var = new d34(this, str, (byte) 6);
        if (o24.d(str)) {
            clb.J3.c(aee.w0, str, new ow1(linkedHashSet, d34Var, (byte) 20));
        } else {
            d34Var.run();
        }
    }
}
