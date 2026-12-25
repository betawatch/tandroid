// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m84 implements Runnable {
    public final /* synthetic */ n84 a;

    public m84(n84 n84Var) {
        this.a = n84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        h34 h34Var = new h34(this, str, (byte) 6);
        if (s24.d(str)) {
            jlb.J3.c(yuc.w0, str, new uw1(linkedHashSet, h34Var, (byte) 20));
        } else {
            h34Var.run();
        }
    }
}
