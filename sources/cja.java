// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cja extends FrameLayout {
    public final int a;
    public final ld0 b;
    public final xf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public cja(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new ld0((f6c) null);
        xf0 xf0Var = new xf0(activity);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(15.0f));
        addView(xf0Var, zdf.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, zdf.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(j6c.p1(0.85f, -1));
        addView(textView2, zdf.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(cm.I2(on6.M0(2131748489, null), false, cm.M(2.6666667f), cm.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(i83.h).withEndAction(new lb8((byte) 11, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? ztc.h(i).e() : gl3.m(inputPeer);
        TextView textView = this.d;
        xf0 xf0Var = this.c;
        ld0 ld0Var = this.b;
        if (e >= 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(e));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
            textView.setText(muc.r(X1));
            return;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-e));
        ld0Var.p(M0);
        xf0Var.g(M0, ld0Var);
        textView.setText(M0 == null ? "" : M0.title);
    }
}
