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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pi6 extends xqa {
    public GoogleSignInAccount E;
    public final /* synthetic */ ak6 F;
    public final nx7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final v86 d;
    public final TextView e;
    public final bk6 f;
    public final s59 h;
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
    public pi6(ak6 ak6Var, Context context) {
        super(context);
        int i;
        this.F = ak6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        s59 s59Var = new s59(context);
        this.h = s59Var;
        s59Var.f(R.raw.tsv_setup_mail, lq7.E1, lq7.E1, null);
        s59Var.setAutoRepeat(false);
        frameLayout.addView(s59Var, rwe.e(lq7.E1, lq7.E1, 1));
        if (!hl.N1()) {
            Point point = hl.q;
            if (point.x <= point.y || hl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, rwe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                ls2.s(textView, 1, 18.0f);
                textView.setText(xd6.M0(ak6Var.G != 3 ? 2131751077 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(hl.M(2.0f), 1.0f);
                addView(textView, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                v86 v86Var = new v86(context, null);
                this.d = v86Var;
                v86Var.setTextSize(1, 14.0f);
                v86Var.setGravity(17);
                v86Var.setLineSpacing(hl.M(2.0f), 1.0f);
                v86Var.setText(xd6.M0(2131754435, null));
                addView(v86Var, rwe.t(-2, -2, 1, 32, 8, 32, 0));
                nx7 nx7Var = new nx7(context, null);
                this.a = nx7Var;
                nx7Var.setText(xd6.M0(ak6Var.G != 3 ? 2131742357 : 2131742373, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(hl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new ts0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                nx7Var.e(editTextBoldCursor);
                nx7Var.addView(editTextBoldCursor, rwe.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 15));
                addView(nx7Var, rwe.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(hl.M(2.0f), 1.0f);
                textView2.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, hl.M(9.0f), hl.M(18.0f), hl.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new qy2((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) xd6.M0(2131745041, null));
                textView2.setText(spannableStringBuilder);
                bk6 bk6Var = new bk6(context);
                this.f = bk6Var;
                addView(new Space(context), rwe.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, rwe.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(bk6Var, rwe.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                bk6Var.setMeasureAfter(textView2);
                addView(frameLayout2, rwe.o(-1, -2));
                er9.c(frameLayout2);
                frameLayout2.setOnClickListener(new uc5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, rwe.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        ls2.s(textView3, 1, 18.0f);
        textView3.setText(xd6.M0(ak6Var.G != 3 ? 2131751077 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView3, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        v86 v86Var2 = new v86(context, null);
        this.d = v86Var2;
        v86Var2.setTextSize(1, 14.0f);
        v86Var2.setGravity(17);
        v86Var2.setLineSpacing(hl.M(2.0f), 1.0f);
        v86Var2.setText(xd6.M0(2131754435, null));
        addView(v86Var2, rwe.t(-2, -2, 1, 32, 8, 32, 0));
        nx7 nx7Var2 = new nx7(context, null);
        this.a = nx7Var2;
        nx7Var2.setText(xd6.M0(ak6Var.G != 3 ? 2131742357 : 2131742373, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(hl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new ts0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        nx7Var2.e(editTextBoldCursor2);
        nx7Var2.addView(editTextBoldCursor2, rwe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 15));
        addView(nx7Var2, rwe.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(hl.M(2.0f), 1.0f);
        textView22.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, hl.M(9.0f), hl.M(18.0f), hl.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new qy2((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131745041, null));
        textView22.setText(spannableStringBuilder2);
        bk6 bk6Var2 = new bk6(context);
        this.f = bk6Var2;
        addView(new Space(context), rwe.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, rwe.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(bk6Var2, rwe.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        bk6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, rwe.o(-1, -2));
        er9.c(frameLayout22);
        frameLayout22.setOnClickListener(new uc5(this, (byte) 23));
    }

    @Override // xqa
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // xqa
    public String getHeaderName() {
        return xd6.M0(2131754434, "AddEmailTitle");
    }

    @Override // xqa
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
        ak6 ak6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (ak6Var.G == 3) {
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
            i2 = ((e) ak6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new n85(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        ak6Var.A1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (ak6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) ak6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new n85(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // xqa
    public final void j() {
        hl.e3(new oi6(this, (byte) 0), ak6.A0);
    }

    @Override // xqa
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

    @Override // xqa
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

    @Override // xqa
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
        this.F.L1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        nx7 nx7Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            nx7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        ak6.D1(nx7Var, true);
        postDelayed(new oi6(this, (byte) 1), 300L);
    }

    @Override // xqa, qrb
    public final void updateColors() {
        int i = xrb.G6;
        this.c.setTextColor(xrb.w0(null, i, false));
        int w0 = xrb.w0(null, xrb.D6, false);
        v86 v86Var = this.d;
        v86Var.setTextColor(w0);
        v86Var.setLinkTextColor(xrb.w0(null, xrb.Xc, false));
        this.b.setTextColor(xrb.w0(null, i, false));
        this.e.setTextColor(xrb.w0(null, xrb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
