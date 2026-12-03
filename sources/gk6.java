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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gk6 extends usa {
    public GoogleSignInAccount E;
    public final /* synthetic */ rl6 F;
    public final hz7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final ma6 d;
    public final TextView e;
    public final sl6 f;
    public final n79 h;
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
    public gk6(rl6 rl6Var, Context context) {
        super(context);
        int i;
        this.F = rl6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        n79 n79Var = new n79(context);
        this.h = n79Var;
        n79Var.f(R.raw.tsv_setup_mail, ds7.E1, ds7.E1, null);
        n79Var.setAutoRepeat(false);
        frameLayout.addView(n79Var, sye.e(ds7.E1, ds7.E1, 1));
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, sye.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                wt2.t(textView, 1, 18.0f);
                textView.setText(of6.M0(rl6Var.G != 3 ? 2131751077 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(ol.M(2.0f), 1.0f);
                addView(textView, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                ma6 ma6Var = new ma6(context, null);
                this.d = ma6Var;
                ma6Var.setTextSize(1, 14.0f);
                ma6Var.setGravity(17);
                ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
                ma6Var.setText(of6.M0(2131754435, null));
                addView(ma6Var, sye.t(-2, -2, 1, 32, 8, 32, 0));
                hz7 hz7Var = new hz7(context, null);
                this.a = hz7Var;
                hz7Var.setText(of6.M0(rl6Var.G != 3 ? 2131742351 : 2131742367, null));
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
                hz7Var.e(editTextBoldCursor);
                hz7Var.addView(editTextBoldCursor, sye.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 15));
                addView(hz7Var, sye.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.append((CharSequence) of6.M0(2131745036, null));
                textView2.setText(spannableStringBuilder);
                sl6 sl6Var = new sl6(context);
                this.f = sl6Var;
                addView(new Space(context), sye.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, sye.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(sl6Var, sye.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                sl6Var.setMeasureAfter(textView2);
                addView(frameLayout2, sye.o(-1, -2));
                xs9.b(frameLayout2);
                frameLayout2.setOnClickListener(new me5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, sye.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        wt2.t(textView3, 1, 18.0f);
        textView3.setText(of6.M0(rl6Var.G != 3 ? 2131751077 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView3, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        ma6 ma6Var2 = new ma6(context, null);
        this.d = ma6Var2;
        ma6Var2.setTextSize(1, 14.0f);
        ma6Var2.setGravity(17);
        ma6Var2.setLineSpacing(ol.M(2.0f), 1.0f);
        ma6Var2.setText(of6.M0(2131754435, null));
        addView(ma6Var2, sye.t(-2, -2, 1, 32, 8, 32, 0));
        hz7 hz7Var2 = new hz7(context, null);
        this.a = hz7Var2;
        hz7Var2.setText(of6.M0(rl6Var.G != 3 ? 2131742351 : 2131742367, null));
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
        hz7Var2.e(editTextBoldCursor2);
        hz7Var2.addView(editTextBoldCursor2, sye.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 15));
        addView(hz7Var2, sye.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.append((CharSequence) of6.M0(2131745036, null));
        textView22.setText(spannableStringBuilder2);
        sl6 sl6Var2 = new sl6(context);
        this.f = sl6Var2;
        addView(new Space(context), sye.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, sye.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(sl6Var2, sye.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        sl6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, sye.o(-1, -2));
        xs9.b(frameLayout22);
        frameLayout22.setOnClickListener(new me5(this, (byte) 23));
    }

    @Override // usa
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // usa
    public String getHeaderName() {
        return of6.M0(2131754434, "AddEmailTitle");
    }

    @Override // usa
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
        rl6 rl6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (rl6Var.G == 3) {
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
            i2 = ((e) rl6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new ea5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        rl6Var.B1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (rl6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) rl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new ea5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // usa
    public final void j() {
        ol.e3(new fk6(this, (byte) 0), rl6.A0);
    }

    @Override // usa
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

    @Override // usa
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

    @Override // usa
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
        hz7 hz7Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            hz7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        rl6.E1(hz7Var, true);
        postDelayed(new fk6(this, (byte) 1), 300L);
    }

    @Override // usa
    public final void updateColors() {
        int i = wtb.G6;
        this.c.setTextColor(wtb.w0(null, i, false));
        int w0 = wtb.w0(null, wtb.D6, false);
        ma6 ma6Var = this.d;
        ma6Var.setTextColor(w0);
        ma6Var.setLinkTextColor(wtb.w0(null, wtb.Xc, false));
        this.b.setTextColor(wtb.w0(null, i, false));
        this.e.setTextColor(wtb.w0(null, wtb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
