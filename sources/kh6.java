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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kh6 extends ppa {
    public GoogleSignInAccount E;
    public final /* synthetic */ vi6 F;
    public final hw7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final s76 d;
    public final TextView e;
    public final wi6 f;
    public final m49 h;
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
    public kh6(vi6 vi6Var, Context context) {
        super(context);
        int i;
        this.F = vi6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        m49 m49Var = new m49(context);
        this.h = m49Var;
        m49Var.f(R.raw.tsv_setup_mail, ep7.E1, ep7.E1, null);
        m49Var.setAutoRepeat(false);
        frameLayout.addView(m49Var, que.e(ep7.E1, ep7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, que.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                ks2.t(textView, 1, 18.0f);
                textView.setText(sc6.M0(vi6Var.G != 3 ? 2131751077 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                s76 s76Var = new s76(context, null);
                this.d = s76Var;
                s76Var.setTextSize(1, 14.0f);
                s76Var.setGravity(17);
                s76Var.setLineSpacing(gl.M(2.0f), 1.0f);
                s76Var.setText(sc6.M0(2131754435, null));
                addView(s76Var, que.t(-2, -2, 1, 32, 8, 32, 0));
                hw7 hw7Var = new hw7(context, null);
                this.a = hw7Var;
                hw7Var.setText(sc6.M0(vi6Var.G != 3 ? 2131742430 : 2131742446, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(gl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new ts0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                hw7Var.e(editTextBoldCursor);
                hw7Var.addView(editTextBoldCursor, que.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 15));
                addView(hw7Var, que.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.setSpan(new oy2((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) sc6.M0(2131745041, null));
                textView2.setText(spannableStringBuilder);
                wi6 wi6Var = new wi6(context);
                this.f = wi6Var;
                addView(new Space(context), que.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, que.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(wi6Var, que.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                wi6Var.setMeasureAfter(textView2);
                addView(frameLayout2, que.o(-1, -2));
                uq9.c(frameLayout2);
                frameLayout2.setOnClickListener(new qb5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, que.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        ks2.t(textView3, 1, 18.0f);
        textView3.setText(sc6.M0(vi6Var.G != 3 ? 2131751077 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView3, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        s76 s76Var2 = new s76(context, null);
        this.d = s76Var2;
        s76Var2.setTextSize(1, 14.0f);
        s76Var2.setGravity(17);
        s76Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        s76Var2.setText(sc6.M0(2131754435, null));
        addView(s76Var2, que.t(-2, -2, 1, 32, 8, 32, 0));
        hw7 hw7Var2 = new hw7(context, null);
        this.a = hw7Var2;
        hw7Var2.setText(sc6.M0(vi6Var.G != 3 ? 2131742430 : 2131742446, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(gl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new ts0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        hw7Var2.e(editTextBoldCursor2);
        hw7Var2.addView(editTextBoldCursor2, que.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 15));
        addView(hw7Var2, que.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.setSpan(new oy2((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131745041, null));
        textView22.setText(spannableStringBuilder2);
        wi6 wi6Var2 = new wi6(context);
        this.f = wi6Var2;
        addView(new Space(context), que.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, que.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(wi6Var2, que.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        wi6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, que.o(-1, -2));
        uq9.c(frameLayout22);
        frameLayout22.setOnClickListener(new qb5(this, (byte) 23));
    }

    @Override // ppa
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // ppa
    public String getHeaderName() {
        return sc6.M0(2131754434, "AddEmailTitle");
    }

    @Override // ppa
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
        vi6 vi6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (vi6Var.G == 3) {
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
            i2 = ((e) vi6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new j75(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        vi6Var.A1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (vi6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) vi6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new j75(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // ppa
    public final void j() {
        gl.e3(new jh6(this, (byte) 0), vi6.A0);
    }

    @Override // ppa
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

    @Override // ppa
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

    @Override // ppa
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
        hw7 hw7Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            hw7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        vi6.D1(hw7Var, true);
        postDelayed(new jh6(this, (byte) 1), 300L);
    }

    @Override // ppa
    public final void updateColors() {
        int i = pqb.G6;
        this.c.setTextColor(pqb.w0(null, i, false));
        int w0 = pqb.w0(null, pqb.D6, false);
        s76 s76Var = this.d;
        s76Var.setTextColor(w0);
        s76Var.setLinkTextColor(pqb.w0(null, pqb.Xc, false));
        this.b.setTextColor(pqb.w0(null, i, false));
        this.e.setTextColor(pqb.w0(null, pqb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
