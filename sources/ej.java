// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ej extends mg9 {
    public final /* synthetic */ ug j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Context context, int i, w73 w73Var, ug ugVar) {
        super(1, w73Var, context, true);
        this.j1 = ugVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, tye.x(-1, -2, 51));
        o79 o79Var = new o79(context);
        o79Var.f(R.raw.report_police, es7.E1, es7.E1, null);
        o79Var.d();
        frameLayout.addView(o79Var, tye.d(es7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        op8.v(textView, 1, 24.0f);
        vub.X(textView, xtb.j5, w73Var);
        if (i == 0) {
            textView.setText(pf6.M0(2131745905, null));
        } else if (i == 6) {
            textView.setText(pf6.M0(2131745907, null));
        } else if (i == 1) {
            textView.setText(pf6.M0(2131745904, null));
        } else if (i == 2) {
            textView.setText(pf6.M0(2131745908, null));
        } else if (i == 5) {
            textView.setText(pf6.M0(2131745906, null));
        } else if (i == 100) {
            textView.setText(pf6.M0(2131745944, null));
        }
        TextView l = op8.l(frameLayout, textView, tye.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        vub.X(l, xtb.r5, w73Var);
        dn9.q(l, 1, null, 2131745931);
        frameLayout.addView(l, tye.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        vub.D(editTextBoldCursor, xtb.H6, w73Var);
        int i2 = xtb.G6;
        vub.X(editTextBoldCursor, i2, w73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        vub.F(editTextBoldCursor, xtb.k6, xtb.l6, xtb.p7, w73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(pf6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(pf6.M0(2131745932, null));
        vub.l(editTextBoldCursor, 30, i2, w73Var);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, tye.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        lg9 lg9Var = new lg9(context);
        View view = new View(context);
        lg9Var.a = view;
        view.setBackground(otb.f(xtb.Fi, 8.0f));
        lg9Var.addView(view, tye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        lg9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        vub.X(textView2, xtb.Ji, w73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        lg9Var.addView(textView2, tye.e(-2, -2, 17));
        this.h1 = lg9Var;
        lg9Var.setBackground(null);
        lg9Var.setText(pf6.M0(2131745922, null));
        e5f.a(lg9Var);
        view.setOnClickListener(new w0(this, i, (byte) 22));
        frameLayout.addView(lg9Var, tye.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
