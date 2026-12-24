// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rj extends am9 {
    public final /* synthetic */ hh j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(Context context, int i, n83 n83Var, hh hhVar) {
        super(1, n83Var, context, true);
        this.j1 = hhVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, o6f.x(-1, -2, 51));
        fd9 fd9Var = new fd9(context);
        fd9Var.f(R.raw.report_police, xw7.E1, xw7.E1, null);
        fd9Var.d();
        frameLayout.addView(fd9Var, o6f.d(xw7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 24.0f);
        r1c.X(textView, p0c.d5, n83Var);
        if (i == 0) {
            textView.setText(wi6.M0(2131745781, null));
        } else if (i == 6) {
            textView.setText(wi6.M0(2131745783, null));
        } else if (i == 1) {
            textView.setText(wi6.M0(2131745780, null));
        } else if (i == 2) {
            textView.setText(wi6.M0(2131745784, null));
        } else if (i == 5) {
            textView.setText(wi6.M0(2131745782, null));
        } else if (i == 100) {
            textView.setText(wi6.M0(2131745820, null));
        }
        TextView m = vu8.m(frameLayout, textView, o6f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        r1c.X(m, p0c.l5, n83Var);
        nu9.q(m, 1, null, 2131745807);
        frameLayout.addView(m, o6f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        r1c.D(editTextBoldCursor, p0c.B6, n83Var);
        int i2 = p0c.A6;
        r1c.X(editTextBoldCursor, i2, n83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        r1c.F(editTextBoldCursor, p0c.e6, p0c.f6, p0c.j7, n83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(wi6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(wi6.M0(2131745808, null));
        r1c.l(editTextBoldCursor, 30, i2, n83Var);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, o6f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        zl9 zl9Var = new zl9(context);
        View view = new View(context);
        zl9Var.a = view;
        view.setBackground(g0c.f(p0c.xi, 8.0f));
        zl9Var.addView(view, o6f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        zl9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        r1c.X(textView2, p0c.Bi, n83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        zl9Var.addView(textView2, o6f.e(-2, -2, 17));
        this.h1 = zl9Var;
        zl9Var.setBackground(null);
        zl9Var.setText(wi6.M0(2131745798, null));
        cdf.a(zl9Var);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView(zl9Var, o6f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
