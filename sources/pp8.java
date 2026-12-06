// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class pp8 extends FrameLayout {
    public final tm a;
    public final TextView b;
    public final li2 c;
    public final /* synthetic */ rp8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp8(rp8 rp8Var, Context context) {
        super(context);
        this.d = rp8Var;
        qwb.h(svb.i5, null, this);
        tm tmVar = new tm(getContext());
        this.a = tmVar;
        tmVar.setTextSize(1, 14.0f);
        tmVar.setTypeface(ul.o());
        int i = svb.f7;
        qwb.X(tmVar, i, null);
        tmVar.setSingleLine(true);
        tmVar.setEllipsize(TextUtils.TruncateAt.END);
        tmVar.setGravity((fg6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, i, null);
        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
        li2 li2Var = new li2(this, getContext(), r7);
        this.c = li2Var;
        li2Var.setTextSize(ul.M(14.0f));
        qwb.U(li2Var, i, null);
        li2Var.setGravity(fg6.a0 ? 3 : 5);
        li2Var.setOnClickListener(new os7(this, (byte) 24));
        boolean z = fg6.a0;
        addView(tmVar, n0f.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, n0f.d(-2, -1.0f, (fg6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(li2Var, n0f.d(-2, -1.0f, (fg6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        tm tmVar = this.a;
        if (arrayList != null) {
            yt7.i(tmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            yw6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = yx3.m(spannableStringBuilder, tmVar.getPaint().getFontMetricsInt(), false, null, 0);
            k97.C5(m, arrayList, tmVar.getPaint().getFontMetricsInt(), false);
            tmVar.setText(m);
        } else {
            tmVar.setText(yx3.m(str, tmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = fg6.a0 ? new SpannableStringBuilder(iq1.p(i, "% – ")) : new SpannableStringBuilder(xg4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new vfc(ul.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        li2 li2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                li2Var.c(fg6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                li2Var.c(fg6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            li2Var.c(fg6.M0(2131746846, null), z, true);
        } else {
            li2Var.c(fg6.M0(2131746850, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fg6.a0;
        TextView textView = this.b;
        tm tmVar = this.a;
        if (z2) {
            int left = tmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = tmVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        li2 li2Var = this.c;
        measureChildWithMargins(li2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, ul.M(32.0f) + li2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(32.0f));
    }
}
