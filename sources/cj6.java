// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cj6 extends csa {
    public final /* synthetic */ xk6 E;
    public final ii6 a;
    public final TextView b;
    public final TextView c;
    public final sua d;
    public final w69 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final aj6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cj6(xk6 xk6Var, Context context) {
        super(context);
        int i;
        this.E = xk6Var;
        this.y = new aj6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        w69 w69Var = new w69(context);
        this.e = w69Var;
        w69Var.f(R.raw.tsv_setup_mail, or7.E1, or7.E1, null);
        w69Var.setAutoRepeat(false);
        frameLayout.addView(w69Var, vxe.e(or7.E1, or7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, vxe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(gl.o());
                textView.setText(ue6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setText(ue6.M0(2131745796, null));
                addView(textView2, vxe.t(-2, -2, 1, 12, 8, 12, 0));
                ii6 ii6Var = new ii6((byte) 1, context, this);
                this.a = ii6Var;
                ii6Var.b(6, 1);
                for (rl2 rl2Var : ii6Var.f) {
                    rl2Var.setShowSoftInputOnFocusCompat(gl.B1());
                    rl2Var.addTextChangedListener(new b7(this, (byte) 28));
                    rl2Var.setOnFocusChangeListener(new ft0(this, (byte) 10));
                }
                addView(this.a, vxe.t(-2, 42, 1, 0, 32, 0, 0));
                sua suaVar = new sua(null, context, false);
                this.d = suaVar;
                suaVar.setGravity(17);
                suaVar.setTextSize(1, 14.0f);
                suaVar.setLineSpacing(gl.M(2.0f), 1.0f);
                suaVar.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                suaVar.setMaxLines(2);
                suaVar.setOnClickListener(new sd5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(suaVar, vxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, vxe.l(1.0f, -1, 0));
                is9.b(suaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, vxe.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(gl.o());
        textView3.setText(ue6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setText(ue6.M0(2131745796, null));
        addView(textView22, vxe.t(-2, -2, 1, 12, 8, 12, 0));
        ii6 ii6Var2 = new ii6((byte) 1, context, this);
        this.a = ii6Var2;
        ii6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, vxe.t(-2, 42, 1, 0, 32, 0, 0));
        sua suaVar2 = new sua(null, context, false);
        this.d = suaVar2;
        suaVar2.setGravity(17);
        suaVar2.setTextSize(1, 14.0f);
        suaVar2.setLineSpacing(gl.M(2.0f), 1.0f);
        suaVar2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        suaVar2.setMaxLines(2);
        suaVar2.setOnClickListener(new sd5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(suaVar2, vxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, vxe.l(1.0f, -1, 0));
        is9.b(suaVar2);
    }

    @Override // csa
    public final boolean a() {
        return true;
    }

    @Override // csa
    public final boolean b() {
        return true;
    }

    @Override // csa
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // csa
    public final void e() {
        this.n = false;
    }

    @Override // csa
    public String getHeaderName() {
        return ue6.M0(2131748472, "LoginPassword");
    }

    @Override // csa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ii6 ii6Var = this.a;
        ii6Var.e = true;
        for (rl2 rl2Var : ii6Var.f) {
            rl2Var.B(0.0f);
        }
        String code = ii6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        xk6 xk6Var = this.E;
        xk6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) xk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new vx3(this, code, (byte) 20), 10);
    }

    @Override // csa
    public final void j() {
        gl.e3(new aj6(this, (byte) 0), xk6.A0);
    }

    @Override // csa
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

    @Override // csa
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

    @Override // csa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        ii6 ii6Var = this.a;
        ii6Var.setText("");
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
            wrb wrbVar = new wrb();
            wrbVar.a |= 256;
            wrbVar.b = indexOf;
            int i = lastIndexOf + 1;
            wrbVar.c = i;
            valueOf.setSpan(new xrb(wrbVar, 0), indexOf, i, 0);
        }
        this.d.setText(gl.n0(ue6.M0(2131745798, null), valueOf));
        this.E.M1(ii6Var);
        ii6Var.requestFocus();
    }

    public final void n(boolean z) {
        ii6 ii6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            ii6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (rl2 rl2Var : ii6Var.f) {
                rl2Var.setText("");
            }
        }
        for (rl2 rl2Var2 : ii6Var.f) {
            rl2Var2.A(1.0f);
        }
        ii6Var.f[0].requestFocus();
        gl.B3(10.0f, ii6Var, new aj6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // csa
    public final void updateColors() {
        this.b.setTextColor(etb.w0(null, etb.G6, false));
        this.c.setTextColor(etb.w0(null, etb.D6, false));
        this.d.setTextColor(etb.w0(null, etb.q6, false));
        this.a.invalidate();
    }
}
