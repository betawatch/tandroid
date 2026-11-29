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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mh6 extends ypa {
    public final /* synthetic */ rj6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final t49 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final qw7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mh6(rj6 rj6Var, Context context) {
        super(context);
        int i;
        this.E = rj6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        t49 t49Var = new t49(context);
        this.e = t49Var;
        t49Var.f(R.raw.tsv_setup_intro, op7.E1, op7.E1, null);
        t49Var.setAutoRepeat(false);
        frameLayout.addView(t49Var, dve.e(op7.E1, op7.E1, 1));
        byte b = 8;
        if (!hm.M1()) {
            Point point = hm.q;
            if (point.x <= point.y || hm.O1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, dve.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(hm.o());
                textView.setText(nd6.M0(2131742402, null));
                textView.setGravity(17);
                textView.setLineSpacing(hm.L(2.0f), 1.0f);
                addView(textView, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(hm.L(2.0f), 1.0f);
                textView2.setText(nd6.M0(2131748446, null));
                addView(textView2, dve.t(-2, -2, 1, 12, 8, 12, 0));
                qw7 qw7Var = new qw7(context, null);
                this.y = qw7Var;
                qw7Var.setText(nd6.M0(2131751049, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(hm.L(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int L = hm.L(16.0f);
                editTextBoldCursor.setPadding(L, L, L, L);
                editTextBoldCursor.setInputType(op7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!nd6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new ut0(this, b));
                qw7Var.e(editTextBoldCursor);
                qw7Var.addView(editTextBoldCursor, dve.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 14));
                addView(qw7Var, dve.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                mk9.q(textView3, 19, null, 2131750519);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(hm.L(2.0f), 1.0f);
                textView3.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, dve.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, dve.r(-1, -1, 80));
                gq9.c(textView3);
                textView3.setOnClickListener(new qx5(this, context, b));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, dve.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(hm.o());
        textView4.setText(nd6.M0(2131742402, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView4, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(hm.L(2.0f), 1.0f);
        textView22.setText(nd6.M0(2131748446, null));
        addView(textView22, dve.t(-2, -2, 1, 12, 8, 12, 0));
        qw7 qw7Var2 = new qw7(context, null);
        this.y = qw7Var2;
        qw7Var2.setText(nd6.M0(2131751049, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(hm.L(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int L2 = hm.L(16.0f);
        editTextBoldCursor2.setPadding(L2, L2, L2, L2);
        editTextBoldCursor2.setInputType(op7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!nd6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new ut0(this, b));
        qw7Var2.e(editTextBoldCursor2);
        qw7Var2.addView(editTextBoldCursor2, dve.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 14));
        addView(qw7Var2, dve.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        mk9.q(textView32, 19, null, 2131750519);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(hm.L(2.0f), 1.0f);
        textView32.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, dve.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, dve.r(-1, -1, 80));
        gq9.c(textView32);
        textView32.setOnClickListener(new qx5(this, context, b));
    }

    @Override // ypa
    public final boolean b() {
        return true;
    }

    @Override // ypa
    public final boolean c(boolean z) {
        this.h = false;
        this.E.y1(true, true);
        this.f = null;
        return true;
    }

    @Override // ypa
    public final void d() {
        this.h = false;
    }

    @Override // ypa
    public String getHeaderName() {
        return nd6.M0(2131748448, "LoginPassword");
    }

    @Override // ypa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            rj6.E1(this.y, true);
        } else {
            this.h = true;
            this.E.B1(0, true);
            Utilities.e.c(new x56(this, obj, (byte) 15));
        }
    }

    @Override // ypa
    public final void j() {
        hm.d3(new z76(this, (byte) 9), rj6.A0);
    }

    @Override // ypa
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

    @Override // ypa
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

    @Override // ypa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            hm.t1(editTextBoldCursor);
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

    @Override // ypa
    public final void updateColors() {
        int i = brb.G6;
        this.d.setTextColor(brb.w0(null, i, false));
        this.b.setTextColor(brb.w0(null, brb.D6, false));
        int w0 = brb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setCursorColor(brb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(brb.w0(null, brb.H6, false));
        this.c.setTextColor(brb.w0(null, brb.q6, false));
        this.y.f();
    }
}
