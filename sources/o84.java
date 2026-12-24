// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o84 implements Runnable {
    public final /* synthetic */ p84 a;

    public o84(p84 p84Var) {
        this.a = p84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        j34 j34Var = new j34(this, str, (byte) 6);
        if (u24.d(str)) {
            imb.J3.c(hwc.w0, str, new ww1(linkedHashSet, j34Var, (byte) 20));
        } else {
            j34Var.run();
        }
    }
}
