// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ksb extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final mf0 f;
    public final mf0 h;
    public final yxb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public ksb(Context context, yxb yxbVar) {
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
        this.n = yxbVar;
        TextView b = b(hi6.M0(2131753510, null), false);
        TextView b2 = b(hi6.M0(2131753166, null), false);
        TextView b3 = b(hi6.M0(2131753488, null), false);
        TextView b4 = b(hi6.M0(2131753309, null), false);
        TextView b5 = b(hi6.M0(2131753527, null), false);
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
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        mf0Var.setRoundRadius(bm.M(12.0f));
        mf0 mf0Var2 = new mf0(context);
        this.h = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = hi6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(mf0Var, h3f.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = hi6.a0;
        frameLayout.addView(b6, h3f.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, hi6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (hi6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = hi6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(mf0Var2, h3f.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = hi6.a0;
        frameLayout2.addView(b7, h3f.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, hi6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (hi6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (hi6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (hi6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (hi6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        isb isbVar = new isb(this, context, yxbVar);
        isbVar.addView(tableRow);
        isbVar.addView(tableRow2);
        isbVar.addView(tableRow3);
        isbVar.addView(tableRow4);
        isbVar.addView(tableRow5);
        if (hi6.a0) {
            z = true;
            isbVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            isbVar.setColumnShrinkable(1, true);
        }
        addView(isbVar, h3f.c(-2.0f, -1));
        isbVar.setOutlineProvider(new sj((byte) 18));
        isbVar.setClipToOutline(z);
        setPaddingRelative(bm.M(14.0f), bm.M(18.0f), bm.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        yxb yxbVar = this.n;
        if (z) {
            textView = new fd6(getContext(), yxbVar);
            ezb.G(textView, cyb.D6, yxbVar);
            i = cyb.g5;
        } else {
            textView = new TextView(getContext());
            i = cyb.d5;
        }
        ezb.X(textView, i, yxbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(hi6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(bm.o());
        textView.setText(str);
        ezb.h(cyb.Y6, yxbVar, textView);
        textView.setPadding(bm.M(hi6.a0 ? 32.0f : 12.0f), bm.M(11.0f), bm.M(hi6.a0 ? 12.0f : 32.0f), bm.M(11.0f));
        return textView;
    }
}
