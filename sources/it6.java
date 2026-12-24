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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class it6 extends o6b {
    public final /* synthetic */ ev6 H;
    public final ms6 a;
    public final TextView b;
    public final TextView c;
    public final e9b d;
    public final yj9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final gt6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public it6(ev6 ev6Var, Context context) {
        super(context);
        int i;
        this.H = ev6Var;
        this.y = new gt6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yj9 yj9Var = new yj9(context);
        this.e = yj9Var;
        yj9Var.f(R.raw.tsv_setup_mail, j38.E1, j38.E1, null);
        yj9Var.setAutoRepeat(false);
        frameLayout.addView(yj9Var, mgf.e(j38.E1, j38.E1, 1));
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, mgf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cn.o());
                textView.setText(xo6.M0(2131751046, null));
                textView.setGravity(17);
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setText(xo6.M0(2131745637, null));
                addView(textView2, mgf.t(-2, -2, 1, 12, 8, 12, 0));
                ms6 ms6Var = new ms6((byte) 1, context, this);
                this.a = ms6Var;
                ms6Var.b(6, 1);
                for (ep2 ep2Var : ms6Var.f) {
                    ep2Var.setShowSoftInputOnFocusCompat(cn.E1());
                    ep2Var.addTextChangedListener(new os6(this, (byte) 1));
                    ep2Var.setOnFocusChangeListener(new qv0(this, (byte) 10));
                }
                addView(this.a, mgf.t(-2, 42, 1, 0, 32, 0, 0));
                e9b e9bVar = new e9b(null, context, false);
                this.d = e9bVar;
                e9bVar.setGravity(17);
                e9bVar.setTextSize(1, 14.0f);
                e9bVar.setLineSpacing(cn.M(2.0f), 1.0f);
                e9bVar.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                e9bVar.setMaxLines(2);
                e9bVar.setOnClickListener(new e95(this, (byte) 26));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(e9bVar, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, mgf.l(1.0f, -1, 0));
                xh8.n(e9bVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, mgf.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(cn.o());
        textView3.setText(xo6.M0(2131751046, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView3, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        textView22.setText(xo6.M0(2131745637, null));
        addView(textView22, mgf.t(-2, -2, 1, 12, 8, 12, 0));
        ms6 ms6Var2 = new ms6((byte) 1, context, this);
        this.a = ms6Var2;
        ms6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, mgf.t(-2, 42, 1, 0, 32, 0, 0));
        e9b e9bVar2 = new e9b(null, context, false);
        this.d = e9bVar2;
        e9bVar2.setGravity(17);
        e9bVar2.setTextSize(1, 14.0f);
        e9bVar2.setLineSpacing(cn.M(2.0f), 1.0f);
        e9bVar2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        e9bVar2.setMaxLines(2);
        e9bVar2.setOnClickListener(new e95(this, (byte) 26));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(e9bVar2, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, mgf.l(1.0f, -1, 0));
        xh8.n(e9bVar2);
    }

    @Override // o6b
    public final boolean a() {
        return true;
    }

    @Override // o6b
    public final boolean b() {
        return true;
    }

    @Override // o6b
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // o6b
    public final void d() {
        this.n = false;
    }

    @Override // o6b
    public String getHeaderName() {
        return xo6.M0(2131748362, "LoginPassword");
    }

    @Override // o6b
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ms6 ms6Var = this.a;
        ms6Var.e = true;
        for (ep2 ep2Var : ms6Var.f) {
            ep2Var.C(0.0f);
        }
        String code = ms6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        ev6 ev6Var = this.H;
        ev6Var.R1(0, true);
        TLMethod_auth_checkRecoveryPassword tLMethod_auth_checkRecoveryPassword = new TLMethod_auth_checkRecoveryPassword();
        tLMethod_auth_checkRecoveryPassword.code = code;
        i = ((e) ev6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkRecoveryPassword, new q34(this, code, (byte) 21), 10);
    }

    @Override // o6b
    public final void j() {
        cn.h3(new gt6(this, (byte) 0), ev6.G0);
    }

    @Override // o6b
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

    @Override // o6b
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

    @Override // o6b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        ms6 ms6Var = this.a;
        ms6Var.setText("");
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
            c7c c7cVar = new c7c();
            c7cVar.a |= 256;
            c7cVar.b = indexOf;
            int i = lastIndexOf + 1;
            c7cVar.c = i;
            valueOf.setSpan(new d7c(c7cVar, 0), indexOf, i, 0);
        }
        this.d.setText(cn.n0(xo6.M0(2131745639, null), valueOf));
        this.H.d2(ms6Var);
        ms6Var.requestFocus();
    }

    public final void n(boolean z) {
        ms6 ms6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            ms6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (ep2 ep2Var : ms6Var.f) {
                ep2Var.setText("");
            }
        }
        for (ep2 ep2Var2 : ms6Var.f) {
            ep2Var2.B(1.0f);
        }
        ms6Var.f[0].requestFocus();
        cn.E3(10.0f, ms6Var, new gt6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // o6b
    public final void updateColors() {
        this.b.setTextColor(l8c.v0(null, l8c.A6, false));
        this.c.setTextColor(l8c.v0(null, l8c.x6, false));
        this.d.setTextColor(l8c.v0(null, l8c.k6, false));
        this.a.invalidate();
    }
}
