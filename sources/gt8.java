// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class gt8 extends FrameLayout {
    public final an a;
    public final TextView b;
    public final bj2 c;
    public final /* synthetic */ it8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt8(it8 it8Var, Context context) {
        super(context);
        this.d = it8Var;
        r1c.h(p0c.c5, null, this);
        an anVar = new an(getContext());
        this.a = anVar;
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        int i = p0c.Z6;
        r1c.X(anVar, i, null);
        anVar.setSingleLine(true);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        anVar.setGravity((wi6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, i, null);
        textView.setGravity((wi6.a0 ? 5 : 3) | 16);
        bj2 bj2Var = new bj2(this, getContext(), r7);
        this.c = bj2Var;
        bj2Var.setTextSize(bm.M(14.0f));
        r1c.U(bj2Var, i, null);
        bj2Var.setGravity(wi6.a0 ? 3 : 5);
        bj2Var.setOnClickListener(new v17(this, (byte) 28));
        boolean z = wi6.a0;
        addView(anVar, o6f.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, o6f.d(-2, -1.0f, (wi6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(bj2Var, o6f.d(-2, -1.0f, (wi6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        an anVar = this.a;
        if (arrayList != null) {
            xw7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            uz6.i(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = sy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            fc7.M5(m, arrayList, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        } else {
            anVar.setText(sy3.m(str, anVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = wi6.a0 ? new SpannableStringBuilder(xr1.q(i, "% – ")) : new SpannableStringBuilder(ho4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new vkc(bm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        bj2 bj2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                bj2Var.c(wi6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                bj2Var.c(wi6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            bj2Var.c(wi6.M0(2131746763, null), z, true);
        } else {
            bj2Var.c(wi6.M0(2131746767, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = wi6.a0;
        TextView textView = this.b;
        an anVar = this.a;
        if (z2) {
            int left = anVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = anVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        bj2 bj2Var = this.c;
        measureChildWithMargins(bj2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, bm.M(32.0f) + bj2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(32.0f));
    }
}
