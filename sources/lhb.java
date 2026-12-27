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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lhb extends LinearLayout implements m28 {
    public long a;
    public final int b;
    public final xk2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public lhb(int i, bqd bqdVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = aee.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        rw2.q(13.0f, 1, 2131744608, textView, null);
        textView.setGravity(5);
        textView.setTypeface(an.o());
        addView(textView, hyg.r(-2, -2, 5));
        xk2 xk2Var = new xk2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = xk2Var;
        xk2Var.n = true;
        xk2Var.getDrawable().r(false, true);
        xk2Var.setTypeface(an.o());
        hrd.U(xk2Var, i2, bqdVar);
        xk2Var.setTextSize(an.M(13.0f));
        xk2Var.setGravity(5);
        xk2Var.setPadding(an.M(19.0f), 0, 0, 0);
        addView(xk2Var, hyg.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(an.M(15.0f), an.M(4.0f), an.M(15.0f), an.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        tfb v = tfb.v(i, false);
        xk2 xk2Var = this.c;
        xk2Var.a();
        byte b = 1;
        if (this.a == aee.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = bw0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new gfa(this, (byte) 21));
            this.f.addListener(new xbb(this, b));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            xk2Var.setText(oo6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new xn6(an.M(48.0f), xk2Var), 0, this.d.length(), 33);
        }
        xk2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.E3) {
            a(true);
        } else if (i == q28.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        q28.f(i).b(this, q28.E3);
        q28.f(i).b(this, q28.I3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        q28.f(i).n(this, q28.E3);
        q28.f(i).n(this, q28.I3);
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
