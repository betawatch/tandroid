// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class q34 implements Runnable {
    public final /* synthetic */ r34 a;

    public q34(r34 r34Var) {
        this.a = r34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        c24 c24Var = new c24(this, str, (byte) 4);
        if (sx3.d(str)) {
            n8b.G3.c(ygc.t0, str, new ty1((Object) linkedHashSet, (Object) c24Var, (byte) 17));
        } else {
            c24Var.run();
        }
    }
}
