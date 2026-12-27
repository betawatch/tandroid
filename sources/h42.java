// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h42 extends j42 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ s42 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h42(s42 s42Var, Context context) {
        super(context);
        this.d = s42Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        bqd bqdVar = s42Var.a;
        hb5 hb5Var = new hb5(context);
        hb5Var.d = bqdVar;
        hb5Var.a0 = true;
        TextView textView = hb5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        hb5Var.b.setVisibility(8);
        hb5Var.b(false);
        vg0 vg0Var = new vg0(context);
        hb5Var.c = vg0Var;
        hb5Var.addView(vg0Var, hyg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        hb5Var.x = fqd.u0(fqd.Ll, bqdVar);
        hb5Var.s = fqd.u0(fqd.Jl, bqdVar);
        hb5Var.w = fqd.u0(fqd.Kl, bqdVar);
        hb5Var.a();
        this.a = hb5Var;
        hb5Var.getBackupImageView().a.k1 = new tz1((byte) 2);
        addView(this.a, hyg.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.i2;
        this.a.f(z2, z);
        qi9 x = this.a.getBackupImageView().getImageReceiver().x();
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
