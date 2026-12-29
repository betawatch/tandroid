// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r00 extends LinearLayout implements ax7 {
    public final cg0 a;
    public final vo b;
    public final vo c;
    public final vo d;
    public final to2[] e;
    public boolean f;

    public r00(Context context, ule uleVar) {
        super(context);
        this.e = new to2[1];
        setOrientation(0);
        vo voVar = new vo(context, false, false, false);
        this.c = voVar;
        int i = yle.A6;
        ane.U(voVar, i, uleVar);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        voVar.setEllipsizeByGradient(true);
        vo voVar2 = new vo(context, false, false, false);
        this.d = voVar2;
        ane.U(voVar2, yle.s6, uleVar);
        voVar2.setTextSize(nm.M(15.0f));
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        vo voVar3 = new vo(context, false, false, false);
        this.b = voVar3;
        voVar3.setTextSize(nm.M(15.0f));
        voVar3.setPadding(nm.M(20.0f), 0, 0, 0);
        ane.U(voVar3, i, uleVar);
        voVar3.setTypeface(nm.o());
        voVar3.setGravity(17);
        addView(voVar3, euh.p(66, -2, 0.0f, 16));
        addView(cg0Var, euh.p(32, 32, 0.0f, 16));
        addView(voVar, euh.p(0, -2, 1.0f, 16));
        addView(voVar2, euh.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        vo voVar = this.b;
        if (!z || i > 3) {
            if (i >= 10000) {
                voVar.setTextSize(nm.M(12.0f));
            } else if (i >= 1000) {
                voVar.setTextSize(nm.M(14.0f));
            } else {
                voVar.setTextSize(nm.M(15.0f));
            }
            voVar.c(Integer.toString(i), z2, true);
            return;
        }
        if (i == 1) {
            voVar.c(oz3.p("🥇", voVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 2) {
            voVar.c(oz3.p("🥈", voVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 3) {
            voVar.c(oz3.p("🥉", voVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        }
    }

    public final void b(k2d k2dVar) {
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(k2dVar);
        cg0 cg0Var = this.a;
        cg0Var.g(k2dVar, sd0Var);
        cg0Var.setRoundRadius(nm.M(16.0f));
        this.c.setText(faf.r(k2dVar));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(nm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - nm.M(16.0f), getMeasuredHeight(), yle.h0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(52.0f), TLObject.FLAG_30));
    }
}
