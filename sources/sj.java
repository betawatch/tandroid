// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sj extends cr9 {
    public final /* synthetic */ ih m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj(Context context, int i, y93 y93Var, ih ihVar) {
        super(1, y93Var, context, true);
        this.m1 = ihVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, zdf.x(-1, -2, 51));
        ei9 ei9Var = new ei9(context);
        ei9Var.f(R.raw.report_police, v18.E1, v18.E1, null);
        ei9Var.d();
        frameLayout.addView(ei9Var, zdf.d(v18.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 24.0f);
        m7c.X(textView, j6c.d5, y93Var);
        if (i == 0) {
            textView.setText(on6.M0(2131745795, null));
        } else if (i == 6) {
            textView.setText(on6.M0(2131745797, null));
        } else if (i == 1) {
            textView.setText(on6.M0(2131745794, null));
        } else if (i == 2) {
            textView.setText(on6.M0(2131745798, null));
        } else if (i == 5) {
            textView.setText(on6.M0(2131745796, null));
        } else if (i == 100) {
            textView.setText(on6.M0(2131745834, null));
        }
        TextView l = wz8.l(frameLayout, textView, zdf.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        m7c.X(l, j6c.l5, y93Var);
        le9.q(l, 1, null, 2131745821);
        frameLayout.addView(l, zdf.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        m7c.D(editTextBoldCursor, j6c.B6, y93Var);
        int i2 = j6c.A6;
        m7c.X(editTextBoldCursor, i2, y93Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        m7c.F(editTextBoldCursor, j6c.e6, j6c.f6, j6c.j7, y93Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(on6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(on6.M0(2131745822, null));
        m7c.l(editTextBoldCursor, 30, i2, y93Var);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, zdf.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        br9 br9Var = new br9(context);
        View view = new View(context);
        br9Var.a = view;
        view.setBackground(b6c.f(j6c.xi, 8.0f));
        br9Var.addView(view, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        br9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        m7c.X(textView2, j6c.Bi, y93Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        br9Var.addView(textView2, zdf.e(-2, -2, 17));
        this.k1 = br9Var;
        br9Var.setBackground(null);
        br9Var.setText(on6.M0(2131745812, null));
        nkf.a(br9Var);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView(br9Var, zdf.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
