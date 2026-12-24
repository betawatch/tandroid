// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class eda extends FrameLayout {
    public final int a;
    public final ad0 b;
    public final mf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public eda(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new ad0((k0c) null);
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(15.0f));
        addView(mf0Var, n6f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n6f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(p0c.p1(0.85f, -1));
        addView(textView2, n6f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(bm.J2(wi6.M0(2131748476, null), false, bm.M(2.6666667f), bm.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(a73.h).withEndAction(new n68((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? znc.h(i).e() : qi3.m(inputPeer);
        TextView textView = this.d;
        mf0 mf0Var = this.c;
        ad0 ad0Var = this.b;
        if (e >= 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(e));
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
            textView.setText(moc.r(Z1));
            return;
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-e));
        ad0Var.p(M0);
        mf0Var.g(M0, ad0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
