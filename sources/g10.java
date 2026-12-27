// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g10 extends LinearLayout implements m28 {
    public final vg0 a;
    public final ip b;
    public final ip c;
    public final ip d;
    public final gr2[] e;
    public boolean f;

    public g10(Context context, bqd bqdVar) {
        super(context);
        this.e = new gr2[1];
        setOrientation(0);
        ip ipVar = new ip(context, false, false, false);
        this.c = ipVar;
        int i = fqd.A6;
        hrd.U(ipVar, i, bqdVar);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        ipVar.setEllipsizeByGradient(true);
        ip ipVar2 = new ip(context, false, false, false);
        this.d = ipVar2;
        hrd.U(ipVar2, fqd.s6, bqdVar);
        ipVar2.setTextSize(an.M(15.0f));
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        ip ipVar3 = new ip(context, false, false, false);
        this.b = ipVar3;
        ipVar3.setTextSize(an.M(15.0f));
        ipVar3.setPadding(an.M(20.0f), 0, 0, 0);
        hrd.U(ipVar3, i, bqdVar);
        ipVar3.setTypeface(an.o());
        ipVar3.setGravity(17);
        addView(ipVar3, hyg.p(66, -2, 0.0f, 16));
        addView(vg0Var, hyg.p(32, 32, 0.0f, 16));
        addView(ipVar, hyg.p(0, -2, 1.0f, 16));
        addView(ipVar2, hyg.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        ip ipVar = this.b;
        if (!z || i > 3) {
            if (i >= 10000) {
                ipVar.setTextSize(an.M(12.0f));
            } else if (i >= 1000) {
                ipVar.setTextSize(an.M(14.0f));
            } else {
                ipVar.setTextSize(an.M(15.0f));
            }
            ipVar.c(Integer.toString(i), z2, true);
            return;
        }
        if (i == 1) {
            ipVar.c(o24.p("🥇", ipVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 2) {
            ipVar.c(o24.p("🥈", ipVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 3) {
            ipVar.c(o24.p("🥉", ipVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        }
    }

    public final void b(TLRPC.User user) {
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        vg0 vg0Var = this.a;
        vg0Var.g(user, je0Var);
        vg0Var.setRoundRadius(an.M(16.0f));
        this.c.setText(nee.r(user));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(an.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - an.M(16.0f), getMeasuredHeight(), fqd.h0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.r4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(52.0f), TLObject.FLAG_30));
    }
}
