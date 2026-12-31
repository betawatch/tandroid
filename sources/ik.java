// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ik extends rf9 {
    public final /* synthetic */ ii m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik(Context context, int i, j63 j63Var, ii iiVar) {
        super(1, j63Var, context, true);
        this.m1 = iiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, g2i.x(-1, -2, 51));
        d79 d79Var = new d79(context);
        d79Var.f(R.raw.report_police, ws7.E1, ws7.E1, null);
        d79Var.d();
        frameLayout.addView(d79Var, g2i.d(ws7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 24.0f);
        bwe.X(textView, ave.d5, j63Var);
        if (i == 0) {
            textView.setText(rf6.M0(2131745720, null));
        } else if (i == 6) {
            textView.setText(rf6.M0(2131745722, null));
        } else if (i == 1) {
            textView.setText(rf6.M0(2131745719, null));
        } else if (i == 2) {
            textView.setText(rf6.M0(2131745723, null));
        } else if (i == 5) {
            textView.setText(rf6.M0(2131745721, null));
        } else if (i == 100) {
            textView.setText(rf6.M0(2131745759, null));
        }
        TextView m = qp8.m(frameLayout, textView, g2i.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        bwe.X(m, ave.l5, j63Var);
        dd8.o(m, 1, null, 2131745746);
        frameLayout.addView(m, g2i.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        bwe.D(editTextBoldCursor, ave.B6, j63Var);
        int i2 = ave.A6;
        bwe.X(editTextBoldCursor, i2, j63Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        bwe.F(editTextBoldCursor, ave.e6, ave.f6, ave.j7, j63Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(rf6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(rf6.M0(2131745747, null));
        bwe.l(editTextBoldCursor, 30, i2, j63Var);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, g2i.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        qf9 qf9Var = new qf9(context);
        View view = new View(context);
        qf9Var.a = view;
        view.setBackground(sue.f(ave.xi, 8.0f));
        qf9Var.addView(view, g2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        qf9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        bwe.X(textView2, ave.Bi, j63Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        qf9Var.addView(textView2, g2i.e(-2, -2, 17));
        this.k1 = qf9Var;
        qf9Var.setBackground(null);
        qf9Var.setText(rf6.M0(2131745737, null));
        u8i.a(qf9Var);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView(qf9Var, g2i.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
