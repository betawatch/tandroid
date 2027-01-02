// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class t1a extends FrameLayout {
    public final int a;
    public final md0 b;
    public final vf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public t1a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new md0((ave) null);
        vf0 vf0Var = new vf0(activity);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(15.0f));
        addView(vf0Var, f2i.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, f2i.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(eve.q1(0.85f, -1));
        addView(textView2, f2i.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(pm.K2(md6.M0(2131748443, null), false, pm.M(2.6666667f), pm.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(q33.h).withEndAction(new hu7((Object) this, z, (byte) 11)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(r2c r2cVar) {
        int i = this.a;
        long e = r2cVar == null ? yhf.h(i).e() : pth.m(r2cVar);
        TextView textView = this.d;
        vf0 vf0Var = this.c;
        md0 md0Var = this.b;
        if (e >= 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(e));
            md0Var.p(b2);
            vf0Var.h(b2, md0Var);
            textView.setText(hif.r(b2));
            return;
        }
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-e));
        md0Var.o(O0);
        vf0Var.h(O0, md0Var);
        textView.setText(O0 == null ? "" : O0.title);
    }
}
