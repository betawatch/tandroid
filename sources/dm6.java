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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dm6 extends nva {
    public GoogleSignInAccount E;
    public final /* synthetic */ nn6 F;
    public final c28 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final ic6 d;
    public final TextView e;
    public final on6 f;
    public final la9 h;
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
    public dm6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        this.F = nn6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        la9 la9Var = new la9(context);
        this.h = la9Var;
        la9Var.f(R.raw.tsv_setup_mail, dv7.E1, dv7.E1, null);
        la9Var.setAutoRepeat(false);
        frameLayout.addView(la9Var, k1f.e(dv7.E1, dv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, k1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                lu2.s(textView, 1, 18.0f);
                textView.setText(kh6.M0(nn6Var.G != 3 ? 2131751078 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                ic6 ic6Var = new ic6(context, null);
                this.d = ic6Var;
                ic6Var.setTextSize(1, 14.0f);
                ic6Var.setGravity(17);
                ic6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                ic6Var.setText(kh6.M0(2131754435, null));
                addView(ic6Var, k1f.t(-2, -2, 1, 32, 8, 32, 0));
                c28 c28Var = new c28(context, null);
                this.a = c28Var;
                c28Var.setText(kh6.M0(nn6Var.G != 3 ? 2131742298 : 2131742314, null));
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
                c28Var.e(editTextBoldCursor);
                c28Var.addView(editTextBoldCursor, k1f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 15));
                addView(c28Var, k1f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.setSpan(new m03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) kh6.M0(2131744985, null));
                textView2.setText(spannableStringBuilder);
                on6 on6Var = new on6(context);
                this.f = on6Var;
                addView(new Space(context), k1f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, k1f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(on6Var, k1f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                on6Var.setMeasureAfter(textView2);
                addView(frameLayout2, k1f.o(-1, -2));
                kv9.d(frameLayout2);
                frameLayout2.setOnClickListener(new tf5(this, (byte) 25));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, k1f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        lu2.s(textView3, 1, 18.0f);
        textView3.setText(kh6.M0(nn6Var.G != 3 ? 2131751078 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        ic6 ic6Var2 = new ic6(context, null);
        this.d = ic6Var2;
        ic6Var2.setTextSize(1, 14.0f);
        ic6Var2.setGravity(17);
        ic6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        ic6Var2.setText(kh6.M0(2131754435, null));
        addView(ic6Var2, k1f.t(-2, -2, 1, 32, 8, 32, 0));
        c28 c28Var2 = new c28(context, null);
        this.a = c28Var2;
        c28Var2.setText(kh6.M0(nn6Var.G != 3 ? 2131742298 : 2131742314, null));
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
        c28Var2.e(editTextBoldCursor2);
        c28Var2.addView(editTextBoldCursor2, k1f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 15));
        addView(c28Var2, k1f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.setSpan(new m03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131744985, null));
        textView22.setText(spannableStringBuilder2);
        on6 on6Var2 = new on6(context);
        this.f = on6Var2;
        addView(new Space(context), k1f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, k1f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(on6Var2, k1f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        on6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, k1f.o(-1, -2));
        kv9.d(frameLayout22);
        frameLayout22.setOnClickListener(new tf5(this, (byte) 25));
    }

    @Override // nva
    public final boolean b() {
        return !this.F.k0;
    }

    @Override // nva
    public String getHeaderName() {
        return kh6.M0(2131754434, "AddEmailTitle");
    }

    @Override // nva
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
        nn6Var.B1(0, true);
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

    @Override // nva
    public final void j() {
        bm.g3(new cm6(this, (byte) 0), nn6.C0);
    }

    @Override // nva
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

    @Override // nva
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

    @Override // nva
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
        this.F.N1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        c28 c28Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            c28Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        nn6.E1(c28Var, true);
        postDelayed(new cm6(this, (byte) 1), 300L);
    }

    @Override // nva
    public final void updateColors() {
        int i = nwb.G6;
        this.c.setTextColor(nwb.x0(null, i, false));
        int x0 = nwb.x0(null, nwb.D6, false);
        ic6 ic6Var = this.d;
        ic6Var.setTextColor(x0);
        ic6Var.setLinkTextColor(nwb.x0(null, nwb.Xc, false));
        this.b.setTextColor(nwb.x0(null, i, false));
        this.e.setTextColor(nwb.x0(null, nwb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
