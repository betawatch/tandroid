// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nka extends FrameLayout {
    public final int a;
    public final je0 b;
    public final vg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public nka(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new je0((krd) null);
        vg0 vg0Var = new vg0(activity);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(15.0f));
        addView(vg0Var, tzg.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, tzg.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(ord.q1(0.85f, -1));
        addView(textView2, tzg.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(an.K2(qo6.M0(2131748446, null), false, an.M(2.6666667f), an.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(d93.h).withEndAction(new vc8((byte) 10, this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? mfe.h(i).e() : dm3.m(inputPeer);
        TextView textView = this.d;
        vg0 vg0Var = this.c;
        je0 je0Var = this.b;
        if (e >= 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(e));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
            textView.setText(zfe.r(b2));
            return;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-e));
        je0Var.p(O0);
        vg0Var.g(O0, je0Var);
        textView.setText(O0 == null ? "" : O0.title);
    }
}
