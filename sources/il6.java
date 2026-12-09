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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class il6 extends nva {
    public final /* synthetic */ nn6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final la9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final c28 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public il6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        this.E = nn6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        la9 la9Var = new la9(context);
        this.e = la9Var;
        la9Var.f(R.raw.tsv_setup_intro, dv7.E1, dv7.E1, null);
        la9Var.setAutoRepeat(false);
        frameLayout.addView(la9Var, k1f.e(dv7.E1, dv7.E1, 1));
        byte b = 8;
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, k1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(kh6.M0(2131742294, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(kh6.M0(2131748459, null));
                addView(textView2, k1f.t(-2, -2, 1, 12, 8, 12, 0));
                c28 c28Var = new c28(context, null);
                this.y = c28Var;
                c28Var.setText(kh6.M0(2131751074, null));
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
                editTextBoldCursor.setInputType(dv7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!kh6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new cu0(this, b));
                c28Var.e(editTextBoldCursor);
                c28Var.addView(editTextBoldCursor, k1f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 13));
                addView(c28Var, k1f.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                op9.q(textView3, 19, null, 2131750544);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(bm.M(2.0f), 1.0f);
                textView3.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, k1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, k1f.r(-1, -1, 80));
                kv9.d(textView3);
                textView3.setOnClickListener(new ix5(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, k1f.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(bm.o());
        textView4.setText(kh6.M0(2131742294, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView4, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(kh6.M0(2131748459, null));
        addView(textView22, k1f.t(-2, -2, 1, 12, 8, 12, 0));
        c28 c28Var2 = new c28(context, null);
        this.y = c28Var2;
        c28Var2.setText(kh6.M0(2131751074, null));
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
        editTextBoldCursor2.setInputType(dv7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!kh6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new cu0(this, b));
        c28Var2.e(editTextBoldCursor2);
        c28Var2.addView(editTextBoldCursor2, k1f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 13));
        addView(c28Var2, k1f.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        op9.q(textView32, 19, null, 2131750544);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(bm.M(2.0f), 1.0f);
        textView32.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, k1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, k1f.r(-1, -1, 80));
        kv9.d(textView32);
        textView32.setOnClickListener(new ix5(this, context, (byte) 11));
    }

    @Override // nva
    public final boolean b() {
        return true;
    }

    @Override // nva
    public final boolean c(boolean z) {
        this.h = false;
        this.E.y1(true, true);
        this.f = null;
        return true;
    }

    @Override // nva
    public final void d() {
        this.h = false;
    }

    @Override // nva
    public String getHeaderName() {
        return kh6.M0(2131748461, "LoginPassword");
    }

    @Override // nva
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            nn6.E1(this.y, true);
        } else {
            this.h = true;
            this.E.B1(0, true);
            Utilities.e.b(new g76(this, obj, (byte) 19));
        }
    }

    @Override // nva
    public final void j() {
        bm.g3(new l66(this, (byte) 13), nn6.C0);
    }

    @Override // nva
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

    @Override // nva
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

    @Override // nva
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

    @Override // nva
    public final void updateColors() {
        int i = nwb.G6;
        this.d.setTextColor(nwb.x0(null, i, false));
        this.b.setTextColor(nwb.x0(null, nwb.D6, false));
        int x0 = nwb.x0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(x0);
        editTextBoldCursor.setCursorColor(nwb.x0(null, i, false));
        editTextBoldCursor.setHintTextColor(nwb.x0(null, nwb.H6, false));
        this.c.setTextColor(nwb.x0(null, nwb.q6, false));
        this.y.f();
    }
}
