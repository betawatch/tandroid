// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ik extends yb9 {
    public final /* synthetic */ ji m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik(Context context, int i, e53 e53Var, ji jiVar) {
        super(1, e53Var, context, true);
        this.m1 = jiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, f2i.x(-1, -2, 51));
        p39 p39Var = new p39(context);
        p39Var.f(R.raw.report_police, jq7.E1, jq7.E1, null);
        p39Var.d();
        frameLayout.addView(p39Var, f2i.d(jq7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 24.0f);
        fwe.X(textView, eve.d5, e53Var);
        if (i == 0) {
            textView.setText(md6.M0(2131745720, null));
        } else if (i == 6) {
            textView.setText(md6.M0(2131745722, null));
        } else if (i == 1) {
            textView.setText(md6.M0(2131745719, null));
        } else if (i == 2) {
            textView.setText(md6.M0(2131745723, null));
        } else if (i == 5) {
            textView.setText(md6.M0(2131745721, null));
        } else if (i == 100) {
            textView.setText(md6.M0(2131745759, null));
        }
        TextView m = qm8.m(frameLayout, textView, f2i.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        fwe.X(m, eve.l5, e53Var);
        s98.o(m, 1, null, 2131745746);
        frameLayout.addView(m, f2i.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        fwe.D(editTextBoldCursor, eve.B6, e53Var);
        int i2 = eve.A6;
        fwe.X(editTextBoldCursor, i2, e53Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        fwe.F(editTextBoldCursor, eve.e6, eve.f6, eve.j7, e53Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(md6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(md6.M0(2131745747, null));
        fwe.l(editTextBoldCursor, 30, i2, e53Var);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, f2i.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        xb9 xb9Var = new xb9(context);
        View view = new View(context);
        xb9Var.a = view;
        view.setBackground(wue.f(eve.xi, 8.0f));
        xb9Var.addView(view, f2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        xb9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        fwe.X(textView2, eve.Bi, e53Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        xb9Var.addView(textView2, f2i.e(-2, -2, 17));
        this.k1 = xb9Var;
        xb9Var.setBackground(null);
        xb9Var.setText(md6.M0(2131745737, null));
        bai.a(xb9Var);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView(xb9Var, f2i.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
