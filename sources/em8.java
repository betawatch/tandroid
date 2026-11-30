// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class em8 extends FrameLayout {
    public final gm a;
    public final TextView b;
    public final ah2 c;
    public final /* synthetic */ gm8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em8(gm8 gm8Var, Context context) {
        super(context);
        this.d = gm8Var;
        vsb.h(xrb.i5, null, this);
        gm gmVar = new gm(getContext());
        this.a = gmVar;
        gmVar.setTextSize(1, 14.0f);
        gmVar.setTypeface(hl.o());
        int i = xrb.f7;
        vsb.X(gmVar, i, null);
        gmVar.setSingleLine(true);
        gmVar.setEllipsize(TextUtils.TruncateAt.END);
        gmVar.setGravity((xd6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, i, null);
        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
        ah2 ah2Var = new ah2(this, getContext(), r7);
        this.c = ah2Var;
        ah2Var.setTextSize(hl.M(14.0f));
        vsb.U(ah2Var, i, null);
        ah2Var.setGravity(xd6.a0 ? 3 : 5);
        ah2Var.setOnClickListener(new tt7(this, (byte) 23));
        boolean z = xd6.a0;
        addView(gmVar, rwe.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, rwe.d(-2, -1.0f, (xd6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ah2Var, rwe.d(-2, -1.0f, (xd6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        gm gmVar = this.a;
        if (arrayList != null) {
            lq7.i(gmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            qu6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = bw3.m(spannableStringBuilder, gmVar.getPaint().getFontMetricsInt(), false, null, 0);
            a77.A5(m, arrayList, gmVar.getPaint().getFontMetricsInt(), false);
            gmVar.setText(m);
        } else {
            gmVar.setText(bw3.m(str, gmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = xd6.a0 ? new SpannableStringBuilder(dp1.n(i, "% – ")) : new SpannableStringBuilder(se4.o(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new xbc(hl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        ah2 ah2Var = this.c;
        if (i3 == 0) {
            if (this.d.s1.quiz) {
                ah2Var.c(xd6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                ah2Var.c(xd6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            ah2Var.c(xd6.M0(2131746890, null), z, true);
        } else {
            ah2Var.c(xd6.M0(2131746894, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = xd6.a0;
        TextView textView = this.b;
        gm gmVar = this.a;
        if (z2) {
            int left = gmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = gmVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        ah2 ah2Var = this.c;
        measureChildWithMargins(ah2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, hl.M(32.0f) + ah2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(32.0f));
    }
}
