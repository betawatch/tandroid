// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gk extends cl9 {
    public final /* synthetic */ fi m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk(Context context, int i, y73 y73Var, fi fiVar) {
        super(1, y73Var, context, true);
        this.m1 = fiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, euh.x(-1, -2, 51));
        lc9 lc9Var = new lc9(context);
        lc9Var.f(R.raw.report_police, ex7.E1, ex7.E1, null);
        lc9Var.d();
        frameLayout.addView(lc9Var, euh.d(ex7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 24.0f);
        ane.X(textView, yle.d5, y73Var);
        if (i == 0) {
            textView.setText(fj6.M0(2131745720, null));
        } else if (i == 6) {
            textView.setText(fj6.M0(2131745722, null));
        } else if (i == 1) {
            textView.setText(fj6.M0(2131745719, null));
        } else if (i == 2) {
            textView.setText(fj6.M0(2131745723, null));
        } else if (i == 5) {
            textView.setText(fj6.M0(2131745721, null));
        } else if (i == 100) {
            textView.setText(fj6.M0(2131745759, null));
        }
        TextView m = nu8.m(frameLayout, textView, euh.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        ane.X(m, yle.l5, y73Var);
        y69.p(m, 1, null, 2131745746);
        frameLayout.addView(m, euh.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        ane.D(editTextBoldCursor, yle.B6, y73Var);
        int i2 = yle.A6;
        ane.X(editTextBoldCursor, i2, y73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        ane.F(editTextBoldCursor, yle.e6, yle.f6, yle.j7, y73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(fj6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(fj6.M0(2131745747, null));
        ane.l(editTextBoldCursor, 30, i2, y73Var);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, euh.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        bl9 bl9Var = new bl9(context);
        View view = new View(context);
        bl9Var.a = view;
        view.setBackground(qle.f(yle.xi, 8.0f));
        bl9Var.addView(view, euh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        bl9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        ane.X(textView2, yle.Bi, y73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        bl9Var.addView(textView2, euh.e(-2, -2, 17));
        this.k1 = bl9Var;
        bl9Var.setBackground(null);
        bl9Var.setText(fj6.M0(2131745737, null));
        u0i.a(bl9Var);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView(bl9Var, euh.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
