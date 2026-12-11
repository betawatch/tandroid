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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sl6 extends hva {
    public final /* synthetic */ nn6 E;
    public final xk6 a;
    public final TextView b;
    public final TextView c;
    public final xxa d;
    public final ca9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final pl6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sl6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        this.E = nn6Var;
        this.y = new pl6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ca9 ca9Var = new ca9(context);
        this.e = ca9Var;
        ca9Var.f(R.raw.tsv_setup_mail, ru7.E1, ru7.E1, null);
        ca9Var.setAutoRepeat(false);
        frameLayout.addView(ca9Var, b1f.e(ru7.E1, ru7.E1, 1));
        if (!am.P1()) {
            Point point = am.q;
            if (point.x <= point.y || am.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, b1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(am.o());
                textView.setText(jh6.M0(2131751082, null));
                textView.setGravity(17);
                textView.setLineSpacing(am.M(2.0f), 1.0f);
                addView(textView, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(am.M(2.0f), 1.0f);
                textView2.setText(jh6.M0(2131745734, null));
                addView(textView2, b1f.t(-2, -2, 1, 12, 8, 12, 0));
                xk6 xk6Var = new xk6((byte) 1, context, this);
                this.a = xk6Var;
                xk6Var.b(6, 1);
                for (nm2 nm2Var : xk6Var.f) {
                    nm2Var.setShowSoftInputOnFocusCompat(am.D1());
                    nm2Var.addTextChangedListener(new rl6(this, (byte) 0));
                    nm2Var.setOnFocusChangeListener(new cu0(this, (byte) 10));
                }
                addView(this.a, b1f.t(-2, 42, 1, 0, 32, 0, 0));
                xxa xxaVar = new xxa(null, context, false);
                this.d = xxaVar;
                xxaVar.setGravity(17);
                xxaVar.setTextSize(1, 14.0f);
                xxaVar.setLineSpacing(am.M(2.0f), 1.0f);
                xxaVar.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                xxaVar.setMaxLines(2);
                xxaVar.setOnClickListener(new tf5(this, (byte) 24));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(xxaVar, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, b1f.l(1.0f, -1, 0));
                op9.d(xxaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, b1f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(am.o());
        textView3.setText(jh6.M0(2131751082, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView3, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(am.M(2.0f), 1.0f);
        textView22.setText(jh6.M0(2131745734, null));
        addView(textView22, b1f.t(-2, -2, 1, 12, 8, 12, 0));
        xk6 xk6Var2 = new xk6((byte) 1, context, this);
        this.a = xk6Var2;
        xk6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, b1f.t(-2, 42, 1, 0, 32, 0, 0));
        xxa xxaVar2 = new xxa(null, context, false);
        this.d = xxaVar2;
        xxaVar2.setGravity(17);
        xxaVar2.setTextSize(1, 14.0f);
        xxaVar2.setLineSpacing(am.M(2.0f), 1.0f);
        xxaVar2.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        xxaVar2.setMaxLines(2);
        xxaVar2.setOnClickListener(new tf5(this, (byte) 24));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(xxaVar2, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, b1f.l(1.0f, -1, 0));
        op9.d(xxaVar2);
    }

    @Override // hva
    public final boolean a() {
        return true;
    }

    @Override // hva
    public final boolean b() {
        return true;
    }

    @Override // hva
    public final boolean c(boolean z) {
        this.E.z1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // hva
    public final void d() {
        this.n = false;
    }

    @Override // hva
    public String getHeaderName() {
        return jh6.M0(2131748453, "LoginPassword");
    }

    @Override // hva
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        xk6 xk6Var = this.a;
        xk6Var.e = true;
        for (nm2 nm2Var : xk6Var.f) {
            nm2Var.C(0.0f);
        }
        String code = xk6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        nn6 nn6Var = this.E;
        nn6Var.C1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) nn6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new xy3(this, code, (byte) 20), 10);
    }

    @Override // hva
    public final void j() {
        am.g3(new pl6(this, (byte) 0), nn6.C0);
    }

    @Override // hva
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

    @Override // hva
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

    @Override // hva
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        xk6 xk6Var = this.a;
        xk6Var.setText("");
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
            bvb bvbVar = new bvb();
            bvbVar.a |= 256;
            bvbVar.b = indexOf;
            int i = lastIndexOf + 1;
            bvbVar.c = i;
            valueOf.setSpan(new cvb(bvbVar, 0), indexOf, i, 0);
        }
        this.d.setText(am.n0(jh6.M0(2131745736, null), valueOf));
        this.E.O1(xk6Var);
        xk6Var.requestFocus();
    }

    public final void n(boolean z) {
        xk6 xk6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            xk6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (nm2 nm2Var : xk6Var.f) {
                nm2Var.setText("");
            }
        }
        for (nm2 nm2Var2 : xk6Var.f) {
            nm2Var2.B(1.0f);
        }
        xk6Var.f[0].requestFocus();
        am.D3(10.0f, xk6Var, new pl6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // hva
    public final void updateColors() {
        this.b.setTextColor(jwb.x0(null, jwb.G6, false));
        this.c.setTextColor(jwb.x0(null, jwb.D6, false));
        this.d.setTextColor(jwb.x0(null, jwb.q6, false));
        this.a.invalidate();
    }
}
