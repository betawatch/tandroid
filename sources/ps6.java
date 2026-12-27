// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ps6 extends i5b {
    public final /* synthetic */ vu6 H;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ti9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final y98 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ps6(vu6 vu6Var, Context context) {
        super(context);
        int i;
        this.H = vu6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ti9 ti9Var = new ti9(context);
        this.e = ti9Var;
        ti9Var.f(R.raw.tsv_setup_intro, q28.E1, q28.E1, null);
        ti9Var.setAutoRepeat(false);
        frameLayout.addView(ti9Var, hyg.e(q28.E1, q28.E1, 1));
        byte b = 8;
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, hyg.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(an.o());
                textView.setText(oo6.M0(2131742149, null));
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView, hyg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                textView2.setText(oo6.M0(2131748363, null));
                addView(textView2, hyg.t(-2, -2, 1, 12, 8, 12, 0));
                y98 y98Var = new y98(context, null);
                this.y = y98Var;
                y98Var.setText(oo6.M0(2131751039, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(an.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = an.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(q28.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!oo6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new lv0(this, b));
                y98Var.e(editTextBoldCursor);
                y98Var.addView(editTextBoldCursor, hyg.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 15));
                addView(y98Var, hyg.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                dd9.p(textView3, 19, null, 2131750509);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(an.M(2.0f), 1.0f);
                textView3.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, hyg.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, hyg.r(-1, -1, 80));
                sg8.o(textView3);
                textView3.setOnClickListener(new h46(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, hyg.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(an.o());
        textView4.setText(oo6.M0(2131742149, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView4, hyg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(an.M(2.0f), 1.0f);
        textView22.setText(oo6.M0(2131748363, null));
        addView(textView22, hyg.t(-2, -2, 1, 12, 8, 12, 0));
        y98 y98Var2 = new y98(context, null);
        this.y = y98Var2;
        y98Var2.setText(oo6.M0(2131751039, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(an.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = an.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(q28.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!oo6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new lv0(this, b));
        y98Var2.e(editTextBoldCursor2);
        y98Var2.addView(editTextBoldCursor2, hyg.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 15));
        addView(y98Var2, hyg.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        dd9.p(textView32, 19, null, 2131750509);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(an.M(2.0f), 1.0f);
        textView32.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, hyg.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, hyg.r(-1, -1, 80));
        sg8.o(textView32);
        textView32.setOnClickListener(new h46(this, context, (byte) 11));
    }

    @Override // i5b
    public final boolean b() {
        return true;
    }

    @Override // i5b
    public final boolean c(boolean z) {
        this.h = false;
        this.H.O1(true, true);
        this.f = null;
        return true;
    }

    @Override // i5b
    public final void d() {
        this.h = false;
    }

    @Override // i5b
    public String getHeaderName() {
        return oo6.M0(2131748365, "LoginPassword");
    }

    @Override // i5b
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.H.getParentActivity() == null) {
                return;
            }
            vu6.U1(this.y, true);
        } else {
            this.h = true;
            this.H.R1(0, true);
            Utilities.e.b(new fc6(this, obj, (byte) 28));
        }
    }

    @Override // i5b
    public final void j() {
        an.i3(new k46(this, (byte) 17), vu6.G0);
    }

    @Override // i5b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("passview_params");
        this.f = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("passview_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // i5b
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("passview_code", obj);
        }
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundle.putBundle("passview_params", bundle2);
        }
    }

    @Override // i5b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            an.x1(editTextBoldCursor);
            return;
        }
        editTextBoldCursor.setText("");
        this.f = bundle;
        String string = bundle.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            this.n = TL_account.Password.TLdeserialize(serializedData, serializedData.readInt32(false), false);
        }
        this.s = bundle.getString("phoneFormated");
        this.w = bundle.getString("phoneHash");
        this.x = bundle.getString("code");
        TL_account.Password password = this.n;
        if (password == null || TextUtils.isEmpty(password.hint)) {
            editTextBoldCursor.setHint((CharSequence) null);
        } else {
            editTextBoldCursor.setHint(this.n.hint);
        }
    }

    @Override // i5b
    public final void updateColors() {
        int i = fqd.A6;
        this.d.setTextColor(fqd.v0(null, i, false));
        this.b.setTextColor(fqd.v0(null, fqd.x6, false));
        int v0 = fqd.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(fqd.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(fqd.v0(null, fqd.B6, false));
        this.c.setTextColor(fqd.v0(null, fqd.k6, false));
        this.y.f();
    }
}
