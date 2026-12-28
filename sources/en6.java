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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class en6 extends fva {
    public GoogleSignInAccount H;
    public final /* synthetic */ po6 I;
    public final f38 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final kd6 d;
    public final TextView e;
    public final qo6 f;
    public final sa9 h;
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
    public en6(po6 po6Var, Context context) {
        super(context);
        int i;
        this.I = po6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        sa9 sa9Var = new sa9(context);
        this.h = sa9Var;
        sa9Var.f(R.raw.tsv_setup_mail, yv7.E1, yv7.E1, null);
        sa9Var.setAutoRepeat(false);
        frameLayout.addView(sa9Var, nqh.e(yv7.E1, yv7.E1, 1));
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, nqh.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                du2.t(textView, 1, 18.0f);
                byte b = 3;
                textView.setText(ki6.M0(po6Var.J != 3 ? 2131751043 : 2131754434, null));
                byte b2 = 17;
                textView.setGravity(17);
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView, nqh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                kd6 kd6Var = new kd6(context, null);
                this.d = kd6Var;
                kd6Var.setTextSize(1, 14.0f);
                kd6Var.setGravity(17);
                kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                kd6Var.setText(ki6.M0(2131754435, null));
                addView(kd6Var, nqh.t(-2, -2, 1, 32, 8, 32, 0));
                f38 f38Var = new f38(context, null);
                this.a = f38Var;
                f38Var.setText(ki6.M0(po6Var.J != 3 ? 2131742153 : 2131742169, null));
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
                f38Var.e(editTextBoldCursor);
                f38Var.addView(editTextBoldCursor, nqh.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new s6(this, b2));
                addView(f38Var, nqh.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
                spannableStringBuilder.setSpan(new a03(b), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(2131744877, null));
                textView2.setText(spannableStringBuilder);
                qo6 qo6Var = new qo6(context);
                this.f = qo6Var;
                addView(new Space(context), nqh.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, nqh.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(qo6Var, nqh.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                qo6Var.setMeasureAfter(textView2);
                addView(frameLayout2, nqh.o(-1, -2));
                wa7.b(frameLayout2);
                frameLayout2.setOnClickListener(new s35(this, (byte) 29));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, nqh.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        du2.t(textView3, 1, 18.0f);
        byte b3 = 3;
        textView3.setText(ki6.M0(po6Var.J != 3 ? 2131751043 : 2131754434, null));
        byte b22 = 17;
        textView3.setGravity(17);
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView3, nqh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        kd6 kd6Var2 = new kd6(context, null);
        this.d = kd6Var2;
        kd6Var2.setTextSize(1, 14.0f);
        kd6Var2.setGravity(17);
        kd6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        kd6Var2.setText(ki6.M0(2131754435, null));
        addView(kd6Var2, nqh.t(-2, -2, 1, 32, 8, 32, 0));
        f38 f38Var2 = new f38(context, null);
        this.a = f38Var2;
        f38Var2.setText(ki6.M0(po6Var.J != 3 ? 2131742153 : 2131742169, null));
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
        f38Var2.e(editTextBoldCursor2);
        f38Var2.addView(editTextBoldCursor2, nqh.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new s6(this, b22));
        addView(f38Var2, nqh.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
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
        spannableStringBuilder2.setSpan(new a03(b3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131744877, null));
        textView22.setText(spannableStringBuilder2);
        qo6 qo6Var2 = new qo6(context);
        this.f = qo6Var2;
        addView(new Space(context), nqh.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, nqh.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(qo6Var2, nqh.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        qo6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, nqh.o(-1, -2));
        wa7.b(frameLayout22);
        frameLayout22.setOnClickListener(new s35(this, (byte) 29));
    }

    @Override // fva
    public final boolean b() {
        return !this.I.n0;
    }

    @Override // fva
    public String getHeaderName() {
        return ki6.M0(2131754434, "AddEmailTitle");
    }

    @Override // fva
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
        po6 po6Var = this.I;
        if (googleSignInAccount2 != null) {
            snd sndVar = new snd();
            if (po6Var.J == 3) {
                sndVar.purpose = new yyb((byte) 0);
            } else {
                zyb zybVar = new zyb();
                zybVar.phone_number = this.x;
                zybVar.phone_code_hash = this.y;
                sndVar.purpose = zybVar;
            }
            wyb wybVar = new wyb();
            wybVar.token = this.H.b;
            sndVar.verification = wybVar;
            this.H = null;
            i2 = ((e) po6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(sndVar, new me5(this, bundle, sndVar, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        po6Var.R1(0, true);
        imd imdVar = new imd();
        if (po6Var.J == 3) {
            imdVar.purpose = new yyb((byte) 0);
        } else {
            zyb zybVar2 = new zyb();
            zybVar2.phone_number = this.x;
            zybVar2.phone_code_hash = this.y;
            imdVar.purpose = zybVar2;
        }
        imdVar.email = obj;
        i = ((e) po6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(imdVar, new me5(this, bundle, imdVar, (byte) 9), 10);
    }

    @Override // fva
    public final void j() {
        nm.i3(new dn6(this, (byte) 0), po6.G0);
    }

    @Override // fva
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

    @Override // fva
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

    @Override // fva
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
        f38 f38Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            f38Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        po6.U1(f38Var, true);
        postDelayed(new dn6(this, (byte) 1), 300L);
    }

    @Override // fva
    public final void updateColors() {
        int i = aje.A6;
        this.c.setTextColor(aje.v0(null, i, false));
        int v0 = aje.v0(null, aje.x6, false);
        kd6 kd6Var = this.d;
        kd6Var.setTextColor(v0);
        kd6Var.setLinkTextColor(aje.v0(null, aje.Rc, false));
        this.b.setTextColor(aje.v0(null, i, false));
        this.e.setTextColor(aje.v0(null, aje.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
