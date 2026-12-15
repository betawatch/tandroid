// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rj extends bk9 {
    public final /* synthetic */ hh j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(Context context, int i, s83 s83Var, hh hhVar) {
        super(1, s83Var, context, true);
        this.j1 = hhVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, h3f.x(-1, -2, 51));
        gb9 gb9Var = new gb9(context);
        gb9Var.f(R.raw.report_police, rv7.E1, rv7.E1, null);
        gb9Var.d();
        frameLayout.addView(gb9Var, h3f.d(rv7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        ct8.w(textView, 1, 24.0f);
        ezb.X(textView, cyb.d5, s83Var);
        if (i == 0) {
            textView.setText(hi6.M0(2131745831, null));
        } else if (i == 6) {
            textView.setText(hi6.M0(2131745833, null));
        } else if (i == 1) {
            textView.setText(hi6.M0(2131745830, null));
        } else if (i == 2) {
            textView.setText(hi6.M0(2131745834, null));
        } else if (i == 5) {
            textView.setText(hi6.M0(2131745832, null));
        } else if (i == 100) {
            textView.setText(hi6.M0(2131745870, null));
        }
        TextView l = ct8.l(frameLayout, textView, h3f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        ezb.X(l, cyb.l5, s83Var);
        ps9.p(l, 1, null, 2131745857);
        frameLayout.addView(l, h3f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        ezb.D(editTextBoldCursor, cyb.B6, s83Var);
        int i2 = cyb.A6;
        ezb.X(editTextBoldCursor, i2, s83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        ezb.F(editTextBoldCursor, cyb.e6, cyb.f6, cyb.j7, s83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(hi6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(hi6.M0(2131745858, null));
        ezb.l(editTextBoldCursor, 30, i2, s83Var);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, h3f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ak9 ak9Var = new ak9(context);
        View view = new View(context);
        ak9Var.a = view;
        view.setBackground(uxb.f(cyb.xi, 8.0f));
        ak9Var.addView(view, h3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        ak9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        ezb.X(textView2, cyb.Bi, s83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        ak9Var.addView(textView2, h3f.e(-2, -2, 17));
        this.h1 = ak9Var;
        ak9Var.setBackground(null);
        ak9Var.setText(hi6.M0(2131745848, null));
        r9f.a(ak9Var);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView(ak9Var, h3f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
