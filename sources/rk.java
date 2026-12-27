// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rk extends pr9 {
    public final /* synthetic */ hi m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(Context context, int i, ta3 ta3Var, hi hiVar) {
        super(1, ta3Var, context, true);
        this.m1 = hiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, hyg.x(-1, -2, 51));
        ti9 ti9Var = new ti9(context);
        ti9Var.f(R.raw.report_police, q28.E1, q28.E1, null);
        ti9Var.d();
        frameLayout.addView(ti9Var, hyg.d(q28.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        g09.w(textView, 1, 24.0f);
        hrd.X(textView, fqd.d5, ta3Var);
        if (i == 0) {
            textView.setText(oo6.M0(2131745753, null));
        } else if (i == 6) {
            textView.setText(oo6.M0(2131745755, null));
        } else if (i == 1) {
            textView.setText(oo6.M0(2131745752, null));
        } else if (i == 2) {
            textView.setText(oo6.M0(2131745756, null));
        } else if (i == 5) {
            textView.setText(oo6.M0(2131745754, null));
        } else if (i == 100) {
            textView.setText(oo6.M0(2131745792, null));
        }
        TextView m = g09.m(frameLayout, textView, hyg.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        hrd.X(m, fqd.l5, ta3Var);
        dd9.p(m, 1, null, 2131745779);
        frameLayout.addView(m, hyg.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        hrd.D(editTextBoldCursor, fqd.B6, ta3Var);
        int i2 = fqd.A6;
        hrd.X(editTextBoldCursor, i2, ta3Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        hrd.F(editTextBoldCursor, fqd.e6, fqd.f6, fqd.j7, ta3Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(oo6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(oo6.M0(2131745780, null));
        hrd.l(editTextBoldCursor, 30, i2, ta3Var);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, hyg.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        or9 or9Var = new or9(context);
        View view = new View(context);
        or9Var.a = view;
        view.setBackground(xpd.f(fqd.xi, 8.0f));
        or9Var.addView(view, hyg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        or9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        hrd.X(textView2, fqd.Bi, ta3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        or9Var.addView(textView2, hyg.e(-2, -2, 17));
        this.k1 = or9Var;
        or9Var.setBackground(null);
        or9Var.setText(oo6.M0(2131745770, null));
        y4h.a(or9Var);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView(or9Var, hyg.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
