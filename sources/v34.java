// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v34 implements Runnable {
    public final /* synthetic */ w34 a;

    public v34(w34 w34Var) {
        this.a = w34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        h24 h24Var = new h24(this, str, (byte) 4);
        if (yx3.d(str)) {
            jab.H3.c(uic.t0, str, new yy1((Object) linkedHashSet, (Object) h24Var, (byte) 17));
        } else {
            h24Var.run();
        }
    }
}
