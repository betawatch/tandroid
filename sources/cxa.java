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
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cxa extends LinearLayout implements fq7 {
    public long a;
    public final int b;
    public final eg2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public cxa(int i, ave aveVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = yhf.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        s98.l(13.0f, 1, 2131744572, textView, null);
        textView.setGravity(5);
        textView.setTypeface(pm.o());
        addView(textView, f2i.r(-2, -2, 5));
        eg2 eg2Var = new eg2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = eg2Var;
        eg2Var.n = true;
        eg2Var.getDrawable().r(false, true);
        eg2Var.setTypeface(pm.o());
        fwe.U(eg2Var, i2, aveVar);
        eg2Var.setTextSize(pm.M(13.0f));
        eg2Var.setGravity(5);
        eg2Var.setPadding(pm.M(19.0f), 0, 0, 0);
        addView(eg2Var, f2i.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(pm.M(15.0f), pm.M(4.0f), pm.M(15.0f), pm.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        hyc hycVar;
        int i = this.b;
        nva v = nva.v(i, false);
        eg2 eg2Var = this.c;
        eg2Var.a();
        if (this.a == yhf.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            wrd h = nu0.g(i).h(this.a, false);
            boolean z3 = h == null || h.status == null;
            j = (h == null || (hycVar = h.status) == null) ? 0L : hycVar.current_balance.amount;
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
            ofFloat.addUpdateListener(new vx9(this, (byte) 21));
            this.f.addListener(new qna(this, (byte) 2));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            eg2Var.setText(md6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new hc6(pm.M(48.0f), eg2Var), 0, this.d.length(), 33);
        }
        eg2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.E3) {
            a(true);
        } else if (i == jq7.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        jq7.f(i).b(this, jq7.E3);
        jq7.f(i).b(this, jq7.I3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        jq7.f(i).n(this, jq7.E3);
        jq7.f(i).n(this, jq7.I3);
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
