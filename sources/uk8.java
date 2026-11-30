// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class uk8 extends FrameLayout {
    public final fm a;
    public final TextView b;
    public final zg2 c;
    public final /* synthetic */ wk8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk8(wk8 wk8Var, Context context) {
        super(context);
        this.d = wk8Var;
        nrb.h(pqb.i5, null, this);
        fm fmVar = new fm(getContext());
        this.a = fmVar;
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        int i = pqb.f7;
        nrb.X(fmVar, i, null);
        fmVar.setSingleLine(true);
        fmVar.setEllipsize(TextUtils.TruncateAt.END);
        fmVar.setGravity((sc6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, i, null);
        textView.setGravity((sc6.a0 ? 5 : 3) | 16);
        zg2 zg2Var = new zg2(this, getContext(), r7);
        this.c = zg2Var;
        zg2Var.setTextSize(gl.M(14.0f));
        nrb.U(zg2Var, i, null);
        zg2Var.setGravity(sc6.a0 ? 3 : 5);
        zg2Var.setOnClickListener(new ls7(this, (byte) 23));
        boolean z = sc6.a0;
        addView(fmVar, que.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, que.d(-2, -1.0f, (sc6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(zg2Var, que.d(-2, -1.0f, (sc6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        fm fmVar = this.a;
        if (arrayList != null) {
            ep7.i(fmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            ot6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = yv3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0);
            y57.A5(m, arrayList, fmVar.getPaint().getFontMetricsInt(), false);
            fmVar.setText(m);
        } else {
            fmVar.setText(yv3.m(str, fmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = sc6.a0 ? new SpannableStringBuilder(dp1.n(i, "% – ")) : new SpannableStringBuilder(me4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new qac(gl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        zg2 zg2Var = this.c;
        if (i3 == 0) {
            if (this.d.s1.quiz) {
                zg2Var.c(sc6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                zg2Var.c(sc6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            zg2Var.c(sc6.M0(2131746890, null), z, true);
        } else {
            zg2Var.c(sc6.M0(2131746894, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = sc6.a0;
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
        zg2 zg2Var = this.c;
        measureChildWithMargins(zg2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, gl.M(32.0f) + zg2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(32.0f));
    }
}
