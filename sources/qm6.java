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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qm6 extends swa {
    public final /* synthetic */ ko6 E;
    public final vl6 a;
    public final TextView b;
    public final TextView c;
    public final kza d;
    public final gb9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final nm6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qm6(ko6 ko6Var, Context context) {
        super(context);
        int i;
        this.E = ko6Var;
        this.y = new nm6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        gb9 gb9Var = new gb9(context);
        this.e = gb9Var;
        gb9Var.f(R.raw.tsv_setup_mail, rv7.E1, rv7.E1, null);
        gb9Var.setAutoRepeat(false);
        frameLayout.addView(gb9Var, h3f.e(rv7.E1, rv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, h3f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(hi6.M0(2131751082, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, h3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(hi6.M0(2131745718, null));
                addView(textView2, h3f.t(-2, -2, 1, 12, 8, 12, 0));
                vl6 vl6Var = new vl6((byte) 1, context, this);
                this.a = vl6Var;
                vl6Var.b(6, 1);
                for (zm2 zm2Var : vl6Var.f) {
                    zm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                    zm2Var.addTextChangedListener(new pm6(this, (byte) 0));
                    zm2Var.setOnFocusChangeListener(new cu0(this, (byte) 10));
                }
                addView(this.a, h3f.t(-2, 42, 1, 0, 32, 0, 0));
                kza kzaVar = new kza(null, context, false);
                this.d = kzaVar;
                kzaVar.setGravity(17);
                kzaVar.setTextSize(1, 14.0f);
                kzaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                kzaVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                kzaVar.setMaxLines(2);
                kzaVar.setOnClickListener(new qg5(this, (byte) 24));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(kzaVar, h3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, h3f.l(1.0f, -1, 0));
                bn9.e(kzaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, h3f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(hi6.M0(2131751082, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, h3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(hi6.M0(2131745718, null));
        addView(textView22, h3f.t(-2, -2, 1, 12, 8, 12, 0));
        vl6 vl6Var2 = new vl6((byte) 1, context, this);
        this.a = vl6Var2;
        vl6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, h3f.t(-2, 42, 1, 0, 32, 0, 0));
        kza kzaVar2 = new kza(null, context, false);
        this.d = kzaVar2;
        kzaVar2.setGravity(17);
        kzaVar2.setTextSize(1, 14.0f);
        kzaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        kzaVar2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        kzaVar2.setMaxLines(2);
        kzaVar2.setOnClickListener(new qg5(this, (byte) 24));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(kzaVar2, h3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, h3f.l(1.0f, -1, 0));
        bn9.e(kzaVar2);
    }

    @Override // swa
    public final boolean a() {
        return true;
    }

    @Override // swa
    public final boolean b() {
        return true;
    }

    @Override // swa
    public final boolean c(boolean z) {
        this.E.z1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // swa
    public final void d() {
        this.n = false;
    }

    @Override // swa
    public String getHeaderName() {
        return hi6.M0(2131748444, "LoginPassword");
    }

    @Override // swa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        vl6 vl6Var = this.a;
        vl6Var.e = true;
        for (zm2 zm2Var : vl6Var.f) {
            zm2Var.C(0.0f);
        }
        String code = vl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        ko6 ko6Var = this.E;
        ko6Var.C1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) ko6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new nz3(this, code, (byte) 20), 10);
    }

    @Override // swa
    public final void j() {
        bm.g3(new nm6(this, (byte) 0), ko6.C0);
    }

    @Override // swa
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

    @Override // swa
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

    @Override // swa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        vl6 vl6Var = this.a;
        vl6Var.setText("");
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
            vwb vwbVar = new vwb();
            vwbVar.a |= 256;
            vwbVar.b = indexOf;
            int i = lastIndexOf + 1;
            vwbVar.c = i;
            valueOf.setSpan(new wwb(vwbVar, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(hi6.M0(2131745720, null), valueOf));
        this.E.O1(vl6Var);
        vl6Var.requestFocus();
    }

    public final void n(boolean z) {
        vl6 vl6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            vl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (zm2 zm2Var : vl6Var.f) {
                zm2Var.setText("");
            }
        }
        for (zm2 zm2Var2 : vl6Var.f) {
            zm2Var2.B(1.0f);
        }
        vl6Var.f[0].requestFocus();
        bm.D3(10.0f, vl6Var, new nm6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // swa
    public final void updateColors() {
        this.b.setTextColor(cyb.v0(null, cyb.A6, false));
        this.c.setTextColor(cyb.v0(null, cyb.x6, false));
        this.d.setTextColor(cyb.v0(null, cyb.k6, false));
        this.a.invalidate();
    }
}
