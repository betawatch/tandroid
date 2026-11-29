// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class a5a extends FrameLayout {
    public final int a;
    public final rc0 b;
    public final df0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public a5a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new rc0((wqb) null);
        df0 df0Var = new df0(activity);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(15.0f));
        addView(df0Var, dve.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, dve.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(brb.p1(0.85f, -1));
        addView(textView2, dve.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(hm.F2(nd6.M0(2131748529, null), false, hm.L(2.6666667f), hm.L(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(r53.h).withEndAction(new z58((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? aec.h(i).e() : fh3.m(inputPeer);
        TextView textView = this.d;
        df0 df0Var = this.c;
        rc0 rc0Var = this.b;
        if (e >= 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(e));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
            textView.setText(nec.r(Y1));
            return;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-e));
        rc0Var.p(N0);
        df0Var.g(N0, rc0Var);
        textView.setText(N0 == null ? "" : N0.title);
    }
}
