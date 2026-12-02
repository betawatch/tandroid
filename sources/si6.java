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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class si6 extends csa {
    public final /* synthetic */ xk6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final w69 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final sy7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public si6(xk6 xk6Var, Context context) {
        super(context);
        int i;
        this.E = xk6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        w69 w69Var = new w69(context);
        this.e = w69Var;
        w69Var.f(R.raw.tsv_setup_intro, or7.E1, or7.E1, null);
        w69Var.setAutoRepeat(false);
        frameLayout.addView(w69Var, vxe.e(or7.E1, or7.E1, 1));
        byte b = 8;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, vxe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(gl.o());
                textView.setText(ue6.M0(2131742348, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setText(ue6.M0(2131748467, null));
                addView(textView2, vxe.t(-2, -2, 1, 12, 8, 12, 0));
                sy7 sy7Var = new sy7(context, null);
                this.y = sy7Var;
                sy7Var.setText(ue6.M0(2131751073, null));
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
                editTextBoldCursor.setInputType(or7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!ue6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new ft0(this, b));
                sy7Var.e(editTextBoldCursor);
                sy7Var.addView(editTextBoldCursor, vxe.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 13));
                addView(sy7Var, vxe.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                nm9.p(textView3, 19, null, 2131750543);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(gl.M(2.0f), 1.0f);
                textView3.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, vxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, vxe.r(-1, -1, 80));
                is9.b(textView3);
                textView3.setOnClickListener(new wy5(this, context, b));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, vxe.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(gl.o());
        textView4.setText(ue6.M0(2131742348, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView4, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setText(ue6.M0(2131748467, null));
        addView(textView22, vxe.t(-2, -2, 1, 12, 8, 12, 0));
        sy7 sy7Var2 = new sy7(context, null);
        this.y = sy7Var2;
        sy7Var2.setText(ue6.M0(2131751073, null));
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
        editTextBoldCursor2.setInputType(or7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!ue6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new ft0(this, b));
        sy7Var2.e(editTextBoldCursor2);
        sy7Var2.addView(editTextBoldCursor2, vxe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 13));
        addView(sy7Var2, vxe.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        nm9.p(textView32, 19, null, 2131750543);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(gl.M(2.0f), 1.0f);
        textView32.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, vxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, vxe.r(-1, -1, 80));
        is9.b(textView32);
        textView32.setOnClickListener(new wy5(this, context, b));
    }

    @Override // csa
    public final boolean b() {
        return true;
    }

    @Override // csa
    public final boolean c(boolean z) {
        this.h = false;
        this.E.y1(true, true);
        this.f = null;
        return true;
    }

    @Override // csa
    public final void e() {
        this.h = false;
    }

    @Override // csa
    public String getHeaderName() {
        return ue6.M0(2131748469, "LoginPassword");
    }

    @Override // csa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            xk6.E1(this.y, true);
        } else {
            this.h = true;
            this.E.B1(0, true);
            Utilities.e.c(new c96(this, obj, (byte) 14));
        }
    }

    @Override // csa
    public final void j() {
        gl.e3(new f96(this, (byte) 9), xk6.A0);
    }

    @Override // csa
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

    @Override // csa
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

    @Override // csa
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

    @Override // csa
    public final void updateColors() {
        int i = etb.G6;
        this.d.setTextColor(etb.w0(null, i, false));
        this.b.setTextColor(etb.w0(null, etb.D6, false));
        int w0 = etb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setCursorColor(etb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(etb.w0(null, etb.H6, false));
        this.c.setTextColor(etb.w0(null, etb.q6, false));
        this.y.f();
    }
}
