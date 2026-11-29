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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gi6 extends ypa {
    public GoogleSignInAccount E;
    public final /* synthetic */ rj6 F;
    public final qw7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final n86 d;
    public final TextView e;
    public final sj6 f;
    public final t49 h;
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
    public gi6(rj6 rj6Var, Context context) {
        super(context);
        int i;
        this.F = rj6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        t49 t49Var = new t49(context);
        this.h = t49Var;
        t49Var.f(R.raw.tsv_setup_mail, op7.E1, op7.E1, null);
        t49Var.setAutoRepeat(false);
        frameLayout.addView(t49Var, dve.e(op7.E1, op7.E1, 1));
        if (!hm.M1()) {
            Point point = hm.q;
            if (point.x <= point.y || hm.O1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, dve.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                ht2.t(textView, 1, 18.0f);
                textView.setText(nd6.M0(rj6Var.G != 3 ? 2131751053 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(hm.L(2.0f), 1.0f);
                addView(textView, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                n86 n86Var = new n86(context, null);
                this.d = n86Var;
                n86Var.setTextSize(1, 14.0f);
                n86Var.setGravity(17);
                n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
                n86Var.setText(nd6.M0(2131754435, null));
                addView(n86Var, dve.t(-2, -2, 1, 32, 8, 32, 0));
                qw7 qw7Var = new qw7(context, null);
                this.a = qw7Var;
                qw7Var.setText(nd6.M0(rj6Var.G != 3 ? 2131742406 : 2131742422, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(hm.L(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new ut0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                qw7Var.e(editTextBoldCursor);
                qw7Var.addView(editTextBoldCursor, dve.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 16));
                addView(qw7Var, dve.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(hm.L(2.0f), 1.0f);
                textView2.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, hm.L(9.0f), hm.L(18.0f), hm.L(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new lz2((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) nd6.M0(2131745017, null));
                textView2.setText(spannableStringBuilder);
                sj6 sj6Var = new sj6(context);
                this.f = sj6Var;
                addView(new Space(context), dve.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, dve.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(sj6Var, dve.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                sj6Var.setMeasureAfter(textView2);
                addView(frameLayout2, dve.o(-1, -2));
                gq9.c(frameLayout2);
                frameLayout2.setOnClickListener(new fc5(this, (byte) 24));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, dve.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        ht2.t(textView3, 1, 18.0f);
        textView3.setText(nd6.M0(rj6Var.G != 3 ? 2131751053 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView3, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        n86 n86Var2 = new n86(context, null);
        this.d = n86Var2;
        n86Var2.setTextSize(1, 14.0f);
        n86Var2.setGravity(17);
        n86Var2.setLineSpacing(hm.L(2.0f), 1.0f);
        n86Var2.setText(nd6.M0(2131754435, null));
        addView(n86Var2, dve.t(-2, -2, 1, 32, 8, 32, 0));
        qw7 qw7Var2 = new qw7(context, null);
        this.a = qw7Var2;
        qw7Var2.setText(nd6.M0(rj6Var.G != 3 ? 2131742406 : 2131742422, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(hm.L(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new ut0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        qw7Var2.e(editTextBoldCursor2);
        qw7Var2.addView(editTextBoldCursor2, dve.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 16));
        addView(qw7Var2, dve.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(hm.L(2.0f), 1.0f);
        textView22.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, hm.L(9.0f), hm.L(18.0f), hm.L(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new lz2((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131745017, null));
        textView22.setText(spannableStringBuilder2);
        sj6 sj6Var2 = new sj6(context);
        this.f = sj6Var2;
        addView(new Space(context), dve.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, dve.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(sj6Var2, dve.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        sj6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, dve.o(-1, -2));
        gq9.c(frameLayout22);
        frameLayout22.setOnClickListener(new fc5(this, (byte) 24));
    }

    @Override // ypa
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // ypa
    public String getHeaderName() {
        return nd6.M0(2131754434, "AddEmailTitle");
    }

    @Override // ypa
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
        rj6 rj6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (rj6Var.G == 3) {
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
            i2 = ((e) rj6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new e85(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        rj6Var.B1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (rj6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) rj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new e85(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // ypa
    public final void j() {
        hm.d3(new fi6(this, (byte) 0), rj6.A0);
    }

    @Override // ypa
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

    @Override // ypa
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

    @Override // ypa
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
        qw7 qw7Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            qw7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        rj6.E1(qw7Var, true);
        postDelayed(new fi6(this, (byte) 1), 300L);
    }

    @Override // ypa
    public final void updateColors() {
        int i = brb.G6;
        this.c.setTextColor(brb.w0(null, i, false));
        int w0 = brb.w0(null, brb.D6, false);
        n86 n86Var = this.d;
        n86Var.setTextColor(w0);
        n86Var.setLinkTextColor(brb.w0(null, brb.Xc, false));
        this.b.setTextColor(brb.w0(null, i, false));
        this.e.setTextColor(brb.w0(null, brb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
