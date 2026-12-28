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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tm6 extends fva {
    public final /* synthetic */ po6 H;
    public final zl6 a;
    public final TextView b;
    public final TextView c;
    public final vxa d;
    public final sa9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final rm6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tm6(po6 po6Var, Context context) {
        super(context);
        int i;
        int length;
        int i2;
        this.H = po6Var;
        this.y = new rm6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        sa9 sa9Var = new sa9(context);
        this.e = sa9Var;
        sa9Var.f(R.raw.tsv_setup_mail, yv7.E1, yv7.E1, null);
        sa9Var.setAutoRepeat(false);
        frameLayout.addView(sa9Var, nqh.e(yv7.E1, yv7.E1, 1));
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, nqh.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(nm.o());
                textView.setText(ki6.M0(2131751046, null));
                textView.setGravity(17);
                float f = 2.0f;
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView, nqh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setText(ki6.M0(2131745640, null));
                addView(textView2, nqh.t(-2, -2, 1, 12, 8, 12, 0));
                zl6 zl6Var = new zl6((byte) 1, context, this);
                this.a = zl6Var;
                byte b = 6;
                zl6Var.b(6, 1);
                hm2[] hm2VarArr = zl6Var.f;
                length = hm2VarArr.length;
                i2 = 0;
                while (i2 < length) {
                    hm2 hm2Var = hm2VarArr[i2];
                    hm2Var.setShowSoftInputOnFocusCompat(nm.E1());
                    hm2Var.addTextChangedListener(new h25(this, b));
                    hm2Var.setOnFocusChangeListener(new lu0(this, (byte) 10));
                    i2++;
                    f = f;
                }
                addView(this.a, nqh.t(-2, 42, 1, 0, 32, 0, 0));
                vxa vxaVar = new vxa(null, context, false);
                this.d = vxaVar;
                vxaVar.setGravity(17);
                vxaVar.setTextSize(1, 14.0f);
                vxaVar.setLineSpacing(nm.M(f), 1.0f);
                vxaVar.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                vxaVar.setMaxLines(2);
                vxaVar.setOnClickListener(new s35(this, (byte) 27));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(vxaVar, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, nqh.l(1.0f, -1, 0));
                wa7.b(vxaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, nqh.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(nm.o());
        textView3.setText(ki6.M0(2131751046, null));
        textView3.setGravity(17);
        float f2 = 2.0f;
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView3, nqh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        textView22.setText(ki6.M0(2131745640, null));
        addView(textView22, nqh.t(-2, -2, 1, 12, 8, 12, 0));
        zl6 zl6Var2 = new zl6((byte) 1, context, this);
        this.a = zl6Var2;
        byte b2 = 6;
        zl6Var2.b(6, 1);
        hm2[] hm2VarArr2 = zl6Var2.f;
        length = hm2VarArr2.length;
        i2 = 0;
        while (i2 < length) {
        }
        addView(this.a, nqh.t(-2, 42, 1, 0, 32, 0, 0));
        vxa vxaVar2 = new vxa(null, context, false);
        this.d = vxaVar2;
        vxaVar2.setGravity(17);
        vxaVar2.setTextSize(1, 14.0f);
        vxaVar2.setLineSpacing(nm.M(f2), 1.0f);
        vxaVar2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        vxaVar2.setMaxLines(2);
        vxaVar2.setOnClickListener(new s35(this, (byte) 27));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(vxaVar2, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, nqh.l(1.0f, -1, 0));
        wa7.b(vxaVar2);
    }

    @Override // fva
    public final boolean a() {
        return true;
    }

    @Override // fva
    public final boolean b() {
        return true;
    }

    @Override // fva
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // fva
    public final void e() {
        this.n = false;
    }

    @Override // fva
    public String getHeaderName() {
        return ki6.M0(2131748365, "LoginPassword");
    }

    @Override // fva
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        zl6 zl6Var = this.a;
        zl6Var.e = true;
        for (hm2 hm2Var : zl6Var.f) {
            hm2Var.C(0.0f);
        }
        String code = zl6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        po6 po6Var = this.H;
        po6Var.R1(0, true);
        nod nodVar = new nod();
        nodVar.code = code;
        i = ((e) po6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(nodVar, new i04(this, code, (byte) 21), 10);
    }

    @Override // fva
    public final void j() {
        nm.i3(new rm6(this, (byte) 0), po6.G0);
    }

    @Override // fva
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

    @Override // fva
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

    @Override // fva
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        zl6 zl6Var = this.a;
        zl6Var.setText("");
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
            she sheVar = new she();
            sheVar.a |= 256;
            sheVar.b = indexOf;
            int i = lastIndexOf + 1;
            sheVar.c = i;
            valueOf.setSpan(new the(sheVar, 0), indexOf, i, 0);
        }
        this.d.setText(nm.n0(ki6.M0(2131745642, null), valueOf));
        this.H.d2(zl6Var);
        zl6Var.requestFocus();
    }

    public final void n(boolean z) {
        zl6 zl6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            zl6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (hm2 hm2Var : zl6Var.f) {
                hm2Var.setText("");
            }
        }
        for (hm2 hm2Var2 : zl6Var.f) {
            hm2Var2.B(1.0f);
        }
        zl6Var.f[0].requestFocus();
        nm.F3(10.0f, zl6Var, new rm6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // fva
    public final void updateColors() {
        this.b.setTextColor(aje.v0(null, aje.A6, false));
        this.c.setTextColor(aje.v0(null, aje.x6, false));
        this.d.setTextColor(aje.v0(null, aje.k6, false));
        this.a.invalidate();
    }
}
