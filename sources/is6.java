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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class is6 extends r4b {
    public GoogleSignInAccount H;
    public final /* synthetic */ ut6 I;
    public final l98 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final mi6 d;
    public final TextView e;
    public final vt6 f;
    public final ei9 h;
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
    public is6(ut6 ut6Var, Context context) {
        super(context);
        int i;
        this.I = ut6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ei9 ei9Var = new ei9(context);
        this.h = ei9Var;
        ei9Var.f(R.raw.tsv_setup_mail, v18.E1, v18.E1, null);
        ei9Var.setAutoRepeat(false);
        frameLayout.addView(ei9Var, zdf.e(v18.E1, v18.E1, 1));
        if (!cm.P1()) {
            Point point = cm.q;
            if (point.x <= point.y || cm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, zdf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                xv2.t(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(on6.M0(ut6Var.J != 3 ? 2131751079 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(cm.M(2.0f), 1.0f);
                addView(textView, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                mi6 mi6Var = new mi6(context, null);
                this.d = mi6Var;
                mi6Var.setTextSize(1, 14.0f);
                mi6Var.setGravity(17);
                mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
                mi6Var.setText(on6.M0(2131754435, null));
                addView(mi6Var, zdf.t(-2, -2, 1, 32, 8, 32, 0));
                l98 l98Var = new l98(context, null);
                this.a = l98Var;
                l98Var.setText(on6.M0(ut6Var.J != 3 ? 2131742226 : 2131742242, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(cm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new qu0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                l98Var.e(editTextBoldCursor);
                l98Var.addView(editTextBoldCursor, zdf.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
                addView(l98Var, zdf.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(cm.M(2.0f), 1.0f);
                textView2.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, cm.M(9.0f), cm.M(18.0f), cm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new b23(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) on6.M0(2131744919, null));
                textView2.setText(spannableStringBuilder);
                vt6 vt6Var = new vt6(context);
                this.f = vt6Var;
                addView(new Space(context), zdf.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, zdf.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(vt6Var, zdf.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                vt6Var.setMeasureAfter(textView2);
                addView(frameLayout2, zdf.o(-1, -2));
                e29.w(frameLayout2);
                frameLayout2.setOnClickListener(new ck5(this, (byte) 27));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, zdf.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        xv2.t(textView3, 1, 18.0f);
        byte b2 = 3;
        textView3.setText(on6.M0(ut6Var.J != 3 ? 2131751079 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView3, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        mi6 mi6Var2 = new mi6(context, null);
        this.d = mi6Var2;
        mi6Var2.setTextSize(1, 14.0f);
        mi6Var2.setGravity(17);
        mi6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
        mi6Var2.setText(on6.M0(2131754435, null));
        addView(mi6Var2, zdf.t(-2, -2, 1, 32, 8, 32, 0));
        l98 l98Var2 = new l98(context, null);
        this.a = l98Var2;
        l98Var2.setText(on6.M0(ut6Var.J != 3 ? 2131742226 : 2131742242, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(cm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new qu0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        l98Var2.e(editTextBoldCursor2);
        l98Var2.addView(editTextBoldCursor2, zdf.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 16));
        addView(l98Var2, zdf.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(cm.M(2.0f), 1.0f);
        textView22.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, cm.M(9.0f), cm.M(18.0f), cm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new b23(b2), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) on6.M0(2131744919, null));
        textView22.setText(spannableStringBuilder2);
        vt6 vt6Var2 = new vt6(context);
        this.f = vt6Var2;
        addView(new Space(context), zdf.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, zdf.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(vt6Var2, zdf.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        vt6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, zdf.o(-1, -2));
        e29.w(frameLayout22);
        frameLayout22.setOnClickListener(new ck5(this, (byte) 27));
    }

    @Override // r4b
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // r4b
    public String getHeaderName() {
        return on6.M0(2131754434, "AddEmailTitle");
    }

    @Override // r4b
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
        ut6 ut6Var = this.I;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (ut6Var.J == 3) {
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            } else {
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.x;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.y;
                verifyemail.purpose = tL_emailVerifyPurposeLoginSetup;
            }
            TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
            tL_emailVerificationGoogle.token = this.H.b;
            verifyemail.verification = tL_emailVerificationGoogle;
            this.H = null;
            i2 = ((e) ut6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new sh5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        ut6Var.J1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (ut6Var.J == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) ut6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new sh5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // r4b
    public final void j() {
        cm.g3(new hs6(this, (byte) 0), ut6.F0);
    }

    @Override // r4b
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

    @Override // r4b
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

    @Override // r4b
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
        this.I.V1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        l98 l98Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            l98Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        ut6.M1(l98Var, true);
        postDelayed(new hs6(this, (byte) 1), 300L);
    }

    @Override // r4b
    public final void updateColors() {
        int i = j6c.A6;
        this.c.setTextColor(j6c.v0(null, i, false));
        int v0 = j6c.v0(null, j6c.x6, false);
        mi6 mi6Var = this.d;
        mi6Var.setTextColor(v0);
        mi6Var.setLinkTextColor(j6c.v0(null, j6c.Rc, false));
        this.b.setTextColor(j6c.v0(null, i, false));
        this.e.setTextColor(j6c.v0(null, j6c.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
