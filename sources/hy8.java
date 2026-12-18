// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class hy8 extends FrameLayout {
    public final bn a;
    public final TextView b;
    public final ek2 c;
    public final /* synthetic */ jy8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy8(jy8 jy8Var, Context context) {
        super(context);
        this.d = jy8Var;
        m7c.h(j6c.c5, null, this);
        bn bnVar = new bn(getContext());
        this.a = bnVar;
        bnVar.setTextSize(1, 14.0f);
        bnVar.setTypeface(cm.o());
        int i = j6c.Z6;
        m7c.X(bnVar, i, null);
        bnVar.setSingleLine(true);
        bnVar.setEllipsize(TextUtils.TruncateAt.END);
        bnVar.setGravity((on6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, i, null);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        ek2 ek2Var = new ek2(this, getContext(), r7);
        this.c = ek2Var;
        ek2Var.setTextSize(cm.M(14.0f));
        m7c.U(ek2Var, i, null);
        ek2Var.setGravity(on6.a0 ? 3 : 5);
        ek2Var.setOnClickListener(new k67(this, (byte) 28));
        boolean z = on6.a0;
        addView(bnVar, zdf.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, zdf.d(-2, -1.0f, (on6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ek2Var, zdf.d(-2, -1.0f, (on6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        bn bnVar = this.a;
        if (arrayList != null) {
            v18.i(bnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            l47.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = m14.m(spannableStringBuilder, bnVar.getPaint().getFontMetricsInt(), false, null, 0);
            ug7.H5(m, arrayList, bnVar.getPaint().getFontMetricsInt(), false);
            bnVar.setText(m);
        } else {
            bnVar.setText(m14.m(str, bnVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = on6.a0 ? new SpannableStringBuilder(fr1.o(i, "% – ")) : new SpannableStringBuilder(nk4.p(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new wqc(cm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        ek2 ek2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                ek2Var.c(on6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                ek2Var.c(on6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            ek2Var.c(on6.M0(2131746777, null), z, true);
        } else {
            ek2Var.c(on6.M0(2131746781, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = on6.a0;
        TextView textView = this.b;
        bn bnVar = this.a;
        if (z2) {
            int left = bnVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = bnVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        ek2 ek2Var = this.c;
        measureChildWithMargins(ek2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, cm.M(32.0f) + ek2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(32.0f));
    }
}
