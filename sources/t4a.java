// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class t4a extends FrameLayout {
    public final int a;
    public final rb0 b;
    public final de0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public t4a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new rb0((kqb) null);
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(15.0f));
        addView(de0Var, que.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, que.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(pqb.p1(0.85f, -1));
        addView(textView2, que.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(gl.G2(sc6.M0(2131748553, null), false, gl.M(2.6666667f), gl.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(t43.h).withEndAction(new q58((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? pdc.h(i).e() : fg3.m(inputPeer);
        TextView textView = this.d;
        de0 de0Var = this.c;
        rb0 rb0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(e));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
            textView.setText(cec.r(X1));
            return;
        }
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-e));
        rb0Var.p(M0);
        de0Var.g(M0, rb0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
