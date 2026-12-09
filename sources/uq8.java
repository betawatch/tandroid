// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class uq8 extends FrameLayout {
    public final an a;
    public final TextView b;
    public final pi2 c;
    public final /* synthetic */ wq8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq8(wq8 wq8Var, Context context) {
        super(context);
        this.d = wq8Var;
        lxb.h(nwb.i5, null, this);
        an anVar = new an(getContext());
        this.a = anVar;
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        int i = nwb.f7;
        lxb.X(anVar, i, null);
        anVar.setSingleLine(true);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        anVar.setGravity((kh6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        lxb.X(textView, i, null);
        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
        pi2 pi2Var = new pi2(this, getContext(), r7);
        this.c = pi2Var;
        pi2Var.setTextSize(bm.M(14.0f));
        lxb.U(pi2Var, i, null);
        pi2Var.setGravity(kh6.a0 ? 3 : 5);
        pi2Var.setOnClickListener(new sc7(this, (byte) 26));
        boolean z = kh6.a0;
        addView(anVar, k1f.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, k1f.d(-2, -1.0f, (kh6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(pi2Var, k1f.d(-2, -1.0f, (kh6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        an anVar = this.a;
        if (arrayList != null) {
            dv7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            dy6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = dy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            pa7.C5(m, arrayList, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        } else {
            anVar.setText(dy3.m(str, anVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = kh6.a0 ? new SpannableStringBuilder(nq1.p(i, "% – ")) : new SpannableStringBuilder(bh4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new pgc(bm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        pi2 pi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                pi2Var.c(kh6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                pi2Var.c(kh6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            pi2Var.c(kh6.M0(2131746837, null), z, true);
        } else {
            pi2Var.c(kh6.M0(2131746841, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = kh6.a0;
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
        pi2 pi2Var = this.c;
        measureChildWithMargins(pi2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, bm.M(32.0f) + pi2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(32.0f));
    }
}
