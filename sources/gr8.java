// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class gr8 extends FrameLayout {
    public final mn a;
    public final TextView b;
    public final li2 c;
    public final /* synthetic */ ir8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr8(ir8 ir8Var, Context context) {
        super(context);
        this.d = ir8Var;
        cke.h(aje.c5, null, this);
        mn mnVar = new mn(getContext());
        this.a = mnVar;
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        int i = aje.Z6;
        cke.X(mnVar, i, null);
        mnVar.setSingleLine(true);
        mnVar.setEllipsize(TextUtils.TruncateAt.END);
        mnVar.setGravity((ki6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        cke.X(textView, i, null);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        li2 li2Var = new li2(this, getContext(), r7);
        this.c = li2Var;
        li2Var.setTextSize(nm.M(14.0f));
        cke.U(li2Var, i, null);
        li2Var.setGravity(ki6.a0 ? 3 : 5);
        li2Var.setOnClickListener(new fr8(this, (byte) 0));
        boolean z = ki6.a0;
        addView(mnVar, nqh.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, nqh.d(-2, -1.0f, (ki6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(li2Var, nqh.d(-2, -1.0f, (ki6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        mn mnVar = this.a;
        if (arrayList != null) {
            yv7.i(mnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            sy6.j(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = nz3.m(spannableStringBuilder, mnVar.getPaint().getFontMetricsInt(), false, null, 0);
            xa7.P5(m, arrayList, mnVar.getPaint().getFontMetricsInt(), false);
            mnVar.setText(m);
        } else {
            mnVar.setText(nz3.m(str, mnVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = ki6.a0 ? new SpannableStringBuilder(mq1.o(i, "% – ")) : new SpannableStringBuilder(rh4.p(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new a3f(nm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        li2 li2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                li2Var.c(ki6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                li2Var.c(ki6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            li2Var.c(ki6.M0(2131746735, null), z, true);
        } else {
            li2Var.c(ki6.M0(2131746739, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ki6.a0;
        TextView textView = this.b;
        mn mnVar = this.a;
        if (z2) {
            int left = mnVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = mnVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        li2 li2Var = this.c;
        measureChildWithMargins(li2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, nm.M(32.0f) + li2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(32.0f));
    }
}
