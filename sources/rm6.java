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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rm6 extends twa {
    public final /* synthetic */ lo6 E;
    public final wl6 a;
    public final TextView b;
    public final TextView c;
    public final lza d;
    public final hb9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final om6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rm6(lo6 lo6Var, Context context) {
        super(context);
        int i;
        this.E = lo6Var;
        this.y = new om6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        hb9 hb9Var = new hb9(context);
        this.e = hb9Var;
        hb9Var.f(R.raw.tsv_setup_mail, sv7.E1, sv7.E1, null);
        hb9Var.setAutoRepeat(false);
        frameLayout.addView(hb9Var, j3f.e(sv7.E1, sv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, j3f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(ii6.M0(2131751082, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, j3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(ii6.M0(2131745718, null));
                addView(textView2, j3f.t(-2, -2, 1, 12, 8, 12, 0));
                wl6 wl6Var = new wl6((byte) 1, context, this);
                this.a = wl6Var;
                wl6Var.b(6, 1);
                for (zm2 zm2Var : wl6Var.f) {
                    zm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                    zm2Var.addTextChangedListener(new qm6(this, (byte) 0));
                    zm2Var.setOnFocusChangeListener(new cu0(this, (byte) 10));
                }
                addView(this.a, j3f.t(-2, 42, 1, 0, 32, 0, 0));
                lza lzaVar = new lza(null, context, false);
                this.d = lzaVar;
                lzaVar.setGravity(17);
                lzaVar.setTextSize(1, 14.0f);
                lzaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                lzaVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                lzaVar.setMaxLines(2);
                lzaVar.setOnClickListener(new rg5(this, (byte) 24));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(lzaVar, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, j3f.l(1.0f, -1, 0));
                cn9.e(lzaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, j3f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(ii6.M0(2131751082, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, j3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(ii6.M0(2131745718, null));
        addView(textView22, j3f.t(-2, -2, 1, 12, 8, 12, 0));
        wl6 wl6Var2 = new wl6((byte) 1, context, this);
        this.a = wl6Var2;
        wl6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, j3f.t(-2, 42, 1, 0, 32, 0, 0));
        lza lzaVar2 = new lza(null, context, false);
        this.d = lzaVar2;
        lzaVar2.setGravity(17);
        lzaVar2.setTextSize(1, 14.0f);
        lzaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        lzaVar2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        lzaVar2.setMaxLines(2);
        lzaVar2.setOnClickListener(new rg5(this, (byte) 24));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(lzaVar2, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, j3f.l(1.0f, -1, 0));
        cn9.e(lzaVar2);
    }

    @Override // twa
    public final boolean a() {
        return true;
    }

    @Override // twa
    public final boolean b() {
        return true;
    }

    @Override // twa
    public final boolean c(boolean z) {
        this.E.z1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // twa
    public final void d() {
        this.n = false;
    }

    @Override // twa
    public String getHeaderName() {
        return ii6.M0(2131748444, "LoginPassword");
    }

    @Override // twa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        wl6 wl6Var = this.a;
        wl6Var.e = true;
        for (zm2 zm2Var : wl6Var.f) {
            zm2Var.C(0.0f);
        }
        String code = wl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        lo6 lo6Var = this.E;
        lo6Var.C1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) lo6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new oz3(this, code, (byte) 20), 10);
    }

    @Override // twa
    public final void j() {
        bm.g3(new om6(this, (byte) 0), lo6.C0);
    }

    @Override // twa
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

    @Override // twa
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

    @Override // twa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        wl6 wl6Var = this.a;
        wl6Var.setText("");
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
            xwb xwbVar = new xwb();
            xwbVar.a |= 256;
            xwbVar.b = indexOf;
            int i = lastIndexOf + 1;
            xwbVar.c = i;
            valueOf.setSpan(new ywb(xwbVar, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(ii6.M0(2131745720, null), valueOf));
        this.E.O1(wl6Var);
        wl6Var.requestFocus();
    }

    public final void n(boolean z) {
        wl6 wl6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            wl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (zm2 zm2Var : wl6Var.f) {
                zm2Var.setText("");
            }
        }
        for (zm2 zm2Var2 : wl6Var.f) {
            zm2Var2.B(1.0f);
        }
        wl6Var.f[0].requestFocus();
        bm.D3(10.0f, wl6Var, new om6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // twa
    public final void updateColors() {
        this.b.setTextColor(eyb.v0(null, eyb.A6, false));
        this.c.setTextColor(eyb.v0(null, eyb.x6, false));
        this.d.setTextColor(eyb.v0(null, eyb.k6, false));
        this.a.invalidate();
    }
}
