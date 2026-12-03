// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fj extends mg9 {
    public final /* synthetic */ vg j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(Context context, int i, x73 x73Var, vg vgVar) {
        super(1, x73Var, context, true);
        this.j1 = vgVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, sye.x(-1, -2, 51));
        o79 o79Var = new o79(context);
        o79Var.f(R.raw.report_police, es7.E1, es7.E1, null);
        o79Var.d();
        frameLayout.addView(o79Var, sye.d(es7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        op8.v(textView, 1, 24.0f);
        uub.X(textView, wtb.j5, x73Var);
        if (i == 0) {
            textView.setText(qf6.M0(2131745903, null));
        } else if (i == 6) {
            textView.setText(qf6.M0(2131745905, null));
        } else if (i == 1) {
            textView.setText(qf6.M0(2131745902, null));
        } else if (i == 2) {
            textView.setText(qf6.M0(2131745906, null));
        } else if (i == 5) {
            textView.setText(qf6.M0(2131745904, null));
        } else if (i == 100) {
            textView.setText(qf6.M0(2131745942, null));
        }
        TextView l = op8.l(frameLayout, textView, sye.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        uub.X(l, wtb.r5, x73Var);
        ep9.p(l, 1, null, 2131745929);
        frameLayout.addView(l, sye.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        uub.D(editTextBoldCursor, wtb.H6, x73Var);
        int i2 = wtb.G6;
        uub.X(editTextBoldCursor, i2, x73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        uub.F(editTextBoldCursor, wtb.k6, wtb.l6, wtb.p7, x73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(qf6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(qf6.M0(2131745930, null));
        uub.l(editTextBoldCursor, 30, i2, x73Var);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, sye.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        lg9 lg9Var = new lg9(context);
        View view = new View(context);
        lg9Var.a = view;
        view.setBackground(otb.f(wtb.Fi, 8.0f));
        lg9Var.addView(view, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        lg9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        uub.X(textView2, wtb.Ji, x73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        lg9Var.addView(textView2, sye.e(-2, -2, 17));
        this.h1 = lg9Var;
        lg9Var.setBackground(null);
        lg9Var.setText(qf6.M0(2131745920, null));
        d5f.a(lg9Var);
        view.setOnClickListener(new w0(this, i, (byte) 22));
        frameLayout.addView(lg9Var, sye.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
