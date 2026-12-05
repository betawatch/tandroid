// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l22 extends n22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ w22 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l22(w22 w22Var, Context context) {
        super(context);
        this.d = w22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        hvb hvbVar = w22Var.a;
        n35 n35Var = new n35(context);
        n35Var.d = hvbVar;
        n35Var.U = true;
        TextView textView = n35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        n35Var.b.setVisibility(8);
        n35Var.b(false);
        bf0 bf0Var = new bf0(context);
        n35Var.c = bf0Var;
        n35Var.addView(bf0Var, j0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n35Var.x = lvb.v0(lvb.Tl, hvbVar);
        n35Var.s = lvb.v0(lvb.Rl, hvbVar);
        n35Var.w = lvb.v0(lvb.Sl, hvbVar);
        n35Var.a();
        this.a = n35Var;
        n35Var.getBackupImageView().a.h1 = new pn0((byte) 29);
        addView(this.a, j0f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        u89 y = this.a.getBackupImageView().getImageReceiver().y();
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
