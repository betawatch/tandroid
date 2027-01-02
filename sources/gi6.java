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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gi6 extends mla {
    public GoogleSignInAccount H;
    public final /* synthetic */ pj6 I;
    public final wx7 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final x76 d;
    public final TextView e;
    public final qj6 f;
    public final p39 h;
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
    public gi6(pj6 pj6Var, Context context) {
        super(context);
        int i;
        this.I = pj6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        p39 p39Var = new p39(context);
        this.h = p39Var;
        p39Var.f(R.raw.tsv_setup_mail, jq7.E1, jq7.E1, null);
        p39Var.setAutoRepeat(false);
        frameLayout.addView(p39Var, f2i.e(jq7.E1, jq7.E1, 1));
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, f2i.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                sr2.s(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(md6.M0(pj6Var.J != 3 ? 2131751043 : 2131754434, null));
                byte b2 = 17;
                textView.setGravity(17);
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(textView, f2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                x76 x76Var = new x76(context, null);
                this.d = x76Var;
                x76Var.setTextSize(1, 14.0f);
                x76Var.setGravity(17);
                x76Var.setLineSpacing(pm.M(2.0f), 1.0f);
                x76Var.setText(md6.M0(2131754435, null));
                addView(x76Var, f2i.t(-2, -2, 1, 32, 8, 32, 0));
                wx7 wx7Var = new wx7(context, null);
                this.a = wx7Var;
                wx7Var.setText(md6.M0(pj6Var.J != 3 ? 2131742054 : 2131742070, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(pm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                wx7Var.e(editTextBoldCursor);
                wx7Var.addView(editTextBoldCursor, f2i.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new u6(this, b2));
                addView(wx7Var, f2i.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, pm.M(9.0f), pm.M(18.0f), pm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new nx2(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) md6.M0(2131744844, null));
                textView2.setText(spannableStringBuilder);
                qj6 qj6Var = new qj6(context);
                this.f = qj6Var;
                addView(new Space(context), f2i.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, f2i.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(qj6Var, f2i.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                qj6Var.setMeasureAfter(textView2);
                addView(frameLayout2, f2i.o(-1, -2));
                mlf.b(frameLayout2);
                frameLayout2.setOnClickListener(new gz4(this, (byte) 29));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, f2i.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        sr2.s(textView3, 1, 18.0f);
        byte b3 = 3;
        textView3.setText(md6.M0(pj6Var.J != 3 ? 2131751043 : 2131754434, null));
        byte b22 = 17;
        textView3.setGravity(17);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView3, f2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        x76 x76Var2 = new x76(context, null);
        this.d = x76Var2;
        x76Var2.setTextSize(1, 14.0f);
        x76Var2.setGravity(17);
        x76Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        x76Var2.setText(md6.M0(2131754435, null));
        addView(x76Var2, f2i.t(-2, -2, 1, 32, 8, 32, 0));
        wx7 wx7Var2 = new wx7(context, null);
        this.a = wx7Var2;
        wx7Var2.setText(md6.M0(pj6Var.J != 3 ? 2131742054 : 2131742070, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new xt0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        wx7Var2.e(editTextBoldCursor2);
        wx7Var2.addView(editTextBoldCursor2, f2i.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new u6(this, b22));
        addView(wx7Var2, f2i.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(pm.M(2.0f), 1.0f);
        textView22.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, pm.M(9.0f), pm.M(18.0f), pm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new nx2(b3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) md6.M0(2131744844, null));
        textView22.setText(spannableStringBuilder2);
        qj6 qj6Var2 = new qj6(context);
        this.f = qj6Var2;
        addView(new Space(context), f2i.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, f2i.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(qj6Var2, f2i.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        qj6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, f2i.o(-1, -2));
        mlf.b(frameLayout22);
        frameLayout22.setOnClickListener(new gz4(this, (byte) 29));
    }

    @Override // mla
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // mla
    public String getHeaderName() {
        return md6.M0(2131754434, "AddEmailTitle");
    }

    @Override // mla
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
        pj6 pj6Var = this.I;
        if (googleSignInAccount2 != null) {
            uzd uzdVar = new uzd();
            if (pj6Var.J == 3) {
                uzdVar.purpose = new ktb((byte) 0);
            } else {
                ltb ltbVar = new ltb();
                ltbVar.phone_number = this.x;
                ltbVar.phone_code_hash = this.y;
                uzdVar.purpose = ltbVar;
            }
            itb itbVar = new itb();
            itbVar.token = this.H.b;
            uzdVar.verification = itbVar;
            this.H = null;
            i2 = ((e) pj6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(uzdVar, new y95(this, bundle, uzdVar, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        pj6Var.R1(0, true);
        kyd kydVar = new kyd();
        if (pj6Var.J == 3) {
            kydVar.purpose = new ktb((byte) 0);
        } else {
            ltb ltbVar2 = new ltb();
            ltbVar2.phone_number = this.x;
            ltbVar2.phone_code_hash = this.y;
            kydVar.purpose = ltbVar2;
        }
        kydVar.email = obj;
        i = ((e) pj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(kydVar, new y95(this, bundle, kydVar, (byte) 9), 10);
    }

    @Override // mla
    public final void j() {
        pm.i3(new ei6(this, (byte) 0), pj6.G0);
    }

    @Override // mla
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

    @Override // mla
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

    @Override // mla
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
        wx7 wx7Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            wx7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        pj6.U1(wx7Var, true);
        postDelayed(new ei6(this, (byte) 1), 300L);
    }

    @Override // mla
    public final void updateColors() {
        int i = eve.A6;
        this.c.setTextColor(eve.v0(null, i, false));
        int v0 = eve.v0(null, eve.x6, false);
        x76 x76Var = this.d;
        x76Var.setTextColor(v0);
        x76Var.setLinkTextColor(eve.v0(null, eve.Rc, false));
        this.b.setTextColor(eve.v0(null, i, false));
        this.e.setTextColor(eve.v0(null, eve.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
