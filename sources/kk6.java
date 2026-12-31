// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kk6 extends iqa {
    public GoogleSignInAccount H;
    public final /* synthetic */ tl6 I;
    public final m08 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final aa6 d;
    public final TextView e;
    public final ul6 f;
    public final d79 h;
    public Bundle n;
    public boolean r;
    public String s;
    public String w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kk6(tl6 tl6Var, Context context) {
        super(context);
        int i;
        this.I = tl6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        d79 d79Var = new d79(context);
        this.h = d79Var;
        d79Var.f(R.raw.tsv_setup_mail, ws7.E1, ws7.E1, null);
        d79Var.setAutoRepeat(false);
        frameLayout.addView(d79Var, g2i.e(ws7.E1, ws7.E1, 1));
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, g2i.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                os2.t(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(rf6.M0(tl6Var.J != 3 ? 2131751043 : 2131754434, null));
                byte b2 = 17;
                textView.setGravity(17);
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(textView, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                aa6 aa6Var = new aa6(context, null);
                this.d = aa6Var;
                aa6Var.setTextSize(1, 14.0f);
                aa6Var.setGravity(17);
                aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
                aa6Var.setText(rf6.M0(2131754435, null));
                addView(aa6Var, g2i.t(-2, -2, 1, 32, 8, 32, 0));
                m08 m08Var = new m08(context, null);
                this.a = m08Var;
                m08Var.setText(rf6.M0(tl6Var.J != 3 ? 2131742116 : 2131742132, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(pm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new au0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                m08Var.e(editTextBoldCursor);
                m08Var.addView(editTextBoldCursor, g2i.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new u6(this, b2));
                addView(m08Var, g2i.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, pm.M(9.0f), pm.M(18.0f), pm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new ny2(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) rf6.M0(2131744844, null));
                textView2.setText(spannableStringBuilder);
                ul6 ul6Var = new ul6(context);
                this.f = ul6Var;
                addView(new Space(context), g2i.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, g2i.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(ul6Var, g2i.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                ul6Var.setMeasureAfter(textView2);
                addView(frameLayout2, g2i.o(-1, -2));
                c27.r(frameLayout2);
                frameLayout2.setOnClickListener(new c15(this, (byte) 29));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, g2i.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        os2.t(textView3, 1, 18.0f);
        byte b3 = 3;
        textView3.setText(rf6.M0(tl6Var.J != 3 ? 2131751043 : 2131754434, null));
        byte b22 = 17;
        textView3.setGravity(17);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView3, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        aa6 aa6Var2 = new aa6(context, null);
        this.d = aa6Var2;
        aa6Var2.setTextSize(1, 14.0f);
        aa6Var2.setGravity(17);
        aa6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        aa6Var2.setText(rf6.M0(2131754435, null));
        addView(aa6Var2, g2i.t(-2, -2, 1, 32, 8, 32, 0));
        m08 m08Var2 = new m08(context, null);
        this.a = m08Var2;
        m08Var2.setText(rf6.M0(tl6Var.J != 3 ? 2131742116 : 2131742132, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new au0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        m08Var2.e(editTextBoldCursor2);
        m08Var2.addView(editTextBoldCursor2, g2i.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new u6(this, b22));
        addView(m08Var2, g2i.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(pm.M(2.0f), 1.0f);
        textView22.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, pm.M(9.0f), pm.M(18.0f), pm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new ny2(b3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131744844, null));
        textView22.setText(spannableStringBuilder2);
        ul6 ul6Var2 = new ul6(context);
        this.f = ul6Var2;
        addView(new Space(context), g2i.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, g2i.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(ul6Var2, g2i.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        ul6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, g2i.o(-1, -2));
        c27.r(frameLayout22);
        frameLayout22.setOnClickListener(new c15(this, (byte) 29));
    }

    @Override // iqa
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // iqa
    public String getHeaderName() {
        return rf6.M0(2131754434, "AddEmailTitle");
    }

    @Override // iqa
    public final void h(String str) {
        int i;
        int i2;
        if (this.r) {
            return;
        }
        GoogleSignInAccount googleSignInAccount = this.H;
        String obj = googleSignInAccount != null ? googleSignInAccount.c : this.b.getText().toString();
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.s);
        bundle.putString("ephone", this.w);
        bundle.putString("phoneFormated", this.x);
        bundle.putString("phoneHash", this.y);
        bundle.putString("email", obj);
        bundle.putBoolean("setup", true);
        GoogleSignInAccount googleSignInAccount2 = this.H;
        tl6 tl6Var = this.I;
        if (googleSignInAccount2 != null) {
            pzd pzdVar = new pzd();
            if (tl6Var.J == 3) {
                pzdVar.purpose = new ewb((byte) 0);
            } else {
                fwb fwbVar = new fwb();
                fwbVar.phone_number = this.x;
                fwbVar.phone_code_hash = this.y;
                pzdVar.purpose = fwbVar;
            }
            cwb cwbVar = new cwb();
            cwbVar.token = this.H.b;
            pzdVar.verification = cwbVar;
            this.H = null;
            i2 = ((e) tl6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(pzdVar, new ub5(this, bundle, pzdVar, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        tl6Var.R1(0, true);
        fyd fydVar = new fyd();
        if (tl6Var.J == 3) {
            fydVar.purpose = new ewb((byte) 0);
        } else {
            fwb fwbVar2 = new fwb();
            fwbVar2.phone_number = this.x;
            fwbVar2.phone_code_hash = this.y;
            fydVar.purpose = fwbVar2;
        }
        fydVar.email = obj;
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(fydVar, new ub5(this, bundle, fydVar, (byte) 9), 10);
    }

    @Override // iqa
    public final void j() {
        pm.i3(new ik6(this, (byte) 0), tl6.G0);
    }

    @Override // iqa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailsetup_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailsetup_email");
        if (string != null) {
            this.b.setText(string);
        }
    }

    @Override // iqa
    public final void l(Bundle bundle) {
        String obj = this.b.getText().toString();
        if (obj != null && obj.length() != 0) {
            bundle.putString("emailsetup_email", obj);
        }
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("emailsetup_params", bundle2);
        }
    }

    @Override // iqa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setText("");
        this.n = bundle;
        this.s = bundle.getString("phone");
        this.w = this.n.getString("ephone");
        this.x = this.n.getString("phoneFormated");
        this.y = this.n.getString("phoneHash");
        int i = (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) ? 0 : 8;
        this.f.setVisibility(i);
        this.e.setVisibility(i);
        this.I.d2(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        m08 m08Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            m08Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        tl6.U1(m08Var, true);
        postDelayed(new ik6(this, (byte) 1), 300L);
    }

    @Override // iqa
    public final void updateColors() {
        int i = ave.A6;
        this.c.setTextColor(ave.v0(null, i, false));
        int v0 = ave.v0(null, ave.x6, false);
        aa6 aa6Var = this.d;
        aa6Var.setTextColor(v0);
        aa6Var.setLinkTextColor(ave.v0(null, ave.Rc, false));
        this.b.setTextColor(ave.v0(null, i, false));
        this.e.setTextColor(ave.v0(null, ave.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
