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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ot6 extends p5b {
    public Boolean H;
    public int I;
    public int J;
    public final /* synthetic */ bv6 K;
    public final yi9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public x04 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot6(bv6 bv6Var, Context context) {
        super(context);
        this.K = bv6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        yi9 yi9Var = new yi9(context);
        this.a = yi9Var;
        yi9Var.setAutoRepeat(true);
        yi9Var.f(R.raw.sandclock, v28.E1, v28.E1, null);
        frameLayout.addView(yi9Var, eff.e(v28.E1, v28.E1, 1));
        Point point = cn.q;
        frameLayout.setVisibility((point.x <= point.y || cn.S1()) ? 0 : 8);
        linearLayout.addView(frameLayout, eff.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131745678, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView, eff.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView2, eff.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, eff.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        hd9.p(textView3, 1, "ResetAccountStatus", 2131745674);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView3, eff.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(cn.o());
        textView4.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView4, eff.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(uo6.M0(2131745678, null));
        textView5.setTypeface(cn.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(cn.M(2.0f), 1.0f);
        textView5.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, eff.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new w75(this, (byte) 28));
    }

    @Override // p5b
    public final boolean b() {
        return true;
    }

    @Override // p5b
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        cn.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // p5b
    public String getHeaderName() {
        return uo6.M0(2131745678, "ResetAccount");
    }

    @Override // p5b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // p5b
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // p5b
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
        hd9.q("ResetAccountInfo", null, 2131745675, new Object[]{uo6.a(an8.g().f("+" + this.r))}, this.c);
        n();
        x04 x04Var = new x04(this, (byte) 25);
        this.h = x04Var;
        cn.h3(x04Var, 1000L);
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
            textView.setText(uo6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.H;
        if (bool == null || bool.booleanValue() != z) {
            yi9 yi9Var = this.a;
            if (z) {
                yi9Var.getAnimatedDrawable().G(0);
            } else {
                yi9Var.setAutoRepeat(true);
                if (!yi9Var.b()) {
                    yi9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.H = Boolean.valueOf(z);
        }
    }

    @Override // p5b
    public final void updateColors() {
        int i = d7c.A6;
        this.b.setTextColor(d7c.v0(null, i, false));
        this.c.setTextColor(d7c.v0(null, i, false));
        this.f.setTextColor(d7c.v0(null, i, false));
        this.e.setTextColor(d7c.v0(null, i, false));
        int v0 = d7c.v0(null, d7c.Fi, false);
        int v02 = d7c.v0(null, d7c.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = cn.M(6.0f);
            textView.setBackground(d7c.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            d7c.G1(textView.getBackground(), v0, false);
            d7c.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
