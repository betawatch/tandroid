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
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class en6 extends axa {
    public final /* synthetic */ kp6 H;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final lc9 e;
    public Bundle f;
    public boolean h;
    public j6d n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final w48 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public en6(kp6 kp6Var, Context context) {
        super(context);
        int i;
        this.H = kp6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        lc9 lc9Var = new lc9(context);
        this.e = lc9Var;
        lc9Var.f(R.raw.tsv_setup_intro, ex7.E1, ex7.E1, null);
        lc9Var.setAutoRepeat(false);
        frameLayout.addView(lc9Var, euh.e(ex7.E1, ex7.E1, 1));
        byte b = 8;
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, euh.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(nm.o());
                textView.setText(fj6.M0(2131742114, null));
                textView.setGravity(17);
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setText(fj6.M0(2131748330, null));
                addView(textView2, euh.t(-2, -2, 1, 12, 8, 12, 0));
                w48 w48Var = new w48(context, null);
                this.y = w48Var;
                w48Var.setText(fj6.M0(2131751039, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(nm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = nm.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(ex7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!fj6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new lu0(this, b));
                w48Var.e(editTextBoldCursor);
                w48Var.addView(editTextBoldCursor, euh.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 15));
                addView(w48Var, euh.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                y69.p(textView3, 19, null, 2131750509);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(nm.M(2.0f), 1.0f);
                textView3.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, euh.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, euh.r(-1, -1, 80));
                cc7.b(textView3);
                textView3.setOnClickListener(new wy5(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, euh.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(nm.o());
        textView4.setText(fj6.M0(2131742114, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView4, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        textView22.setText(fj6.M0(2131748330, null));
        addView(textView22, euh.t(-2, -2, 1, 12, 8, 12, 0));
        w48 w48Var2 = new w48(context, null);
        this.y = w48Var2;
        w48Var2.setText(fj6.M0(2131751039, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(nm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = nm.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(ex7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!fj6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new lu0(this, b));
        w48Var2.e(editTextBoldCursor2);
        w48Var2.addView(editTextBoldCursor2, euh.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new s6(this, (byte) 15));
        addView(w48Var2, euh.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        y69.p(textView32, 19, null, 2131750509);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(nm.M(2.0f), 1.0f);
        textView32.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, euh.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, euh.r(-1, -1, 80));
        cc7.b(textView32);
        textView32.setOnClickListener(new wy5(this, context, (byte) 11));
    }

    @Override // axa
    public final boolean b() {
        return true;
    }

    @Override // axa
    public final boolean c(boolean z) {
        this.h = false;
        this.H.O1(true, true);
        this.f = null;
        return true;
    }

    @Override // axa
    public final void e() {
        this.h = false;
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131748332, "LoginPassword");
    }

    @Override // axa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.H.getParentActivity() == null) {
                return;
            }
            kp6.U1(this.y, true);
        } else {
            this.h = true;
            this.H.R1(0, true);
            Utilities.e.b(new dn6((Object) this, (Object) obj, (byte) 0));
        }
    }

    @Override // axa
    public final void j() {
        nm.i3(new yy5(this, (byte) 21), kp6.G0);
    }

    @Override // axa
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

    @Override // axa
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

    @Override // axa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            nm.x1(editTextBoldCursor);
            return;
        }
        editTextBoldCursor.setText("");
        this.f = bundle;
        String string = bundle.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            this.n = j6d.a(serializedData, serializedData.readInt32(false), false);
        }
        this.s = bundle.getString("phoneFormated");
        this.w = bundle.getString("phoneHash");
        this.x = bundle.getString("code");
        j6d j6dVar = this.n;
        if (j6dVar == null || TextUtils.isEmpty(j6dVar.hint)) {
            editTextBoldCursor.setHint((CharSequence) null);
        } else {
            editTextBoldCursor.setHint(this.n.hint);
        }
    }

    @Override // axa
    public final void updateColors() {
        int i = yle.A6;
        this.d.setTextColor(yle.v0(null, i, false));
        this.b.setTextColor(yle.v0(null, yle.x6, false));
        int v0 = yle.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(yle.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(yle.v0(null, yle.B6, false));
        this.c.setTextColor(yle.v0(null, yle.k6, false));
        this.y.f();
    }
}
