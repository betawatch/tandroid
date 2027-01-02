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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class di6 extends mla {
    public Boolean H;
    public int I;
    public int J;
    public final /* synthetic */ pj6 K;
    public final p39 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public ci6 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di6(pj6 pj6Var, Context context) {
        super(context);
        this.K = pj6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        p39 p39Var = new p39(context);
        this.a = p39Var;
        p39Var.setAutoRepeat(true);
        p39Var.f(R.raw.sandclock, jq7.E1, jq7.E1, null);
        frameLayout.addView(p39Var, f2i.e(jq7.E1, jq7.E1, 1));
        Point point = pm.q;
        frameLayout.setVisibility((point.x <= point.y || pm.S1()) ? 0 : 8);
        linearLayout.addView(frameLayout, f2i.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131745645, null));
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(textView, f2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, f2i.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, f2i.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        s98.o(textView3, 1, "ResetAccountStatus", 2131745641);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView3, f2i.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(pm.o());
        textView4.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView4, f2i.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(md6.M0(2131745645, null));
        textView5.setTypeface(pm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(pm.M(2.0f), 1.0f);
        textView5.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, f2i.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new gz4(this, (byte) 28));
    }

    @Override // mla
    public final boolean b() {
        return true;
    }

    @Override // mla
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        pm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // mla
    public String getHeaderName() {
        return md6.M0(2131745645, "ResetAccount");
    }

    @Override // mla
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // mla
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // mla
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
        s98.p("ResetAccountInfo", null, 2131745642, new Object[]{md6.a(x98.g().f("+" + this.r))}, this.c);
        n();
        ci6 ci6Var = new ci6(this, (byte) 0);
        this.h = ci6Var;
        pm.i3(ci6Var, 1000L);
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
            textView.setText(md6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.H;
        if (bool == null || bool.booleanValue() != z) {
            p39 p39Var = this.a;
            if (z) {
                p39Var.getAnimatedDrawable().G(0);
            } else {
                p39Var.setAutoRepeat(true);
                if (!p39Var.b()) {
                    p39Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.H = Boolean.valueOf(z);
        }
    }

    @Override // mla
    public final void updateColors() {
        int i = eve.A6;
        this.b.setTextColor(eve.v0(null, i, false));
        this.c.setTextColor(eve.v0(null, i, false));
        this.f.setTextColor(eve.v0(null, i, false));
        this.e.setTextColor(eve.v0(null, i, false));
        int v0 = eve.v0(null, eve.Fi, false);
        int v02 = eve.v0(null, eve.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = pm.M(6.0f);
            textView.setBackground(eve.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            eve.G1(textView.getBackground(), v0, false);
            eve.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
