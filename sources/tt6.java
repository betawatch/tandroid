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
import org.telegram.tlgen.TLMethod_account_sendVerifyEmailCode;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tt6 extends o6b {
    public GoogleSignInAccount H;
    public final /* synthetic */ ev6 I;
    public final ab8 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final vj6 d;
    public final TextView e;
    public final fv6 f;
    public final yj9 h;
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
    public tt6(ev6 ev6Var, Context context) {
        super(context);
        int i;
        this.I = ev6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yj9 yj9Var = new yj9(context);
        this.h = yj9Var;
        yj9Var.f(R.raw.tsv_setup_mail, j38.E1, j38.E1, null);
        yj9Var.setAutoRepeat(false);
        frameLayout.addView(yj9Var, mgf.e(j38.E1, j38.E1, 1));
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, mgf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                ax2.t(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(xo6.M0(ev6Var.J != 3 ? 2131751043 : 2131754434, null));
                byte b2 = 17;
                textView.setGravity(17);
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                vj6 vj6Var = new vj6(context, null);
                this.d = vj6Var;
                vj6Var.setTextSize(1, 14.0f);
                vj6Var.setGravity(17);
                vj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                vj6Var.setText(xo6.M0(2131754435, null));
                addView(vj6Var, mgf.t(-2, -2, 1, 32, 8, 32, 0));
                ab8 ab8Var = new ab8(context, null);
                this.a = ab8Var;
                ab8Var.setText(xo6.M0(ev6Var.J != 3 ? 2131742150 : 2131742166, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(cn.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new qv0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                ab8Var.e(editTextBoldCursor);
                ab8Var.addView(editTextBoldCursor, mgf.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, b2));
                addView(ab8Var, mgf.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, cn.M(9.0f), cn.M(18.0f), cn.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new d33(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) xo6.M0(2131744874, null));
                textView2.setText(spannableStringBuilder);
                fv6 fv6Var = new fv6(context);
                this.f = fv6Var;
                addView(new Space(context), mgf.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, mgf.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(fv6Var, mgf.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                fv6Var.setMeasureAfter(textView2);
                addView(frameLayout2, mgf.o(-1, -2));
                xh8.n(frameLayout2);
                frameLayout2.setOnClickListener(new e95(this, (byte) 28));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, mgf.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        ax2.t(textView3, 1, 18.0f);
        byte b3 = 3;
        textView3.setText(xo6.M0(ev6Var.J != 3 ? 2131751043 : 2131754434, null));
        byte b22 = 17;
        textView3.setGravity(17);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView3, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        vj6 vj6Var2 = new vj6(context, null);
        this.d = vj6Var2;
        vj6Var2.setTextSize(1, 14.0f);
        vj6Var2.setGravity(17);
        vj6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        vj6Var2.setText(xo6.M0(2131754435, null));
        addView(vj6Var2, mgf.t(-2, -2, 1, 32, 8, 32, 0));
        ab8 ab8Var2 = new ab8(context, null);
        this.a = ab8Var2;
        ab8Var2.setText(xo6.M0(ev6Var.J != 3 ? 2131742150 : 2131742166, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(cn.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new qv0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        ab8Var2.e(editTextBoldCursor2);
        ab8Var2.addView(editTextBoldCursor2, mgf.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, b22));
        addView(ab8Var2, mgf.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        textView22.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, cn.M(9.0f), cn.M(18.0f), cn.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new d33(b3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) xo6.M0(2131744874, null));
        textView22.setText(spannableStringBuilder2);
        fv6 fv6Var2 = new fv6(context);
        this.f = fv6Var2;
        addView(new Space(context), mgf.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, mgf.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(fv6Var2, mgf.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        fv6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, mgf.o(-1, -2));
        xh8.n(frameLayout22);
        frameLayout22.setOnClickListener(new e95(this, (byte) 28));
    }

    @Override // o6b
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // o6b
    public String getHeaderName() {
        return xo6.M0(2131754434, "AddEmailTitle");
    }

    @Override // o6b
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
        ev6 ev6Var = this.I;
        if (googleSignInAccount2 != null) {
            TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
            if (ev6Var.J == 3) {
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            } else {
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.x;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.y;
                tLMethod_account_verifyEmail.purpose = tL_emailVerifyPurposeLoginSetup;
            }
            TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
            tL_emailVerificationGoogle.token = this.H.b;
            tLMethod_account_verifyEmail.verification = tL_emailVerificationGoogle;
            this.H = null;
            i2 = ((e) ev6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_verifyEmail, new zi5(this, bundle, tLMethod_account_verifyEmail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        ev6Var.R1(0, true);
        TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = new TLMethod_account_sendVerifyEmailCode();
        if (ev6Var.J == 3) {
            tLMethod_account_sendVerifyEmailCode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            tLMethod_account_sendVerifyEmailCode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        tLMethod_account_sendVerifyEmailCode.email = obj;
        i = ((e) ev6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_sendVerifyEmailCode, new zi5(this, bundle, tLMethod_account_sendVerifyEmailCode, (byte) 9), 10);
    }

    @Override // o6b
    public final void j() {
        cn.h3(new st6(this, (byte) 0), ev6.G0);
    }

    @Override // o6b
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

    @Override // o6b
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

    @Override // o6b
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
        ab8 ab8Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            ab8Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        ev6.U1(ab8Var, true);
        postDelayed(new st6(this, (byte) 1), 300L);
    }

    @Override // o6b
    public final void updateColors() {
        int i = l8c.A6;
        this.c.setTextColor(l8c.v0(null, i, false));
        int v0 = l8c.v0(null, l8c.x6, false);
        vj6 vj6Var = this.d;
        vj6Var.setTextColor(v0);
        vj6Var.setLinkTextColor(l8c.v0(null, l8c.Rc, false));
        this.b.setTextColor(l8c.v0(null, i, false));
        this.e.setTextColor(l8c.v0(null, l8c.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
