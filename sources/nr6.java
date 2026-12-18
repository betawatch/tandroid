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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nr6 extends r4b {
    public final /* synthetic */ ut6 H;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ei9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final l98 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nr6(ut6 ut6Var, Context context) {
        super(context);
        int i;
        this.H = ut6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ei9 ei9Var = new ei9(context);
        this.e = ei9Var;
        ei9Var.f(R.raw.tsv_setup_intro, v18.E1, v18.E1, null);
        ei9Var.setAutoRepeat(false);
        frameLayout.addView(ei9Var, zdf.e(v18.E1, v18.E1, 1));
        byte b = 8;
        if (!cm.P1()) {
            Point point = cm.q;
            if (point.x <= point.y || cm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, zdf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cm.o());
                textView.setText(on6.M0(2131742222, null));
                textView.setGravity(17);
                textView.setLineSpacing(cm.M(2.0f), 1.0f);
                addView(textView, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(cm.M(2.0f), 1.0f);
                textView2.setText(on6.M0(2131748406, null));
                addView(textView2, zdf.t(-2, -2, 1, 12, 8, 12, 0));
                l98 l98Var = new l98(context, null);
                this.y = l98Var;
                l98Var.setText(on6.M0(2131751075, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(cm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = cm.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(v18.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!on6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new qu0(this, b));
                l98Var.e(editTextBoldCursor);
                l98Var.addView(editTextBoldCursor, zdf.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 14));
                addView(l98Var, zdf.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                le9.q(textView3, 19, null, 2131750545);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(cm.M(2.0f), 1.0f);
                textView3.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, zdf.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, zdf.r(-1, -1, 80));
                e29.w(textView3);
                textView3.setOnClickListener(new k36(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, zdf.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(cm.o());
        textView4.setText(on6.M0(2131742222, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView4, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(cm.M(2.0f), 1.0f);
        textView22.setText(on6.M0(2131748406, null));
        addView(textView22, zdf.t(-2, -2, 1, 12, 8, 12, 0));
        l98 l98Var2 = new l98(context, null);
        this.y = l98Var2;
        l98Var2.setText(on6.M0(2131751075, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(cm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = cm.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(v18.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!on6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new qu0(this, b));
        l98Var2.e(editTextBoldCursor2);
        l98Var2.addView(editTextBoldCursor2, zdf.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 14));
        addView(l98Var2, zdf.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        le9.q(textView32, 19, null, 2131750545);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(cm.M(2.0f), 1.0f);
        textView32.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, zdf.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, zdf.r(-1, -1, 80));
        e29.w(textView32);
        textView32.setOnClickListener(new k36(this, context, (byte) 11));
    }

    @Override // r4b
    public final boolean b() {
        return true;
    }

    @Override // r4b
    public final boolean c(boolean z) {
        this.h = false;
        this.H.G1(true, true);
        this.f = null;
        return true;
    }

    @Override // r4b
    public final void d() {
        this.h = false;
    }

    @Override // r4b
    public String getHeaderName() {
        return on6.M0(2131748408, "LoginPassword");
    }

    @Override // r4b
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.H.getParentActivity() == null) {
                return;
            }
            ut6.M1(this.y, true);
        } else {
            this.h = true;
            this.H.J1(0, true);
            Utilities.e.b(new xb6(this, obj, (byte) 26));
        }
    }

    @Override // r4b
    public final void j() {
        cm.g3(new nd6(this, (byte) 11), ut6.F0);
    }

    @Override // r4b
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

    @Override // r4b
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

    @Override // r4b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            cm.w1(editTextBoldCursor);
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

    @Override // r4b
    public final void updateColors() {
        int i = j6c.A6;
        this.d.setTextColor(j6c.v0(null, i, false));
        this.b.setTextColor(j6c.v0(null, j6c.x6, false));
        int v0 = j6c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(j6c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(j6c.v0(null, j6c.B6, false));
        this.c.setTextColor(j6c.v0(null, j6c.k6, false));
        this.y.f();
    }
}
