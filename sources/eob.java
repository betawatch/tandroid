// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class eob extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final bf0 f;
    public final bf0 h;
    public final stb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public eob(Context context, stb stbVar) {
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
        this.n = stbVar;
        TextView b = b(qf6.M0(2131753508, null), false);
        TextView b2 = b(qf6.M0(2131753164, null), false);
        TextView b3 = b(qf6.M0(2131753486, null), false);
        TextView b4 = b(qf6.M0(2131753307, null), false);
        TextView b5 = b(qf6.M0(2131753525, null), false);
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
        bf0 bf0Var = new bf0(context);
        this.f = bf0Var;
        bf0Var.setRoundRadius(pl.M(12.0f));
        bf0 bf0Var2 = new bf0(context);
        this.h = bf0Var2;
        bf0Var2.setRoundRadius(pl.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = qf6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(bf0Var, sye.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = qf6.a0;
        frameLayout.addView(b6, sye.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, qf6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (qf6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = qf6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(bf0Var2, sye.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = qf6.a0;
        frameLayout2.addView(b7, sye.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, qf6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (qf6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (qf6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (qf6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (qf6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        cob cobVar = new cob(this, context, stbVar);
        cobVar.addView(tableRow);
        cobVar.addView(tableRow2);
        cobVar.addView(tableRow3);
        cobVar.addView(tableRow4);
        cobVar.addView(tableRow5);
        if (qf6.a0) {
            z = true;
            cobVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            cobVar.setColumnShrinkable(1, true);
        }
        addView(cobVar, sye.c(-2.0f, -1));
        cobVar.setOutlineProvider(new gj((byte) 18));
        cobVar.setClipToOutline(z);
        setPaddingRelative(pl.M(14.0f), pl.M(18.0f), pl.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        stb stbVar = this.n;
        if (z) {
            textView = new oa6(getContext(), stbVar);
            uub.G(textView, wtb.J6, stbVar);
            i = wtb.m5;
        } else {
            textView = new TextView(getContext());
            i = wtb.j5;
        }
        uub.X(textView, i, stbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(qf6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(pl.o());
        textView.setText(str);
        uub.h(wtb.e7, stbVar, textView);
        textView.setPadding(pl.M(qf6.a0 ? 32.0f : 12.0f), pl.M(11.0f), pl.M(qf6.a0 ? 12.0f : 32.0f), pl.M(11.0f));
        return textView;
    }
}
