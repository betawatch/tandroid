// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class uka extends FrameLayout {
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public uka(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new le0((h8c) null);
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(15.0f));
        addView(yg0Var, mgf.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, mgf.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(l8c.q1(0.85f, -1));
        addView(textView2, mgf.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(cn.J2(xo6.M0(2131748443, null), false, cn.M(2.6666667f), cn.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(m93.h).withEndAction(new ad8((byte) 10, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? hwc.h(i).e() : km3.m(inputPeer);
        TextView textView = this.d;
        yg0 yg0Var = this.c;
        le0 le0Var = this.b;
        if (e >= 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(e));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
            textView.setText(uwc.r(a2));
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-e));
        le0Var.p(N0);
        yg0Var.g(N0, le0Var);
        textView.setText(N0 == null ? "" : N0.title);
    }
}
