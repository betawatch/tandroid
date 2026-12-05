// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rpb extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final bf0 f;
    public final bf0 h;
    public final hvb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public rpb(Context context, hvb hvbVar) {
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
        this.n = hvbVar;
        TextView b = b(ag6.M0(2131753508, null), false);
        TextView b2 = b(ag6.M0(2131753164, null), false);
        TextView b3 = b(ag6.M0(2131753486, null), false);
        TextView b4 = b(ag6.M0(2131753307, null), false);
        TextView b5 = b(ag6.M0(2131753525, null), false);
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
        boolean z2 = ag6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(bf0Var, j0f.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = ag6.a0;
        frameLayout.addView(b6, j0f.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, ag6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (ag6.a0) {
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
        boolean z4 = ag6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(bf0Var2, j0f.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = ag6.a0;
        frameLayout2.addView(b7, j0f.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, ag6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (ag6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (ag6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (ag6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (ag6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        ppb ppbVar = new ppb(this, context, hvbVar);
        ppbVar.addView(tableRow);
        ppbVar.addView(tableRow2);
        ppbVar.addView(tableRow3);
        ppbVar.addView(tableRow4);
        ppbVar.addView(tableRow5);
        if (ag6.a0) {
            z = true;
            ppbVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            ppbVar.setColumnShrinkable(1, true);
        }
        addView(ppbVar, j0f.c(-2.0f, -1));
        ppbVar.setOutlineProvider(new gj((byte) 18));
        ppbVar.setClipToOutline(z);
        setPaddingRelative(pl.M(14.0f), pl.M(18.0f), pl.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        hvb hvbVar = this.n;
        if (z) {
            textView = new ya6(getContext(), hvbVar);
            jwb.G(textView, lvb.J6, hvbVar);
            i = lvb.m5;
        } else {
            textView = new TextView(getContext());
            i = lvb.j5;
        }
        jwb.X(textView, i, hvbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(ag6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(pl.o());
        textView.setText(str);
        jwb.h(lvb.e7, hvbVar, textView);
        textView.setPadding(pl.M(ag6.a0 ? 32.0f : 12.0f), pl.M(11.0f), pl.M(ag6.a0 ? 12.0f : 32.0f), pl.M(11.0f));
        return textView;
    }
}
