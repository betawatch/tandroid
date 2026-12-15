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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bn6 extends vwa {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ no6 H;
    public final jb9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public ex3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn6(no6 no6Var, Context context) {
        super(context);
        this.H = no6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        jb9 jb9Var = new jb9(context);
        this.a = jb9Var;
        jb9Var.setAutoRepeat(true);
        jb9Var.f(R.raw.sandclock, uv7.E1, uv7.E1, null);
        frameLayout.addView(jb9Var, l3f.e(uv7.E1, uv7.E1, 1));
        Point point = bm.q;
        frameLayout.setVisibility((point.x <= point.y || bm.R1()) ? 0 : 8);
        linearLayout.addView(frameLayout, l3f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(bm.o());
        textView.setText(ki6.M0(2131745756, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView, l3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, l3f.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, l3f.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        ss9.p(textView3, 1, "ResetAccountStatus", 2131745752);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, l3f.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(bm.o());
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView4, l3f.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(ki6.M0(2131745756, null));
        textView5.setTypeface(bm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(bm.M(2.0f), 1.0f);
        textView5.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, l3f.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new tg5(this, (byte) 25));
    }

    @Override // vwa
    public final boolean b() {
        return true;
    }

    @Override // vwa
    public final boolean c(boolean z) {
        this.H.z1(true, true);
        bm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // vwa
    public String getHeaderName() {
        return ki6.M0(2131745756, "ResetAccount");
    }

    @Override // vwa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // vwa
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // vwa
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
        ss9.q("ResetAccountInfo", null, 2131745753, new Object[]{ki6.a(yf8.g().f("+" + this.r))}, this.c);
        n();
        ex3 ex3Var = new ex3(this, (byte) 25);
        this.h = ex3Var;
        bm.g3(ex3Var, 1000L);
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
            textView.setText(ki6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            jb9 jb9Var = this.a;
            if (z) {
                jb9Var.getAnimatedDrawable().G(0);
            } else {
                jb9Var.setAutoRepeat(true);
                if (!jb9Var.b()) {
                    jb9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // vwa
    public final void updateColors() {
        int i = gyb.A6;
        this.b.setTextColor(gyb.v0(null, i, false));
        this.c.setTextColor(gyb.v0(null, i, false));
        this.f.setTextColor(gyb.v0(null, i, false));
        this.e.setTextColor(gyb.v0(null, i, false));
        int v0 = gyb.v0(null, gyb.Fi, false);
        int v02 = gyb.v0(null, gyb.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = bm.M(6.0f);
            textView.setBackground(gyb.g0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.F || v02 != this.G) {
            gyb.F1(textView.getBackground(), v0, false);
            gyb.F1(textView.getBackground(), v02, true);
        }
        this.F = v0;
        this.G = v02;
    }
}
