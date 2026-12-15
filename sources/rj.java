// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rj extends ek9 {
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
        scrollView.addView(frameLayout, l3f.x(-1, -2, 51));
        jb9 jb9Var = new jb9(context);
        jb9Var.f(R.raw.report_police, uv7.E1, uv7.E1, null);
        jb9Var.d();
        frameLayout.addView(jb9Var, l3f.d(uv7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        ft8.w(textView, 1, 24.0f);
        izb.X(textView, gyb.d5, s83Var);
        if (i == 0) {
            textView.setText(ki6.M0(2131745831, null));
        } else if (i == 6) {
            textView.setText(ki6.M0(2131745833, null));
        } else if (i == 1) {
            textView.setText(ki6.M0(2131745830, null));
        } else if (i == 2) {
            textView.setText(ki6.M0(2131745834, null));
        } else if (i == 5) {
            textView.setText(ki6.M0(2131745832, null));
        } else if (i == 100) {
            textView.setText(ki6.M0(2131745870, null));
        }
        TextView l = ft8.l(frameLayout, textView, l3f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        izb.X(l, gyb.l5, s83Var);
        ss9.p(l, 1, null, 2131745857);
        frameLayout.addView(l, l3f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        izb.D(editTextBoldCursor, gyb.B6, s83Var);
        int i2 = gyb.A6;
        izb.X(editTextBoldCursor, i2, s83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        izb.F(editTextBoldCursor, gyb.e6, gyb.f6, gyb.j7, s83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(ki6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ki6.M0(2131745858, null));
        izb.l(editTextBoldCursor, 30, i2, s83Var);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, l3f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        dk9 dk9Var = new dk9(context);
        View view = new View(context);
        dk9Var.a = view;
        view.setBackground(yxb.f(gyb.xi, 8.0f));
        dk9Var.addView(view, l3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        dk9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        izb.X(textView2, gyb.Bi, s83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        dk9Var.addView(textView2, l3f.e(-2, -2, 17));
        this.h1 = dk9Var;
        dk9Var.setBackground(null);
        dk9Var.setText(ki6.M0(2131745848, null));
        v9f.a(dk9Var);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView(dk9Var, l3f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
