// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rk extends os9 {
    public final /* synthetic */ hi m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(Context context, int i, ua3 ua3Var, hi hiVar) {
        super(1, ua3Var, context, true);
        this.m1 = hiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, tzg.x(-1, -2, 51));
        tj9 tj9Var = new tj9(context);
        tj9Var.f(R.raw.report_police, e38.E1, e38.E1, null);
        tj9Var.d();
        frameLayout.addView(tj9Var, tzg.d(e38.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        g19.w(textView, 1, 24.0f);
        qsd.X(textView, ord.d5, ua3Var);
        if (i == 0) {
            textView.setText(qo6.M0(2131745753, null));
        } else if (i == 6) {
            textView.setText(qo6.M0(2131745755, null));
        } else if (i == 1) {
            textView.setText(qo6.M0(2131745752, null));
        } else if (i == 2) {
            textView.setText(qo6.M0(2131745756, null));
        } else if (i == 5) {
            textView.setText(qo6.M0(2131745754, null));
        } else if (i == 100) {
            textView.setText(qo6.M0(2131745792, null));
        }
        TextView m = g19.m(frameLayout, textView, tzg.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        qsd.X(m, ord.l5, ua3Var);
        de9.p(m, 1, null, 2131745779);
        frameLayout.addView(m, tzg.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        qsd.D(editTextBoldCursor, ord.B6, ua3Var);
        int i2 = ord.A6;
        qsd.X(editTextBoldCursor, i2, ua3Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        qsd.F(editTextBoldCursor, ord.e6, ord.f6, ord.j7, ua3Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(qo6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(qo6.M0(2131745780, null));
        qsd.l(editTextBoldCursor, 30, i2, ua3Var);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, tzg.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ns9 ns9Var = new ns9(context);
        View view = new View(context);
        ns9Var.a = view;
        view.setBackground(grd.f(ord.xi, 8.0f));
        ns9Var.addView(view, tzg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        ns9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        qsd.X(textView2, ord.Bi, ua3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        ns9Var.addView(textView2, tzg.e(-2, -2, 17));
        this.k1 = ns9Var;
        ns9Var.setBackground(null);
        ns9Var.setText(qo6.M0(2131745770, null));
        m6h.a(ns9Var);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView(ns9Var, tzg.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
