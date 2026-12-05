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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qk6 extends hua {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ dm6 H;
    public final x89 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public hw3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk6(dm6 dm6Var, Context context) {
        super(context);
        this.H = dm6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        x89 x89Var = new x89(context);
        this.a = x89Var;
        x89Var.setAutoRepeat(true);
        x89Var.f(R.raw.sandclock, rt7.E1, rt7.E1, null);
        frameLayout.addView(x89Var, j0f.e(rt7.E1, rt7.E1, 1));
        Point point = pl.q;
        frameLayout.setVisibility((point.x <= point.y || pl.Q1()) ? 0 : 8);
        linearLayout.addView(frameLayout, j0f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131745788, null));
        textView.setGravity(17);
        textView.setLineSpacing(pl.M(2.0f), 1.0f);
        linearLayout.addView(textView, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(pl.M(2.0f), 1.0f);
        linearLayout.addView(textView2, j0f.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, j0f.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        io9.p(textView3, 1, "ResetAccountStatus", 2131745784);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView3, j0f.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(pl.o());
        textView4.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView4, j0f.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(ag6.M0(2131745788, null));
        textView5.setTypeface(pl.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(pl.M(2.0f), 1.0f);
        textView5.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, j0f.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new ve5(this, (byte) 22));
    }

    @Override // hua
    public final boolean b() {
        return true;
    }

    @Override // hua
    public final boolean c(boolean z) {
        this.H.y1(true, true);
        pl.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // hua
    public String getHeaderName() {
        return ag6.M0(2131745788, "ResetAccount");
    }

    @Override // hua
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // hua
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // hua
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
        io9.q("ResetAccountInfo", null, 2131745785, new Object[]{ag6.a(nd8.g().f("+" + this.r))}, this.c);
        n();
        hw3 hw3Var = new hw3(this, (byte) 25);
        this.h = hw3Var;
        pl.f3(hw3Var, 1000L);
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
            textView.setText(ag6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            x89 x89Var = this.a;
            if (z) {
                x89Var.getAnimatedDrawable().G(0);
            } else {
                x89Var.setAutoRepeat(true);
                if (!x89Var.b()) {
                    x89Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // hua
    public final void updateColors() {
        int i = lvb.G6;
        this.b.setTextColor(lvb.w0(null, i, false));
        this.c.setTextColor(lvb.w0(null, i, false));
        this.f.setTextColor(lvb.w0(null, i, false));
        this.e.setTextColor(lvb.w0(null, i, false));
        int w0 = lvb.w0(null, lvb.Ni, false);
        int w02 = lvb.w0(null, lvb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = pl.M(6.0f);
            textView.setBackground(lvb.i0(M, M, M, M, w0, w02, w02));
        } else if (w0 != this.F || w02 != this.G) {
            lvb.F1(textView.getBackground(), w0, false);
            lvb.F1(textView.getBackground(), w02, true);
        }
        this.F = w0;
        this.G = w02;
    }
}
