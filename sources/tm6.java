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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tm6 extends vwa {
    public final /* synthetic */ no6 E;
    public final yl6 a;
    public final TextView b;
    public final TextView c;
    public final nza d;
    public final jb9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final qm6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tm6(no6 no6Var, Context context) {
        super(context);
        int i;
        this.E = no6Var;
        this.y = new qm6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        jb9 jb9Var = new jb9(context);
        this.e = jb9Var;
        jb9Var.f(R.raw.tsv_setup_mail, uv7.E1, uv7.E1, null);
        jb9Var.setAutoRepeat(false);
        frameLayout.addView(jb9Var, l3f.e(uv7.E1, uv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, l3f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(ki6.M0(2131751082, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, l3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(ki6.M0(2131745718, null));
                addView(textView2, l3f.t(-2, -2, 1, 12, 8, 12, 0));
                yl6 yl6Var = new yl6((byte) 1, context, this);
                this.a = yl6Var;
                yl6Var.b(6, 1);
                for (zm2 zm2Var : yl6Var.f) {
                    zm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                    zm2Var.addTextChangedListener(new sm6(this, (byte) 0));
                    zm2Var.setOnFocusChangeListener(new cu0(this, (byte) 10));
                }
                addView(this.a, l3f.t(-2, 42, 1, 0, 32, 0, 0));
                nza nzaVar = new nza(null, context, false);
                this.d = nzaVar;
                nzaVar.setGravity(17);
                nzaVar.setTextSize(1, 14.0f);
                nzaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                nzaVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                nzaVar.setMaxLines(2);
                nzaVar.setOnClickListener(new tg5(this, (byte) 24));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(nzaVar, l3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, l3f.l(1.0f, -1, 0));
                en9.e(nzaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, l3f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(ki6.M0(2131751082, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, l3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(ki6.M0(2131745718, null));
        addView(textView22, l3f.t(-2, -2, 1, 12, 8, 12, 0));
        yl6 yl6Var2 = new yl6((byte) 1, context, this);
        this.a = yl6Var2;
        yl6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, l3f.t(-2, 42, 1, 0, 32, 0, 0));
        nza nzaVar2 = new nza(null, context, false);
        this.d = nzaVar2;
        nzaVar2.setGravity(17);
        nzaVar2.setTextSize(1, 14.0f);
        nzaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        nzaVar2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        nzaVar2.setMaxLines(2);
        nzaVar2.setOnClickListener(new tg5(this, (byte) 24));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(nzaVar2, l3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, l3f.l(1.0f, -1, 0));
        en9.e(nzaVar2);
    }

    @Override // vwa
    public final boolean a() {
        return true;
    }

    @Override // vwa
    public final boolean b() {
        return true;
    }

    @Override // vwa
    public final boolean c(boolean z) {
        this.E.z1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // vwa
    public final void d() {
        this.n = false;
    }

    @Override // vwa
    public String getHeaderName() {
        return ki6.M0(2131748444, "LoginPassword");
    }

    @Override // vwa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        yl6 yl6Var = this.a;
        yl6Var.e = true;
        for (zm2 zm2Var : yl6Var.f) {
            zm2Var.C(0.0f);
        }
        String code = yl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        no6 no6Var = this.E;
        no6Var.C1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) no6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new oz3(this, code, (byte) 20), 10);
    }

    @Override // vwa
    public final void j() {
        bm.g3(new qm6(this, (byte) 0), no6.C0);
    }

    @Override // vwa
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

    @Override // vwa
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

    @Override // vwa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        yl6 yl6Var = this.a;
        yl6Var.setText("");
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
            zwb zwbVar = new zwb();
            zwbVar.a |= 256;
            zwbVar.b = indexOf;
            int i = lastIndexOf + 1;
            zwbVar.c = i;
            valueOf.setSpan(new axb(zwbVar, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(ki6.M0(2131745720, null), valueOf));
        this.E.O1(yl6Var);
        yl6Var.requestFocus();
    }

    public final void n(boolean z) {
        yl6 yl6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            yl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (zm2 zm2Var : yl6Var.f) {
                zm2Var.setText("");
            }
        }
        for (zm2 zm2Var2 : yl6Var.f) {
            zm2Var2.B(1.0f);
        }
        yl6Var.f[0].requestFocus();
        bm.D3(10.0f, yl6Var, new qm6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // vwa
    public final void updateColors() {
        this.b.setTextColor(gyb.v0(null, gyb.A6, false));
        this.c.setTextColor(gyb.v0(null, gyb.x6, false));
        this.d.setTextColor(gyb.v0(null, gyb.k6, false));
        this.a.invalidate();
    }
}
