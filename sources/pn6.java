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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pn6 extends axa {
    public final /* synthetic */ kp6 H;
    public final tm6 a;
    public final TextView b;
    public final TextView c;
    public final qza d;
    public final lc9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final nn6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pn6(kp6 kp6Var, Context context) {
        super(context);
        int i;
        int length;
        int i2;
        this.H = kp6Var;
        this.y = new nn6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        lc9 lc9Var = new lc9(context);
        this.e = lc9Var;
        lc9Var.f(R.raw.tsv_setup_mail, ex7.E1, ex7.E1, null);
        lc9Var.setAutoRepeat(false);
        frameLayout.addView(lc9Var, euh.e(ex7.E1, ex7.E1, 1));
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, euh.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(nm.o());
                textView.setText(fj6.M0(2131751046, null));
                textView.setGravity(17);
                float f = 2.0f;
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setText(fj6.M0(2131745607, null));
                addView(textView2, euh.t(-2, -2, 1, 12, 8, 12, 0));
                tm6 tm6Var = new tm6((byte) 1, context, this);
                this.a = tm6Var;
                byte b = 6;
                tm6Var.b(6, 1);
                im2[] im2VarArr = tm6Var.f;
                length = im2VarArr.length;
                i2 = 0;
                while (i2 < length) {
                    im2 im2Var = im2VarArr[i2];
                    im2Var.setShowSoftInputOnFocusCompat(nm.E1());
                    im2Var.addTextChangedListener(new i25(this, b));
                    im2Var.setOnFocusChangeListener(new lu0(this, (byte) 10));
                    i2++;
                    f = f;
                }
                addView(this.a, euh.t(-2, 42, 1, 0, 32, 0, 0));
                qza qzaVar = new qza(null, context, false);
                this.d = qzaVar;
                qzaVar.setGravity(17);
                qzaVar.setTextSize(1, 14.0f);
                qzaVar.setLineSpacing(nm.M(f), 1.0f);
                qzaVar.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                qzaVar.setMaxLines(2);
                qzaVar.setOnClickListener(new t35(this, (byte) 27));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(qzaVar, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, euh.l(1.0f, -1, 0));
                cc7.b(qzaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, euh.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(nm.o());
        textView3.setText(fj6.M0(2131751046, null));
        textView3.setGravity(17);
        float f2 = 2.0f;
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView3, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        textView22.setText(fj6.M0(2131745607, null));
        addView(textView22, euh.t(-2, -2, 1, 12, 8, 12, 0));
        tm6 tm6Var2 = new tm6((byte) 1, context, this);
        this.a = tm6Var2;
        byte b2 = 6;
        tm6Var2.b(6, 1);
        im2[] im2VarArr2 = tm6Var2.f;
        length = im2VarArr2.length;
        i2 = 0;
        while (i2 < length) {
        }
        addView(this.a, euh.t(-2, 42, 1, 0, 32, 0, 0));
        qza qzaVar2 = new qza(null, context, false);
        this.d = qzaVar2;
        qzaVar2.setGravity(17);
        qzaVar2.setTextSize(1, 14.0f);
        qzaVar2.setLineSpacing(nm.M(f2), 1.0f);
        qzaVar2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        qzaVar2.setMaxLines(2);
        qzaVar2.setOnClickListener(new t35(this, (byte) 27));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(qzaVar2, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, euh.l(1.0f, -1, 0));
        cc7.b(qzaVar2);
    }

    @Override // axa
    public final boolean a() {
        return true;
    }

    @Override // axa
    public final boolean b() {
        return true;
    }

    @Override // axa
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // axa
    public final void e() {
        this.n = false;
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131748332, "LoginPassword");
    }

    @Override // axa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        tm6 tm6Var = this.a;
        tm6Var.e = true;
        for (im2 im2Var : tm6Var.f) {
            im2Var.C(0.0f);
        }
        String code = tm6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        kp6 kp6Var = this.H;
        kp6Var.R1(0, true);
        ird irdVar = new ird();
        irdVar.code = code;
        i = ((e) kp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(irdVar, new j04(this, code, (byte) 21), 10);
    }

    @Override // axa
    public final void j() {
        nm.i3(new nn6(this, (byte) 0), kp6.G0);
    }

    @Override // axa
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

    @Override // axa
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

    @Override // axa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        tm6 tm6Var = this.a;
        tm6Var.setText("");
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
            oke okeVar = new oke();
            okeVar.a |= 256;
            okeVar.b = indexOf;
            int i = lastIndexOf + 1;
            okeVar.c = i;
            valueOf.setSpan(new pke(okeVar, 0), indexOf, i, 0);
        }
        this.d.setText(nm.n0(fj6.M0(2131745609, null), valueOf));
        this.H.d2(tm6Var);
        tm6Var.requestFocus();
    }

    public final void n(boolean z) {
        tm6 tm6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            tm6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (im2 im2Var : tm6Var.f) {
                im2Var.setText("");
            }
        }
        for (im2 im2Var2 : tm6Var.f) {
            im2Var2.B(1.0f);
        }
        tm6Var.f[0].requestFocus();
        nm.F3(10.0f, tm6Var, new nn6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // axa
    public final void updateColors() {
        this.b.setTextColor(yle.v0(null, yle.A6, false));
        this.c.setTextColor(yle.v0(null, yle.x6, false));
        this.d.setTextColor(yle.v0(null, yle.k6, false));
        this.a.invalidate();
    }
}
