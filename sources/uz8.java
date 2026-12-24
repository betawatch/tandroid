// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class uz8 extends FrameLayout {
    public final bo a;
    public final TextView b;
    public final hl2 c;
    public final /* synthetic */ wz8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz8(wz8 wz8Var, Context context) {
        super(context);
        this.d = wz8Var;
        n9c.h(l8c.c5, null, this);
        bo boVar = new bo(getContext());
        this.a = boVar;
        boVar.setTextSize(1, 14.0f);
        boVar.setTypeface(cn.o());
        int i = l8c.Z6;
        n9c.X(boVar, i, null);
        boVar.setSingleLine(true);
        boVar.setEllipsize(TextUtils.TruncateAt.END);
        boVar.setGravity((xo6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, i, null);
        textView.setGravity((xo6.a0 ? 5 : 3) | 16);
        hl2 hl2Var = new hl2(this, getContext(), r7);
        this.c = hl2Var;
        hl2Var.setTextSize(cn.M(14.0f));
        n9c.U(hl2Var, i, null);
        hl2Var.setGravity(xo6.a0 ? 3 : 5);
        hl2Var.setOnClickListener(new jx6(this, (byte) 29));
        boolean z = xo6.a0;
        addView(boVar, mgf.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, mgf.d(-2, -1.0f, (xo6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(hl2Var, mgf.d(-2, -1.0f, (xo6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        bo boVar = this.a;
        if (arrayList != null) {
            j38.i(boVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            x57.i(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = u24.m(spannableStringBuilder, boVar.getPaint().getFontMetricsInt(), false, null, 0);
            fi7.O5(m, arrayList, boVar.getPaint().getFontMetricsInt(), false);
            boVar.setText(m);
        } else {
            boVar.setText(u24.m(str, boVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = xo6.a0 ? new SpannableStringBuilder(ds1.o(i, "% – ")) : new SpannableStringBuilder(rl4.p(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new etc(cn.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        hl2 hl2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                hl2Var.c(xo6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                hl2Var.c(xo6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            hl2Var.c(xo6.M0(2131746732, null), z, true);
        } else {
            hl2Var.c(xo6.M0(2131746736, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = xo6.a0;
        TextView textView = this.b;
        bo boVar = this.a;
        if (z2) {
            int left = boVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = boVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        hl2 hl2Var = this.c;
        measureChildWithMargins(hl2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, cn.M(32.0f) + hl2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(32.0f));
    }
}
