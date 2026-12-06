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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p6b extends LinearLayout implements ut7 {
    public long a;
    public final int b;
    public final li2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public p6b(int i, nvb nvbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = uic.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        gu2.q(13.0f, 1, 2131744754, textView, null);
        textView.setGravity(5);
        textView.setTypeface(ul.o());
        addView(textView, n0f.r(-2, -2, 5));
        li2 li2Var = new li2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = li2Var;
        li2Var.n = true;
        li2Var.getDrawable().r(false, true);
        li2Var.setTypeface(ul.o());
        qwb.U(li2Var, i2, nvbVar);
        li2Var.setTextSize(ul.M(13.0f));
        li2Var.setGravity(5);
        li2Var.setPadding(ul.M(19.0f), 0, 0, 0);
        addView(li2Var, n0f.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(ul.M(15.0f), ul.M(4.0f), ul.M(15.0f), ul.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        x4b v = x4b.v(i, false);
        li2 li2Var = this.c;
        li2Var.a();
        if (this.a == uic.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = ou0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new dba(this, (byte) 15));
            this.f.addListener(new g59(this, (byte) 25));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            li2Var.setText(fg6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new of6(ul.M(48.0f), li2Var), 0, this.d.length(), 33);
        }
        li2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.B3) {
            a(true);
        } else if (i == yt7.F3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        yt7.f(i).b(this, yt7.B3);
        yt7.f(i).b(this, yt7.F3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        yt7.f(i).n(this, yt7.B3);
        yt7.f(i).n(this, yt7.F3);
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
