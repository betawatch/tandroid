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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cn6 extends fva {
    public Boolean H;
    public int I;
    public int J;
    public final /* synthetic */ po6 K;
    public final sa9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public qu3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn6(po6 po6Var, Context context) {
        super(context);
        this.K = po6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        sa9 sa9Var = new sa9(context);
        this.a = sa9Var;
        sa9Var.setAutoRepeat(true);
        sa9Var.f(R.raw.sandclock, yv7.E1, yv7.E1, null);
        frameLayout.addView(sa9Var, nqh.e(yv7.E1, yv7.E1, 1));
        Point point = nm.q;
        frameLayout.setVisibility((point.x <= point.y || nm.S1()) ? 0 : 8);
        linearLayout.addView(frameLayout, nqh.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131745678, null));
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(textView, nqh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, nqh.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, nqh.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        g59.p(textView3, 1, "ResetAccountStatus", 2131745674);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView3, nqh.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(nm.o());
        textView4.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView4, nqh.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(ki6.M0(2131745678, null));
        textView5.setTypeface(nm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(nm.M(2.0f), 1.0f);
        textView5.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, nqh.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new s35(this, (byte) 28));
    }

    @Override // fva
    public final boolean b() {
        return true;
    }

    @Override // fva
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        nm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // fva
    public String getHeaderName() {
        return ki6.M0(2131745678, "ResetAccount");
    }

    @Override // fva
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // fva
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // fva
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
        g59.q("ResetAccountInfo", null, 2131745675, new Object[]{ki6.a(sf8.g().f("+" + this.r))}, this.c);
        n();
        qu3 qu3Var = new qu3(this, (byte) 28);
        this.h = qu3Var;
        nm.i3(qu3Var, 1000L);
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
            textView.setText(ki6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.H;
        if (bool == null || bool.booleanValue() != z) {
            sa9 sa9Var = this.a;
            if (z) {
                sa9Var.getAnimatedDrawable().G(0);
            } else {
                sa9Var.setAutoRepeat(true);
                if (!sa9Var.b()) {
                    sa9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.H = Boolean.valueOf(z);
        }
    }

    @Override // fva
    public final void updateColors() {
        int i = aje.A6;
        this.b.setTextColor(aje.v0(null, i, false));
        this.c.setTextColor(aje.v0(null, i, false));
        this.f.setTextColor(aje.v0(null, i, false));
        this.e.setTextColor(aje.v0(null, i, false));
        int v0 = aje.v0(null, aje.Fi, false);
        int v02 = aje.v0(null, aje.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = nm.M(6.0f);
            textView.setBackground(aje.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            aje.G1(textView.getBackground(), v0, false);
            aje.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
