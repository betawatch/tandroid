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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nk6 extends qua {
    public final /* synthetic */ im6 E;
    public final tj6 a;
    public final TextView b;
    public final TextView c;
    public final hxa d;
    public final g99 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final lk6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nk6(im6 im6Var, Context context) {
        super(context);
        int i;
        this.E = im6Var;
        this.y = new lk6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        g99 g99Var = new g99(context);
        this.e = g99Var;
        g99Var.f(R.raw.tsv_setup_mail, yt7.E1, yt7.E1, null);
        g99Var.setAutoRepeat(false);
        frameLayout.addView(g99Var, n0f.e(yt7.E1, yt7.E1, 1));
        if (!ul.O1()) {
            Point point = ul.q;
            if (point.x <= point.y || ul.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, n0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(ul.o());
                textView.setText(fg6.M0(2131751081, null));
                textView.setGravity(17);
                textView.setLineSpacing(ul.M(2.0f), 1.0f);
                addView(textView, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(ul.M(2.0f), 1.0f);
                textView2.setText(fg6.M0(2131745751, null));
                addView(textView2, n0f.t(-2, -2, 1, 12, 8, 12, 0));
                tj6 tj6Var = new tj6((byte) 1, context, this);
                this.a = tj6Var;
                tj6Var.b(6, 1);
                for (jm2 jm2Var : tj6Var.f) {
                    jm2Var.setShowSoftInputOnFocusCompat(ul.C1());
                    jm2Var.addTextChangedListener(new d7(this, (byte) 28));
                    jm2Var.setOnFocusChangeListener(new xt0(this, (byte) 10));
                }
                addView(this.a, n0f.t(-2, 42, 1, 0, 32, 0, 0));
                hxa hxaVar = new hxa(null, context, false);
                this.d = hxaVar;
                hxaVar.setGravity(17);
                hxaVar.setTextSize(1, 14.0f);
                hxaVar.setLineSpacing(ul.M(2.0f), 1.0f);
                hxaVar.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                hxaVar.setMaxLines(2);
                hxaVar.setOnClickListener(new bf5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(hxaVar, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, n0f.l(1.0f, -1, 0));
                ou9.e(hxaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, n0f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(ul.o());
        textView3.setText(fg6.M0(2131751081, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView3, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(ul.M(2.0f), 1.0f);
        textView22.setText(fg6.M0(2131745751, null));
        addView(textView22, n0f.t(-2, -2, 1, 12, 8, 12, 0));
        tj6 tj6Var2 = new tj6((byte) 1, context, this);
        this.a = tj6Var2;
        tj6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, n0f.t(-2, 42, 1, 0, 32, 0, 0));
        hxa hxaVar2 = new hxa(null, context, false);
        this.d = hxaVar2;
        hxaVar2.setGravity(17);
        hxaVar2.setTextSize(1, 14.0f);
        hxaVar2.setLineSpacing(ul.M(2.0f), 1.0f);
        hxaVar2.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        hxaVar2.setMaxLines(2);
        hxaVar2.setOnClickListener(new bf5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(hxaVar2, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, n0f.l(1.0f, -1, 0));
        ou9.e(hxaVar2);
    }

    @Override // qua
    public final boolean a() {
        return true;
    }

    @Override // qua
    public final boolean b() {
        return true;
    }

    @Override // qua
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // qua
    public final void d() {
        this.n = false;
    }

    @Override // qua
    public String getHeaderName() {
        return fg6.M0(2131748470, "LoginPassword");
    }

    @Override // qua
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        tj6 tj6Var = this.a;
        tj6Var.e = true;
        for (jm2 jm2Var : tj6Var.f) {
            jm2Var.C(0.0f);
        }
        String code = tj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        im6 im6Var = this.E;
        im6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) im6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new vy3(this, code, (byte) 20), 10);
    }

    @Override // qua
    public final void j() {
        ul.f3(new lk6(this, (byte) 0), im6.A0);
    }

    @Override // qua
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

    @Override // qua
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

    @Override // qua
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        tj6 tj6Var = this.a;
        tj6Var.setText("");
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
            jub jubVar = new jub();
            jubVar.a |= 256;
            jubVar.b = indexOf;
            int i = lastIndexOf + 1;
            jubVar.c = i;
            valueOf.setSpan(new kub(jubVar, 0), indexOf, i, 0);
        }
        this.d.setText(ul.n0(fg6.M0(2131745753, null), valueOf));
        this.E.M1(tj6Var);
        tj6Var.requestFocus();
    }

    public final void n(boolean z) {
        tj6 tj6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            tj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (jm2 jm2Var : tj6Var.f) {
                jm2Var.setText("");
            }
        }
        for (jm2 jm2Var2 : tj6Var.f) {
            jm2Var2.B(1.0f);
        }
        tj6Var.f[0].requestFocus();
        ul.C3(10.0f, tj6Var, new lk6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // qua
    public final void updateColors() {
        this.b.setTextColor(svb.x0(null, svb.G6, false));
        this.c.setTextColor(svb.x0(null, svb.D6, false));
        this.d.setTextColor(svb.x0(null, svb.q6, false));
        this.a.invalidate();
    }
}
