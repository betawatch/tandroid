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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ah6 extends ppa {
    public final /* synthetic */ vi6 E;
    public final gg6 a;
    public final TextView b;
    public final TextView c;
    public final fsa d;
    public final m49 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final yg6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ah6(vi6 vi6Var, Context context) {
        super(context);
        int i;
        this.E = vi6Var;
        this.y = new yg6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        m49 m49Var = new m49(context);
        this.e = m49Var;
        m49Var.f(R.raw.tsv_setup_mail, ep7.E1, ep7.E1, null);
        m49Var.setAutoRepeat(false);
        frameLayout.addView(m49Var, que.e(ep7.E1, ep7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, que.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(gl.o());
                textView.setText(sc6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setText(sc6.M0(2131745798, null));
                addView(textView2, que.t(-2, -2, 1, 12, 8, 12, 0));
                gg6 gg6Var = new gg6((byte) 1, context, this);
                this.a = gg6Var;
                gg6Var.b(6, 1);
                for (xk2 xk2Var : gg6Var.f) {
                    xk2Var.setShowSoftInputOnFocusCompat(gl.B1());
                    xk2Var.addTextChangedListener(new b7(this, (byte) 28));
                    xk2Var.setOnFocusChangeListener(new ts0(this, (byte) 10));
                }
                addView(this.a, que.t(-2, 42, 1, 0, 32, 0, 0));
                fsa fsaVar = new fsa(null, context, false);
                this.d = fsaVar;
                fsaVar.setGravity(17);
                fsaVar.setTextSize(1, 14.0f);
                fsaVar.setLineSpacing(gl.M(2.0f), 1.0f);
                fsaVar.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                fsaVar.setMaxLines(2);
                fsaVar.setOnClickListener(new qb5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(fsaVar, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, que.l(1.0f, -1, 0));
                uq9.c(fsaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, que.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(gl.o());
        textView3.setText(sc6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setText(sc6.M0(2131745798, null));
        addView(textView22, que.t(-2, -2, 1, 12, 8, 12, 0));
        gg6 gg6Var2 = new gg6((byte) 1, context, this);
        this.a = gg6Var2;
        gg6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, que.t(-2, 42, 1, 0, 32, 0, 0));
        fsa fsaVar2 = new fsa(null, context, false);
        this.d = fsaVar2;
        fsaVar2.setGravity(17);
        fsaVar2.setTextSize(1, 14.0f);
        fsaVar2.setLineSpacing(gl.M(2.0f), 1.0f);
        fsaVar2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        fsaVar2.setMaxLines(2);
        fsaVar2.setOnClickListener(new qb5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(fsaVar2, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, que.l(1.0f, -1, 0));
        uq9.c(fsaVar2);
    }

    @Override // ppa
    public final boolean a() {
        return true;
    }

    @Override // ppa
    public final boolean b() {
        return true;
    }

    @Override // ppa
    public final boolean c(boolean z) {
        this.E.x1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // ppa
    public final void d() {
        this.n = false;
    }

    @Override // ppa
    public String getHeaderName() {
        return sc6.M0(2131748472, "LoginPassword");
    }

    @Override // ppa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        gg6 gg6Var = this.a;
        gg6Var.e = true;
        for (xk2 xk2Var : gg6Var.f) {
            xk2Var.B(0.0f);
        }
        String code = gg6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        vi6 vi6Var = this.E;
        vi6Var.A1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) vi6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new vw3(this, code, (byte) 20), 10);
    }

    @Override // ppa
    public final void j() {
        gl.e3(new yg6(this, (byte) 0), vi6.A0);
    }

    @Override // ppa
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

    @Override // ppa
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

    @Override // ppa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        gg6 gg6Var = this.a;
        gg6Var.setText("");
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
            hpb hpbVar = new hpb();
            hpbVar.a |= 256;
            hpbVar.b = indexOf;
            int i = lastIndexOf + 1;
            hpbVar.c = i;
            valueOf.setSpan(new ipb(hpbVar, 0), indexOf, i, 0);
        }
        this.d.setText(gl.n0(sc6.M0(2131745800, null), valueOf));
        this.E.L1(gg6Var);
        gg6Var.requestFocus();
    }

    public final void n(boolean z) {
        gg6 gg6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            gg6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (xk2 xk2Var : gg6Var.f) {
                xk2Var.setText("");
            }
        }
        for (xk2 xk2Var2 : gg6Var.f) {
            xk2Var2.A(1.0f);
        }
        gg6Var.f[0].requestFocus();
        gl.B3(10.0f, gg6Var, new yg6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // ppa
    public final void updateColors() {
        this.b.setTextColor(pqb.w0(null, pqb.G6, false));
        this.c.setTextColor(pqb.w0(null, pqb.D6, false));
        this.d.setTextColor(pqb.w0(null, pqb.q6, false));
        this.a.invalidate();
    }
}
