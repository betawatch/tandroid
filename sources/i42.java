// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i42 extends k42 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ t42 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i42(t42 t42Var, Context context) {
        super(context);
        this.d = t42Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        krd krdVar = t42Var.a;
        ib5 ib5Var = new ib5(context);
        ib5Var.d = krdVar;
        ib5Var.a0 = true;
        TextView textView = ib5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        ib5Var.b.setVisibility(8);
        ib5Var.b(false);
        vg0 vg0Var = new vg0(context);
        ib5Var.c = vg0Var;
        ib5Var.addView(vg0Var, tzg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        ib5Var.x = ord.u0(ord.Ll, krdVar);
        ib5Var.s = ord.u0(ord.Jl, krdVar);
        ib5Var.w = ord.u0(ord.Kl, krdVar);
        ib5Var.a();
        this.a = ib5Var;
        ib5Var.getBackupImageView().a.k1 = new uz1((byte) 2);
        addView(this.a, tzg.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.i2;
        this.a.f(z2, z);
        qj9 x = this.a.getBackupImageView().getImageReceiver().x();
        if (!z) {
            if (x != null) {
                x.stop();
                x.P(false, 0.0f);
                return;
            }
            return;
        }
        if (!z2 || x == null) {
            return;
        }
        x.G(0);
        x.L(-1);
        x.P(false, 0.0f);
        x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
