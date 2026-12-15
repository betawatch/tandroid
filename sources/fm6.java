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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fm6 extends swa {
    public final /* synthetic */ ko6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final gb9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final x28 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fm6(ko6 ko6Var, Context context) {
        super(context);
        int i;
        this.E = ko6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        gb9 gb9Var = new gb9(context);
        this.e = gb9Var;
        gb9Var.f(R.raw.tsv_setup_intro, rv7.E1, rv7.E1, null);
        gb9Var.setAutoRepeat(false);
        frameLayout.addView(gb9Var, h3f.e(rv7.E1, rv7.E1, 1));
        byte b = 8;
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, h3f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(hi6.M0(2131742260, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, h3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(hi6.M0(2131748442, null));
                addView(textView2, h3f.t(-2, -2, 1, 12, 8, 12, 0));
                x28 x28Var = new x28(context, null);
                this.y = x28Var;
                x28Var.setText(hi6.M0(2131751075, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = bm.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(rv7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!hi6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new cu0(this, b));
                x28Var.e(editTextBoldCursor);
                x28Var.addView(editTextBoldCursor, h3f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 14));
                addView(x28Var, h3f.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                ps9.p(textView3, 19, null, 2131750545);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(bm.M(2.0f), 1.0f);
                textView3.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, h3f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, h3f.r(-1, -1, 80));
                bn9.e(textView3);
                textView3.setOnClickListener(new ey5(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, h3f.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(bm.o());
        textView4.setText(hi6.M0(2131742260, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView4, h3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(hi6.M0(2131748442, null));
        addView(textView22, h3f.t(-2, -2, 1, 12, 8, 12, 0));
        x28 x28Var2 = new x28(context, null);
        this.y = x28Var2;
        x28Var2.setText(hi6.M0(2131751075, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = bm.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(rv7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!hi6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new cu0(this, b));
        x28Var2.e(editTextBoldCursor2);
        x28Var2.addView(editTextBoldCursor2, h3f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 14));
        addView(x28Var2, h3f.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        ps9.p(textView32, 19, null, 2131750545);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(bm.M(2.0f), 1.0f);
        textView32.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, h3f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, h3f.r(-1, -1, 80));
        bn9.e(textView32);
        textView32.setOnClickListener(new ey5(this, context, (byte) 11));
    }

    @Override // swa
    public final boolean b() {
        return true;
    }

    @Override // swa
    public final boolean c(boolean z) {
        this.h = false;
        this.E.z1(true, true);
        this.f = null;
        return true;
    }

    @Override // swa
    public final void d() {
        this.h = false;
    }

    @Override // swa
    public String getHeaderName() {
        return hi6.M0(2131748444, "LoginPassword");
    }

    @Override // swa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            ko6.F1(this.y, true);
        } else {
            this.h = true;
            this.E.C1(0, true);
            Utilities.e.b(new z76(this, obj, (byte) 19));
        }
    }

    @Override // swa
    public final void j() {
        bm.g3(new f86(this, (byte) 11), ko6.C0);
    }

    @Override // swa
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

    @Override // swa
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

    @Override // swa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            bm.w1(editTextBoldCursor);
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

    @Override // swa
    public final void updateColors() {
        int i = cyb.A6;
        this.d.setTextColor(cyb.v0(null, i, false));
        this.b.setTextColor(cyb.v0(null, cyb.x6, false));
        int v0 = cyb.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(cyb.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(cyb.v0(null, cyb.B6, false));
        this.c.setTextColor(cyb.v0(null, cyb.k6, false));
        this.y.f();
    }
}
