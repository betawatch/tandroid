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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tl6 extends nva {
    public final /* synthetic */ nn6 E;
    public final yk6 a;
    public final TextView b;
    public final TextView c;
    public final dya d;
    public final la9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final ql6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tl6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        this.E = nn6Var;
        this.y = new ql6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        la9 la9Var = new la9(context);
        this.e = la9Var;
        la9Var.f(R.raw.tsv_setup_mail, dv7.E1, dv7.E1, null);
        la9Var.setAutoRepeat(false);
        frameLayout.addView(la9Var, k1f.e(dv7.E1, dv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, k1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(kh6.M0(2131751081, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(kh6.M0(2131745742, null));
                addView(textView2, k1f.t(-2, -2, 1, 12, 8, 12, 0));
                yk6 yk6Var = new yk6((byte) 1, context, this);
                this.a = yk6Var;
                yk6Var.b(6, 1);
                for (nm2 nm2Var : yk6Var.f) {
                    nm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                    nm2Var.addTextChangedListener(new sl6(this, (byte) 0));
                    nm2Var.setOnFocusChangeListener(new cu0(this, (byte) 10));
                }
                addView(this.a, k1f.t(-2, 42, 1, 0, 32, 0, 0));
                dya dyaVar = new dya(null, context, false);
                this.d = dyaVar;
                dyaVar.setGravity(17);
                dyaVar.setTextSize(1, 14.0f);
                dyaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                dyaVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                dyaVar.setMaxLines(2);
                dyaVar.setOnClickListener(new tf5(this, (byte) 23));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(dyaVar, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, k1f.l(1.0f, -1, 0));
                kv9.d(dyaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, k1f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(kh6.M0(2131751081, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(kh6.M0(2131745742, null));
        addView(textView22, k1f.t(-2, -2, 1, 12, 8, 12, 0));
        yk6 yk6Var2 = new yk6((byte) 1, context, this);
        this.a = yk6Var2;
        yk6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, k1f.t(-2, 42, 1, 0, 32, 0, 0));
        dya dyaVar2 = new dya(null, context, false);
        this.d = dyaVar2;
        dyaVar2.setGravity(17);
        dyaVar2.setTextSize(1, 14.0f);
        dyaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        dyaVar2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        dyaVar2.setMaxLines(2);
        dyaVar2.setOnClickListener(new tf5(this, (byte) 23));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(dyaVar2, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, k1f.l(1.0f, -1, 0));
        kv9.d(dyaVar2);
    }

    @Override // nva
    public final boolean a() {
        return true;
    }

    @Override // nva
    public final boolean b() {
        return true;
    }

    @Override // nva
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // nva
    public final void d() {
        this.n = false;
    }

    @Override // nva
    public String getHeaderName() {
        return kh6.M0(2131748461, "LoginPassword");
    }

    @Override // nva
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        yk6 yk6Var = this.a;
        yk6Var.e = true;
        for (nm2 nm2Var : yk6Var.f) {
            nm2Var.C(0.0f);
        }
        String code = yk6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        nn6 nn6Var = this.E;
        nn6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) nn6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new zy3(this, code, (byte) 20), 10);
    }

    @Override // nva
    public final void j() {
        bm.g3(new ql6(this, (byte) 0), nn6.C0);
    }

    @Override // nva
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

    @Override // nva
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

    @Override // nva
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        yk6 yk6Var = this.a;
        yk6Var.setText("");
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
            fvb fvbVar = new fvb();
            fvbVar.a |= 256;
            fvbVar.b = indexOf;
            int i = lastIndexOf + 1;
            fvbVar.c = i;
            valueOf.setSpan(new gvb(fvbVar, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(kh6.M0(2131745744, null), valueOf));
        this.E.N1(yk6Var);
        yk6Var.requestFocus();
    }

    public final void n(boolean z) {
        yk6 yk6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            yk6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (nm2 nm2Var : yk6Var.f) {
                nm2Var.setText("");
            }
        }
        for (nm2 nm2Var2 : yk6Var.f) {
            nm2Var2.B(1.0f);
        }
        yk6Var.f[0].requestFocus();
        bm.D3(10.0f, yk6Var, new ql6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // nva
    public final void updateColors() {
        this.b.setTextColor(nwb.x0(null, nwb.G6, false));
        this.c.setTextColor(nwb.x0(null, nwb.D6, false));
        this.d.setTextColor(nwb.x0(null, nwb.q6, false));
        this.a.invalidate();
    }
}
