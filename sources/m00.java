// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m00 extends LinearLayout implements fq7 {
    public final vf0 a;
    public final xo b;
    public final xo c;
    public final xo d;
    public final jm2[] e;
    public boolean f;

    public m00(Context context, ave aveVar) {
        super(context);
        this.e = new jm2[1];
        setOrientation(0);
        xo xoVar = new xo(context, false, false, false);
        this.c = xoVar;
        int i = eve.A6;
        fwe.U(xoVar, i, aveVar);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        xoVar.setEllipsizeByGradient(true);
        xo xoVar2 = new xo(context, false, false, false);
        this.d = xoVar2;
        fwe.U(xoVar2, eve.s6, aveVar);
        xoVar2.setTextSize(pm.M(15.0f));
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        xo xoVar3 = new xo(context, false, false, false);
        this.b = xoVar3;
        xoVar3.setTextSize(pm.M(15.0f));
        xoVar3.setPadding(pm.M(20.0f), 0, 0, 0);
        fwe.U(xoVar3, i, aveVar);
        xoVar3.setTypeface(pm.o());
        xoVar3.setGravity(17);
        addView(xoVar3, f2i.p(66, -2, 0.0f, 16));
        addView(vf0Var, f2i.p(32, 32, 0.0f, 16));
        addView(xoVar, f2i.p(0, -2, 1.0f, 16));
        addView(xoVar2, f2i.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        xo xoVar = this.b;
        if (!z || i > 3) {
            if (i >= 10000) {
                xoVar.setTextSize(pm.M(12.0f));
            } else if (i >= 1000) {
                xoVar.setTextSize(pm.M(14.0f));
            } else {
                xoVar.setTextSize(pm.M(15.0f));
            }
            xoVar.c(Integer.toString(i), z2, true);
            return;
        }
        if (i == 1) {
            xoVar.c(lw3.p("🥇", xoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 2) {
            xoVar.c(lw3.p("🥈", xoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 3) {
            xoVar.c(lw3.p("🥉", xoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        }
    }

    public final void b(w8d w8dVar) {
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        vf0 vf0Var = this.a;
        vf0Var.h(w8dVar, md0Var);
        vf0Var.setRoundRadius(pm.M(16.0f));
        this.c.setText(hif.r(w8dVar));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(pm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(16.0f), getMeasuredHeight(), eve.h0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
    }
}
