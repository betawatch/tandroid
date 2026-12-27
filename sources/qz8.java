// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class qz8 extends FrameLayout {
    public final zn a;
    public final TextView b;
    public final yk2 c;
    public final /* synthetic */ sz8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz8(sz8 sz8Var, Context context) {
        super(context);
        this.d = sz8Var;
        qsd.h(ord.c5, null, this);
        zn znVar = new zn(getContext());
        this.a = znVar;
        znVar.setTextSize(1, 14.0f);
        znVar.setTypeface(an.o());
        int i = ord.Z6;
        qsd.X(znVar, i, null);
        znVar.setSingleLine(true);
        znVar.setEllipsize(TextUtils.TruncateAt.END);
        znVar.setGravity((qo6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, i, null);
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        yk2 yk2Var = new yk2(this, getContext(), r7);
        this.c = yk2Var;
        yk2Var.setTextSize(an.M(14.0f));
        qsd.U(yk2Var, i, null);
        yk2Var.setGravity(qo6.a0 ? 3 : 5);
        yk2Var.setOnClickListener(new pz8(this, (byte) 0));
        boolean z = qo6.a0;
        addView(znVar, tzg.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, tzg.d(-2, -1.0f, (qo6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(yk2Var, tzg.d(-2, -1.0f, (qo6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        zn znVar = this.a;
        if (arrayList != null) {
            e38.i(znVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            q57.i(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = p24.m(spannableStringBuilder, znVar.getPaint().getFontMetricsInt(), false, null, 0);
            vh7.O5(m, arrayList, znVar.getPaint().getFontMetricsInt(), false);
            znVar.setText(m);
        } else {
            znVar.setText(p24.m(str, znVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = qo6.a0 ? new SpannableStringBuilder(xr1.o(i, "% – ")) : new SpannableStringBuilder(kl4.p(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new ice(an.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        yk2 yk2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                yk2Var.c(qo6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                yk2Var.c(qo6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            yk2Var.c(qo6.M0(2131746735, null), z, true);
        } else {
            yk2Var.c(qo6.M0(2131746739, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = qo6.a0;
        TextView textView = this.b;
        zn znVar = this.a;
        if (z2) {
            int left = znVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = znVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        yk2 yk2Var = this.c;
        measureChildWithMargins(yk2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, an.M(32.0f) + yk2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(32.0f));
    }
}
