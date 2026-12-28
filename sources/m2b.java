// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m2b extends j2b {
    public final boolean c;
    public final ImageReceiver d;

    public m2b(View view, tpc tpcVar) {
        this.a = tpcVar.name;
        this.b = pzh.a(tpcVar);
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        s7b.m1(imageReceiver, tpcVar.document, yv7.p2);
    }

    @Override // j2b
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // j2b
    public final boolean b() {
        return this.d.x() != null;
    }

    public m2b(cg0 cg0Var, tpc tpcVar) {
        this.a = tpcVar.name;
        this.b = pzh.a(tpcVar);
        this.c = false;
        this.d = cg0Var.getImageReceiver();
    }
}
