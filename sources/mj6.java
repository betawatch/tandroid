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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mj6 extends usa {
    public final /* synthetic */ rl6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final n79 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final hz7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mj6(rl6 rl6Var, Context context) {
        super(context);
        int i;
        this.E = rl6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        n79 n79Var = new n79(context);
        this.e = n79Var;
        n79Var.f(R.raw.tsv_setup_intro, ds7.E1, ds7.E1, null);
        n79Var.setAutoRepeat(false);
        frameLayout.addView(n79Var, sye.e(ds7.E1, ds7.E1, 1));
        byte b = 8;
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, sye.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(ol.o());
                textView.setText(of6.M0(2131742347, null));
                textView.setGravity(17);
                textView.setLineSpacing(ol.M(2.0f), 1.0f);
                addView(textView, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(ol.M(2.0f), 1.0f);
                textView2.setText(of6.M0(2131748467, null));
                addView(textView2, sye.t(-2, -2, 1, 12, 8, 12, 0));
                hz7 hz7Var = new hz7(context, null);
                this.y = hz7Var;
                hz7Var.setText(of6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(ol.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = ol.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(ds7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!of6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new rt0(this, b));
                hz7Var.e(editTextBoldCursor);
                hz7Var.addView(editTextBoldCursor, sye.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 13));
                addView(hz7Var, sye.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                cn9.q(textView3, 19, null, 2131750543);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(ol.M(2.0f), 1.0f);
                textView3.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, sye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, sye.r(-1, -1, 80));
                xs9.b(textView3);
                textView3.setOnClickListener(new qz5(this, context, b));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, sye.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(ol.o());
        textView4.setText(of6.M0(2131742347, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView4, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(ol.M(2.0f), 1.0f);
        textView22.setText(of6.M0(2131748467, null));
        addView(textView22, sye.t(-2, -2, 1, 12, 8, 12, 0));
        hz7 hz7Var2 = new hz7(context, null);
        this.y = hz7Var2;
        hz7Var2.setText(of6.M0(2131751073, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(ol.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = ol.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(ds7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!of6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new rt0(this, b));
        hz7Var2.e(editTextBoldCursor2);
        hz7Var2.addView(editTextBoldCursor2, sye.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 13));
        addView(hz7Var2, sye.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        cn9.q(textView32, 19, null, 2131750543);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(ol.M(2.0f), 1.0f);
        textView32.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, sye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, sye.r(-1, -1, 80));
        xs9.b(textView32);
        textView32.setOnClickListener(new qz5(this, context, b));
    }

    @Override // usa
    public final boolean b() {
        return true;
    }

    @Override // usa
    public final boolean c(boolean z) {
        this.h = false;
        this.E.y1(true, true);
        this.f = null;
        return true;
    }

    @Override // usa
    public final void e() {
        this.h = false;
    }

    @Override // usa
    public String getHeaderName() {
        return of6.M0(2131748469, "LoginPassword");
    }

    @Override // usa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            rl6.E1(this.y, true);
        } else {
            this.h = true;
            this.E.B1(0, true);
            Utilities.e.c(new w96(this, obj, (byte) 14));
        }
    }

    @Override // usa
    public final void j() {
        ol.e3(new pc6(this, (byte) 8), rl6.A0);
    }

    @Override // usa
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

    @Override // usa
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

    @Override // usa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            ol.u1(editTextBoldCursor);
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

    @Override // usa
    public final void updateColors() {
        int i = wtb.G6;
        this.d.setTextColor(wtb.w0(null, i, false));
        this.b.setTextColor(wtb.w0(null, wtb.D6, false));
        int w0 = wtb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setCursorColor(wtb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(wtb.w0(null, wtb.H6, false));
        this.c.setTextColor(wtb.w0(null, wtb.q6, false));
        this.y.f();
    }
}
