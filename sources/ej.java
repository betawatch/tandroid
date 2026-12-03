// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ej extends lg9 {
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
        scrollView.addView(frameLayout, sye.x(-1, -2, 51));
        n79 n79Var = new n79(context);
        n79Var.f(R.raw.report_police, ds7.E1, ds7.E1, null);
        n79Var.d();
        frameLayout.addView(n79Var, sye.d(ds7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        np8.v(textView, 1, 24.0f);
        uub.X(textView, wtb.j5, w73Var);
        if (i == 0) {
            textView.setText(of6.M0(2131745905, null));
        } else if (i == 6) {
            textView.setText(of6.M0(2131745907, null));
        } else if (i == 1) {
            textView.setText(of6.M0(2131745904, null));
        } else if (i == 2) {
            textView.setText(of6.M0(2131745908, null));
        } else if (i == 5) {
            textView.setText(of6.M0(2131745906, null));
        } else if (i == 100) {
            textView.setText(of6.M0(2131745944, null));
        }
        TextView l = np8.l(frameLayout, textView, sye.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        uub.X(l, wtb.r5, w73Var);
        cn9.q(l, 1, null, 2131745931);
        frameLayout.addView(l, sye.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        uub.D(editTextBoldCursor, wtb.H6, w73Var);
        int i2 = wtb.G6;
        uub.X(editTextBoldCursor, i2, w73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        uub.F(editTextBoldCursor, wtb.k6, wtb.l6, wtb.p7, w73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(of6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(of6.M0(2131745932, null));
        uub.l(editTextBoldCursor, 30, i2, w73Var);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, sye.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        kg9 kg9Var = new kg9(context);
        View view = new View(context);
        kg9Var.a = view;
        view.setBackground(ntb.f(wtb.Fi, 8.0f));
        kg9Var.addView(view, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        kg9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        uub.X(textView2, wtb.Ji, w73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        kg9Var.addView(textView2, sye.e(-2, -2, 17));
        this.h1 = kg9Var;
        kg9Var.setBackground(null);
        kg9Var.setText(of6.M0(2131745922, null));
        d5f.a(kg9Var);
        view.setOnClickListener(new w0(this, i, (byte) 22));
        frameLayout.addView(kg9Var, sye.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
