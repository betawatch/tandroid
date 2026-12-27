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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kt6 extends i5b {
    public GoogleSignInAccount H;
    public final /* synthetic */ vu6 I;
    public final y98 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final nj6 d;
    public final TextView e;
    public final wu6 f;
    public final ti9 h;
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
    public kt6(vu6 vu6Var, Context context) {
        super(context);
        int i;
        this.I = vu6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ti9 ti9Var = new ti9(context);
        this.h = ti9Var;
        ti9Var.f(R.raw.tsv_setup_mail, q28.E1, q28.E1, null);
        ti9Var.setAutoRepeat(false);
        frameLayout.addView(ti9Var, hyg.e(q28.E1, q28.E1, 1));
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, hyg.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                rw2.t(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(oo6.M0(vu6Var.J != 3 ? 2131751043 : 2131754434, null));
                byte b2 = 17;
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView, hyg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                nj6 nj6Var = new nj6(context, null);
                this.d = nj6Var;
                nj6Var.setTextSize(1, 14.0f);
                nj6Var.setGravity(17);
                nj6Var.setLineSpacing(an.M(2.0f), 1.0f);
                nj6Var.setText(oo6.M0(2131754435, null));
                addView(nj6Var, hyg.t(-2, -2, 1, 32, 8, 32, 0));
                y98 y98Var = new y98(context, null);
                this.a = y98Var;
                y98Var.setText(oo6.M0(vu6Var.J != 3 ? 2131742153 : 2131742169, null));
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
                y98Var.e(editTextBoldCursor);
                y98Var.addView(editTextBoldCursor, hyg.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, b2));
                addView(y98Var, hyg.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.setSpan(new u23(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) oo6.M0(2131744877, null));
                textView2.setText(spannableStringBuilder);
                wu6 wu6Var = new wu6(context);
                this.f = wu6Var;
                addView(new Space(context), hyg.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, hyg.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(wu6Var, hyg.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                wu6Var.setMeasureAfter(textView2);
                addView(frameLayout2, hyg.o(-1, -2));
                sg8.o(frameLayout2);
                frameLayout2.setOnClickListener(new s75(this, (byte) 29));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, hyg.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        rw2.t(textView3, 1, 18.0f);
        byte b3 = 3;
        textView3.setText(oo6.M0(vu6Var.J != 3 ? 2131751043 : 2131754434, null));
        byte b22 = 17;
        textView3.setGravity(17);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView3, hyg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        nj6 nj6Var2 = new nj6(context, null);
        this.d = nj6Var2;
        nj6Var2.setTextSize(1, 14.0f);
        nj6Var2.setGravity(17);
        nj6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        nj6Var2.setText(oo6.M0(2131754435, null));
        addView(nj6Var2, hyg.t(-2, -2, 1, 32, 8, 32, 0));
        y98 y98Var2 = new y98(context, null);
        this.a = y98Var2;
        y98Var2.setText(oo6.M0(vu6Var.J != 3 ? 2131742153 : 2131742169, null));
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
        y98Var2.e(editTextBoldCursor2);
        y98Var2.addView(editTextBoldCursor2, hyg.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, b22));
        addView(y98Var2, hyg.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.setSpan(new u23(b3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) oo6.M0(2131744877, null));
        textView22.setText(spannableStringBuilder2);
        wu6 wu6Var2 = new wu6(context);
        this.f = wu6Var2;
        addView(new Space(context), hyg.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, hyg.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(wu6Var2, hyg.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        wu6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, hyg.o(-1, -2));
        sg8.o(frameLayout22);
        frameLayout22.setOnClickListener(new s75(this, (byte) 29));
    }

    @Override // i5b
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // i5b
    public String getHeaderName() {
        return oo6.M0(2131754434, "AddEmailTitle");
    }

    @Override // i5b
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
        vu6 vu6Var = this.I;
        if (googleSignInAccount2 != null) {
            fuc fucVar = new fuc();
            if (vu6Var.J == 3) {
                fucVar.purpose = new m1c((byte) 0);
            } else {
                n1c n1cVar = new n1c();
                n1cVar.phone_number = this.x;
                n1cVar.phone_code_hash = this.y;
                fucVar.purpose = n1cVar;
            }
            k1c k1cVar = new k1c();
            k1cVar.token = this.H.b;
            fucVar.verification = k1cVar;
            this.H = null;
            i2 = ((e) vu6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(fucVar, new oi5(this, bundle, fucVar, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        vu6Var.R1(0, true);
        vsc vscVar = new vsc();
        if (vu6Var.J == 3) {
            vscVar.purpose = new m1c((byte) 0);
        } else {
            n1c n1cVar2 = new n1c();
            n1cVar2.phone_number = this.x;
            n1cVar2.phone_code_hash = this.y;
            vscVar.purpose = n1cVar2;
        }
        vscVar.email = obj;
        i = ((e) vu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(vscVar, new oi5(this, bundle, vscVar, (byte) 9), 10);
    }

    @Override // i5b
    public final void j() {
        an.i3(new jt6(this, (byte) 0), vu6.G0);
    }

    @Override // i5b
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

    @Override // i5b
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

    @Override // i5b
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
        y98 y98Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            y98Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        vu6.U1(y98Var, true);
        postDelayed(new jt6(this, (byte) 1), 300L);
    }

    @Override // i5b
    public final void updateColors() {
        int i = fqd.A6;
        this.c.setTextColor(fqd.v0(null, i, false));
        int v0 = fqd.v0(null, fqd.x6, false);
        nj6 nj6Var = this.d;
        nj6Var.setTextColor(v0);
        nj6Var.setLinkTextColor(fqd.v0(null, fqd.Rc, false));
        this.b.setTextColor(fqd.v0(null, i, false));
        this.e.setTextColor(fqd.v0(null, fqd.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
