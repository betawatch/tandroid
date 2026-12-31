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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hk6 extends iqa {
    public Boolean H;
    public int I;
    public int J;
    public final /* synthetic */ tl6 K;
    public final d79 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public bt3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk6(tl6 tl6Var, Context context) {
        super(context);
        this.K = tl6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        d79 d79Var = new d79(context);
        this.a = d79Var;
        d79Var.setAutoRepeat(true);
        d79Var.f(R.raw.sandclock, ws7.E1, ws7.E1, null);
        frameLayout.addView(d79Var, g2i.e(ws7.E1, ws7.E1, 1));
        Point point = pm.q;
        frameLayout.setVisibility((point.x <= point.y || pm.S1()) ? 0 : 8);
        linearLayout.addView(frameLayout, g2i.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131745645, null));
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(textView, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, g2i.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, g2i.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        dd8.o(textView3, 1, "ResetAccountStatus", 2131745641);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView3, g2i.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(pm.o());
        textView4.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView4, g2i.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(rf6.M0(2131745645, null));
        textView5.setTypeface(pm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(pm.M(2.0f), 1.0f);
        textView5.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, g2i.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new c15(this, (byte) 28));
    }

    @Override // iqa
    public final boolean b() {
        return true;
    }

    @Override // iqa
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        pm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // iqa
    public String getHeaderName() {
        return rf6.M0(2131745645, "ResetAccount");
    }

    @Override // iqa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // iqa
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // iqa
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
        dd8.p("ResetAccountInfo", null, 2131745642, new Object[]{rf6.a(oc8.g().f("+" + this.r))}, this.c);
        n();
        bt3 bt3Var = new bt3(this, (byte) 28);
        this.h = bt3Var;
        pm.i3(bt3Var, 1000L);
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
            textView.setText(rf6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.H;
        if (bool == null || bool.booleanValue() != z) {
            d79 d79Var = this.a;
            if (z) {
                d79Var.getAnimatedDrawable().G(0);
            } else {
                d79Var.setAutoRepeat(true);
                if (!d79Var.b()) {
                    d79Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.H = Boolean.valueOf(z);
        }
    }

    @Override // iqa
    public final void updateColors() {
        int i = ave.A6;
        this.b.setTextColor(ave.v0(null, i, false));
        this.c.setTextColor(ave.v0(null, i, false));
        this.f.setTextColor(ave.v0(null, i, false));
        this.e.setTextColor(ave.v0(null, i, false));
        int v0 = ave.v0(null, ave.Fi, false);
        int v02 = ave.v0(null, ave.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = pm.M(6.0f);
            textView.setBackground(ave.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            ave.G1(textView.getBackground(), v0, false);
            ave.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
