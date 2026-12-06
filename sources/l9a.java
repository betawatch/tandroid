// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class l9a extends FrameLayout {
    public final int a;
    public final uc0 b;
    public final gf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public l9a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new uc0((nvb) null);
        gf0 gf0Var = new gf0(activity);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(15.0f));
        addView(gf0Var, n0f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n0f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(svb.r1(0.85f, -1));
        addView(textView2, n0f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(ul.H2(fg6.M0(2131748551, null), false, ul.M(2.6666667f), ul.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(n63.h).withEndAction(new ga8((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? uic.h(i).e() : ai3.m(inputPeer);
        TextView textView = this.d;
        gf0 gf0Var = this.c;
        uc0 uc0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(e));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
            textView.setText(ijc.r(X1));
            return;
        }
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-e));
        uc0Var.p(M0);
        gf0Var.g(M0, uc0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
