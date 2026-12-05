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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sk6 extends hua {
    public GoogleSignInAccount E;
    public final /* synthetic */ dm6 F;
    public final q08 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final ya6 d;
    public final TextView e;
    public final em6 f;
    public final x89 h;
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
    public sk6(dm6 dm6Var, Context context) {
        super(context);
        int i;
        this.F = dm6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        x89 x89Var = new x89(context);
        this.h = x89Var;
        x89Var.f(R.raw.tsv_setup_mail, rt7.E1, rt7.E1, null);
        x89Var.setAutoRepeat(false);
        frameLayout.addView(x89Var, j0f.e(rt7.E1, rt7.E1, 1));
        if (!pl.O1()) {
            Point point = pl.q;
            if (point.x <= point.y || pl.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, j0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                zt2.s(textView, 1, 18.0f);
                textView.setText(ag6.M0(dm6Var.G != 3 ? 2131751077 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(textView, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                ya6 ya6Var = new ya6(context, null);
                this.d = ya6Var;
                ya6Var.setTextSize(1, 14.0f);
                ya6Var.setGravity(17);
                ya6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                ya6Var.setText(ag6.M0(2131754435, null));
                addView(ya6Var, j0f.t(-2, -2, 1, 32, 8, 32, 0));
                q08 q08Var = new q08(context, null);
                this.a = q08Var;
                q08Var.setText(ag6.M0(dm6Var.G != 3 ? 2131742306 : 2131742322, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(pl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new st0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                q08Var.e(editTextBoldCursor);
                q08Var.addView(editTextBoldCursor, j0f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 14));
                addView(q08Var, j0f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                textView2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, pl.M(9.0f), pl.M(18.0f), pl.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new c03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) ag6.M0(2131744993, null));
                textView2.setText(spannableStringBuilder);
                em6 em6Var = new em6(context);
                this.f = em6Var;
                addView(new Space(context), j0f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, j0f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(em6Var, j0f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                em6Var.setMeasureAfter(textView2);
                addView(frameLayout2, j0f.o(-1, -2));
                du9.d(frameLayout2);
                frameLayout2.setOnClickListener(new ve5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, j0f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        zt2.s(textView3, 1, 18.0f);
        textView3.setText(ag6.M0(dm6Var.G != 3 ? 2131751077 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView3, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        ya6 ya6Var2 = new ya6(context, null);
        this.d = ya6Var2;
        ya6Var2.setTextSize(1, 14.0f);
        ya6Var2.setGravity(17);
        ya6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
        ya6Var2.setText(ag6.M0(2131754435, null));
        addView(ya6Var2, j0f.t(-2, -2, 1, 32, 8, 32, 0));
        q08 q08Var2 = new q08(context, null);
        this.a = q08Var2;
        q08Var2.setText(ag6.M0(dm6Var.G != 3 ? 2131742306 : 2131742322, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new st0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        q08Var2.e(editTextBoldCursor2);
        q08Var2.addView(editTextBoldCursor2, j0f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new s6(this, (byte) 14));
        addView(q08Var2, j0f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(pl.M(2.0f), 1.0f);
        textView22.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, pl.M(9.0f), pl.M(18.0f), pl.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new c03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) ag6.M0(2131744993, null));
        textView22.setText(spannableStringBuilder2);
        em6 em6Var2 = new em6(context);
        this.f = em6Var2;
        addView(new Space(context), j0f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, j0f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(em6Var2, j0f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        em6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, j0f.o(-1, -2));
        du9.d(frameLayout22);
        frameLayout22.setOnClickListener(new ve5(this, (byte) 23));
    }

    @Override // hua
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // hua
    public String getHeaderName() {
        return ag6.M0(2131754434, "AddEmailTitle");
    }

    @Override // hua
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
        dm6 dm6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (dm6Var.G == 3) {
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
            i2 = ((e) dm6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new oa5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        dm6Var.B1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (dm6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) dm6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new oa5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // hua
    public final void j() {
        pl.f3(new rk6(this, (byte) 0), dm6.A0);
    }

    @Override // hua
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

    @Override // hua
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

    @Override // hua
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
        q08 q08Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            q08Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        dm6.E1(q08Var, true);
        postDelayed(new rk6(this, (byte) 1), 300L);
    }

    @Override // hua
    public final void updateColors() {
        int i = lvb.G6;
        this.c.setTextColor(lvb.w0(null, i, false));
        int w0 = lvb.w0(null, lvb.D6, false);
        ya6 ya6Var = this.d;
        ya6Var.setTextColor(w0);
        ya6Var.setLinkTextColor(lvb.w0(null, lvb.Xc, false));
        this.b.setTextColor(lvb.w0(null, i, false));
        this.e.setTextColor(lvb.w0(null, lvb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
