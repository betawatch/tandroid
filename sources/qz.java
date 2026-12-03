// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qz extends LinearLayout implements zr7 {
    public final af0 a;
    public final un b;
    public final un c;
    public final un d;
    public final mo2[] e;
    public boolean f;

    public qz(Context context, rtb rtbVar) {
        super(context);
        this.e = new mo2[1];
        setOrientation(0);
        un unVar = new un(context, false, false, false);
        this.c = unVar;
        int i = wtb.G6;
        uub.U(unVar, i, rtbVar);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        unVar.setEllipsizeByGradient(true);
        un unVar2 = new un(context, false, false, false);
        this.d = unVar2;
        uub.U(unVar2, wtb.y6, rtbVar);
        unVar2.setTextSize(ol.M(15.0f));
        af0 af0Var = new af0(context);
        this.a = af0Var;
        un unVar3 = new un(context, false, false, false);
        this.b = unVar3;
        unVar3.setTextSize(ol.M(15.0f));
        unVar3.setPadding(ol.M(20.0f), 0, 0, 0);
        uub.U(unVar3, i, rtbVar);
        unVar3.setTypeface(ol.o());
        unVar3.setGravity(17);
        addView(unVar3, sye.p(66, -2, 0.0f, 16));
        addView(af0Var, sye.p(32, 32, 0.0f, 16));
        addView(unVar, sye.p(0, -2, 1.0f, 16));
        addView(unVar2, sye.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        un unVar = this.b;
        if (!z || i > 3) {
            if (i >= 10000) {
                unVar.setTextSize(ol.M(12.0f));
            } else if (i >= 1000) {
                unVar.setTextSize(ol.M(14.0f));
            } else {
                unVar.setTextSize(ol.M(15.0f));
            }
            unVar.c(Integer.toString(i), z2, true);
            return;
        }
        if (i == 1) {
            unVar.c(sx3.o("🥇", unVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 2) {
            unVar.c(sx3.o("🥈", unVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 3) {
            unVar.c(sx3.o("🥉", unVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        }
    }

    public final void b(TLRPC.User user) {
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.q(user);
        af0 af0Var = this.a;
        af0Var.g(user, oc0Var);
        af0Var.setRoundRadius(ol.M(16.0f));
        this.c.setText(lhc.r(user));
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(ol.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - ol.M(16.0f), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.e().n(this, ds7.l4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(52.0f), TLObject.FLAG_30));
    }
}
