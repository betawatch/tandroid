// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p42 extends r42 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ a52 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(a52 a52Var, Context context) {
        super(context);
        this.d = a52Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        h8c h8cVar = a52Var.a;
        ob5 ob5Var = new ob5(context);
        ob5Var.d = h8cVar;
        ob5Var.a0 = true;
        TextView textView = ob5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        ob5Var.b.setVisibility(8);
        ob5Var.b(false);
        yg0 yg0Var = new yg0(context);
        ob5Var.c = yg0Var;
        ob5Var.addView(yg0Var, mgf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        ob5Var.x = l8c.u0(l8c.Ll, h8cVar);
        ob5Var.s = l8c.u0(l8c.Jl, h8cVar);
        ob5Var.w = l8c.u0(l8c.Kl, h8cVar);
        ob5Var.a();
        this.a = ob5Var;
        ob5Var.getBackupImageView().a.k1 = new b02((byte) 2);
        addView(this.a, mgf.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.i2;
        this.a.f(z2, z);
        vj9 x = this.a.getBackupImageView().getImageReceiver().x();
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
