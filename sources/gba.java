// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gba extends FrameLayout {
    public final int a;
    public final ad0 b;
    public final mf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public gba(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new ad0((yxb) null);
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(15.0f));
        addView(mf0Var, h3f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, h3f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(cyb.p1(0.85f, -1));
        addView(textView2, h3f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(bm.I2(hi6.M0(2131748525, null), false, bm.M(2.6666667f), bm.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(f73.h).withEndAction(new hc8((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? dlc.h(i).e() : si3.m(inputPeer);
        TextView textView = this.d;
        mf0 mf0Var = this.c;
        ad0 ad0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(e));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            textView.setText(rlc.r(X1));
            return;
        }
        TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-e));
        ad0Var.p(M0);
        mf0Var.g(M0, ad0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
