// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q22 extends s22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ b32 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q22(b32 b32Var, Context context) {
        super(context);
        this.d = b32Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        nvb nvbVar = b32Var.a;
        t35 t35Var = new t35(context);
        t35Var.d = nvbVar;
        t35Var.U = true;
        TextView textView = t35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        t35Var.b.setVisibility(8);
        t35Var.b(false);
        gf0 gf0Var = new gf0(context);
        t35Var.c = gf0Var;
        t35Var.addView(gf0Var, n0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        t35Var.x = svb.w0(svb.Rl, nvbVar);
        t35Var.s = svb.w0(svb.Pl, nvbVar);
        t35Var.w = svb.w0(svb.Ql, nvbVar);
        t35Var.a();
        this.a = t35Var;
        t35Var.getBackupImageView().a.h1 = new un0((byte) 29);
        addView(this.a, n0f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        d99 y = this.a.getBackupImageView().getImageReceiver().y();
        if (!z) {
            if (y != null) {
                y.stop();
                y.P(false, 0.0f);
                return;
            }
            return;
        }
        if (!z2 || y == null) {
            return;
        }
        y.G(0);
        y.L(-1);
        y.P(false, 0.0f);
        y.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
