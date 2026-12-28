// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class im0 extends wp6 {
    @Override // wp6
    public final void e(wp6 wp6Var) {
        if (wp6Var instanceof im0) {
            this.b = wp6Var;
        } else {
            ji6.l("Parent of block must also be block (can not be inline)");
        }
    }
}
