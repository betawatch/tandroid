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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bm6 extends nva {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ nn6 H;
    public final la9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public qw3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm6(nn6 nn6Var, Context context) {
        super(context);
        this.H = nn6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        la9 la9Var = new la9(context);
        this.a = la9Var;
        la9Var.setAutoRepeat(true);
        la9Var.f(R.raw.sandclock, dv7.E1, dv7.E1, null);
        frameLayout.addView(la9Var, k1f.e(dv7.E1, dv7.E1, 1));
        Point point = bm.q;
        frameLayout.setVisibility((point.x <= point.y || bm.R1()) ? 0 : 8);
        linearLayout.addView(frameLayout, k1f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(bm.o());
        textView.setText(kh6.M0(2131745780, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, k1f.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, k1f.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        op9.q(textView3, 1, "ResetAccountStatus", 2131745776);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, k1f.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(bm.o());
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView4, k1f.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(kh6.M0(2131745780, null));
        textView5.setTypeface(bm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(bm.M(2.0f), 1.0f);
        textView5.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, k1f.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new tf5(this, (byte) 24));
    }

    @Override // nva
    public final boolean b() {
        return true;
    }

    @Override // nva
    public final boolean c(boolean z) {
        this.H.y1(true, true);
        bm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // nva
    public String getHeaderName() {
        return kh6.M0(2131745780, "ResetAccount");
    }

    @Override // nva
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // nva
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // nva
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
        op9.r("ResetAccountInfo", null, 2131745777, new Object[]{kh6.a(ze8.g().f("+" + this.r))}, this.c);
        n();
        qw3 qw3Var = new qw3(this, (byte) 25);
        this.h = qw3Var;
        bm.g3(qw3Var, 1000L);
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
            textView.setText(kh6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            la9 la9Var = this.a;
            if (z) {
                la9Var.getAnimatedDrawable().G(0);
            } else {
                la9Var.setAutoRepeat(true);
                if (!la9Var.b()) {
                    la9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // nva
    public final void updateColors() {
        int i = nwb.G6;
        this.b.setTextColor(nwb.x0(null, i, false));
        this.c.setTextColor(nwb.x0(null, i, false));
        this.f.setTextColor(nwb.x0(null, i, false));
        this.e.setTextColor(nwb.x0(null, i, false));
        int x0 = nwb.x0(null, nwb.Li, false);
        int x02 = nwb.x0(null, nwb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = bm.M(6.0f);
            textView.setBackground(nwb.i0(M, M, M, M, x0, x02, x02));
        } else if (x0 != this.F || x02 != this.G) {
            nwb.H1(textView.getBackground(), x0, false);
            nwb.H1(textView.getBackground(), x02, true);
        }
        this.F = x0;
        this.G = x02;
    }
}
