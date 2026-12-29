// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class eca extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final cg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public eca(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new sd0((ule) null);
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(15.0f));
        addView(cg0Var, euh.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, euh.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(yle.q1(0.85f, -1));
        addView(textView2, euh.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(nm.K2(fj6.M0(2131748443, null), false, nm.M(2.6666667f), nm.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        set(null);
    }

    public final void a(boolean z, boolean z2) {
        ViewPropertyAnimator viewPropertyAnimator = this.e;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            this.e = null;
        }
        if (!z2) {
            setVisibility(z ? 0 : 8);
            setAlpha(z ? 1.0f : 0.0f);
        } else {
            setVisibility(0);
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(i63.h).withEndAction(new f18((Object) this, z, (byte) 11)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(g8c g8cVar) {
        int i = this.a;
        long e = g8cVar == null ? t9f.h(i).e() : gj3.m(g8cVar);
        TextView textView = this.d;
        cg0 cg0Var = this.c;
        sd0 sd0Var = this.b;
        if (e >= 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(e));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            textView.setText(faf.r(b2));
            return;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-e));
        sd0Var.o(O0);
        cg0Var.g(O0, sd0Var);
        textView.setText(O0 == null ? "" : O0.title);
    }
}
