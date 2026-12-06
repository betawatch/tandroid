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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dk6 extends qua {
    public final /* synthetic */ im6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final g99 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final x08 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dk6(im6 im6Var, Context context) {
        super(context);
        int i;
        this.E = im6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        g99 g99Var = new g99(context);
        this.e = g99Var;
        g99Var.f(R.raw.tsv_setup_intro, yt7.E1, yt7.E1, null);
        g99Var.setAutoRepeat(false);
        frameLayout.addView(g99Var, n0f.e(yt7.E1, yt7.E1, 1));
        byte b = 8;
        if (!ul.O1()) {
            Point point = ul.q;
            if (point.x <= point.y || ul.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, n0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(ul.o());
                textView.setText(fg6.M0(2131742303, null));
                textView.setGravity(17);
                textView.setLineSpacing(ul.M(2.0f), 1.0f);
                addView(textView, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(ul.M(2.0f), 1.0f);
                textView2.setText(fg6.M0(2131748468, null));
                addView(textView2, n0f.t(-2, -2, 1, 12, 8, 12, 0));
                x08 x08Var = new x08(context, null);
                this.y = x08Var;
                x08Var.setText(fg6.M0(2131751074, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(ul.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = ul.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(yt7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!fg6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new xt0(this, b));
                x08Var.e(editTextBoldCursor);
                x08Var.addView(editTextBoldCursor, n0f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 12));
                addView(x08Var, n0f.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                to9.q(textView3, 19, null, 2131750544);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(ul.M(2.0f), 1.0f);
                textView3.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, n0f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, n0f.r(-1, -1, 80));
                ou9.e(textView3);
                textView3.setOnClickListener(new hy5(this, context, (byte) 9));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, n0f.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(ul.o());
        textView4.setText(fg6.M0(2131742303, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView4, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(ul.M(2.0f), 1.0f);
        textView22.setText(fg6.M0(2131748468, null));
        addView(textView22, n0f.t(-2, -2, 1, 12, 8, 12, 0));
        x08 x08Var2 = new x08(context, null);
        this.y = x08Var2;
        x08Var2.setText(fg6.M0(2131751074, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(ul.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = ul.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(yt7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!fg6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new xt0(this, b));
        x08Var2.e(editTextBoldCursor2);
        x08Var2.addView(editTextBoldCursor2, n0f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 12));
        addView(x08Var2, n0f.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        to9.q(textView32, 19, null, 2131750544);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(ul.M(2.0f), 1.0f);
        textView32.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, n0f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, n0f.r(-1, -1, 80));
        ou9.e(textView32);
        textView32.setOnClickListener(new hy5(this, context, (byte) 9));
    }

    @Override // qua
    public final boolean b() {
        return true;
    }

    @Override // qua
    public final boolean c(boolean z) {
        this.h = false;
        this.E.y1(true, true);
        this.f = null;
        return true;
    }

    @Override // qua
    public final void d() {
        this.h = false;
    }

    @Override // qua
    public String getHeaderName() {
        return fg6.M0(2131748470, "LoginPassword");
    }

    @Override // qua
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            im6.E1(this.y, true);
        } else {
            this.h = true;
            this.E.B1(0, true);
            Utilities.e.b(new j86(this, obj, (byte) 16));
        }
    }

    @Override // qua
    public final void j() {
        ul.f3(new pa6(this, (byte) 9), im6.A0);
    }

    @Override // qua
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

    @Override // qua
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

    @Override // qua
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            ul.v1(editTextBoldCursor);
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

    @Override // qua
    public final void updateColors() {
        int i = svb.G6;
        this.d.setTextColor(svb.x0(null, i, false));
        this.b.setTextColor(svb.x0(null, svb.D6, false));
        int x0 = svb.x0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(x0);
        editTextBoldCursor.setCursorColor(svb.x0(null, i, false));
        editTextBoldCursor.setHintTextColor(svb.x0(null, svb.H6, false));
        this.c.setTextColor(svb.x0(null, svb.q6, false));
        this.y.f();
    }
}
