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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rt6 extends o6b {
    public Boolean H;
    public int I;
    public int J;
    public final /* synthetic */ ev6 K;
    public final yj9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public z04 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt6(ev6 ev6Var, Context context) {
        super(context);
        this.K = ev6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        yj9 yj9Var = new yj9(context);
        this.a = yj9Var;
        yj9Var.setAutoRepeat(true);
        yj9Var.f(R.raw.sandclock, j38.E1, j38.E1, null);
        frameLayout.addView(yj9Var, mgf.e(j38.E1, j38.E1, 1));
        Point point = cn.q;
        frameLayout.setVisibility((point.x <= point.y || cn.S1()) ? 0 : 8);
        linearLayout.addView(frameLayout, mgf.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131745675, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView2, mgf.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, mgf.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        dg9.q(textView3, 1, "ResetAccountStatus", 2131745671);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView3, mgf.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(cn.o());
        textView4.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView4, mgf.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(xo6.M0(2131745675, null));
        textView5.setTypeface(cn.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(cn.M(2.0f), 1.0f);
        textView5.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, mgf.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new e95(this, (byte) 27));
    }

    @Override // o6b
    public final boolean b() {
        return true;
    }

    @Override // o6b
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        cn.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // o6b
    public String getHeaderName() {
        return xo6.M0(2131745675, "ResetAccount");
    }

    @Override // o6b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // o6b
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // o6b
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
        dg9.r("ResetAccountInfo", null, 2131745672, new Object[]{xo6.a(ao8.g().f("+" + this.r))}, this.c);
        n();
        z04 z04Var = new z04(this, (byte) 25);
        this.h = z04Var;
        cn.h3(z04Var, 1000L);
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
            textView.setText(xo6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.H;
        if (bool == null || bool.booleanValue() != z) {
            yj9 yj9Var = this.a;
            if (z) {
                yj9Var.getAnimatedDrawable().G(0);
            } else {
                yj9Var.setAutoRepeat(true);
                if (!yj9Var.b()) {
                    yj9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.H = Boolean.valueOf(z);
        }
    }

    @Override // o6b
    public final void updateColors() {
        int i = l8c.A6;
        this.b.setTextColor(l8c.v0(null, i, false));
        this.c.setTextColor(l8c.v0(null, i, false));
        this.f.setTextColor(l8c.v0(null, i, false));
        this.e.setTextColor(l8c.v0(null, i, false));
        int v0 = l8c.v0(null, l8c.Fi, false);
        int v02 = l8c.v0(null, l8c.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = cn.M(6.0f);
            textView.setBackground(l8c.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            l8c.G1(textView.getBackground(), v0, false);
            l8c.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
