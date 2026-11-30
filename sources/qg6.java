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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qg6 extends ppa {
    public final /* synthetic */ vi6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final m49 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final hw7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qg6(vi6 vi6Var, Context context) {
        super(context);
        int i;
        this.E = vi6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        m49 m49Var = new m49(context);
        this.e = m49Var;
        m49Var.f(R.raw.tsv_setup_intro, ep7.E1, ep7.E1, null);
        m49Var.setAutoRepeat(false);
        frameLayout.addView(m49Var, que.e(ep7.E1, ep7.E1, 1));
        byte b = 8;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, que.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(gl.o());
                textView.setText(sc6.M0(2131742426, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setText(sc6.M0(2131748470, null));
                addView(textView2, que.t(-2, -2, 1, 12, 8, 12, 0));
                hw7 hw7Var = new hw7(context, null);
                this.y = hw7Var;
                hw7Var.setText(sc6.M0(2131751073, null));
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
                editTextBoldCursor.setInputType(ep7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!sc6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new ts0(this, b));
                hw7Var.e(editTextBoldCursor);
                hw7Var.addView(editTextBoldCursor, que.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 13));
                addView(hw7Var, que.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                ck9.q(textView3, 19, null, 2131750543);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(gl.M(2.0f), 1.0f);
                textView3.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, que.r(-1, -1, 80));
                uq9.c(textView3);
                textView3.setOnClickListener(new vw5(this, context, b));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, que.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(gl.o());
        textView4.setText(sc6.M0(2131742426, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView4, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setText(sc6.M0(2131748470, null));
        addView(textView22, que.t(-2, -2, 1, 12, 8, 12, 0));
        hw7 hw7Var2 = new hw7(context, null);
        this.y = hw7Var2;
        hw7Var2.setText(sc6.M0(2131751073, null));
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
        editTextBoldCursor2.setInputType(ep7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!sc6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new ts0(this, b));
        hw7Var2.e(editTextBoldCursor2);
        hw7Var2.addView(editTextBoldCursor2, que.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 13));
        addView(hw7Var2, que.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        ck9.q(textView32, 19, null, 2131750543);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(gl.M(2.0f), 1.0f);
        textView32.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, que.r(-1, -1, 80));
        uq9.c(textView32);
        textView32.setOnClickListener(new vw5(this, context, b));
    }

    @Override // ppa
    public final boolean b() {
        return true;
    }

    @Override // ppa
    public final boolean c(boolean z) {
        this.h = false;
        this.E.x1(true, true);
        this.f = null;
        return true;
    }

    @Override // ppa
    public final void d() {
        this.h = false;
    }

    @Override // ppa
    public String getHeaderName() {
        return sc6.M0(2131748472, "LoginPassword");
    }

    @Override // ppa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            vi6.D1(this.y, true);
        } else {
            this.h = true;
            this.E.A1(0, true);
            Utilities.e.c(new c76(this, obj, (byte) 14));
        }
    }

    @Override // ppa
    public final void j() {
        gl.e3(new gb6(this, (byte) 4), vi6.A0);
    }

    @Override // ppa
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

    @Override // ppa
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

    @Override // ppa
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

    @Override // ppa
    public final void updateColors() {
        int i = pqb.G6;
        this.d.setTextColor(pqb.w0(null, i, false));
        this.b.setTextColor(pqb.w0(null, pqb.D6, false));
        int w0 = pqb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setCursorColor(pqb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(pqb.w0(null, pqb.H6, false));
        this.c.setTextColor(pqb.w0(null, pqb.q6, false));
        this.y.f();
    }
}
