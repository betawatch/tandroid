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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ih6 extends ppa {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ vi6 H;
    public final m49 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public i04 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih6(vi6 vi6Var, Context context) {
        super(context);
        this.H = vi6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        m49 m49Var = new m49(context);
        this.a = m49Var;
        m49Var.setAutoRepeat(true);
        m49Var.f(R.raw.sandclock, ep7.E1, ep7.E1, null);
        frameLayout.addView(m49Var, que.e(ep7.E1, ep7.E1, 1));
        Point point = gl.q;
        frameLayout.setVisibility((point.x <= point.y || gl.P1()) ? 0 : 8);
        linearLayout.addView(frameLayout, que.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(2131745836, null));
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(textView, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(textView2, que.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, que.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        ck9.q(textView3, 1, "ResetAccountStatus", 2131745832);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, que.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(gl.o());
        textView4.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView4, que.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(sc6.M0(2131745836, null));
        textView5.setTypeface(gl.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(gl.M(2.0f), 1.0f);
        textView5.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, que.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new qb5(this, (byte) 22));
    }

    @Override // ppa
    public final boolean b() {
        return true;
    }

    @Override // ppa
    public final boolean c(boolean z) {
        this.H.x1(true, true);
        gl.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // ppa
    public String getHeaderName() {
        return sc6.M0(2131745836, "ResetAccount");
    }

    @Override // ppa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // ppa
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // ppa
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
        ck9.r("ResetAccountInfo", null, 2131745833, new Object[]{sc6.a(d98.f().e("+" + this.r))}, this.c);
        n();
        i04 i04Var = new i04(this, (byte) 23);
        this.h = i04Var;
        gl.e3(i04Var, 1000L);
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
            textView.setText(sc6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            m49 m49Var = this.a;
            if (z) {
                m49Var.getAnimatedDrawable().F(0);
            } else {
                m49Var.setAutoRepeat(true);
                if (!m49Var.b()) {
                    m49Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // ppa
    public final void updateColors() {
        int i = pqb.G6;
        this.b.setTextColor(pqb.w0(null, i, false));
        this.c.setTextColor(pqb.w0(null, i, false));
        this.f.setTextColor(pqb.w0(null, i, false));
        this.e.setTextColor(pqb.w0(null, i, false));
        int w0 = pqb.w0(null, pqb.Ni, false);
        int w02 = pqb.w0(null, pqb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = gl.M(6.0f);
            textView.setBackground(pqb.i0(M, M, M, M, w0, w02, w02));
        } else if (w0 != this.F || w02 != this.G) {
            pqb.F1(textView.getBackground(), w0, false);
            pqb.F1(textView.getBackground(), w02, true);
        }
        this.F = w0;
        this.G = w02;
    }
}
