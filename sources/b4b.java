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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b4b extends LinearLayout implements kr7 {
    public long a;
    public final int b;
    public final th2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public b4b(int i, atb atbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = dgc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = etb.G6;
        cub.X(textView, i2, atbVar);
        et2.q(13.0f, 1, 2131744799, textView, null);
        textView.setGravity(5);
        textView.setTypeface(gl.o());
        addView(textView, vxe.r(-2, -2, 5));
        th2 th2Var = new th2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = th2Var;
        th2Var.n = true;
        th2Var.getDrawable().r(false, true);
        th2Var.setTypeface(gl.o());
        cub.U(th2Var, i2, atbVar);
        th2Var.setTextSize(gl.M(13.0f));
        th2Var.setGravity(5);
        th2Var.setPadding(gl.M(19.0f), 0, 0, 0);
        addView(th2Var, vxe.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(gl.M(15.0f), gl.M(4.0f), gl.M(15.0f), gl.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        j2b v = j2b.v(i, false);
        th2 th2Var = this.c;
        th2Var.a();
        if (this.a == dgc.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = wt0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new nia(this, (byte) 11));
            this.f.addListener(new za9(this, (byte) 21));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            th2Var.setText(ue6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new de6(gl.M(48.0f), th2Var), 0, this.d.length(), 33);
        }
        th2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.z3) {
            a(true);
        } else if (i == or7.D3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        or7.f(i).b(this, or7.z3);
        or7.f(i).b(this, or7.D3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        or7.f(i).n(this, or7.z3);
        or7.f(i).n(this, or7.D3);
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
