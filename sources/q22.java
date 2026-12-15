// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        rxb rxbVar = b32Var.a;
        n55 n55Var = new n55(context);
        n55Var.d = rxbVar;
        n55Var.U = true;
        TextView textView = n55Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        n55Var.b.setVisibility(8);
        n55Var.b(false);
        mf0 mf0Var = new mf0(context);
        n55Var.c = mf0Var;
        n55Var.addView(mf0Var, x2f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n55Var.x = vxb.u0(vxb.Ll, rxbVar);
        n55Var.s = vxb.u0(vxb.Jl, rxbVar);
        n55Var.w = vxb.u0(vxb.Kl, rxbVar);
        n55Var.a();
        this.a = n55Var;
        n55Var.getBackupImageView().a.h1 = new ao0((byte) 29);
        addView(this.a, x2f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        ab9 y = this.a.getBackupImageView().getImageReceiver().y();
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
