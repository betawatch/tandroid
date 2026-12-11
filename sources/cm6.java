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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cm6 extends hva {
    public GoogleSignInAccount E;
    public final /* synthetic */ nn6 F;
    public final r18 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final hc6 d;
    public final TextView e;
    public final on6 f;
    public final ca9 h;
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
    public cm6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        this.F = nn6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ca9 ca9Var = new ca9(context);
        this.h = ca9Var;
        ca9Var.f(R.raw.tsv_setup_mail, ru7.E1, ru7.E1, null);
        ca9Var.setAutoRepeat(false);
        frameLayout.addView(ca9Var, b1f.e(ru7.E1, ru7.E1, 1));
        if (!am.P1()) {
            Point point = am.q;
            if (point.x <= point.y || am.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, b1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                ku2.s(textView, 1, 18.0f);
                textView.setText(jh6.M0(nn6Var.G != 3 ? 2131751079 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(am.M(2.0f), 1.0f);
                addView(textView, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                hc6 hc6Var = new hc6(context, null);
                this.d = hc6Var;
                hc6Var.setTextSize(1, 14.0f);
                hc6Var.setGravity(17);
                hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
                hc6Var.setText(jh6.M0(2131754435, null));
                addView(hc6Var, b1f.t(-2, -2, 1, 32, 8, 32, 0));
                r18 r18Var = new r18(context, null);
                this.a = r18Var;
                r18Var.setText(jh6.M0(nn6Var.G != 3 ? 2131742284 : 2131742300, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(am.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                r18Var.e(editTextBoldCursor);
                r18Var.addView(editTextBoldCursor, b1f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
                addView(r18Var, b1f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(am.M(2.0f), 1.0f);
                textView2.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, am.M(9.0f), am.M(18.0f), am.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new j03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) jh6.M0(2131744971, null));
                textView2.setText(spannableStringBuilder);
                on6 on6Var = new on6(context);
                this.f = on6Var;
                addView(new Space(context), b1f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, b1f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(on6Var, b1f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                on6Var.setMeasureAfter(textView2);
                addView(frameLayout2, b1f.o(-1, -2));
                op9.d(frameLayout2);
                frameLayout2.setOnClickListener(new tf5(this, (byte) 26));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, b1f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        ku2.s(textView3, 1, 18.0f);
        textView3.setText(jh6.M0(nn6Var.G != 3 ? 2131751079 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView3, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        hc6 hc6Var2 = new hc6(context, null);
        this.d = hc6Var2;
        hc6Var2.setTextSize(1, 14.0f);
        hc6Var2.setGravity(17);
        hc6Var2.setLineSpacing(am.M(2.0f), 1.0f);
        hc6Var2.setText(jh6.M0(2131754435, null));
        addView(hc6Var2, b1f.t(-2, -2, 1, 32, 8, 32, 0));
        r18 r18Var2 = new r18(context, null);
        this.a = r18Var2;
        r18Var2.setText(jh6.M0(nn6Var.G != 3 ? 2131742284 : 2131742300, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(am.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new cu0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        r18Var2.e(editTextBoldCursor2);
        r18Var2.addView(editTextBoldCursor2, b1f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 16));
        addView(r18Var2, b1f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(am.M(2.0f), 1.0f);
        textView22.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, am.M(9.0f), am.M(18.0f), am.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new j03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131744971, null));
        textView22.setText(spannableStringBuilder2);
        on6 on6Var2 = new on6(context);
        this.f = on6Var2;
        addView(new Space(context), b1f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, b1f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(on6Var2, b1f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        on6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, b1f.o(-1, -2));
        op9.d(frameLayout22);
        frameLayout22.setOnClickListener(new tf5(this, (byte) 26));
    }

    @Override // hva
    public final boolean b() {
        return !this.F.k0;
    }

    @Override // hva
    public String getHeaderName() {
        return jh6.M0(2131754434, "AddEmailTitle");
    }

    @Override // hva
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
        nn6 nn6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (nn6Var.G == 3) {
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
            i2 = ((e) nn6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new zb5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        nn6Var.C1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (nn6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) nn6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new zb5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // hva
    public final void j() {
        am.g3(new bm6(this, (byte) 0), nn6.C0);
    }

    @Override // hva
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

    @Override // hva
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

    @Override // hva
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
        r18 r18Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            r18Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        nn6.F1(r18Var, true);
        postDelayed(new bm6(this, (byte) 1), 300L);
    }

    @Override // hva
    public final void updateColors() {
        int i = jwb.G6;
        this.c.setTextColor(jwb.x0(null, i, false));
        int x0 = jwb.x0(null, jwb.D6, false);
        hc6 hc6Var = this.d;
        hc6Var.setTextColor(x0);
        hc6Var.setLinkTextColor(jwb.x0(null, jwb.Xc, false));
        this.b.setTextColor(jwb.x0(null, i, false));
        this.e.setTextColor(jwb.x0(null, jwb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
