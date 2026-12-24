// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sk extends us9 {
    public final /* synthetic */ ii m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk(Context context, int i, cb3 cb3Var, ii iiVar) {
        super(1, cb3Var, context, true);
        this.m1 = iiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, mgf.x(-1, -2, 51));
        yj9 yj9Var = new yj9(context);
        yj9Var.f(R.raw.report_police, j38.E1, j38.E1, null);
        yj9Var.d();
        frameLayout.addView(yj9Var, mgf.d(j38.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        j19.w(textView, 1, 24.0f);
        n9c.X(textView, l8c.d5, cb3Var);
        if (i == 0) {
            textView.setText(xo6.M0(2131745750, null));
        } else if (i == 6) {
            textView.setText(xo6.M0(2131745752, null));
        } else if (i == 1) {
            textView.setText(xo6.M0(2131745749, null));
        } else if (i == 2) {
            textView.setText(xo6.M0(2131745753, null));
        } else if (i == 5) {
            textView.setText(xo6.M0(2131745751, null));
        } else if (i == 100) {
            textView.setText(xo6.M0(2131745789, null));
        }
        TextView m = j19.m(frameLayout, textView, mgf.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        n9c.X(m, l8c.l5, cb3Var);
        dg9.q(m, 1, null, 2131745776);
        frameLayout.addView(m, mgf.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        n9c.D(editTextBoldCursor, l8c.B6, cb3Var);
        int i2 = l8c.A6;
        n9c.X(editTextBoldCursor, i2, cb3Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        n9c.F(editTextBoldCursor, l8c.e6, l8c.f6, l8c.j7, cb3Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(xo6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(xo6.M0(2131745777, null));
        n9c.l(editTextBoldCursor, 30, i2, cb3Var);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, mgf.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ts9 ts9Var = new ts9(context);
        View view = new View(context);
        ts9Var.a = view;
        view.setBackground(d8c.f(l8c.xi, 8.0f));
        ts9Var.addView(view, mgf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        ts9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        n9c.X(textView2, l8c.Bi, cb3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        ts9Var.addView(textView2, mgf.e(-2, -2, 17));
        this.k1 = ts9Var;
        ts9Var.setBackground(null);
        ts9Var.setText(xo6.M0(2131745767, null));
        anf.a(ts9Var);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView(ts9Var, mgf.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
