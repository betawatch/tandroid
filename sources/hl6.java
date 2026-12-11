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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hl6 extends hva {
    public final /* synthetic */ nn6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ca9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final r18 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hl6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        this.E = nn6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ca9 ca9Var = new ca9(context);
        this.e = ca9Var;
        ca9Var.f(R.raw.tsv_setup_intro, ru7.E1, ru7.E1, null);
        ca9Var.setAutoRepeat(false);
        frameLayout.addView(ca9Var, b1f.e(ru7.E1, ru7.E1, 1));
        byte b = 8;
        if (!am.P1()) {
            Point point = am.q;
            if (point.x <= point.y || am.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, b1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(am.o());
                textView.setText(jh6.M0(2131742280, null));
                textView.setGravity(17);
                textView.setLineSpacing(am.M(2.0f), 1.0f);
                addView(textView, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(am.M(2.0f), 1.0f);
                textView2.setText(jh6.M0(2131748451, null));
                addView(textView2, b1f.t(-2, -2, 1, 12, 8, 12, 0));
                r18 r18Var = new r18(context, null);
                this.y = r18Var;
                r18Var.setText(jh6.M0(2131751075, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(am.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = am.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(ru7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!jh6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new cu0(this, b));
                r18Var.e(editTextBoldCursor);
                r18Var.addView(editTextBoldCursor, b1f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 14));
                addView(r18Var, b1f.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                gp9.q(textView3, 19, null, 2131750545);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(am.M(2.0f), 1.0f);
                textView3.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, b1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, b1f.r(-1, -1, 80));
                op9.d(textView3);
                textView3.setOnClickListener(new gx5(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, b1f.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(am.o());
        textView4.setText(jh6.M0(2131742280, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView4, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(am.M(2.0f), 1.0f);
        textView22.setText(jh6.M0(2131748451, null));
        addView(textView22, b1f.t(-2, -2, 1, 12, 8, 12, 0));
        r18 r18Var2 = new r18(context, null);
        this.y = r18Var2;
        r18Var2.setText(jh6.M0(2131751075, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(am.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = am.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(ru7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!jh6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new cu0(this, b));
        r18Var2.e(editTextBoldCursor2);
        r18Var2.addView(editTextBoldCursor2, b1f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 14));
        addView(r18Var2, b1f.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        gp9.q(textView32, 19, null, 2131750545);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(am.M(2.0f), 1.0f);
        textView32.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, b1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, b1f.r(-1, -1, 80));
        op9.d(textView32);
        textView32.setOnClickListener(new gx5(this, context, (byte) 11));
    }

    @Override // hva
    public final boolean b() {
        return true;
    }

    @Override // hva
    public final boolean c(boolean z) {
        this.h = false;
        this.E.z1(true, true);
        this.f = null;
        return true;
    }

    @Override // hva
    public final void d() {
        this.h = false;
    }

    @Override // hva
    public String getHeaderName() {
        return jh6.M0(2131748453, "LoginPassword");
    }

    @Override // hva
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            nn6.F1(this.y, true);
        } else {
            this.h = true;
            this.E.C1(0, true);
            Utilities.e.b(new b76(this, obj, (byte) 20));
        }
    }

    @Override // hva
    public final void j() {
        am.g3(new s76(this, (byte) 11), nn6.C0);
    }

    @Override // hva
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

    @Override // hva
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

    @Override // hva
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            am.w1(editTextBoldCursor);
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

    @Override // hva
    public final void updateColors() {
        int i = jwb.G6;
        this.d.setTextColor(jwb.x0(null, i, false));
        this.b.setTextColor(jwb.x0(null, jwb.D6, false));
        int x0 = jwb.x0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(x0);
        editTextBoldCursor.setCursorColor(jwb.x0(null, i, false));
        editTextBoldCursor.setHintTextColor(jwb.x0(null, jwb.H6, false));
        this.c.setTextColor(jwb.x0(null, jwb.q6, false));
        this.y.f();
    }
}
