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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lj6 extends bsa {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ yk6 H;
    public final u69 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public mv3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj6(yk6 yk6Var, Context context) {
        super(context);
        this.H = yk6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        u69 u69Var = new u69(context);
        this.a = u69Var;
        u69Var.setAutoRepeat(true);
        u69Var.f(R.raw.sandclock, nr7.E1, nr7.E1, null);
        frameLayout.addView(u69Var, uxe.e(nr7.E1, nr7.E1, 1));
        Point point = gl.q;
        frameLayout.setVisibility((point.x <= point.y || gl.P1()) ? 0 : 8);
        linearLayout.addView(frameLayout, uxe.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131745836, null));
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(textView, uxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(textView2, uxe.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, uxe.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        mm9.p(textView3, 1, "ResetAccountStatus", 2131745832);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, uxe.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(gl.o());
        textView4.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView4, uxe.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(ve6.M0(2131745836, null));
        textView5.setTypeface(gl.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(gl.M(2.0f), 1.0f);
        textView5.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, uxe.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new td5(this, (byte) 22));
    }

    @Override // bsa
    public final boolean b() {
        return true;
    }

    @Override // bsa
    public final boolean c(boolean z) {
        this.H.x1(true, true);
        gl.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // bsa
    public String getHeaderName() {
        return ve6.M0(2131745836, "ResetAccount");
    }

    @Override // bsa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // bsa
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // bsa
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
        mm9.q("ResetAccountInfo", null, 2131745833, new Object[]{ve6.a(ob8.f().e("+" + this.r))}, this.c);
        n();
        mv3 mv3Var = new mv3(this, (byte) 25);
        this.h = mv3Var;
        gl.e3(mv3Var, 1000L);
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
            textView.setText(ve6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            u69 u69Var = this.a;
            if (z) {
                u69Var.getAnimatedDrawable().F(0);
            } else {
                u69Var.setAutoRepeat(true);
                if (!u69Var.b()) {
                    u69Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // bsa
    public final void updateColors() {
        int i = ctb.G6;
        this.b.setTextColor(ctb.w0(null, i, false));
        this.c.setTextColor(ctb.w0(null, i, false));
        this.f.setTextColor(ctb.w0(null, i, false));
        this.e.setTextColor(ctb.w0(null, i, false));
        int w0 = ctb.w0(null, ctb.Ni, false);
        int w02 = ctb.w0(null, ctb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = gl.M(6.0f);
            textView.setBackground(ctb.i0(M, M, M, M, w0, w02, w02));
        } else if (w0 != this.F || w02 != this.G) {
            ctb.F1(textView.getBackground(), w0, false);
            ctb.F1(textView.getBackground(), w02, true);
        }
        this.F = w0;
        this.G = w02;
    }
}
