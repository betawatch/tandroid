// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bt6 extends h6b {
    public final /* synthetic */ xu6 H;
    public final gs6 a;
    public final TextView b;
    public final TextView c;
    public final x8b d;
    public final tj9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final zs6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bt6(xu6 xu6Var, Context context) {
        super(context);
        int i;
        this.H = xu6Var;
        this.y = new zs6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        tj9 tj9Var = new tj9(context);
        this.e = tj9Var;
        tj9Var.f(R.raw.tsv_setup_mail, e38.E1, e38.E1, null);
        tj9Var.setAutoRepeat(false);
        frameLayout.addView(tj9Var, tzg.e(e38.E1, e38.E1, 1));
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, tzg.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(an.o());
                textView.setText(qo6.M0(2131751046, null));
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                textView2.setText(qo6.M0(2131745640, null));
                addView(textView2, tzg.t(-2, -2, 1, 12, 8, 12, 0));
                gs6 gs6Var = new gs6((byte) 1, context, this);
                this.a = gs6Var;
                gs6Var.b(6, 1);
                for (wo2 wo2Var : gs6Var.f) {
                    wo2Var.setShowSoftInputOnFocusCompat(an.E1());
                    wo2Var.addTextChangedListener(new is6(this, (byte) 1));
                    wo2Var.setOnFocusChangeListener(new lv0(this, (byte) 10));
                }
                addView(this.a, tzg.t(-2, 42, 1, 0, 32, 0, 0));
                x8b x8bVar = new x8b(null, context, false);
                this.d = x8bVar;
                x8bVar.setGravity(17);
                x8bVar.setTextSize(1, 14.0f);
                x8bVar.setLineSpacing(an.M(2.0f), 1.0f);
                x8bVar.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                x8bVar.setMaxLines(2);
                x8bVar.setOnClickListener(new t75(this, (byte) 27));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(x8bVar, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, tzg.l(1.0f, -1, 0));
                sh8.o(x8bVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, tzg.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(an.o());
        textView3.setText(qo6.M0(2131751046, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView3, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(an.M(2.0f), 1.0f);
        textView22.setText(qo6.M0(2131745640, null));
        addView(textView22, tzg.t(-2, -2, 1, 12, 8, 12, 0));
        gs6 gs6Var2 = new gs6((byte) 1, context, this);
        this.a = gs6Var2;
        gs6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, tzg.t(-2, 42, 1, 0, 32, 0, 0));
        x8b x8bVar2 = new x8b(null, context, false);
        this.d = x8bVar2;
        x8bVar2.setGravity(17);
        x8bVar2.setTextSize(1, 14.0f);
        x8bVar2.setLineSpacing(an.M(2.0f), 1.0f);
        x8bVar2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        x8bVar2.setMaxLines(2);
        x8bVar2.setOnClickListener(new t75(this, (byte) 27));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(x8bVar2, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, tzg.l(1.0f, -1, 0));
        sh8.o(x8bVar2);
    }

    @Override // h6b
    public final boolean a() {
        return true;
    }

    @Override // h6b
    public final boolean b() {
        return true;
    }

    @Override // h6b
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // h6b
    public final void d() {
        this.n = false;
    }

    @Override // h6b
    public String getHeaderName() {
        return qo6.M0(2131748365, "LoginPassword");
    }

    @Override // h6b
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        gs6 gs6Var = this.a;
        gs6Var.e = true;
        for (wo2 wo2Var : gs6Var.f) {
            wo2Var.C(0.0f);
        }
        String code = gs6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        xu6 xu6Var = this.H;
        xu6Var.R1(0, true);
        jwc jwcVar = new jwc();
        jwcVar.code = code;
        i = ((e) xu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(jwcVar, new l34(this, code, (byte) 21), 10);
    }

    @Override // h6b
    public final void j() {
        an.i3(new zs6(this, (byte) 0), xu6.G0);
    }

    @Override // h6b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params");
        this.f = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("recoveryview_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // h6b
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("recoveryview_code", code);
        }
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundle.putBundle("recoveryview_params", bundle2);
        }
    }

    @Override // h6b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        gs6 gs6Var = this.a;
        gs6Var.setText("");
        this.f = bundle;
        this.h = bundle.getString("password");
        this.r = this.f.getString("requestPhone");
        this.s = this.f.getString("phoneHash");
        this.w = this.f.getString("phoneCode");
        String string = this.f.getString("email_unconfirmed_pattern");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(string);
        int indexOf = string.indexOf(42);
        int lastIndexOf = string.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            gqd gqdVar = new gqd();
            gqdVar.a |= 256;
            gqdVar.b = indexOf;
            int i = lastIndexOf + 1;
            gqdVar.c = i;
            valueOf.setSpan(new hqd(gqdVar, 0), indexOf, i, 0);
        }
        this.d.setText(an.n0(qo6.M0(2131745642, null), valueOf));
        this.H.d2(gs6Var);
        gs6Var.requestFocus();
    }

    public final void n(boolean z) {
        gs6 gs6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            gs6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (wo2 wo2Var : gs6Var.f) {
                wo2Var.setText("");
            }
        }
        for (wo2 wo2Var2 : gs6Var.f) {
            wo2Var2.B(1.0f);
        }
        gs6Var.f[0].requestFocus();
        an.F3(10.0f, gs6Var, new zs6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // h6b
    public final void updateColors() {
        this.b.setTextColor(ord.v0(null, ord.A6, false));
        this.c.setTextColor(ord.v0(null, ord.x6, false));
        this.d.setTextColor(ord.v0(null, ord.k6, false));
        this.a.invalidate();
    }
}
