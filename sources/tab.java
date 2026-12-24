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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tab extends LinearLayout implements tw7 {
    public long a;
    public final int b;
    public final bj2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public tab(int i, k0c k0cVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = znc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = p0c.A6;
        r1c.X(textView, i2, k0cVar);
        xu2.p(13.0f, 1, 2131744636, textView, null);
        textView.setGravity(5);
        textView.setTypeface(bm.o());
        addView(textView, n6f.r(-2, -2, 5));
        bj2 bj2Var = new bj2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = bj2Var;
        bj2Var.n = true;
        bj2Var.getDrawable().r(false, true);
        bj2Var.setTypeface(bm.o());
        r1c.U(bj2Var, i2, k0cVar);
        bj2Var.setTextSize(bm.M(13.0f));
        bj2Var.setGravity(5);
        bj2Var.setPadding(bm.M(19.0f), 0, 0, 0);
        addView(bj2Var, n6f.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(bm.M(15.0f), bm.M(4.0f), bm.M(15.0f), bm.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        a9b v = a9b.v(i, false);
        bj2 bj2Var = this.c;
        bj2Var.a();
        if (this.a == znc.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = pu0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new bca(this, (byte) 18));
            this.f.addListener(new o29(this, (byte) 28));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            bj2Var.setText(wi6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new fi6(bm.M(48.0f), bj2Var), 0, this.d.length(), 33);
        }
        bj2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.E3) {
            a(true);
        } else if (i == xw7.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        xw7.f(i).b(this, xw7.E3);
        xw7.f(i).b(this, xw7.I3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        xw7.f(i).n(this, xw7.E3);
        xw7.f(i).n(this, xw7.I3);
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
