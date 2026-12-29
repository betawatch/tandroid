// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u44 implements Runnable {
    public final /* synthetic */ v44 a;

    public u44(v44 v44Var) {
        this.a = v44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        c04 c04Var = new c04(this, str, (byte) 6);
        if (oz3.d(str)) {
            mcb.J3.c(t9f.w0, str, new ox1(linkedHashSet, c04Var, (byte) 19));
        } else {
            c04Var.run();
        }
    }
}
