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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class om6 extends pwa {
    public final /* synthetic */ io6 E;
    public final tl6 a;
    public final TextView b;
    public final TextView c;
    public final hza d;
    public final db9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final lm6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public om6(io6 io6Var, Context context) {
        super(context);
        int i;
        this.E = io6Var;
        this.y = new lm6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        db9 db9Var = new db9(context);
        this.e = db9Var;
        db9Var.f(R.raw.tsv_setup_mail, ov7.E1, ov7.E1, null);
        db9Var.setAutoRepeat(false);
        frameLayout.addView(db9Var, x2f.e(ov7.E1, ov7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, x2f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(fi6.M0(2131751082, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, x2f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(fi6.M0(2131745718, null));
                addView(textView2, x2f.t(-2, -2, 1, 12, 8, 12, 0));
                tl6 tl6Var = new tl6((byte) 1, context, this);
                this.a = tl6Var;
                tl6Var.b(6, 1);
                for (zm2 zm2Var : tl6Var.f) {
                    zm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                    zm2Var.addTextChangedListener(new nm6(this, (byte) 0));
                    zm2Var.setOnFocusChangeListener(new cu0(this, (byte) 10));
                }
                addView(this.a, x2f.t(-2, 42, 1, 0, 32, 0, 0));
                hza hzaVar = new hza(null, context, false);
                this.d = hzaVar;
                hzaVar.setGravity(17);
                hzaVar.setTextSize(1, 14.0f);
                hzaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                hzaVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                hzaVar.setMaxLines(2);
                hzaVar.setOnClickListener(new og5(this, (byte) 24));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(hzaVar, x2f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, x2f.l(1.0f, -1, 0));
                ym9.e(hzaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, x2f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(fi6.M0(2131751082, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, x2f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(fi6.M0(2131745718, null));
        addView(textView22, x2f.t(-2, -2, 1, 12, 8, 12, 0));
        tl6 tl6Var2 = new tl6((byte) 1, context, this);
        this.a = tl6Var2;
        tl6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, x2f.t(-2, 42, 1, 0, 32, 0, 0));
        hza hzaVar2 = new hza(null, context, false);
        this.d = hzaVar2;
        hzaVar2.setGravity(17);
        hzaVar2.setTextSize(1, 14.0f);
        hzaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        hzaVar2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        hzaVar2.setMaxLines(2);
        hzaVar2.setOnClickListener(new og5(this, (byte) 24));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(hzaVar2, x2f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, x2f.l(1.0f, -1, 0));
        ym9.e(hzaVar2);
    }

    @Override // pwa
    public final boolean a() {
        return true;
    }

    @Override // pwa
    public final boolean b() {
        return true;
    }

    @Override // pwa
    public final boolean c(boolean z) {
        this.E.z1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // pwa
    public final void d() {
        this.n = false;
    }

    @Override // pwa
    public String getHeaderName() {
        return fi6.M0(2131748444, "LoginPassword");
    }

    @Override // pwa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        tl6 tl6Var = this.a;
        tl6Var.e = true;
        for (zm2 zm2Var : tl6Var.f) {
            zm2Var.C(0.0f);
        }
        String code = tl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        io6 io6Var = this.E;
        io6Var.C1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) io6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new lz3(this, code, (byte) 20), 10);
    }

    @Override // pwa
    public final void j() {
        bm.g3(new lm6(this, (byte) 0), io6.C0);
    }

    @Override // pwa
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

    @Override // pwa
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

    @Override // pwa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        tl6 tl6Var = this.a;
        tl6Var.setText("");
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
            owb owbVar = new owb();
            owbVar.a |= 256;
            owbVar.b = indexOf;
            int i = lastIndexOf + 1;
            owbVar.c = i;
            valueOf.setSpan(new pwb(owbVar, 0), indexOf, i, 0);
        }
        this.d.setText(bm.n0(fi6.M0(2131745720, null), valueOf));
        this.E.O1(tl6Var);
        tl6Var.requestFocus();
    }

    public final void n(boolean z) {
        tl6 tl6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            tl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (zm2 zm2Var : tl6Var.f) {
                zm2Var.setText("");
            }
        }
        for (zm2 zm2Var2 : tl6Var.f) {
            zm2Var2.B(1.0f);
        }
        tl6Var.f[0].requestFocus();
        bm.D3(10.0f, tl6Var, new lm6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // pwa
    public final void updateColors() {
        this.b.setTextColor(vxb.v0(null, vxb.A6, false));
        this.c.setTextColor(vxb.v0(null, vxb.x6, false));
        this.d.setTextColor(vxb.v0(null, vxb.k6, false));
        this.a.invalidate();
    }
}
