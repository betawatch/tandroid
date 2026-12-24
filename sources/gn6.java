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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gn6 extends uya {
    public final /* synthetic */ cp6 E;
    public final lm6 a;
    public final TextView b;
    public final TextView c;
    public final j1b d;
    public final fd9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final dn6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gn6(cp6 cp6Var, Context context) {
        super(context);
        int i;
        this.E = cp6Var;
        this.y = new dn6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        fd9 fd9Var = new fd9(context);
        this.e = fd9Var;
        fd9Var.f(R.raw.tsv_setup_mail, xw7.E1, xw7.E1, null);
        fd9Var.setAutoRepeat(false);
        frameLayout.addView(fd9Var, o6f.e(xw7.E1, xw7.E1, 1));
        if (!bm.Q1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, o6f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(wi6.M0(2131751079, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, o6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(wi6.M0(2131745668, null));
                addView(textView2, o6f.t(-2, -2, 1, 12, 8, 12, 0));
                lm6 lm6Var = new lm6((byte) 1, context, this);
                this.a = lm6Var;
                lm6Var.b(6, 1);
                for (ym2 ym2Var : lm6Var.f) {
                    ym2Var.setShowSoftInputOnFocusCompat(bm.E1());
                    ym2Var.addTextChangedListener(new fn6(this, (byte) 0));
                    ym2Var.setOnFocusChangeListener(new yt0(this, (byte) 10));
                }
                addView(this.a, o6f.t(-2, 42, 1, 0, 32, 0, 0));
                j1b j1bVar = new j1b(null, context, false);
                this.d = j1bVar;
                j1bVar.setGravity(17);
                j1bVar.setTextSize(1, 14.0f);
                j1bVar.setLineSpacing(bm.M(2.0f), 1.0f);
                j1bVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                j1bVar.setMaxLines(2);
                j1bVar.setOnClickListener(new uf5(this, (byte) 25));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(j1bVar, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, o6f.l(1.0f, -1, 0));
                on9.b(j1bVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, o6f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(wi6.M0(2131751079, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, o6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(wi6.M0(2131745668, null));
        addView(textView22, o6f.t(-2, -2, 1, 12, 8, 12, 0));
        lm6 lm6Var2 = new lm6((byte) 1, context, this);
        this.a = lm6Var2;
        lm6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, o6f.t(-2, 42, 1, 0, 32, 0, 0));
        j1b j1bVar2 = new j1b(null, context, false);
        this.d = j1bVar2;
        j1bVar2.setGravity(17);
        j1bVar2.setTextSize(1, 14.0f);
        j1bVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        j1bVar2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        j1bVar2.setMaxLines(2);
        j1bVar2.setOnClickListener(new uf5(this, (byte) 25));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(j1bVar2, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, o6f.l(1.0f, -1, 0));
        on9.b(j1bVar2);
    }

    @Override // uya
    public final boolean a() {
        return true;
    }

    @Override // uya
    public final boolean b() {
        return true;
    }

    @Override // uya
    public final boolean c(boolean z) {
        this.E.H1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // uya
    public final void e() {
        this.n = false;
    }

    @Override // uya
    public String getHeaderName() {
        return wi6.M0(2131748395, "LoginPassword");
    }

    @Override // uya
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        lm6 lm6Var = this.a;
        lm6Var.e = true;
        for (ym2 ym2Var : lm6Var.f) {
            ym2Var.C(0.0f);
        }
        String code = lm6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        cp6 cp6Var = this.E;
        cp6Var.K1(0, true);
        TLMethod_auth_checkRecoveryPassword tLMethod_auth_checkRecoveryPassword = new TLMethod_auth_checkRecoveryPassword();
        tLMethod_auth_checkRecoveryPassword.code = code;
        i = ((e) cp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_checkRecoveryPassword, new oz3(this, code, (byte) 21), 10);
    }

    @Override // uya
    public final void j() {
        bm.h3(new dn6(this, (byte) 0), cp6.D0);
    }

    @Override // uya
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

    @Override // uya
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

    @Override // uya
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        lm6 lm6Var = this.a;
        lm6Var.setText("");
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
            gzb gzbVar = new gzb();
            gzbVar.a |= 256;
            gzbVar.b = indexOf;
            int i = lastIndexOf + 1;
            gzbVar.c = i;
            valueOf.setSpan(new hzb(gzbVar, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(wi6.M0(2131745670, null), valueOf));
        this.E.W1(lm6Var);
        lm6Var.requestFocus();
    }

    public final void n(boolean z) {
        lm6 lm6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            lm6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (ym2 ym2Var : lm6Var.f) {
                ym2Var.setText("");
            }
        }
        for (ym2 ym2Var2 : lm6Var.f) {
            ym2Var2.B(1.0f);
        }
        lm6Var.f[0].requestFocus();
        bm.E3(10.0f, lm6Var, new dn6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // uya
    public final void updateColors() {
        this.b.setTextColor(p0c.v0(null, p0c.A6, false));
        this.c.setTextColor(p0c.v0(null, p0c.x6, false));
        this.d.setTextColor(p0c.v0(null, p0c.k6, false));
        this.a.invalidate();
    }
}
