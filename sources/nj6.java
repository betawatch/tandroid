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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nj6 extends iqa {
    public final /* synthetic */ tl6 H;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final d79 e;
    public Bundle f;
    public boolean h;
    public led n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final m08 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nj6(tl6 tl6Var, Context context) {
        super(context);
        int i;
        this.H = tl6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        d79 d79Var = new d79(context);
        this.e = d79Var;
        d79Var.f(R.raw.tsv_setup_intro, ws7.E1, ws7.E1, null);
        d79Var.setAutoRepeat(false);
        frameLayout.addView(d79Var, g2i.e(ws7.E1, ws7.E1, 1));
        byte b = 8;
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, g2i.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pm.o());
                textView.setText(rf6.M0(2131742112, null));
                textView.setGravity(17);
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(textView, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setText(rf6.M0(2131748330, null));
                addView(textView2, g2i.t(-2, -2, 1, 12, 8, 12, 0));
                m08 m08Var = new m08(context, null);
                this.y = m08Var;
                m08Var.setText(rf6.M0(2131751039, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(pm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = pm.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(ws7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!rf6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new au0(this, b));
                m08Var.e(editTextBoldCursor);
                m08Var.addView(editTextBoldCursor, g2i.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 15));
                addView(m08Var, g2i.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                dd8.o(textView3, 19, null, 2131750509);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(pm.M(2.0f), 1.0f);
                textView3.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, g2i.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, g2i.r(-1, -1, 80));
                c27.r(textView3);
                textView3.setOnClickListener(new kx5(this, context, (byte) 10));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, g2i.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(pm.o());
        textView4.setText(rf6.M0(2131742112, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView4, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(pm.M(2.0f), 1.0f);
        textView22.setText(rf6.M0(2131748330, null));
        addView(textView22, g2i.t(-2, -2, 1, 12, 8, 12, 0));
        m08 m08Var2 = new m08(context, null);
        this.y = m08Var2;
        m08Var2.setText(rf6.M0(2131751039, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = pm.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(ws7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!rf6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new au0(this, b));
        m08Var2.e(editTextBoldCursor2);
        m08Var2.addView(editTextBoldCursor2, g2i.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new u6(this, (byte) 15));
        addView(m08Var2, g2i.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        dd8.o(textView32, 19, null, 2131750509);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(pm.M(2.0f), 1.0f);
        textView32.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, g2i.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, g2i.r(-1, -1, 80));
        c27.r(textView32);
        textView32.setOnClickListener(new kx5(this, context, (byte) 10));
    }

    @Override // iqa
    public final boolean b() {
        return true;
    }

    @Override // iqa
    public final boolean c(boolean z) {
        this.h = false;
        this.H.O1(true, true);
        this.f = null;
        return true;
    }

    @Override // iqa
    public final void d() {
        this.h = false;
    }

    @Override // iqa
    public String getHeaderName() {
        return rf6.M0(2131748332, "LoginPassword");
    }

    @Override // iqa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.H.getParentActivity() == null) {
                return;
            }
            tl6.U1(this.y, true);
        } else {
            this.h = true;
            this.H.R1(0, true);
            Utilities.e.b(new mj6((Object) this, (Object) obj, (byte) 0));
        }
    }

    @Override // iqa
    public final void j() {
        pm.i3(new zv5(this, (byte) 18), tl6.G0);
    }

    @Override // iqa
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

    @Override // iqa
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

    @Override // iqa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            pm.x1(editTextBoldCursor);
            return;
        }
        editTextBoldCursor.setText("");
        this.f = bundle;
        String string = bundle.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            this.n = led.a(serializedData, serializedData.readInt32(false), false);
        }
        this.s = bundle.getString("phoneFormated");
        this.w = bundle.getString("phoneHash");
        this.x = bundle.getString("code");
        led ledVar = this.n;
        if (ledVar == null || TextUtils.isEmpty(ledVar.hint)) {
            editTextBoldCursor.setHint((CharSequence) null);
        } else {
            editTextBoldCursor.setHint(this.n.hint);
        }
    }

    @Override // iqa
    public final void updateColors() {
        int i = ave.A6;
        this.d.setTextColor(ave.v0(null, i, false));
        this.b.setTextColor(ave.v0(null, ave.x6, false));
        int v0 = ave.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(ave.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(ave.v0(null, ave.B6, false));
        this.c.setTextColor(ave.v0(null, ave.k6, false));
        this.y.f();
    }
}
