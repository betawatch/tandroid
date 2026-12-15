// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rj extends ck9 {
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
        scrollView.addView(frameLayout, j3f.x(-1, -2, 51));
        hb9 hb9Var = new hb9(context);
        hb9Var.f(R.raw.report_police, sv7.E1, sv7.E1, null);
        hb9Var.d();
        frameLayout.addView(hb9Var, j3f.d(sv7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        dt8.w(textView, 1, 24.0f);
        gzb.X(textView, eyb.d5, s83Var);
        if (i == 0) {
            textView.setText(ii6.M0(2131745831, null));
        } else if (i == 6) {
            textView.setText(ii6.M0(2131745833, null));
        } else if (i == 1) {
            textView.setText(ii6.M0(2131745830, null));
        } else if (i == 2) {
            textView.setText(ii6.M0(2131745834, null));
        } else if (i == 5) {
            textView.setText(ii6.M0(2131745832, null));
        } else if (i == 100) {
            textView.setText(ii6.M0(2131745870, null));
        }
        TextView l = dt8.l(frameLayout, textView, j3f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        gzb.X(l, eyb.l5, s83Var);
        qs9.p(l, 1, null, 2131745857);
        frameLayout.addView(l, j3f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        gzb.D(editTextBoldCursor, eyb.B6, s83Var);
        int i2 = eyb.A6;
        gzb.X(editTextBoldCursor, i2, s83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        gzb.F(editTextBoldCursor, eyb.e6, eyb.f6, eyb.j7, s83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(ii6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ii6.M0(2131745858, null));
        gzb.l(editTextBoldCursor, 30, i2, s83Var);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, j3f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        bk9 bk9Var = new bk9(context);
        View view = new View(context);
        bk9Var.a = view;
        view.setBackground(wxb.f(eyb.xi, 8.0f));
        bk9Var.addView(view, j3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        bk9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        gzb.X(textView2, eyb.Bi, s83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        bk9Var.addView(textView2, j3f.e(-2, -2, 17));
        this.h1 = bk9Var;
        bk9Var.setBackground(null);
        bk9Var.setText(ii6.M0(2131745848, null));
        t9f.a(bk9Var);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView(bk9Var, j3f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
