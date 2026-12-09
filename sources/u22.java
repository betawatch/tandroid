// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u22 extends w22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ f32 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u22(f32 f32Var, Context context) {
        super(context);
        this.d = f32Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        iwb iwbVar = f32Var.a;
        y45 y45Var = new y45(context);
        y45Var.d = iwbVar;
        y45Var.U = true;
        TextView textView = y45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        y45Var.b.setVisibility(8);
        y45Var.b(false);
        lf0 lf0Var = new lf0(context);
        y45Var.c = lf0Var;
        y45Var.addView(lf0Var, k1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        y45Var.x = nwb.w0(nwb.Rl, iwbVar);
        y45Var.s = nwb.w0(nwb.Pl, iwbVar);
        y45Var.w = nwb.w0(nwb.Ql, iwbVar);
        y45Var.a();
        this.a = y45Var;
        y45Var.getBackupImageView().a.h1 = new zn0((byte) 29);
        addView(this.a, k1f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        ia9 y = this.a.getBackupImageView().getImageReceiver().y();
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
