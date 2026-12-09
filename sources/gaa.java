// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gaa extends FrameLayout {
    public final int a;
    public final zc0 b;
    public final lf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public gaa(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new zc0((iwb) null);
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(15.0f));
        addView(lf0Var, k1f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, k1f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(nwb.r1(0.85f, -1));
        addView(textView2, k1f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(bm.I2(kh6.M0(2131748542, null), false, bm.M(2.6666667f), bm.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(t63.h).withEndAction(new lb8((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? njc.h(i).e() : gi3.m(inputPeer);
        TextView textView = this.d;
        lf0 lf0Var = this.c;
        zc0 zc0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(e));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            textView.setText(bkc.r(X1));
            return;
        }
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-e));
        zc0Var.p(M0);
        lf0Var.g(M0, zc0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
