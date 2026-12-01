// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class e7a extends FrameLayout {
    public final int a;
    public final bc0 b;
    public final ne0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public e7a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new bc0((atb) null);
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(15.0f));
        addView(ne0Var, vxe.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, vxe.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(etb.p1(0.85f, -1));
        addView(textView2, vxe.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(gl.G2(ue6.M0(2131748553, null), false, gl.M(2.6666667f), gl.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(q53.h).withEndAction(new b88((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? dgc.h(i).e() : bh3.m(inputPeer);
        TextView textView = this.d;
        ne0 ne0Var = this.c;
        bc0 bc0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(e));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            textView.setText(rgc.r(X1));
            return;
        }
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-e));
        bc0Var.p(M0);
        ne0Var.g(M0, bc0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
