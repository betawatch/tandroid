// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class plg implements Runnable {
    public final wqg a;
    public final dpg b;

    public plg(wqg wqgVar, dpg dpgVar) {
        this.a = wqgVar;
        this.b = dpgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            dpg dpgVar = this.b;
            if (gmg.h.f(this.a, this, wqg.h(dpgVar))) {
                wqg.j(this.a);
            }
        }
    }
}
