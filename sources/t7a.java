// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class t7a extends FrameLayout {
    public final int a;
    public final pc0 b;
    public final bf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public t7a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new pc0((stb) null);
        bf0 bf0Var = new bf0(activity);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(15.0f));
        addView(bf0Var, sye.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, sye.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(wtb.p1(0.85f, -1));
        addView(textView2, sye.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(pl.H2(qf6.M0(2131748550, null), false, pl.M(2.6666667f), pl.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(k63.h).withEndAction(new r88((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? ygc.h(i).e() : vh3.m(inputPeer);
        TextView textView = this.d;
        bf0 bf0Var = this.c;
        pc0 pc0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(e));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            textView.setText(mhc.r(X1));
            return;
        }
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-e));
        pc0Var.p(M0);
        bf0Var.g(M0, pc0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
