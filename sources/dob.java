// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dob extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final af0 f;
    public final af0 h;
    public final rtb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public dob(Context context, rtb rtbVar) {
        super(context);
        float f;
        int i;
        float f2;
        int i2;
        boolean z;
        Paint paint = new Paint();
        this.r = paint;
        this.s = new Path();
        this.w = new RectF();
        paint.setStyle(Paint.Style.STROKE);
        this.n = rtbVar;
        TextView b = b(of6.M0(2131753508, null), false);
        TextView b2 = b(of6.M0(2131753164, null), false);
        TextView b3 = b(of6.M0(2131753486, null), false);
        TextView b4 = b(of6.M0(2131753307, null), false);
        TextView b5 = b(of6.M0(2131753525, null), false);
        TextView b6 = b(null, true);
        this.a = b6;
        TextView b7 = b(null, true);
        this.b = b7;
        TextView b8 = b(null, false);
        this.c = b8;
        TextView b9 = b(null, true);
        this.d = b9;
        TextView b10 = b(null, false);
        this.e = b10;
        af0 af0Var = new af0(context);
        this.f = af0Var;
        af0Var.setRoundRadius(ol.M(12.0f));
        af0 af0Var2 = new af0(context);
        this.h = af0Var2;
        af0Var2.setRoundRadius(ol.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = of6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(af0Var, sye.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = of6.a0;
        frameLayout.addView(b6, sye.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, of6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (of6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = of6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(af0Var2, sye.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = of6.a0;
        frameLayout2.addView(b7, sye.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, of6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (of6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (of6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (of6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (of6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        bob bobVar = new bob(this, context, rtbVar);
        bobVar.addView(tableRow);
        bobVar.addView(tableRow2);
        bobVar.addView(tableRow3);
        bobVar.addView(tableRow4);
        bobVar.addView(tableRow5);
        if (of6.a0) {
            z = true;
            bobVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            bobVar.setColumnShrinkable(1, true);
        }
        addView(bobVar, sye.c(-2.0f, -1));
        bobVar.setOutlineProvider(new fj((byte) 18));
        bobVar.setClipToOutline(z);
        setPaddingRelative(ol.M(14.0f), ol.M(18.0f), ol.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        rtb rtbVar = this.n;
        if (z) {
            textView = new ma6(getContext(), rtbVar);
            uub.G(textView, wtb.J6, rtbVar);
            i = wtb.m5;
        } else {
            textView = new TextView(getContext());
            i = wtb.j5;
        }
        uub.X(textView, i, rtbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(of6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(ol.o());
        textView.setText(str);
        uub.h(wtb.e7, rtbVar, textView);
        textView.setPadding(ol.M(of6.a0 ? 32.0f : 12.0f), ol.M(11.0f), ol.M(of6.a0 ? 12.0f : 32.0f), ol.M(11.0f));
        return textView;
    }
}
