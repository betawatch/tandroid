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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nj6 extends bsa {
    public GoogleSignInAccount E;
    public final /* synthetic */ yk6 F;
    public final ry7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final t96 d;
    public final TextView e;
    public final zk6 f;
    public final u69 h;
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
    public nj6(yk6 yk6Var, Context context) {
        super(context);
        int i;
        this.F = yk6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        u69 u69Var = new u69(context);
        this.h = u69Var;
        u69Var.f(R.raw.tsv_setup_mail, nr7.E1, nr7.E1, null);
        u69Var.setAutoRepeat(false);
        frameLayout.addView(u69Var, uxe.e(nr7.E1, nr7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, uxe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                et2.s(textView, 1, 18.0f);
                textView.setText(ve6.M0(yk6Var.G != 3 ? 2131751077 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, uxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                t96 t96Var = new t96(context, null);
                this.d = t96Var;
                t96Var.setTextSize(1, 14.0f);
                t96Var.setGravity(17);
                t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
                t96Var.setText(ve6.M0(2131754435, null));
                addView(t96Var, uxe.t(-2, -2, 1, 32, 8, 32, 0));
                ry7 ry7Var = new ry7(context, null);
                this.a = ry7Var;
                ry7Var.setText(ve6.M0(yk6Var.G != 3 ? 2131742357 : 2131742373, null));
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
                ry7Var.e(editTextBoldCursor);
                ry7Var.addView(editTextBoldCursor, uxe.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 15));
                addView(ry7Var, uxe.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.append((CharSequence) ve6.M0(2131745041, null));
                textView2.setText(spannableStringBuilder);
                zk6 zk6Var = new zk6(context);
                this.f = zk6Var;
                addView(new Space(context), uxe.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, uxe.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(zk6Var, uxe.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                zk6Var.setMeasureAfter(textView2);
                addView(frameLayout2, uxe.o(-1, -2));
                gs9.b(frameLayout2);
                frameLayout2.setOnClickListener(new td5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, uxe.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        et2.s(textView3, 1, 18.0f);
        textView3.setText(ve6.M0(yk6Var.G != 3 ? 2131751077 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, uxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        t96 t96Var2 = new t96(context, null);
        this.d = t96Var2;
        t96Var2.setTextSize(1, 14.0f);
        t96Var2.setGravity(17);
        t96Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        t96Var2.setText(ve6.M0(2131754435, null));
        addView(t96Var2, uxe.t(-2, -2, 1, 32, 8, 32, 0));
        ry7 ry7Var2 = new ry7(context, null);
        this.a = ry7Var2;
        ry7Var2.setText(ve6.M0(yk6Var.G != 3 ? 2131742357 : 2131742373, null));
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
        ry7Var2.e(editTextBoldCursor2);
        ry7Var2.addView(editTextBoldCursor2, uxe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 15));
        addView(ry7Var2, uxe.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.append((CharSequence) ve6.M0(2131745041, null));
        textView22.setText(spannableStringBuilder2);
        zk6 zk6Var2 = new zk6(context);
        this.f = zk6Var2;
        addView(new Space(context), uxe.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, uxe.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(zk6Var2, uxe.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        zk6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, uxe.o(-1, -2));
        gs9.b(frameLayout22);
        frameLayout22.setOnClickListener(new td5(this, (byte) 23));
    }

    @Override // bsa
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // bsa
    public String getHeaderName() {
        return ve6.M0(2131754434, "AddEmailTitle");
    }

    @Override // bsa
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
        yk6 yk6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (yk6Var.G == 3) {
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
            i2 = ((e) yk6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new l95(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        yk6Var.A1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (yk6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) yk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new l95(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // bsa
    public final void j() {
        gl.e3(new mj6(this, (byte) 0), yk6.A0);
    }

    @Override // bsa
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

    @Override // bsa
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

    @Override // bsa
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
        ry7 ry7Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            ry7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        yk6.D1(ry7Var, true);
        postDelayed(new mj6(this, (byte) 1), 300L);
    }

    @Override // bsa
    public final void updateColors() {
        int i = ctb.G6;
        this.c.setTextColor(ctb.w0(null, i, false));
        int w0 = ctb.w0(null, ctb.D6, false);
        t96 t96Var = this.d;
        t96Var.setTextColor(w0);
        t96Var.setLinkTextColor(ctb.w0(null, ctb.Xc, false));
        this.b.setTextColor(ctb.w0(null, i, false));
        this.e.setTextColor(ctb.w0(null, ctb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
