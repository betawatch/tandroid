// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class el8 extends FrameLayout {
    public final gn a;
    public final TextView b;
    public final yh2 c;
    public final /* synthetic */ gl8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el8(gl8 gl8Var, Context context) {
        super(context);
        this.d = gl8Var;
        asb.h(brb.i5, null, this);
        gn gnVar = new gn(getContext());
        this.a = gnVar;
        gnVar.setTextSize(1, 14.0f);
        gnVar.setTypeface(hm.o());
        int i = brb.f7;
        asb.X(gnVar, i, null);
        gnVar.setSingleLine(true);
        gnVar.setEllipsize(TextUtils.TruncateAt.END);
        gnVar.setGravity((nd6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, i, null);
        textView.setGravity((nd6.a0 ? 5 : 3) | 16);
        yh2 yh2Var = new yh2(this, getContext(), r7);
        this.c = yh2Var;
        yh2Var.setTextSize(hm.L(14.0f));
        asb.U(yh2Var, i, null);
        yh2Var.setGravity(nd6.a0 ? 3 : 5);
        yh2Var.setOnClickListener(new b97(this, (byte) 25));
        boolean z = nd6.a0;
        addView(gnVar, dve.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, dve.d(-2, -1.0f, (nd6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(yh2Var, dve.d(-2, -1.0f, (nd6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        gn gnVar = this.a;
        if (arrayList != null) {
            op7.i(gnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            iu6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = uw3.m(spannableStringBuilder, gnVar.getPaint().getFontMetricsInt(), false, null, 0);
            s67.A5(m, arrayList, gnVar.getPaint().getFontMetricsInt(), false);
            gnVar.setText(m);
        } else {
            gnVar.setText(uw3.m(str, gnVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = nd6.a0 ? new SpannableStringBuilder(bq1.n(i, "% – ")) : new SpannableStringBuilder(te4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new bbc(hm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        yh2 yh2Var = this.c;
        if (i3 == 0) {
            if (this.d.s1.quiz) {
                yh2Var.c(nd6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                yh2Var.c(nd6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            yh2Var.c(nd6.M0(2131746866, null), z, true);
        } else {
            yh2Var.c(nd6.M0(2131746870, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = nd6.a0;
        TextView textView = this.b;
        gn gnVar = this.a;
        if (z2) {
            int left = gnVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = gnVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        yh2 yh2Var = this.c;
        measureChildWithMargins(yh2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, hm.L(32.0f) + yh2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(32.0f));
    }
}
