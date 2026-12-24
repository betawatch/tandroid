// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class d00 extends LinearLayout implements tw7 {
    public final mf0 a;
    public final jo b;
    public final jo c;
    public final jo d;
    public final gp2[] e;
    public boolean f;

    public d00(Context context, k0c k0cVar) {
        super(context);
        this.e = new gp2[1];
        setOrientation(0);
        jo joVar = new jo(context, false, false, false);
        this.c = joVar;
        int i = p0c.A6;
        r1c.U(joVar, i, k0cVar);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        joVar.setEllipsizeByGradient(true);
        jo joVar2 = new jo(context, false, false, false);
        this.d = joVar2;
        r1c.U(joVar2, p0c.s6, k0cVar);
        joVar2.setTextSize(bm.M(15.0f));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        jo joVar3 = new jo(context, false, false, false);
        this.b = joVar3;
        joVar3.setTextSize(bm.M(15.0f));
        joVar3.setPadding(bm.M(20.0f), 0, 0, 0);
        r1c.U(joVar3, i, k0cVar);
        joVar3.setTypeface(bm.o());
        joVar3.setGravity(17);
        addView(joVar3, n6f.p(66, -2, 0.0f, 16));
        addView(mf0Var, n6f.p(32, 32, 0.0f, 16));
        addView(joVar, n6f.p(0, -2, 1.0f, 16));
        addView(joVar2, n6f.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        jo joVar = this.b;
        if (!z || i > 3) {
            if (i >= 10000) {
                joVar.setTextSize(bm.M(12.0f));
            } else if (i >= 1000) {
                joVar.setTextSize(bm.M(14.0f));
            } else {
                joVar.setTextSize(bm.M(15.0f));
            }
            joVar.c(Integer.toString(i), z2, true);
            return;
        }
        if (i == 1) {
            joVar.c(sy3.p("🥇", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 2) {
            joVar.c(sy3.p("🥈", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        } else if (i == 3) {
            joVar.c(sy3.p("🥉", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
        }
    }

    public final void b(TLRPC.User user) {
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(user);
        mf0 mf0Var = this.a;
        mf0Var.g(user, ad0Var);
        mf0Var.setRoundRadius(bm.M(16.0f));
        this.c.setText(moc.r(user));
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(bm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(16.0f), getMeasuredHeight(), p0c.h0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.q4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), TLObject.FLAG_30));
    }
}
