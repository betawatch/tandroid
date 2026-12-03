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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ek6 extends usa {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ rl6 H;
    public final n79 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public fw3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek6(rl6 rl6Var, Context context) {
        super(context);
        this.H = rl6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        n79 n79Var = new n79(context);
        this.a = n79Var;
        n79Var.setAutoRepeat(true);
        n79Var.f(R.raw.sandclock, ds7.E1, ds7.E1, null);
        frameLayout.addView(n79Var, sye.e(ds7.E1, ds7.E1, 1));
        Point point = ol.q;
        frameLayout.setVisibility((point.x <= point.y || ol.P1()) ? 0 : 8);
        linearLayout.addView(frameLayout, sye.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(ol.o());
        textView.setText(of6.M0(2131745831, null));
        textView.setGravity(17);
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
        linearLayout.addView(textView, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        linearLayout.addView(textView2, sye.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, sye.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        cn9.q(textView3, 1, "ResetAccountStatus", 2131745827);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView3, sye.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(ol.o());
        textView4.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView4, sye.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(of6.M0(2131745831, null));
        textView5.setTypeface(ol.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(ol.M(2.0f), 1.0f);
        textView5.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, sye.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new me5(this, (byte) 22));
    }

    @Override // usa
    public final boolean b() {
        return true;
    }

    @Override // usa
    public final boolean c(boolean z) {
        this.H.y1(true, true);
        ol.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // usa
    public String getHeaderName() {
        return of6.M0(2131745831, "ResetAccount");
    }

    @Override // usa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // usa
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // usa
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
        cn9.r("ResetAccountInfo", null, 2131745828, new Object[]{of6.a(ec8.g().f("+" + this.r))}, this.c);
        n();
        fw3 fw3Var = new fw3(this, (byte) 25);
        this.h = fw3Var;
        ol.e3(fw3Var, 1000L);
    }

    public final void n() {
        int i;
        int i2 = this.y;
        i = ((e) this.H).currentAccount;
        int max = Math.max(0, i2 - (ConnectionsManager.getInstance(i).getCurrentTime() - this.x));
        int i3 = max / 86400;
        int round = Math.round(max / 86400.0f);
        int i4 = max / 3600;
        int i5 = (max / 60) % 60;
        int i6 = max % 60;
        TextView textView = this.e;
        if (i3 >= 2) {
            textView.setText(of6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            n79 n79Var = this.a;
            if (z) {
                n79Var.getAnimatedDrawable().G(0);
            } else {
                n79Var.setAutoRepeat(true);
                if (!n79Var.b()) {
                    n79Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // usa
    public final void updateColors() {
        int i = wtb.G6;
        this.b.setTextColor(wtb.w0(null, i, false));
        this.c.setTextColor(wtb.w0(null, i, false));
        this.f.setTextColor(wtb.w0(null, i, false));
        this.e.setTextColor(wtb.w0(null, i, false));
        int w0 = wtb.w0(null, wtb.Ni, false);
        int w02 = wtb.w0(null, wtb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = ol.M(6.0f);
            textView.setBackground(wtb.i0(M, M, M, M, w0, w02, w02));
        } else if (w0 != this.F || w02 != this.G) {
            wtb.F1(textView.getBackground(), w0, false);
            wtb.F1(textView.getBackground(), w02, true);
        }
        this.F = w0;
        this.G = w02;
    }
}
