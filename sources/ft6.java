// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_auth_checkRecoveryPassword;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ft6 extends p5b {
    public final /* synthetic */ bv6 H;
    public final ks6 a;
    public final TextView b;
    public final TextView c;
    public final f8b d;
    public final yi9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final dt6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ft6(bv6 bv6Var, Context context) {
        super(context);
        int i;
        this.H = bv6Var;
        this.y = new dt6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yi9 yi9Var = new yi9(context);
        this.e = yi9Var;
        yi9Var.f(R.raw.tsv_setup_mail, v28.E1, v28.E1, null);
        yi9Var.setAutoRepeat(false);
        frameLayout.addView(yi9Var, eff.e(v28.E1, v28.E1, 1));
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, eff.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cn.o());
                textView.setText(uo6.M0(2131751046, null));
                textView.setGravity(17);
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView, eff.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setText(uo6.M0(2131745640, null));
                addView(textView2, eff.t(-2, -2, 1, 12, 8, 12, 0));
                ks6 ks6Var = new ks6((byte) 1, context, this);
                this.a = ks6Var;
                ks6Var.b(6, 1);
                for (cp2 cp2Var : ks6Var.f) {
                    cp2Var.setShowSoftInputOnFocusCompat(cn.E1());
                    cp2Var.addTextChangedListener(new ms6(this, (byte) 1));
                    cp2Var.setOnFocusChangeListener(new pv0(this, (byte) 10));
                }
                addView(this.a, eff.t(-2, 42, 1, 0, 32, 0, 0));
                f8b f8bVar = new f8b(null, context, false);
                this.d = f8bVar;
                f8bVar.setGravity(17);
                f8bVar.setTextSize(1, 14.0f);
                f8bVar.setLineSpacing(cn.M(2.0f), 1.0f);
                f8bVar.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                f8bVar.setMaxLines(2);
                f8bVar.setOnClickListener(new w75(this, (byte) 27));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(f8bVar, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, eff.l(1.0f, -1, 0));
                xg8.n(f8bVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, eff.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(cn.o());
        textView3.setText(uo6.M0(2131751046, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView3, eff.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        textView22.setText(uo6.M0(2131745640, null));
        addView(textView22, eff.t(-2, -2, 1, 12, 8, 12, 0));
        ks6 ks6Var2 = new ks6((byte) 1, context, this);
        this.a = ks6Var2;
        ks6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, eff.t(-2, 42, 1, 0, 32, 0, 0));
        f8b f8bVar2 = new f8b(null, context, false);
        this.d = f8bVar2;
        f8bVar2.setGravity(17);
        f8bVar2.setTextSize(1, 14.0f);
        f8bVar2.setLineSpacing(cn.M(2.0f), 1.0f);
        f8bVar2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        f8bVar2.setMaxLines(2);
        f8bVar2.setOnClickListener(new w75(this, (byte) 27));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(f8bVar2, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, eff.l(1.0f, -1, 0));
        xg8.n(f8bVar2);
    }

    @Override // p5b
    public final boolean a() {
        return true;
    }

    @Override // p5b
    public final boolean b() {
        return true;
    }

    @Override // p5b
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // p5b
    public final void d() {
        this.n = false;
    }

    @Override // p5b
    public String getHeaderName() {
        return uo6.M0(2131748365, "LoginPassword");
    }

    @Override // p5b
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ks6 ks6Var = this.a;
        ks6Var.e = true;
        for (cp2 cp2Var : ks6Var.f) {
            cp2Var.C(0.0f);
        }
        String code = ks6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        bv6 bv6Var = this.H;
        bv6Var.R1(0, true);
        TLMethod_auth_checkRecoveryPassword tLMethod_auth_checkRecoveryPassword = new TLMethod_auth_checkRecoveryPassword();
        tLMethod_auth_checkRecoveryPassword.code = code;
        i = ((e) bv6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkRecoveryPassword, new o34(this, code, (byte) 21), 10);
    }

    @Override // p5b
    public final void j() {
        cn.h3(new dt6(this, (byte) 0), bv6.G0);
    }

    @Override // p5b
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

    @Override // p5b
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

    @Override // p5b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        ks6 ks6Var = this.a;
        ks6Var.setText("");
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
            v5c v5cVar = new v5c();
            v5cVar.a |= 256;
            v5cVar.b = indexOf;
            int i = lastIndexOf + 1;
            v5cVar.c = i;
            valueOf.setSpan(new w5c(v5cVar, 0), indexOf, i, 0);
        }
        this.d.setText(cn.n0(uo6.M0(2131745642, null), valueOf));
        this.H.d2(ks6Var);
        ks6Var.requestFocus();
    }

    public final void n(boolean z) {
        ks6 ks6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            ks6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (cp2 cp2Var : ks6Var.f) {
                cp2Var.setText("");
            }
        }
        for (cp2 cp2Var2 : ks6Var.f) {
            cp2Var2.B(1.0f);
        }
        ks6Var.f[0].requestFocus();
        cn.E3(10.0f, ks6Var, new dt6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // p5b
    public final void updateColors() {
        this.b.setTextColor(d7c.v0(null, d7c.A6, false));
        this.c.setTextColor(d7c.v0(null, d7c.x6, false));
        this.d.setTextColor(d7c.v0(null, d7c.k6, false));
        this.a.invalidate();
    }
}
