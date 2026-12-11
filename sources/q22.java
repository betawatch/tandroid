// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        ewb ewbVar = b32Var.a;
        y45 y45Var = new y45(context);
        y45Var.d = ewbVar;
        y45Var.U = true;
        TextView textView = y45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        y45Var.b.setVisibility(8);
        y45Var.b(false);
        lf0 lf0Var = new lf0(context);
        y45Var.c = lf0Var;
        y45Var.addView(lf0Var, b1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        y45Var.x = jwb.w0(jwb.Rl, ewbVar);
        y45Var.s = jwb.w0(jwb.Pl, ewbVar);
        y45Var.w = jwb.w0(jwb.Ql, ewbVar);
        y45Var.a();
        this.a = y45Var;
        y45Var.getBackupImageView().a.h1 = new ao0((byte) 29);
        addView(this.a, b1f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        z99 y = this.a.getBackupImageView().getImageReceiver().y();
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
