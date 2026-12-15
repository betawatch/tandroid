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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dn6 extends vwa {
    public GoogleSignInAccount E;
    public final /* synthetic */ no6 F;
    public final b38 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final id6 d;
    public final TextView e;
    public final oo6 f;
    public final jb9 h;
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
    public dn6(no6 no6Var, Context context) {
        super(context);
        int i;
        this.F = no6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        jb9 jb9Var = new jb9(context);
        this.h = jb9Var;
        jb9Var.f(R.raw.tsv_setup_mail, uv7.E1, uv7.E1, null);
        jb9Var.setAutoRepeat(false);
        frameLayout.addView(jb9Var, l3f.e(uv7.E1, uv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, l3f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                zu2.r(textView, 1, 18.0f);
                textView.setText(ki6.M0(no6Var.G != 3 ? 2131751079 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, l3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                id6 id6Var = new id6(context, null);
                this.d = id6Var;
                id6Var.setTextSize(1, 14.0f);
                id6Var.setGravity(17);
                id6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                id6Var.setText(ki6.M0(2131754435, null));
                addView(id6Var, l3f.t(-2, -2, 1, 32, 8, 32, 0));
                b38 b38Var = new b38(context, null);
                this.a = b38Var;
                b38Var.setText(ki6.M0(no6Var.G != 3 ? 2131742264 : 2131742280, null));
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
                b38Var.e(editTextBoldCursor);
                b38Var.addView(editTextBoldCursor, l3f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
                addView(b38Var, l3f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.append((CharSequence) ki6.M0(2131744955, null));
                textView2.setText(spannableStringBuilder);
                oo6 oo6Var = new oo6(context);
                this.f = oo6Var;
                addView(new Space(context), l3f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, l3f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(oo6Var, l3f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                oo6Var.setMeasureAfter(textView2);
                addView(frameLayout2, l3f.o(-1, -2));
                en9.e(frameLayout2);
                frameLayout2.setOnClickListener(new tg5(this, (byte) 26));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, l3f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        zu2.r(textView3, 1, 18.0f);
        textView3.setText(ki6.M0(no6Var.G != 3 ? 2131751079 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, l3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        id6 id6Var2 = new id6(context, null);
        this.d = id6Var2;
        id6Var2.setTextSize(1, 14.0f);
        id6Var2.setGravity(17);
        id6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        id6Var2.setText(ki6.M0(2131754435, null));
        addView(id6Var2, l3f.t(-2, -2, 1, 32, 8, 32, 0));
        b38 b38Var2 = new b38(context, null);
        this.a = b38Var2;
        b38Var2.setText(ki6.M0(no6Var.G != 3 ? 2131742264 : 2131742280, null));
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
        b38Var2.e(editTextBoldCursor2);
        b38Var2.addView(editTextBoldCursor2, l3f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 16));
        addView(b38Var2, l3f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131744955, null));
        textView22.setText(spannableStringBuilder2);
        oo6 oo6Var2 = new oo6(context);
        this.f = oo6Var2;
        addView(new Space(context), l3f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, l3f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(oo6Var2, l3f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        oo6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, l3f.o(-1, -2));
        en9.e(frameLayout22);
        frameLayout22.setOnClickListener(new tg5(this, (byte) 26));
    }

    @Override // vwa
    public final boolean b() {
        return !this.F.k0;
    }

    @Override // vwa
    public String getHeaderName() {
        return ki6.M0(2131754434, "AddEmailTitle");
    }

    @Override // vwa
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
        no6 no6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (no6Var.G == 3) {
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
            i2 = ((e) no6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new zc5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        no6Var.C1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (no6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) no6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new zc5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // vwa
    public final void j() {
        bm.g3(new cn6(this, (byte) 0), no6.C0);
    }

    @Override // vwa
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

    @Override // vwa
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

    @Override // vwa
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
        b38 b38Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            b38Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        no6.F1(b38Var, true);
        postDelayed(new cn6(this, (byte) 1), 300L);
    }

    @Override // vwa
    public final void updateColors() {
        int i = gyb.A6;
        this.c.setTextColor(gyb.v0(null, i, false));
        int v0 = gyb.v0(null, gyb.x6, false);
        id6 id6Var = this.d;
        id6Var.setTextColor(v0);
        id6Var.setLinkTextColor(gyb.v0(null, gyb.Rc, false));
        this.b.setTextColor(gyb.v0(null, i, false));
        this.e.setTextColor(gyb.v0(null, gyb.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
