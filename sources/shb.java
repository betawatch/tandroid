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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class shb extends LinearLayout implements r28 {
    public long a;
    public final int b;
    public final fl2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public shb(int i, z6c z6cVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = yuc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        yw2.q(13.0f, 1, 2131744608, textView, null);
        textView.setGravity(5);
        textView.setTypeface(cn.o());
        addView(textView, eff.r(-2, -2, 5));
        fl2 fl2Var = new fl2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = fl2Var;
        fl2Var.n = true;
        fl2Var.getDrawable().r(false, true);
        fl2Var.setTypeface(cn.o());
        f8c.U(fl2Var, i2, z6cVar);
        fl2Var.setTextSize(cn.M(13.0f));
        fl2Var.setGravity(5);
        fl2Var.setPadding(cn.M(19.0f), 0, 0, 0);
        addView(fl2Var, eff.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(cn.M(15.0f), cn.M(4.0f), cn.M(15.0f), cn.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        zfb v = zfb.v(i, false);
        fl2 fl2Var = this.c;
        fl2Var.a();
        if (this.a == yuc.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = fw0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new nfa(this, (byte) 21));
            this.f.addListener(new rhb(this, (byte) 0));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            fl2Var.setText(uo6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new do6(cn.M(48.0f), fl2Var), 0, this.d.length(), 33);
        }
        fl2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.E3) {
            a(true);
        } else if (i == v28.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        v28.f(i).b(this, v28.E3);
        v28.f(i).b(this, v28.I3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        v28.f(i).n(this, v28.E3);
        v28.f(i).n(this, v28.I3);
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
