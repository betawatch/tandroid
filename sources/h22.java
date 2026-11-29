// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h22 extends j22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ o22 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h22(o22 o22Var, Context context) {
        super(context);
        this.d = o22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        int i = o22.G4;
        wqb wqbVar = o22Var.J0;
        n15 n15Var = new n15(context);
        n15Var.d = wqbVar;
        n15Var.R = true;
        TextView textView = n15Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        n15Var.b.setVisibility(8);
        n15Var.b(false);
        df0 df0Var = new df0(context);
        n15Var.c = df0Var;
        n15Var.addView(df0Var, dve.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n15Var.x = brb.v0(brb.Tl, wqbVar);
        n15Var.s = brb.v0(brb.Rl, wqbVar);
        n15Var.w = brb.v0(brb.Sl, wqbVar);
        n15Var.a();
        this.a = n15Var;
        n15Var.getBackupImageView().a.h1 = new rn0((byte) 29);
        addView(this.a, dve.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.T2;
        this.a.f(z2, z);
        q49 y = this.a.getBackupImageView().getImageReceiver().y();
        if (!z) {
            if (y != null) {
                y.stop();
                y.O(false, 0.0f);
                return;
            }
            return;
        }
        if (!z2 || y == null) {
            return;
        }
        y.F(0);
        y.K(-1);
        y.O(false, 0.0f);
        y.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
