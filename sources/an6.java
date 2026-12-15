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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class an6 extends swa {
    public GoogleSignInAccount E;
    public final /* synthetic */ ko6 F;
    public final x28 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final fd6 d;
    public final TextView e;
    public final lo6 f;
    public final gb9 h;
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
    public an6(ko6 ko6Var, Context context) {
        super(context);
        int i;
        this.F = ko6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        gb9 gb9Var = new gb9(context);
        this.h = gb9Var;
        gb9Var.f(R.raw.tsv_setup_mail, rv7.E1, rv7.E1, null);
        gb9Var.setAutoRepeat(false);
        frameLayout.addView(gb9Var, h3f.e(rv7.E1, rv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, h3f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                zu2.r(textView, 1, 18.0f);
                textView.setText(hi6.M0(ko6Var.G != 3 ? 2131751079 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, h3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                fd6 fd6Var = new fd6(context, null);
                this.d = fd6Var;
                fd6Var.setTextSize(1, 14.0f);
                fd6Var.setGravity(17);
                fd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                fd6Var.setText(hi6.M0(2131754435, null));
                addView(fd6Var, h3f.t(-2, -2, 1, 32, 8, 32, 0));
                x28 x28Var = new x28(context, null);
                this.a = x28Var;
                x28Var.setText(hi6.M0(ko6Var.G != 3 ? 2131742264 : 2131742280, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                x28Var.e(editTextBoldCursor);
                x28Var.addView(editTextBoldCursor, h3f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
                addView(x28Var, h3f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.setSpan(new w03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) hi6.M0(2131744955, null));
                textView2.setText(spannableStringBuilder);
                lo6 lo6Var = new lo6(context);
                this.f = lo6Var;
                addView(new Space(context), h3f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, h3f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(lo6Var, h3f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                lo6Var.setMeasureAfter(textView2);
                addView(frameLayout2, h3f.o(-1, -2));
                bn9.e(frameLayout2);
                frameLayout2.setOnClickListener(new qg5(this, (byte) 26));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, h3f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        zu2.r(textView3, 1, 18.0f);
        textView3.setText(hi6.M0(ko6Var.G != 3 ? 2131751079 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, h3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        fd6 fd6Var2 = new fd6(context, null);
        this.d = fd6Var2;
        fd6Var2.setTextSize(1, 14.0f);
        fd6Var2.setGravity(17);
        fd6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        fd6Var2.setText(hi6.M0(2131754435, null));
        addView(fd6Var2, h3f.t(-2, -2, 1, 32, 8, 32, 0));
        x28 x28Var2 = new x28(context, null);
        this.a = x28Var2;
        x28Var2.setText(hi6.M0(ko6Var.G != 3 ? 2131742264 : 2131742280, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new cu0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        x28Var2.e(editTextBoldCursor2);
        x28Var2.addView(editTextBoldCursor2, h3f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 16));
        addView(x28Var2, h3f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.setSpan(new w03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) hi6.M0(2131744955, null));
        textView22.setText(spannableStringBuilder2);
        lo6 lo6Var2 = new lo6(context);
        this.f = lo6Var2;
        addView(new Space(context), h3f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, h3f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(lo6Var2, h3f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        lo6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, h3f.o(-1, -2));
        bn9.e(frameLayout22);
        frameLayout22.setOnClickListener(new qg5(this, (byte) 26));
    }

    @Override // swa
    public final boolean b() {
        return !this.F.k0;
    }

    @Override // swa
    public String getHeaderName() {
        return hi6.M0(2131754434, "AddEmailTitle");
    }

    @Override // swa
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
        ko6 ko6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (ko6Var.G == 3) {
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
            i2 = ((e) ko6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new wc5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        ko6Var.C1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (ko6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) ko6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new wc5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // swa
    public final void j() {
        bm.g3(new zm6(this, (byte) 0), ko6.C0);
    }

    @Override // swa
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

    @Override // swa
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

    @Override // swa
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
        this.F.O1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        x28 x28Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            x28Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        ko6.F1(x28Var, true);
        postDelayed(new zm6(this, (byte) 1), 300L);
    }

    @Override // swa
    public final void updateColors() {
        int i = cyb.A6;
        this.c.setTextColor(cyb.v0(null, i, false));
        int v0 = cyb.v0(null, cyb.x6, false);
        fd6 fd6Var = this.d;
        fd6Var.setTextColor(v0);
        fd6Var.setLinkTextColor(cyb.v0(null, cyb.Rc, false));
        this.b.setTextColor(cyb.v0(null, i, false));
        this.e.setTextColor(cyb.v0(null, cyb.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
