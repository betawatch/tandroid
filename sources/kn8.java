// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class kn8 extends FrameLayout {
    public final fm a;
    public final TextView b;
    public final th2 c;
    public final /* synthetic */ mn8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn8(mn8 mn8Var, Context context) {
        super(context);
        this.d = mn8Var;
        cub.h(etb.i5, null, this);
        fm fmVar = new fm(getContext());
        this.a = fmVar;
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        int i = etb.f7;
        cub.X(fmVar, i, null);
        fmVar.setSingleLine(true);
        fmVar.setEllipsize(TextUtils.TruncateAt.END);
        fmVar.setGravity((ue6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        cub.X(textView, i, null);
        textView.setGravity((ue6.a0 ? 5 : 3) | 16);
        th2 th2Var = new th2(this, getContext(), r7);
        this.c = th2Var;
        th2Var.setTextSize(gl.M(14.0f));
        cub.U(th2Var, i, null);
        th2Var.setGravity(ue6.a0 ? 3 : 5);
        th2Var.setOnClickListener(new yu7(this, (byte) 23));
        boolean z = ue6.a0;
        addView(fmVar, vxe.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, vxe.d(-2, -1.0f, (ue6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(th2Var, vxe.d(-2, -1.0f, (ue6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        fm fmVar = this.a;
        if (arrayList != null) {
            or7.i(fmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            nv6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0);
            z77.A5(m, arrayList, fmVar.getPaint().getFontMetricsInt(), false);
            fmVar.setText(m);
        } else {
            fmVar.setText(yw3.m(str, fmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = ue6.a0 ? new SpannableStringBuilder(pp1.n(i, "% – ")) : new SpannableStringBuilder(nf4.o(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new edc(gl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        th2 th2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                th2Var.c(ue6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                th2Var.c(ue6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            th2Var.c(ue6.M0(2131746885, null), z, true);
        } else {
            th2Var.c(ue6.M0(2131746889, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ue6.a0;
        TextView textView = this.b;
        fm fmVar = this.a;
        if (z2) {
            int left = fmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = fmVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        th2 th2Var = this.c;
        measureChildWithMargins(th2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, gl.M(32.0f) + th2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(32.0f));
    }
}
