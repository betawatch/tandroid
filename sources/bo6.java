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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bo6 extends axa {
    public GoogleSignInAccount H;
    public final /* synthetic */ kp6 I;
    public final w48 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final od6 d;
    public final TextView e;
    public final lp6 f;
    public final lc9 h;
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
    public bo6(kp6 kp6Var, Context context) {
        super(context);
        int i;
        this.I = kp6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        lc9 lc9Var = new lc9(context);
        this.h = lc9Var;
        lc9Var.f(R.raw.tsv_setup_mail, ex7.E1, ex7.E1, null);
        lc9Var.setAutoRepeat(false);
        frameLayout.addView(lc9Var, euh.e(ex7.E1, ex7.E1, 1));
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, euh.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                eu2.t(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(fj6.M0(kp6Var.J != 3 ? 2131751043 : 2131754434, null));
                byte b2 = 17;
                textView.setGravity(17);
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                od6 od6Var = new od6(context, null);
                this.d = od6Var;
                od6Var.setTextSize(1, 14.0f);
                od6Var.setGravity(17);
                od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                od6Var.setText(fj6.M0(2131754435, null));
                addView(od6Var, euh.t(-2, -2, 1, 32, 8, 32, 0));
                w48 w48Var = new w48(context, null);
                this.a = w48Var;
                w48Var.setText(fj6.M0(kp6Var.J != 3 ? 2131742118 : 2131742134, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(nm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                w48Var.e(editTextBoldCursor);
                w48Var.addView(editTextBoldCursor, euh.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new s6(this, b2));
                addView(w48Var, euh.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, nm.M(9.0f), nm.M(18.0f), nm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new c03(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) fj6.M0(2131744844, null));
                textView2.setText(spannableStringBuilder);
                lp6 lp6Var = new lp6(context);
                this.f = lp6Var;
                addView(new Space(context), euh.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, euh.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(lp6Var, euh.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                lp6Var.setMeasureAfter(textView2);
                addView(frameLayout2, euh.o(-1, -2));
                cc7.b(frameLayout2);
                frameLayout2.setOnClickListener(new t35(this, (byte) 29));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, euh.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        eu2.t(textView3, 1, 18.0f);
        byte b3 = 3;
        textView3.setText(fj6.M0(kp6Var.J != 3 ? 2131751043 : 2131754434, null));
        byte b22 = 17;
        textView3.setGravity(17);
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView3, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        od6 od6Var2 = new od6(context, null);
        this.d = od6Var2;
        od6Var2.setTextSize(1, 14.0f);
        od6Var2.setGravity(17);
        od6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        od6Var2.setText(fj6.M0(2131754435, null));
        addView(od6Var2, euh.t(-2, -2, 1, 32, 8, 32, 0));
        w48 w48Var2 = new w48(context, null);
        this.a = w48Var2;
        w48Var2.setText(fj6.M0(kp6Var.J != 3 ? 2131742118 : 2131742134, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(nm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new lu0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        w48Var2.e(editTextBoldCursor2);
        w48Var2.addView(editTextBoldCursor2, euh.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new s6(this, b22));
        addView(w48Var2, euh.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        textView22.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, nm.M(9.0f), nm.M(18.0f), nm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new c03(b3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131744844, null));
        textView22.setText(spannableStringBuilder2);
        lp6 lp6Var2 = new lp6(context);
        this.f = lp6Var2;
        addView(new Space(context), euh.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, euh.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(lp6Var2, euh.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        lp6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, euh.o(-1, -2));
        cc7.b(frameLayout22);
        frameLayout22.setOnClickListener(new t35(this, (byte) 29));
    }

    @Override // axa
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131754434, "AddEmailTitle");
    }

    @Override // axa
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
        kp6 kp6Var = this.I;
        if (googleSignInAccount2 != null) {
            nqd nqdVar = new nqd();
            if (kp6Var.J == 3) {
                nqdVar.purpose = new p1c((byte) 0);
            } else {
                q1c q1cVar = new q1c();
                q1cVar.phone_number = this.x;
                q1cVar.phone_code_hash = this.y;
                nqdVar.purpose = q1cVar;
            }
            n1c n1cVar = new n1c();
            n1cVar.token = this.H.b;
            nqdVar.verification = n1cVar;
            this.H = null;
            i2 = ((e) kp6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(nqdVar, new oe5(this, bundle, nqdVar, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        kp6Var.R1(0, true);
        dpd dpdVar = new dpd();
        if (kp6Var.J == 3) {
            dpdVar.purpose = new p1c((byte) 0);
        } else {
            q1c q1cVar2 = new q1c();
            q1cVar2.phone_number = this.x;
            q1cVar2.phone_code_hash = this.y;
            dpdVar.purpose = q1cVar2;
        }
        dpdVar.email = obj;
        i = ((e) kp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(dpdVar, new oe5(this, bundle, dpdVar, (byte) 9), 10);
    }

    @Override // axa
    public final void j() {
        nm.i3(new zn6(this, (byte) 0), kp6.G0);
    }

    @Override // axa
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

    @Override // axa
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

    @Override // axa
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
        w48 w48Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            w48Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        kp6.U1(w48Var, true);
        postDelayed(new zn6(this, (byte) 1), 300L);
    }

    @Override // axa
    public final void updateColors() {
        int i = yle.A6;
        this.c.setTextColor(yle.v0(null, i, false));
        int v0 = yle.v0(null, yle.x6, false);
        od6 od6Var = this.d;
        od6Var.setTextColor(v0);
        od6Var.setLinkTextColor(yle.v0(null, yle.Rc, false));
        this.b.setTextColor(yle.v0(null, i, false));
        this.e.setTextColor(yle.v0(null, yle.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
