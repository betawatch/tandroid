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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class am6 extends hva {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ nn6 H;
    public final ca9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public ow3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am6(nn6 nn6Var, Context context) {
        super(context);
        this.H = nn6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        ca9 ca9Var = new ca9(context);
        this.a = ca9Var;
        ca9Var.setAutoRepeat(true);
        ca9Var.f(R.raw.sandclock, ru7.E1, ru7.E1, null);
        frameLayout.addView(ca9Var, b1f.e(ru7.E1, ru7.E1, 1));
        Point point = am.q;
        frameLayout.setVisibility((point.x <= point.y || am.R1()) ? 0 : 8);
        linearLayout.addView(frameLayout, b1f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(2131745772, null));
        textView.setGravity(17);
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        linearLayout.addView(textView, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(am.M(2.0f), 1.0f);
        linearLayout.addView(textView2, b1f.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, b1f.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        gp9.q(textView3, 1, "ResetAccountStatus", 2131745768);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView3, b1f.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(am.o());
        textView4.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView4, b1f.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(jh6.M0(2131745772, null));
        textView5.setTypeface(am.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(am.M(2.0f), 1.0f);
        textView5.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, b1f.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new tf5(this, (byte) 25));
    }

    @Override // hva
    public final boolean b() {
        return true;
    }

    @Override // hva
    public final boolean c(boolean z) {
        this.H.z1(true, true);
        am.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // hva
    public String getHeaderName() {
        return jh6.M0(2131745772, "ResetAccount");
    }

    @Override // hva
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // hva
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // hva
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
        gp9.r("ResetAccountInfo", null, 2131745769, new Object[]{jh6.a(qe8.g().f("+" + this.r))}, this.c);
        n();
        ow3 ow3Var = new ow3(this, (byte) 25);
        this.h = ow3Var;
        am.g3(ow3Var, 1000L);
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
            textView.setText(jh6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            ca9 ca9Var = this.a;
            if (z) {
                ca9Var.getAnimatedDrawable().G(0);
            } else {
                ca9Var.setAutoRepeat(true);
                if (!ca9Var.b()) {
                    ca9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // hva
    public final void updateColors() {
        int i = jwb.G6;
        this.b.setTextColor(jwb.x0(null, i, false));
        this.c.setTextColor(jwb.x0(null, i, false));
        this.f.setTextColor(jwb.x0(null, i, false));
        this.e.setTextColor(jwb.x0(null, i, false));
        int x0 = jwb.x0(null, jwb.Li, false);
        int x02 = jwb.x0(null, jwb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = am.M(6.0f);
            textView.setBackground(jwb.i0(M, M, M, M, x0, x02, x02));
        } else if (x0 != this.F || x02 != this.G) {
            jwb.H1(textView.getBackground(), x0, false);
            jwb.H1(textView.getBackground(), x02, true);
        }
        this.F = x0;
        this.G = x02;
    }
}
