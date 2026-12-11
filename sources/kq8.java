// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class kq8 extends FrameLayout {
    public final zm a;
    public final TextView b;
    public final pi2 c;
    public final /* synthetic */ mq8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq8(mq8 mq8Var, Context context) {
        super(context);
        this.d = mq8Var;
        hxb.h(jwb.i5, null, this);
        zm zmVar = new zm(getContext());
        this.a = zmVar;
        zmVar.setTextSize(1, 14.0f);
        zmVar.setTypeface(am.o());
        int i = jwb.f7;
        hxb.X(zmVar, i, null);
        zmVar.setSingleLine(true);
        zmVar.setEllipsize(TextUtils.TruncateAt.END);
        zmVar.setGravity((jh6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, i, null);
        textView.setGravity((jh6.a0 ? 5 : 3) | 16);
        pi2 pi2Var = new pi2(this, getContext(), r7);
        this.c = pi2Var;
        pi2Var.setTextSize(am.M(14.0f));
        hxb.U(pi2Var, i, null);
        pi2Var.setGravity(jh6.a0 ? 3 : 5);
        pi2Var.setOnClickListener(new fb7(this, (byte) 27));
        boolean z = jh6.a0;
        addView(zmVar, b1f.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, b1f.d(-2, -1.0f, (jh6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(pi2Var, b1f.d(-2, -1.0f, (jh6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        zm zmVar = this.a;
        if (arrayList != null) {
            ru7.i(zmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            rx6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = ay3.m(spannableStringBuilder, zmVar.getPaint().getFontMetricsInt(), false, null, 0);
            ca7.D5(m, arrayList, zmVar.getPaint().getFontMetricsInt(), false);
            zmVar.setText(m);
        } else {
            zmVar.setText(ay3.m(str, zmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = jh6.a0 ? new SpannableStringBuilder(kq1.p(i, "% – ")) : new SpannableStringBuilder(ah4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new dgc(am.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        pi2 pi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                pi2Var.c(jh6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                pi2Var.c(jh6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            pi2Var.c(jh6.M0(2131746829, null), z, true);
        } else {
            pi2Var.c(jh6.M0(2131746833, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = jh6.a0;
        TextView textView = this.b;
        zm zmVar = this.a;
        if (z2) {
            int left = zmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = zmVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        pi2 pi2Var = this.c;
        measureChildWithMargins(pi2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, am.M(32.0f) + pi2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(32.0f));
    }
}
