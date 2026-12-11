// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h7b extends LinearLayout implements nu7 {
    public long a;
    public final int b;
    public final pi2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public h7b(int i, ewb ewbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = djc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        ku2.q(13.0f, 1, 2131744731, textView, null);
        textView.setGravity(5);
        textView.setTypeface(am.o());
        addView(textView, b1f.r(-2, -2, 5));
        pi2 pi2Var = new pi2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = pi2Var;
        pi2Var.n = true;
        pi2Var.getDrawable().r(false, true);
        pi2Var.setTypeface(am.o());
        hxb.U(pi2Var, i2, ewbVar);
        pi2Var.setTextSize(am.M(13.0f));
        pi2Var.setGravity(5);
        pi2Var.setPadding(am.M(19.0f), 0, 0, 0);
        addView(pi2Var, b1f.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(am.M(15.0f), am.M(4.0f), am.M(15.0f), am.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        o5b v = o5b.v(i, false);
        pi2 pi2Var = this.c;
        pi2Var.a();
        if (this.a == djc.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = tu0.g(i).h(this.a, false);
            boolean z3 = h == null || h.status == null;
            j = (h == null || (tL_starsRevenueStatus = h.status) == null) ? 0L : tL_starsRevenueStatus.current_balance.amount;
            z2 = z3;
        }
        long j2 = this.e;
        if (j > j2 && j2 != -1) {
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new oaa(this, (byte) 17));
            this.f.addListener(new w29(this, (byte) 27));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            pi2Var.setText(jh6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new sg6(am.M(48.0f), pi2Var), 0, this.d.length(), 33);
        }
        pi2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.B3) {
            a(true);
        } else if (i == ru7.F3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        ru7.f(i).b(this, ru7.B3);
        ru7.f(i).b(this, ru7.F3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        ru7.f(i).n(this, ru7.B3);
        ru7.f(i).n(this, ru7.F3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a.getCurrentActionBarHeight(), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        if (this.a != j) {
            this.a = j;
            a(true);
        }
    }
}
