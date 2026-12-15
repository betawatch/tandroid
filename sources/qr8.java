// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class qr8 extends FrameLayout {
    public final an a;
    public final TextView b;
    public final bj2 c;
    public final /* synthetic */ sr8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr8(sr8 sr8Var, Context context) {
        super(context);
        this.d = sr8Var;
        izb.h(gyb.c5, null, this);
        an anVar = new an(getContext());
        this.a = anVar;
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        int i = gyb.Z6;
        izb.X(anVar, i, null);
        anVar.setSingleLine(true);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        anVar.setGravity((ki6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        izb.X(textView, i, null);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        bj2 bj2Var = new bj2(this, getContext(), r7);
        this.c = bj2Var;
        bj2Var.setTextSize(bm.M(14.0f));
        izb.U(bj2Var, i, null);
        bj2Var.setGravity(ki6.a0 ? 3 : 5);
        bj2Var.setOnClickListener(new gc7(this, (byte) 27));
        boolean z = ki6.a0;
        addView(anVar, l3f.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, l3f.d(-2, -1.0f, (ki6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(bj2Var, l3f.d(-2, -1.0f, (ki6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        an anVar = this.a;
        if (arrayList != null) {
            uv7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            sy6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = ry3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            db7.E5(m, arrayList, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        } else {
            anVar.setText(ry3.m(str, anVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = ki6.a0 ? new SpannableStringBuilder(ds1.q(i, "% – ")) : new SpannableStringBuilder(jo4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new hic(bm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        bj2 bj2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                bj2Var.c(ki6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                bj2Var.c(ki6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            bj2Var.c(ki6.M0(2131746813, null), z, true);
        } else {
            bj2Var.c(ki6.M0(2131746817, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ki6.a0;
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
        bj2 bj2Var = this.c;
        measureChildWithMargins(bj2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, bm.M(32.0f) + bj2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(32.0f));
    }
}
