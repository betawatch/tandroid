// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class hp8 extends FrameLayout {
    public final om a;
    public final TextView b;
    public final gi2 c;
    public final /* synthetic */ jp8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp8(jp8 jp8Var, Context context) {
        super(context);
        this.d = jp8Var;
        jwb.h(lvb.i5, null, this);
        om omVar = new om(getContext());
        this.a = omVar;
        omVar.setTextSize(1, 14.0f);
        omVar.setTypeface(pl.o());
        int i = lvb.f7;
        jwb.X(omVar, i, null);
        omVar.setSingleLine(true);
        omVar.setEllipsize(TextUtils.TruncateAt.END);
        omVar.setGravity((ag6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, i, null);
        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
        gi2 gi2Var = new gi2(this, getContext(), r7);
        this.c = gi2Var;
        gi2Var.setTextSize(pl.M(14.0f));
        jwb.U(gi2Var, i, null);
        gi2Var.setGravity(ag6.a0 ? 3 : 5);
        gi2Var.setOnClickListener(new is7(this, (byte) 24));
        boolean z = ag6.a0;
        addView(omVar, j0f.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, j0f.d(-2, -1.0f, (ag6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(gi2Var, j0f.d(-2, -1.0f, (ag6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        om omVar = this.a;
        if (arrayList != null) {
            rt7.i(omVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            sw6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = ux3.m(spannableStringBuilder, omVar.getPaint().getFontMetricsInt(), false, null, 0);
            e97.C5(m, arrayList, omVar.getPaint().getFontMetricsInt(), false);
            omVar.setText(m);
        } else {
            omVar.setText(ux3.m(str, omVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = ag6.a0 ? new SpannableStringBuilder(cq1.o(i, "% – ")) : new SpannableStringBuilder(tg4.o(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new ofc(pl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        gi2 gi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                gi2Var.c(ag6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                gi2Var.c(ag6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            gi2Var.c(ag6.M0(2131746845, null), z, true);
        } else {
            gi2Var.c(ag6.M0(2131746849, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ag6.a0;
        TextView textView = this.b;
        om omVar = this.a;
        if (z2) {
            int left = omVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = omVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        gi2 gi2Var = this.c;
        measureChildWithMargins(gi2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, pl.M(32.0f) + gi2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(32.0f));
    }
}
