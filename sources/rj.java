// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rj extends yj9 {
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
        scrollView.addView(frameLayout, x2f.x(-1, -2, 51));
        db9 db9Var = new db9(context);
        db9Var.f(R.raw.report_police, ov7.E1, ov7.E1, null);
        db9Var.d();
        frameLayout.addView(db9Var, x2f.d(ov7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        zs8.w(textView, 1, 24.0f);
        xyb.X(textView, vxb.d5, s83Var);
        if (i == 0) {
            textView.setText(fi6.M0(2131745831, null));
        } else if (i == 6) {
            textView.setText(fi6.M0(2131745833, null));
        } else if (i == 1) {
            textView.setText(fi6.M0(2131745830, null));
        } else if (i == 2) {
            textView.setText(fi6.M0(2131745834, null));
        } else if (i == 5) {
            textView.setText(fi6.M0(2131745832, null));
        } else if (i == 100) {
            textView.setText(fi6.M0(2131745870, null));
        }
        TextView l = zs8.l(frameLayout, textView, x2f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        xyb.X(l, vxb.l5, s83Var);
        ms9.p(l, 1, null, 2131745857);
        frameLayout.addView(l, x2f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        xyb.D(editTextBoldCursor, vxb.B6, s83Var);
        int i2 = vxb.A6;
        xyb.X(editTextBoldCursor, i2, s83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        xyb.F(editTextBoldCursor, vxb.e6, vxb.f6, vxb.j7, s83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(fi6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(fi6.M0(2131745858, null));
        xyb.l(editTextBoldCursor, 30, i2, s83Var);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, x2f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        xj9 xj9Var = new xj9(context);
        View view = new View(context);
        xj9Var.a = view;
        view.setBackground(nxb.f(vxb.xi, 8.0f));
        xj9Var.addView(view, x2f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        xj9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        xyb.X(textView2, vxb.Bi, s83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        xj9Var.addView(textView2, x2f.e(-2, -2, 17));
        this.h1 = xj9Var;
        xj9Var.setBackground(null);
        xj9Var.setText(fi6.M0(2131745848, null));
        h9f.a(xj9Var);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView(xj9Var, x2f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
