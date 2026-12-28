// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jb1 {
    public Serializable a;
    public lb1 b;
    public tl9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        lb1 lb1Var = this.b;
        if (lb1Var == null || !lb1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        tl9 tl9Var;
        lb1 lb1Var = this.b;
        if (lb1Var != null) {
            kb1 kb1Var = lb1Var.b;
            if (!kb1Var.isDone()) {
                kb1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (tl9Var = this.c) == null) {
            return;
        }
        tl9Var.k(null);
    }
}
