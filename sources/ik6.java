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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ik6 extends hua {
    public final /* synthetic */ dm6 E;
    public final oj6 a;
    public final TextView b;
    public final TextView c;
    public final ywa d;
    public final x89 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final gk6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ik6(dm6 dm6Var, Context context) {
        super(context);
        int i;
        this.E = dm6Var;
        this.y = new gk6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        x89 x89Var = new x89(context);
        this.e = x89Var;
        x89Var.f(R.raw.tsv_setup_mail, rt7.E1, rt7.E1, null);
        x89Var.setAutoRepeat(false);
        frameLayout.addView(x89Var, j0f.e(rt7.E1, rt7.E1, 1));
        if (!pl.O1()) {
            Point point = pl.q;
            if (point.x <= point.y || pl.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, j0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pl.o());
                textView.setText(ag6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(textView, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                textView2.setText(ag6.M0(2131745750, null));
                addView(textView2, j0f.t(-2, -2, 1, 12, 8, 12, 0));
                oj6 oj6Var = new oj6((byte) 1, context, this);
                this.a = oj6Var;
                oj6Var.b(6, 1);
                for (em2 em2Var : oj6Var.f) {
                    em2Var.setShowSoftInputOnFocusCompat(pl.C1());
                    em2Var.addTextChangedListener(new c7(this, (byte) 28));
                    em2Var.setOnFocusChangeListener(new st0(this, (byte) 10));
                }
                addView(this.a, j0f.t(-2, 42, 1, 0, 32, 0, 0));
                ywa ywaVar = new ywa(null, context, false);
                this.d = ywaVar;
                ywaVar.setGravity(17);
                ywaVar.setTextSize(1, 14.0f);
                ywaVar.setLineSpacing(pl.M(2.0f), 1.0f);
                ywaVar.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                ywaVar.setMaxLines(2);
                ywaVar.setOnClickListener(new ve5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(ywaVar, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, j0f.l(1.0f, -1, 0));
                du9.d(ywaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, j0f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(pl.o());
        textView3.setText(ag6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView3, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(pl.M(2.0f), 1.0f);
        textView22.setText(ag6.M0(2131745750, null));
        addView(textView22, j0f.t(-2, -2, 1, 12, 8, 12, 0));
        oj6 oj6Var2 = new oj6((byte) 1, context, this);
        this.a = oj6Var2;
        oj6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, j0f.t(-2, 42, 1, 0, 32, 0, 0));
        ywa ywaVar2 = new ywa(null, context, false);
        this.d = ywaVar2;
        ywaVar2.setGravity(17);
        ywaVar2.setTextSize(1, 14.0f);
        ywaVar2.setLineSpacing(pl.M(2.0f), 1.0f);
        ywaVar2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        ywaVar2.setMaxLines(2);
        ywaVar2.setOnClickListener(new ve5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(ywaVar2, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, j0f.l(1.0f, -1, 0));
        du9.d(ywaVar2);
    }

    @Override // hua
    public final boolean a() {
        return true;
    }

    @Override // hua
    public final boolean b() {
        return true;
    }

    @Override // hua
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // hua
    public final void e() {
        this.n = false;
    }

    @Override // hua
    public String getHeaderName() {
        return ag6.M0(2131748469, "LoginPassword");
    }

    @Override // hua
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        oj6 oj6Var = this.a;
        oj6Var.e = true;
        for (em2 em2Var : oj6Var.f) {
            em2Var.C(0.0f);
        }
        String code = oj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        dm6 dm6Var = this.E;
        dm6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) dm6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new ry3(this, code, (byte) 20), 10);
    }

    @Override // hua
    public final void j() {
        pl.f3(new gk6(this, (byte) 0), dm6.A0);
    }

    @Override // hua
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

    @Override // hua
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

    @Override // hua
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        oj6 oj6Var = this.a;
        oj6Var.setText("");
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
            cub cubVar = new cub();
            cubVar.a |= 256;
            cubVar.b = indexOf;
            int i = lastIndexOf + 1;
            cubVar.c = i;
            valueOf.setSpan(new dub(cubVar, 0), indexOf, i, 0);
        }
        this.d.setText(pl.n0(ag6.M0(2131745752, null), valueOf));
        this.E.M1(oj6Var);
        oj6Var.requestFocus();
    }

    public final void n(boolean z) {
        oj6 oj6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            oj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (em2 em2Var : oj6Var.f) {
                em2Var.setText("");
            }
        }
        for (em2 em2Var2 : oj6Var.f) {
            em2Var2.B(1.0f);
        }
        oj6Var.f[0].requestFocus();
        pl.C3(10.0f, oj6Var, new gk6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // hua
    public final void updateColors() {
        this.b.setTextColor(lvb.w0(null, lvb.G6, false));
        this.c.setTextColor(lvb.w0(null, lvb.D6, false));
        this.d.setTextColor(lvb.w0(null, lvb.q6, false));
        this.a.invalidate();
    }
}
