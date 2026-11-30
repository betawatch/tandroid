// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l12 extends n12 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ s12 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l12(s12 s12Var, Context context) {
        super(context);
        this.d = s12Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        int i = s12.G4;
        trb trbVar = s12Var.J0;
        m15 m15Var = new m15(context);
        m15Var.d = trbVar;
        m15Var.R = true;
        TextView textView = m15Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        m15Var.b.setVisibility(8);
        m15Var.b(false);
        de0 de0Var = new de0(context);
        m15Var.c = de0Var;
        m15Var.addView(de0Var, rwe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        m15Var.x = xrb.v0(xrb.Tl, trbVar);
        m15Var.s = xrb.v0(xrb.Rl, trbVar);
        m15Var.w = xrb.v0(xrb.Sl, trbVar);
        m15Var.a();
        this.a = m15Var;
        m15Var.getBackupImageView().a.h1 = new rm0((byte) 29);
        addView(this.a, rwe.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.T2;
        this.a.f(z2, z);
        p59 y = this.a.getBackupImageView().getImageReceiver().y();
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
