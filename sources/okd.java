// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class okd extends FrameLayout {
    public final TableRow H;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final vg0 f;
    public final vg0 h;
    public final bqd n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public okd(Context context, bqd bqdVar) {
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
        this.n = bqdVar;
        TextView b = b(oo6.M0(2131753478, null), false);
        TextView b2 = b(oo6.M0(2131753134, null), false);
        TextView b3 = b(oo6.M0(2131753456, null), false);
        TextView b4 = b(oo6.M0(2131753277, null), false);
        TextView b5 = b(oo6.M0(2131753495, null), false);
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
        vg0 vg0Var = new vg0(context);
        this.f = vg0Var;
        vg0Var.setRoundRadius(an.M(12.0f));
        vg0 vg0Var2 = new vg0(context);
        this.h = vg0Var2;
        vg0Var2.setRoundRadius(an.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = oo6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(vg0Var, hyg.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = oo6.a0;
        frameLayout.addView(b6, hyg.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, oo6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (oo6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = oo6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(vg0Var2, hyg.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = oo6.a0;
        frameLayout2.addView(b7, hyg.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, oo6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (oo6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (oo6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.H = tableRow4;
        if (oo6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (oo6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        mkd mkdVar = new mkd(this, context, bqdVar);
        mkdVar.addView(tableRow);
        mkdVar.addView(tableRow2);
        mkdVar.addView(tableRow3);
        mkdVar.addView(tableRow4);
        mkdVar.addView(tableRow5);
        if (oo6.a0) {
            z = true;
            mkdVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            mkdVar.setColumnShrinkable(1, true);
        }
        addView(mkdVar, hyg.c(-2.0f, -1));
        mkdVar.setOutlineProvider(new sk((byte) 16));
        mkdVar.setClipToOutline(z);
        setPaddingRelative(an.M(14.0f), an.M(18.0f), an.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        bqd bqdVar = this.n;
        if (z) {
            textView = new nj6(getContext(), bqdVar);
            hrd.G(textView, fqd.D6, bqdVar);
            i = fqd.g5;
        } else {
            textView = new TextView(getContext());
            i = fqd.d5;
        }
        hrd.X(textView, i, bqdVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(oo6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(an.o());
        textView.setText(str);
        hrd.h(fqd.Y6, bqdVar, textView);
        textView.setPadding(an.M(oo6.a0 ? 32.0f : 12.0f), an.M(11.0f), an.M(oo6.a0 ? 12.0f : 32.0f), an.M(11.0f));
        return textView;
    }
}
