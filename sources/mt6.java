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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mt6 extends h6b {
    public GoogleSignInAccount H;
    public final /* synthetic */ xu6 I;
    public final wa8 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final pj6 d;
    public final TextView e;
    public final yu6 f;
    public final tj9 h;
    public Bundle n;
    public boolean r;
    public String s;
    public String w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mt6(xu6 xu6Var, Context context) {
        super(context);
        int i;
        this.I = xu6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        tj9 tj9Var = new tj9(context);
        this.h = tj9Var;
        tj9Var.f(R.raw.tsv_setup_mail, e38.E1, e38.E1, null);
        tj9Var.setAutoRepeat(false);
        frameLayout.addView(tj9Var, tzg.e(e38.E1, e38.E1, 1));
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, tzg.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                sw2.t(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(qo6.M0(xu6Var.J != 3 ? 2131751043 : 2131754434, null));
                byte b2 = 17;
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                pj6 pj6Var = new pj6(context, null);
                this.d = pj6Var;
                pj6Var.setTextSize(1, 14.0f);
                pj6Var.setGravity(17);
                pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
                pj6Var.setText(qo6.M0(2131754435, null));
                addView(pj6Var, tzg.t(-2, -2, 1, 32, 8, 32, 0));
                wa8 wa8Var = new wa8(context, null);
                this.a = wa8Var;
                wa8Var.setText(qo6.M0(xu6Var.J != 3 ? 2131742153 : 2131742169, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(an.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new lv0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                wa8Var.e(editTextBoldCursor);
                wa8Var.addView(editTextBoldCursor, tzg.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, b2));
                addView(wa8Var, tzg.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                textView2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, an.M(9.0f), an.M(18.0f), an.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new v23(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) qo6.M0(2131744877, null));
                textView2.setText(spannableStringBuilder);
                yu6 yu6Var = new yu6(context);
                this.f = yu6Var;
                addView(new Space(context), tzg.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, tzg.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(yu6Var, tzg.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                yu6Var.setMeasureAfter(textView2);
                addView(frameLayout2, tzg.o(-1, -2));
                sh8.o(frameLayout2);
                frameLayout2.setOnClickListener(new t75(this, (byte) 29));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, tzg.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        sw2.t(textView3, 1, 18.0f);
        byte b3 = 3;
        textView3.setText(qo6.M0(xu6Var.J != 3 ? 2131751043 : 2131754434, null));
        byte b22 = 17;
        textView3.setGravity(17);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView3, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        pj6 pj6Var2 = new pj6(context, null);
        this.d = pj6Var2;
        pj6Var2.setTextSize(1, 14.0f);
        pj6Var2.setGravity(17);
        pj6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        pj6Var2.setText(qo6.M0(2131754435, null));
        addView(pj6Var2, tzg.t(-2, -2, 1, 32, 8, 32, 0));
        wa8 wa8Var2 = new wa8(context, null);
        this.a = wa8Var2;
        wa8Var2.setText(qo6.M0(xu6Var.J != 3 ? 2131742153 : 2131742169, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(an.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new lv0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        wa8Var2.e(editTextBoldCursor2);
        wa8Var2.addView(editTextBoldCursor2, tzg.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, b22));
        addView(wa8Var2, tzg.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(an.M(2.0f), 1.0f);
        textView22.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, an.M(9.0f), an.M(18.0f), an.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new v23(b3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131744877, null));
        textView22.setText(spannableStringBuilder2);
        yu6 yu6Var2 = new yu6(context);
        this.f = yu6Var2;
        addView(new Space(context), tzg.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, tzg.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(yu6Var2, tzg.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        yu6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, tzg.o(-1, -2));
        sh8.o(frameLayout22);
        frameLayout22.setOnClickListener(new t75(this, (byte) 29));
    }

    @Override // h6b
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // h6b
    public String getHeaderName() {
        return qo6.M0(2131754434, "AddEmailTitle");
    }

    @Override // h6b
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
        xu6 xu6Var = this.I;
        if (googleSignInAccount2 != null) {
            nvc nvcVar = new nvc();
            if (xu6Var.J == 3) {
                nvcVar.purpose = new t2c((byte) 0);
            } else {
                u2c u2cVar = new u2c();
                u2cVar.phone_number = this.x;
                u2cVar.phone_code_hash = this.y;
                nvcVar.purpose = u2cVar;
            }
            r2c r2cVar = new r2c();
            r2cVar.token = this.H.b;
            nvcVar.verification = r2cVar;
            this.H = null;
            i2 = ((e) xu6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(nvcVar, new qi5(this, bundle, nvcVar, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        xu6Var.R1(0, true);
        duc ducVar = new duc();
        if (xu6Var.J == 3) {
            ducVar.purpose = new t2c((byte) 0);
        } else {
            u2c u2cVar2 = new u2c();
            u2cVar2.phone_number = this.x;
            u2cVar2.phone_code_hash = this.y;
            ducVar.purpose = u2cVar2;
        }
        ducVar.email = obj;
        i = ((e) xu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(ducVar, new qi5(this, bundle, ducVar, (byte) 9), 10);
    }

    @Override // h6b
    public final void j() {
        an.i3(new lt6(this, (byte) 0), xu6.G0);
    }

    @Override // h6b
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

    @Override // h6b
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

    @Override // h6b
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
        this.I.d2(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        wa8 wa8Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            wa8Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        xu6.U1(wa8Var, true);
        postDelayed(new lt6(this, (byte) 1), 300L);
    }

    @Override // h6b
    public final void updateColors() {
        int i = ord.A6;
        this.c.setTextColor(ord.v0(null, i, false));
        int v0 = ord.v0(null, ord.x6, false);
        pj6 pj6Var = this.d;
        pj6Var.setTextColor(v0);
        pj6Var.setLinkTextColor(ord.v0(null, ord.Rc, false));
        this.b.setTextColor(ord.v0(null, i, false));
        this.e.setTextColor(ord.v0(null, ord.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
