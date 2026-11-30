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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fi6 extends xqa {
    public final /* synthetic */ ak6 E;
    public final lh6 a;
    public final TextView b;
    public final TextView c;
    public final nta d;
    public final s59 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final di6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fi6(ak6 ak6Var, Context context) {
        super(context);
        int i;
        this.E = ak6Var;
        this.y = new di6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        s59 s59Var = new s59(context);
        this.e = s59Var;
        s59Var.f(R.raw.tsv_setup_mail, lq7.E1, lq7.E1, null);
        s59Var.setAutoRepeat(false);
        frameLayout.addView(s59Var, rwe.e(lq7.E1, lq7.E1, 1));
        if (!hl.N1()) {
            Point point = hl.q;
            if (point.x <= point.y || hl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, rwe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(hl.o());
                textView.setText(xd6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(hl.M(2.0f), 1.0f);
                addView(textView, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(hl.M(2.0f), 1.0f);
                textView2.setText(xd6.M0(2131745798, null));
                addView(textView2, rwe.t(-2, -2, 1, 12, 8, 12, 0));
                lh6 lh6Var = new lh6((byte) 1, context, this);
                this.a = lh6Var;
                lh6Var.b(6, 1);
                for (yk2 yk2Var : lh6Var.f) {
                    yk2Var.setShowSoftInputOnFocusCompat(hl.B1());
                    yk2Var.addTextChangedListener(new b7(this, (byte) 28));
                    yk2Var.setOnFocusChangeListener(new ts0(this, (byte) 10));
                }
                addView(this.a, rwe.t(-2, 42, 1, 0, 32, 0, 0));
                nta ntaVar = new nta(null, context, false);
                this.d = ntaVar;
                ntaVar.setGravity(17);
                ntaVar.setTextSize(1, 14.0f);
                ntaVar.setLineSpacing(hl.M(2.0f), 1.0f);
                ntaVar.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                ntaVar.setMaxLines(2);
                ntaVar.setOnClickListener(new uc5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(ntaVar, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, rwe.l(1.0f, -1, 0));
                er9.c(ntaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, rwe.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(hl.o());
        textView3.setText(xd6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView3, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(hl.M(2.0f), 1.0f);
        textView22.setText(xd6.M0(2131745798, null));
        addView(textView22, rwe.t(-2, -2, 1, 12, 8, 12, 0));
        lh6 lh6Var2 = new lh6((byte) 1, context, this);
        this.a = lh6Var2;
        lh6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, rwe.t(-2, 42, 1, 0, 32, 0, 0));
        nta ntaVar2 = new nta(null, context, false);
        this.d = ntaVar2;
        ntaVar2.setGravity(17);
        ntaVar2.setTextSize(1, 14.0f);
        ntaVar2.setLineSpacing(hl.M(2.0f), 1.0f);
        ntaVar2.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        ntaVar2.setMaxLines(2);
        ntaVar2.setOnClickListener(new uc5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(ntaVar2, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, rwe.l(1.0f, -1, 0));
        er9.c(ntaVar2);
    }

    @Override // xqa
    public final boolean a() {
        return true;
    }

    @Override // xqa
    public final boolean b() {
        return true;
    }

    @Override // xqa
    public final boolean c(boolean z) {
        this.E.x1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // xqa
    public final void d() {
        this.n = false;
    }

    @Override // xqa
    public String getHeaderName() {
        return xd6.M0(2131748472, "LoginPassword");
    }

    @Override // xqa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        lh6 lh6Var = this.a;
        lh6Var.e = true;
        for (yk2 yk2Var : lh6Var.f) {
            yk2Var.B(0.0f);
        }
        String code = lh6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        ak6 ak6Var = this.E;
        ak6Var.A1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) ak6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new yw3(this, code, (byte) 20), 10);
    }

    @Override // xqa
    public final void j() {
        hl.e3(new di6(this, (byte) 0), ak6.A0);
    }

    @Override // xqa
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

    @Override // xqa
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

    @Override // xqa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        lh6 lh6Var = this.a;
        lh6Var.setText("");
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
            pqb pqbVar = new pqb();
            pqbVar.a |= 256;
            pqbVar.b = indexOf;
            int i = lastIndexOf + 1;
            pqbVar.c = i;
            valueOf.setSpan(new qqb(pqbVar, 0), indexOf, i, 0);
        }
        this.d.setText(hl.n0(xd6.M0(2131745800, null), valueOf));
        this.E.L1(lh6Var);
        lh6Var.requestFocus();
    }

    public final void n(boolean z) {
        lh6 lh6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            lh6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (yk2 yk2Var : lh6Var.f) {
                yk2Var.setText("");
            }
        }
        for (yk2 yk2Var2 : lh6Var.f) {
            yk2Var2.A(1.0f);
        }
        lh6Var.f[0].requestFocus();
        hl.B3(10.0f, lh6Var, new di6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // xqa, qrb
    public final void updateColors() {
        this.b.setTextColor(xrb.w0(null, xrb.G6, false));
        this.c.setTextColor(xrb.w0(null, xrb.D6, false));
        this.d.setTextColor(xrb.w0(null, xrb.q6, false));
        this.a.invalidate();
    }
}
