// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u02 extends w02 {
    public w8d b;
    public efb c;
    public final /* synthetic */ f12 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(f12 f12Var, Context context) {
        super(context);
        this.d = f12Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        ave aveVar = f12Var.a;
        r25 r25Var = new r25(context);
        r25Var.d = aveVar;
        r25Var.a0 = true;
        TextView textView = r25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        r25Var.b.setVisibility(8);
        r25Var.b(false);
        vf0 vf0Var = new vf0(context);
        r25Var.c = vf0Var;
        r25Var.addView(vf0Var, f2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        r25Var.x = eve.u0(eve.Ll, aveVar);
        r25Var.s = eve.u0(eve.Jl, aveVar);
        r25Var.w = eve.u0(eve.Kl, aveVar);
        r25Var.a();
        this.a = r25Var;
        r25Var.getBackupImageView().a.k1 = new nw1((byte) 2);
        addView(this.a, f2i.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.i2;
        this.a.f(z2, z);
        n39 x = this.a.getBackupImageView().getImageReceiver().x();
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
