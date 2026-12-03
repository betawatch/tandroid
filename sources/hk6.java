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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hk6 extends vsa {
    public GoogleSignInAccount E;
    public final /* synthetic */ sl6 F;
    public final iz7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final na6 d;
    public final TextView e;
    public final tl6 f;
    public final o79 h;
    public Bundle n;
    public boolean r;
    public String s;
    public String w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hk6(sl6 sl6Var, Context context) {
        super(context);
        int i;
        this.F = sl6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        o79 o79Var = new o79(context);
        this.h = o79Var;
        o79Var.f(R.raw.tsv_setup_mail, es7.E1, es7.E1, null);
        o79Var.setAutoRepeat(false);
        frameLayout.addView(o79Var, tye.e(es7.E1, es7.E1, 1));
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, tye.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                wt2.t(textView, 1, 18.0f);
                textView.setText(pf6.M0(sl6Var.G != 3 ? 2131751077 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(ol.M(2.0f), 1.0f);
                addView(textView, tye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                na6 na6Var = new na6(context, null);
                this.d = na6Var;
                na6Var.setTextSize(1, 14.0f);
                na6Var.setGravity(17);
                na6Var.setLineSpacing(ol.M(2.0f), 1.0f);
                na6Var.setText(pf6.M0(2131754435, null));
                addView(na6Var, tye.t(-2, -2, 1, 32, 8, 32, 0));
                iz7 iz7Var = new iz7(context, null);
                this.a = iz7Var;
                iz7Var.setText(pf6.M0(sl6Var.G != 3 ? 2131742351 : 2131742367, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(ol.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new rt0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                iz7Var.e(editTextBoldCursor);
                iz7Var.addView(editTextBoldCursor, tye.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 15));
                addView(iz7Var, tye.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(ol.M(2.0f), 1.0f);
                textView2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, ol.M(9.0f), ol.M(18.0f), ol.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new c03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) pf6.M0(2131745036, null));
                textView2.setText(spannableStringBuilder);
                tl6 tl6Var = new tl6(context);
                this.f = tl6Var;
                addView(new Space(context), tye.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, tye.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(tl6Var, tye.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                tl6Var.setMeasureAfter(textView2);
                addView(frameLayout2, tye.o(-1, -2));
                ys9.b(frameLayout2);
                frameLayout2.setOnClickListener(new ne5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, tye.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        wt2.t(textView3, 1, 18.0f);
        textView3.setText(pf6.M0(sl6Var.G != 3 ? 2131751077 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView3, tye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        na6 na6Var2 = new na6(context, null);
        this.d = na6Var2;
        na6Var2.setTextSize(1, 14.0f);
        na6Var2.setGravity(17);
        na6Var2.setLineSpacing(ol.M(2.0f), 1.0f);
        na6Var2.setText(pf6.M0(2131754435, null));
        addView(na6Var2, tye.t(-2, -2, 1, 32, 8, 32, 0));
        iz7 iz7Var2 = new iz7(context, null);
        this.a = iz7Var2;
        iz7Var2.setText(pf6.M0(sl6Var.G != 3 ? 2131742351 : 2131742367, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(ol.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new rt0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        iz7Var2.e(editTextBoldCursor2);
        iz7Var2.addView(editTextBoldCursor2, tye.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 15));
        addView(iz7Var2, tye.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(ol.M(2.0f), 1.0f);
        textView22.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, ol.M(9.0f), ol.M(18.0f), ol.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new c03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) pf6.M0(2131745036, null));
        textView22.setText(spannableStringBuilder2);
        tl6 tl6Var2 = new tl6(context);
        this.f = tl6Var2;
        addView(new Space(context), tye.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, tye.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(tl6Var2, tye.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        tl6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, tye.o(-1, -2));
        ys9.b(frameLayout22);
        frameLayout22.setOnClickListener(new ne5(this, (byte) 23));
    }

    @Override // vsa
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // vsa
    public String getHeaderName() {
        return pf6.M0(2131754434, "AddEmailTitle");
    }

    @Override // vsa
    public final void h(String str) {
        int i;
        int i2;
        if (this.r) {
            return;
        }
        GoogleSignInAccount googleSignInAccount = this.E;
        String obj = googleSignInAccount != null ? googleSignInAccount.c : this.b.getText().toString();
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.s);
        bundle.putString("ephone", this.w);
        bundle.putString("phoneFormated", this.x);
        bundle.putString("phoneHash", this.y);
        bundle.putString("email", obj);
        bundle.putBoolean("setup", true);
        GoogleSignInAccount googleSignInAccount2 = this.E;
        sl6 sl6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (sl6Var.G == 3) {
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            } else {
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.x;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.y;
                verifyemail.purpose = tL_emailVerifyPurposeLoginSetup;
            }
            TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
            tL_emailVerificationGoogle.token = this.E.b;
            verifyemail.verification = tL_emailVerificationGoogle;
            this.E = null;
            i2 = ((e) sl6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new fa5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        sl6Var.B1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (sl6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) sl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new fa5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // vsa
    public final void j() {
        ol.e3(new gk6(this, (byte) 0), sl6.A0);
    }

    @Override // vsa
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

    @Override // vsa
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

    @Override // vsa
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
        this.F.M1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        iz7 iz7Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            iz7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        sl6.E1(iz7Var, true);
        postDelayed(new gk6(this, (byte) 1), 300L);
    }

    @Override // vsa
    public final void updateColors() {
        int i = xtb.G6;
        this.c.setTextColor(xtb.w0(null, i, false));
        int w0 = xtb.w0(null, xtb.D6, false);
        na6 na6Var = this.d;
        na6Var.setTextColor(w0);
        na6Var.setLinkTextColor(xtb.w0(null, xtb.Xc, false));
        this.b.setTextColor(xtb.w0(null, i, false));
        this.e.setTextColor(xtb.w0(null, xtb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
