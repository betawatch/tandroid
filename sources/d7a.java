// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class d7a extends FrameLayout {
    public final int a;
    public final bc0 b;
    public final ne0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public d7a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new bc0((ysb) null);
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(15.0f));
        addView(ne0Var, uxe.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, uxe.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(ctb.p1(0.85f, -1));
        addView(textView2, uxe.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(gl.G2(ve6.M0(2131748553, null), false, gl.M(2.6666667f), gl.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(q53.h).withEndAction(new a88((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? bgc.h(i).e() : bh3.m(inputPeer);
        TextView textView = this.d;
        ne0 ne0Var = this.c;
        bc0 bc0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(e));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            textView.setText(ogc.r(X1));
            return;
        }
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-e));
        bc0Var.p(M0);
        ne0Var.g(M0, bc0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
