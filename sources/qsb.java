// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qsb extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final mf0 f;
    public final mf0 h;
    public final cyb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public qsb(Context context, cyb cybVar) {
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
        this.n = cybVar;
        TextView b = b(ki6.M0(2131753510, null), false);
        TextView b2 = b(ki6.M0(2131753166, null), false);
        TextView b3 = b(ki6.M0(2131753488, null), false);
        TextView b4 = b(ki6.M0(2131753309, null), false);
        TextView b5 = b(ki6.M0(2131753527, null), false);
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
        boolean z2 = ki6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(mf0Var, l3f.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = ki6.a0;
        frameLayout.addView(b6, l3f.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, ki6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (ki6.a0) {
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
        boolean z4 = ki6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(mf0Var2, l3f.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = ki6.a0;
        frameLayout2.addView(b7, l3f.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, ki6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (ki6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (ki6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (ki6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (ki6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        osb osbVar = new osb(this, context, cybVar);
        osbVar.addView(tableRow);
        osbVar.addView(tableRow2);
        osbVar.addView(tableRow3);
        osbVar.addView(tableRow4);
        osbVar.addView(tableRow5);
        if (ki6.a0) {
            z = true;
            osbVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            osbVar.setColumnShrinkable(1, true);
        }
        addView(osbVar, l3f.c(-2.0f, -1));
        osbVar.setOutlineProvider(new sj((byte) 18));
        osbVar.setClipToOutline(z);
        setPaddingRelative(bm.M(14.0f), bm.M(18.0f), bm.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        cyb cybVar = this.n;
        if (z) {
            textView = new id6(getContext(), cybVar);
            izb.G(textView, gyb.D6, cybVar);
            i = gyb.g5;
        } else {
            textView = new TextView(getContext());
            i = gyb.d5;
        }
        izb.X(textView, i, cybVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(ki6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(bm.o());
        textView.setText(str);
        izb.h(gyb.Y6, cybVar, textView);
        textView.setPadding(bm.M(ki6.a0 ? 32.0f : 12.0f), bm.M(11.0f), bm.M(ki6.a0 ? 12.0f : 32.0f), bm.M(11.0f));
        return textView;
    }
}
