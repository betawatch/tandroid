// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class th6 extends mla {
    public final /* synthetic */ pj6 H;
    public final xg6 a;
    public final TextView b;
    public final TextView c;
    public final coa d;
    public final p39 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final rh6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public th6(pj6 pj6Var, Context context) {
        super(context);
        int i;
        this.H = pj6Var;
        this.y = new rh6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        p39 p39Var = new p39(context);
        this.e = p39Var;
        p39Var.f(R.raw.tsv_setup_mail, jq7.E1, jq7.E1, null);
        p39Var.setAutoRepeat(false);
        frameLayout.addView(p39Var, f2i.e(jq7.E1, jq7.E1, 1));
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, f2i.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pm.o());
                textView.setText(md6.M0(2131751046, null));
                textView.setGravity(17);
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(textView, f2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setText(md6.M0(2131745607, null));
                addView(textView2, f2i.t(-2, -2, 1, 12, 8, 12, 0));
                xg6 xg6Var = new xg6((byte) 1, context, this);
                this.a = xg6Var;
                xg6Var.b(6, 1);
                for (zj2 zj2Var : xg6Var.f) {
                    zj2Var.setShowSoftInputOnFocusCompat(pm.E1());
                    zj2Var.addTextChangedListener(new jx4(this, (byte) 9));
                    zj2Var.setOnFocusChangeListener(new xt0(this, (byte) 10));
                }
                addView(this.a, f2i.t(-2, 42, 1, 0, 32, 0, 0));
                coa coaVar = new coa(null, context, false);
                this.d = coaVar;
                coaVar.setGravity(17);
                coaVar.setTextSize(1, 14.0f);
                coaVar.setLineSpacing(pm.M(2.0f), 1.0f);
                coaVar.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                coaVar.setMaxLines(2);
                coaVar.setOnClickListener(new gz4(this, (byte) 27));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(coaVar, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, f2i.l(1.0f, -1, 0));
                mlf.b(coaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, f2i.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(pm.o());
        textView3.setText(md6.M0(2131751046, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView3, f2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(pm.M(2.0f), 1.0f);
        textView22.setText(md6.M0(2131745607, null));
        addView(textView22, f2i.t(-2, -2, 1, 12, 8, 12, 0));
        xg6 xg6Var2 = new xg6((byte) 1, context, this);
        this.a = xg6Var2;
        xg6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, f2i.t(-2, 42, 1, 0, 32, 0, 0));
        coa coaVar2 = new coa(null, context, false);
        this.d = coaVar2;
        coaVar2.setGravity(17);
        coaVar2.setTextSize(1, 14.0f);
        coaVar2.setLineSpacing(pm.M(2.0f), 1.0f);
        coaVar2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        coaVar2.setMaxLines(2);
        coaVar2.setOnClickListener(new gz4(this, (byte) 27));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(coaVar2, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, f2i.l(1.0f, -1, 0));
        mlf.b(coaVar2);
    }

    @Override // mla
    public final boolean a() {
        return true;
    }

    @Override // mla
    public final boolean b() {
        return true;
    }

    @Override // mla
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // mla
    public final void d() {
        this.n = false;
    }

    @Override // mla
    public String getHeaderName() {
        return md6.M0(2131748332, "LoginPassword");
    }

    @Override // mla
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        xg6 xg6Var = this.a;
        xg6Var.e = true;
        for (zj2 zj2Var : xg6Var.f) {
            zj2Var.C(0.0f);
        }
        String code = xg6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        pj6 pj6Var = this.H;
        pj6Var.R1(0, true);
        p0e p0eVar = new p0e();
        p0eVar.code = code;
        i = ((e) pj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(p0eVar, new fx3(this, code, (byte) 21), 10);
    }

    @Override // mla
    public final void j() {
        pm.i3(new rh6(this, (byte) 0), pj6.G0);
    }

    @Override // mla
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

    @Override // mla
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

    @Override // mla
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        xg6 xg6Var = this.a;
        xg6Var.setText("");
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
            ute uteVar = new ute();
            uteVar.a |= 256;
            uteVar.b = indexOf;
            int i = lastIndexOf + 1;
            uteVar.c = i;
            valueOf.setSpan(new vte(uteVar, 0), indexOf, i, 0);
        }
        this.d.setText(pm.n0(md6.M0(2131745609, null), valueOf));
        this.H.d2(xg6Var);
        xg6Var.requestFocus();
    }

    public final void n(boolean z) {
        xg6 xg6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            xg6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (zj2 zj2Var : xg6Var.f) {
                zj2Var.setText("");
            }
        }
        for (zj2 zj2Var2 : xg6Var.f) {
            zj2Var2.B(1.0f);
        }
        xg6Var.f[0].requestFocus();
        pm.F3(10.0f, xg6Var, new rh6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // mla
    public final void updateColors() {
        this.b.setTextColor(eve.v0(null, eve.A6, false));
        this.c.setTextColor(eve.v0(null, eve.x6, false));
        this.d.setTextColor(eve.v0(null, eve.k6, false));
        this.a.invalidate();
    }
}
