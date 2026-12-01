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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ti6 extends bsa {
    public final /* synthetic */ yk6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final u69 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final ry7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ti6(yk6 yk6Var, Context context) {
        super(context);
        int i;
        this.E = yk6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        u69 u69Var = new u69(context);
        this.e = u69Var;
        u69Var.f(R.raw.tsv_setup_intro, nr7.E1, nr7.E1, null);
        u69Var.setAutoRepeat(false);
        frameLayout.addView(u69Var, uxe.e(nr7.E1, nr7.E1, 1));
        byte b = 8;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, uxe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(gl.o());
                textView.setText(ve6.M0(2131742353, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, uxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setText(ve6.M0(2131748470, null));
                addView(textView2, uxe.t(-2, -2, 1, 12, 8, 12, 0));
                ry7 ry7Var = new ry7(context, null);
                this.y = ry7Var;
                ry7Var.setText(ve6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(gl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = gl.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(nr7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!ve6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new ft0(this, b));
                ry7Var.e(editTextBoldCursor);
                ry7Var.addView(editTextBoldCursor, uxe.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 13));
                addView(ry7Var, uxe.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                mm9.p(textView3, 19, null, 2131750543);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(gl.M(2.0f), 1.0f);
                textView3.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, uxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, uxe.r(-1, -1, 80));
                gs9.b(textView3);
                textView3.setOnClickListener(new xy5(this, context, b));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, uxe.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(gl.o());
        textView4.setText(ve6.M0(2131742353, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView4, uxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setText(ve6.M0(2131748470, null));
        addView(textView22, uxe.t(-2, -2, 1, 12, 8, 12, 0));
        ry7 ry7Var2 = new ry7(context, null);
        this.y = ry7Var2;
        ry7Var2.setText(ve6.M0(2131751073, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(gl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = gl.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(nr7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!ve6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new ft0(this, b));
        ry7Var2.e(editTextBoldCursor2);
        ry7Var2.addView(editTextBoldCursor2, uxe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 13));
        addView(ry7Var2, uxe.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        mm9.p(textView32, 19, null, 2131750543);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(gl.M(2.0f), 1.0f);
        textView32.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, uxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, uxe.r(-1, -1, 80));
        gs9.b(textView32);
        textView32.setOnClickListener(new xy5(this, context, b));
    }

    @Override // bsa
    public final boolean b() {
        return true;
    }

    @Override // bsa
    public final boolean c(boolean z) {
        this.h = false;
        this.E.x1(true, true);
        this.f = null;
        return true;
    }

    @Override // bsa
    public final void e() {
        this.h = false;
    }

    @Override // bsa
    public String getHeaderName() {
        return ve6.M0(2131748472, "LoginPassword");
    }

    @Override // bsa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            yk6.D1(this.y, true);
        } else {
            this.h = true;
            this.E.A1(0, true);
            Utilities.e.c(new d96(this, obj, (byte) 14));
        }
    }

    @Override // bsa
    public final void j() {
        gl.e3(new ac6(this, (byte) 7), yk6.A0);
    }

    @Override // bsa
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

    @Override // bsa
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

    @Override // bsa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            gl.u1(editTextBoldCursor);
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

    @Override // bsa
    public final void updateColors() {
        int i = ctb.G6;
        this.d.setTextColor(ctb.w0(null, i, false));
        this.b.setTextColor(ctb.w0(null, ctb.D6, false));
        int w0 = ctb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setCursorColor(ctb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(ctb.w0(null, ctb.H6, false));
        this.c.setTextColor(ctb.w0(null, ctb.q6, false));
        this.y.f();
    }
}
