// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ovg extends z33 {
    public final ym7 b;

    public ovg(ym7 ym7Var) {
        super((byte) 4);
        this.b = ym7Var;
    }

    @Override // z33
    public final Object a(Object obj) {
        bt5 bt5Var = (bt5) obj;
        Context b = this.b.b();
        v75.b.getClass();
        return new leh(bt5Var, o85.a(b) >= 204700000 ? new wlf(b, bt5Var) : new h51(b, bt5Var), n7i.c());
    }
}
