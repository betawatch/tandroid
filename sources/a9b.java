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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a9b extends LinearLayout implements qv7 {
    public long a;
    public final int b;
    public final bj2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public a9b(int i, cyb cybVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = ilc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = gyb.A6;
        izb.X(textView, i2, cybVar);
        zu2.p(13.0f, 1, 2131744715, textView, null);
        textView.setGravity(5);
        textView.setTypeface(bm.o());
        addView(textView, l3f.r(-2, -2, 5));
        bj2 bj2Var = new bj2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = bj2Var;
        bj2Var.n = true;
        bj2Var.getDrawable().r(false, true);
        bj2Var.setTypeface(bm.o());
        izb.U(bj2Var, i2, cybVar);
        bj2Var.setTextSize(bm.M(13.0f));
        bj2Var.setGravity(5);
        bj2Var.setPadding(bm.M(19.0f), 0, 0, 0);
        addView(bj2Var, l3f.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(bm.M(15.0f), bm.M(4.0f), bm.M(15.0f), bm.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        g7b v = g7b.v(i, false);
        bj2 bj2Var = this.c;
        bj2Var.a();
        if (this.a == ilc.h(i).e()) {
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
            ofFloat.addUpdateListener(new gaa(this, (byte) 18));
            this.f.addListener(new c19(this, (byte) 28));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            bj2Var.setText(ki6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new th6(bm.M(48.0f), bj2Var), 0, this.d.length(), 33);
        }
        bj2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.B3) {
            a(true);
        } else if (i == uv7.F3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        uv7.f(i).b(this, uv7.B3);
        uv7.f(i).b(this, uv7.F3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        uv7.f(i).n(this, uv7.B3);
        uv7.f(i).n(this, uv7.F3);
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
