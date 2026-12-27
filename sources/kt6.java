// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kt6 extends h6b {
    public Boolean H;
    public int I;
    public int J;
    public final /* synthetic */ xu6 K;
    public final tj9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public u04 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt6(xu6 xu6Var, Context context) {
        super(context);
        this.K = xu6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        tj9 tj9Var = new tj9(context);
        this.a = tj9Var;
        tj9Var.setAutoRepeat(true);
        tj9Var.f(R.raw.sandclock, e38.E1, e38.E1, null);
        frameLayout.addView(tj9Var, tzg.e(e38.E1, e38.E1, 1));
        Point point = an.q;
        frameLayout.setVisibility((point.x <= point.y || an.S1()) ? 0 : 8);
        linearLayout.addView(frameLayout, tzg.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131745678, null));
        textView.setGravity(17);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(textView, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(textView2, tzg.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, tzg.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        de9.p(textView3, 1, "ResetAccountStatus", 2131745674);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView3, tzg.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(an.o());
        textView4.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView4, tzg.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(qo6.M0(2131745678, null));
        textView5.setTypeface(an.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(an.M(2.0f), 1.0f);
        textView5.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, tzg.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new t75(this, (byte) 28));
    }

    @Override // h6b
    public final boolean b() {
        return true;
    }

    @Override // h6b
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        an.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // h6b
    public String getHeaderName() {
        return qo6.M0(2131745678, "ResetAccount");
    }

    @Override // h6b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // h6b
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // h6b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        this.n = bundle;
        this.r = bundle.getString("phoneFormated");
        this.s = bundle.getString("phoneHash");
        this.w = bundle.getString("code");
        this.x = bundle.getInt("startTime");
        this.y = bundle.getInt("waitTime");
        de9.q("ResetAccountInfo", null, 2131745675, new Object[]{qo6.a(wn8.g().f("+" + this.r))}, this.c);
        n();
        u04 u04Var = new u04(this, (byte) 25);
        this.h = u04Var;
        an.i3(u04Var, 1000L);
    }

    public final void n() {
        int i;
        int i2 = this.y;
        i = ((e) this.K).currentAccount;
        int max = Math.max(0, i2 - (ConnectionsManager.getInstance(i).getCurrentTime() - this.x));
        int i3 = max / 86400;
        int round = Math.round(max / 86400.0f);
        int i4 = max / 3600;
        int i5 = (max / 60) % 60;
        int i6 = max % 60;
        TextView textView = this.e;
        if (i3 >= 2) {
            textView.setText(qo6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.H;
        if (bool == null || bool.booleanValue() != z) {
            tj9 tj9Var = this.a;
            if (z) {
                tj9Var.getAnimatedDrawable().G(0);
            } else {
                tj9Var.setAutoRepeat(true);
                if (!tj9Var.b()) {
                    tj9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.H = Boolean.valueOf(z);
        }
    }

    @Override // h6b
    public final void updateColors() {
        int i = ord.A6;
        this.b.setTextColor(ord.v0(null, i, false));
        this.c.setTextColor(ord.v0(null, i, false));
        this.f.setTextColor(ord.v0(null, i, false));
        this.e.setTextColor(ord.v0(null, i, false));
        int v0 = ord.v0(null, ord.Fi, false);
        int v02 = ord.v0(null, ord.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = an.M(6.0f);
            textView.setBackground(ord.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            ord.G1(textView.getBackground(), v0, false);
            ord.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
