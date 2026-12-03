// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class t7a extends FrameLayout {
    public final int a;
    public final oc0 b;
    public final af0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public t7a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new oc0((stb) null);
        af0 af0Var = new af0(activity);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(15.0f));
        addView(af0Var, tye.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, tye.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(xtb.p1(0.85f, -1));
        addView(textView2, tye.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(ol.G2(pf6.M0(2131748550, null), false, ol.M(2.6666667f), ol.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(j63.h).withEndAction(new r88((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? ygc.h(i).e() : uh3.m(inputPeer);
        TextView textView = this.d;
        af0 af0Var = this.c;
        oc0 oc0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(e));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
            textView.setText(mhc.r(X1));
            return;
        }
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-e));
        oc0Var.p(M0);
        af0Var.g(M0, oc0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
