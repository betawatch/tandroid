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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mj6 extends csa {
    public GoogleSignInAccount E;
    public final /* synthetic */ xk6 F;
    public final sy7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final t96 d;
    public final TextView e;
    public final yk6 f;
    public final w69 h;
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
    public mj6(xk6 xk6Var, Context context) {
        super(context);
        int i;
        this.F = xk6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        w69 w69Var = new w69(context);
        this.h = w69Var;
        w69Var.f(R.raw.tsv_setup_mail, or7.E1, or7.E1, null);
        w69Var.setAutoRepeat(false);
        frameLayout.addView(w69Var, vxe.e(or7.E1, or7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, vxe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                et2.s(textView, 1, 18.0f);
                textView.setText(ue6.M0(xk6Var.G != 3 ? 2131751077 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                t96 t96Var = new t96(context, null);
                this.d = t96Var;
                t96Var.setTextSize(1, 14.0f);
                t96Var.setGravity(17);
                t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
                t96Var.setText(ue6.M0(2131754435, null));
                addView(t96Var, vxe.t(-2, -2, 1, 32, 8, 32, 0));
                sy7 sy7Var = new sy7(context, null);
                this.a = sy7Var;
                sy7Var.setText(ue6.M0(xk6Var.G != 3 ? 2131742355 : 2131742371, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(gl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new ft0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                sy7Var.e(editTextBoldCursor);
                sy7Var.addView(editTextBoldCursor, vxe.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 15));
                addView(sy7Var, vxe.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, gl.M(9.0f), gl.M(18.0f), gl.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new jz2((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) ue6.M0(2131745039, null));
                textView2.setText(spannableStringBuilder);
                yk6 yk6Var = new yk6(context);
                this.f = yk6Var;
                addView(new Space(context), vxe.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, vxe.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(yk6Var, vxe.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                yk6Var.setMeasureAfter(textView2);
                addView(frameLayout2, vxe.o(-1, -2));
                is9.b(frameLayout2);
                frameLayout2.setOnClickListener(new sd5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, vxe.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        et2.s(textView3, 1, 18.0f);
        textView3.setText(ue6.M0(xk6Var.G != 3 ? 2131751077 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        t96 t96Var2 = new t96(context, null);
        this.d = t96Var2;
        t96Var2.setTextSize(1, 14.0f);
        t96Var2.setGravity(17);
        t96Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        t96Var2.setText(ue6.M0(2131754435, null));
        addView(t96Var2, vxe.t(-2, -2, 1, 32, 8, 32, 0));
        sy7 sy7Var2 = new sy7(context, null);
        this.a = sy7Var2;
        sy7Var2.setText(ue6.M0(xk6Var.G != 3 ? 2131742355 : 2131742371, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(gl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new ft0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        sy7Var2.e(editTextBoldCursor2);
        sy7Var2.addView(editTextBoldCursor2, vxe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 15));
        addView(sy7Var2, vxe.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, gl.M(9.0f), gl.M(18.0f), gl.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new jz2((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) ue6.M0(2131745039, null));
        textView22.setText(spannableStringBuilder2);
        yk6 yk6Var2 = new yk6(context);
        this.f = yk6Var2;
        addView(new Space(context), vxe.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, vxe.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(yk6Var2, vxe.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        yk6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, vxe.o(-1, -2));
        is9.b(frameLayout22);
        frameLayout22.setOnClickListener(new sd5(this, (byte) 23));
    }

    @Override // csa
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // csa
    public String getHeaderName() {
        return ue6.M0(2131754434, "AddEmailTitle");
    }

    @Override // csa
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
        xk6 xk6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (xk6Var.G == 3) {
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
            i2 = ((e) xk6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new k95(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        xk6Var.B1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (xk6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) xk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new k95(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // csa
    public final void j() {
        gl.e3(new lj6(this, (byte) 0), xk6.A0);
    }

    @Override // csa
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

    @Override // csa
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

    @Override // csa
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
        sy7 sy7Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            sy7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        xk6.E1(sy7Var, true);
        postDelayed(new lj6(this, (byte) 1), 300L);
    }

    @Override // csa
    public final void updateColors() {
        int i = etb.G6;
        this.c.setTextColor(etb.w0(null, i, false));
        int w0 = etb.w0(null, etb.D6, false);
        t96 t96Var = this.d;
        t96Var.setTextColor(w0);
        t96Var.setLinkTextColor(etb.w0(null, etb.Xc, false));
        this.b.setTextColor(etb.w0(null, i, false));
        this.e.setTextColor(etb.w0(null, etb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
