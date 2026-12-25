// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tja extends FrameLayout {
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public tja(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new le0((z6c) null);
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(15.0f));
        addView(yg0Var, eff.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, eff.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(d7c.q1(0.85f, -1));
        addView(textView2, eff.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(cn.J2(uo6.M0(2131748446, null), false, cn.M(2.6666667f), cn.M(0.33f), 1.0f, R.drawable.msg_mini_forumarrow));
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
            ViewPropertyAnimator duration = animate().alpha(z ? 1.0f : 0.0f).setInterpolator(k93.h).withEndAction(new mj8((byte) 9, (Object) this, z)).setDuration(320L);
            this.e = duration;
            duration.start();
        }
    }

    public void set(TLRPC.InputPeer inputPeer) {
        int i = this.a;
        long e = inputPeer == null ? yuc.h(i).e() : im3.m(inputPeer);
        TextView textView = this.d;
        yg0 yg0Var = this.c;
        le0 le0Var = this.b;
        if (e >= 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(e));
            le0Var.q(b2);
            yg0Var.g(b2, le0Var);
            textView.setText(lvc.r(b2));
            return;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-e));
        le0Var.p(O0);
        yg0Var.g(O0, le0Var);
        textView.setText(O0 == null ? "" : O0.title);
    }
}
