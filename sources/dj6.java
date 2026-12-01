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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dj6 extends bsa {
    public final /* synthetic */ yk6 E;
    public final ji6 a;
    public final TextView b;
    public final TextView c;
    public final rua d;
    public final u69 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final bj6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dj6(yk6 yk6Var, Context context) {
        super(context);
        int i;
        this.E = yk6Var;
        this.y = new bj6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        u69 u69Var = new u69(context);
        this.e = u69Var;
        u69Var.f(R.raw.tsv_setup_mail, nr7.E1, nr7.E1, null);
        u69Var.setAutoRepeat(false);
        frameLayout.addView(u69Var, uxe.e(nr7.E1, nr7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, uxe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(gl.o());
                textView.setText(ve6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, uxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setText(ve6.M0(2131745798, null));
                addView(textView2, uxe.t(-2, -2, 1, 12, 8, 12, 0));
                ji6 ji6Var = new ji6((byte) 1, context, this);
                this.a = ji6Var;
                ji6Var.b(6, 1);
                for (rl2 rl2Var : ji6Var.f) {
                    rl2Var.setShowSoftInputOnFocusCompat(gl.B1());
                    rl2Var.addTextChangedListener(new b7(this, (byte) 28));
                    rl2Var.setOnFocusChangeListener(new ft0(this, (byte) 10));
                }
                addView(this.a, uxe.t(-2, 42, 1, 0, 32, 0, 0));
                rua ruaVar = new rua(null, context, false);
                this.d = ruaVar;
                ruaVar.setGravity(17);
                ruaVar.setTextSize(1, 14.0f);
                ruaVar.setLineSpacing(gl.M(2.0f), 1.0f);
                ruaVar.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                ruaVar.setMaxLines(2);
                ruaVar.setOnClickListener(new td5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(ruaVar, uxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, uxe.l(1.0f, -1, 0));
                gs9.b(ruaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, uxe.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(gl.o());
        textView3.setText(ve6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, uxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setText(ve6.M0(2131745798, null));
        addView(textView22, uxe.t(-2, -2, 1, 12, 8, 12, 0));
        ji6 ji6Var2 = new ji6((byte) 1, context, this);
        this.a = ji6Var2;
        ji6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, uxe.t(-2, 42, 1, 0, 32, 0, 0));
        rua ruaVar2 = new rua(null, context, false);
        this.d = ruaVar2;
        ruaVar2.setGravity(17);
        ruaVar2.setTextSize(1, 14.0f);
        ruaVar2.setLineSpacing(gl.M(2.0f), 1.0f);
        ruaVar2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        ruaVar2.setMaxLines(2);
        ruaVar2.setOnClickListener(new td5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(ruaVar2, uxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, uxe.l(1.0f, -1, 0));
        gs9.b(ruaVar2);
    }

    @Override // bsa
    public final boolean a() {
        return true;
    }

    @Override // bsa
    public final boolean b() {
        return true;
    }

    @Override // bsa
    public final boolean c(boolean z) {
        this.E.x1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // bsa
    public final void e() {
        this.n = false;
    }

    @Override // bsa
    public String getHeaderName() {
        return ve6.M0(2131748472, "LoginPassword");
    }

    @Override // bsa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ji6 ji6Var = this.a;
        ji6Var.e = true;
        for (rl2 rl2Var : ji6Var.f) {
            rl2Var.B(0.0f);
        }
        String code = ji6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        yk6 yk6Var = this.E;
        yk6Var.A1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) yk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new wx3(this, code, (byte) 20), 10);
    }

    @Override // bsa
    public final void j() {
        gl.e3(new bj6(this, (byte) 0), yk6.A0);
    }

    @Override // bsa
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

    @Override // bsa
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

    @Override // bsa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        ji6 ji6Var = this.a;
        ji6Var.setText("");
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
            urb urbVar = new urb();
            urbVar.a |= 256;
            urbVar.b = indexOf;
            int i = lastIndexOf + 1;
            urbVar.c = i;
            valueOf.setSpan(new vrb(urbVar, 0), indexOf, i, 0);
        }
        this.d.setText(gl.n0(ve6.M0(2131745800, null), valueOf));
        this.E.L1(ji6Var);
        ji6Var.requestFocus();
    }

    public final void n(boolean z) {
        ji6 ji6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            ji6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (rl2 rl2Var : ji6Var.f) {
                rl2Var.setText("");
            }
        }
        for (rl2 rl2Var2 : ji6Var.f) {
            rl2Var2.A(1.0f);
        }
        ji6Var.f[0].requestFocus();
        gl.B3(10.0f, ji6Var, new bj6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // bsa
    public final void updateColors() {
        this.b.setTextColor(ctb.w0(null, ctb.G6, false));
        this.c.setTextColor(ctb.w0(null, ctb.D6, false));
        this.d.setTextColor(ctb.w0(null, ctb.q6, false));
        this.a.invalidate();
    }
}
