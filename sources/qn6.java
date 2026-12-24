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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qn6 extends uya {
    public GoogleSignInAccount E;
    public final /* synthetic */ cp6 F;
    public final n48 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final ud6 d;
    public final TextView e;
    public final dp6 f;
    public final fd9 h;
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
    public qn6(cp6 cp6Var, Context context) {
        super(context);
        int i;
        this.F = cp6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        fd9 fd9Var = new fd9(context);
        this.h = fd9Var;
        fd9Var.f(R.raw.tsv_setup_mail, xw7.E1, xw7.E1, null);
        fd9Var.setAutoRepeat(false);
        frameLayout.addView(fd9Var, n6f.e(xw7.E1, xw7.E1, 1));
        if (!bm.Q1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, n6f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                xu2.r(textView, 1, 18.0f);
                textView.setText(wi6.M0(cp6Var.G != 3 ? 2131751076 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, n6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                ud6 ud6Var = new ud6(context, null);
                this.d = ud6Var;
                ud6Var.setTextSize(1, 14.0f);
                ud6Var.setGravity(17);
                ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                ud6Var.setText(wi6.M0(2131754435, null));
                addView(ud6Var, n6f.t(-2, -2, 1, 32, 8, 32, 0));
                n48 n48Var = new n48(context, null);
                this.a = n48Var;
                n48Var.setText(wi6.M0(cp6Var.G != 3 ? 2131742181 : 2131742197, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new yt0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                n48Var.e(editTextBoldCursor);
                n48Var.addView(editTextBoldCursor, n6f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
                addView(n48Var, n6f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new t03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) wi6.M0(2131744905, null));
                textView2.setText(spannableStringBuilder);
                dp6 dp6Var = new dp6(context);
                this.f = dp6Var;
                addView(new Space(context), n6f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, n6f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(dp6Var, n6f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                dp6Var.setMeasureAfter(textView2);
                addView(frameLayout2, n6f.o(-1, -2));
                on9.b(frameLayout2);
                frameLayout2.setOnClickListener(new uf5(this, (byte) 27));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, n6f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        xu2.r(textView3, 1, 18.0f);
        textView3.setText(wi6.M0(cp6Var.G != 3 ? 2131751076 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, n6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        ud6 ud6Var2 = new ud6(context, null);
        this.d = ud6Var2;
        ud6Var2.setTextSize(1, 14.0f);
        ud6Var2.setGravity(17);
        ud6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        ud6Var2.setText(wi6.M0(2131754435, null));
        addView(ud6Var2, n6f.t(-2, -2, 1, 32, 8, 32, 0));
        n48 n48Var2 = new n48(context, null);
        this.a = n48Var2;
        n48Var2.setText(wi6.M0(cp6Var.G != 3 ? 2131742181 : 2131742197, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new yt0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        n48Var2.e(editTextBoldCursor2);
        n48Var2.addView(editTextBoldCursor2, n6f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 16));
        addView(n48Var2, n6f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new t03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131744905, null));
        textView22.setText(spannableStringBuilder2);
        dp6 dp6Var2 = new dp6(context);
        this.f = dp6Var2;
        addView(new Space(context), n6f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, n6f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(dp6Var2, n6f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        dp6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, n6f.o(-1, -2));
        on9.b(frameLayout22);
        frameLayout22.setOnClickListener(new uf5(this, (byte) 27));
    }

    @Override // uya
    public final boolean b() {
        return !this.F.k0;
    }

    @Override // uya
    public String getHeaderName() {
        return wi6.M0(2131754434, "AddEmailTitle");
    }

    @Override // uya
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
        cp6 cp6Var = this.F;
        if (googleSignInAccount2 != null) {
            TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
            if (cp6Var.G == 3) {
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            } else {
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.x;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.y;
                tLMethod_account_verifyEmail.purpose = tL_emailVerifyPurposeLoginSetup;
            }
            TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
            tL_emailVerificationGoogle.token = this.E.b;
            tLMethod_account_verifyEmail.verification = tL_emailVerificationGoogle;
            this.E = null;
            i2 = ((e) cp6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_verifyEmail, new jd5(this, bundle, tLMethod_account_verifyEmail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        cp6Var.K1(0, true);
        TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = new TLMethod_account_sendVerifyEmailCode();
        if (cp6Var.G == 3) {
            tLMethod_account_sendVerifyEmailCode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            tLMethod_account_sendVerifyEmailCode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        tLMethod_account_sendVerifyEmailCode.email = obj;
        i = ((e) cp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_sendVerifyEmailCode, new jd5(this, bundle, tLMethod_account_sendVerifyEmailCode, (byte) 9), 10);
    }

    @Override // uya
    public final void j() {
        bm.h3(new pn6(this, (byte) 0), cp6.D0);
    }

    @Override // uya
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

    @Override // uya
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

    @Override // uya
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
        this.F.W1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        n48 n48Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            n48Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        cp6.N1(n48Var, true);
        postDelayed(new pn6(this, (byte) 1), 300L);
    }

    @Override // uya
    public final void updateColors() {
        int i = p0c.A6;
        this.c.setTextColor(p0c.v0(null, i, false));
        int v0 = p0c.v0(null, p0c.x6, false);
        ud6 ud6Var = this.d;
        ud6Var.setTextColor(v0);
        ud6Var.setLinkTextColor(p0c.v0(null, p0c.Rc, false));
        this.b.setTextColor(p0c.v0(null, i, false));
        this.e.setTextColor(p0c.v0(null, p0c.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
