// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hlb extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final df0 f;
    public final df0 h;
    public final wqb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public hlb(Context context, wqb wqbVar) {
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
        this.n = wqbVar;
        TextView b = b(nd6.M0(2131753484, null), false);
        TextView b2 = b(nd6.M0(2131753140, null), false);
        TextView b3 = b(nd6.M0(2131753462, null), false);
        TextView b4 = b(nd6.M0(2131753283, null), false);
        TextView b5 = b(nd6.M0(2131753501, null), false);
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
        df0 df0Var = new df0(context);
        this.f = df0Var;
        df0Var.setRoundRadius(hm.L(12.0f));
        df0 df0Var2 = new df0(context);
        this.h = df0Var2;
        df0Var2.setRoundRadius(hm.L(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = nd6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(df0Var, dve.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = nd6.a0;
        frameLayout.addView(b6, dve.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, nd6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (nd6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = nd6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(df0Var2, dve.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = nd6.a0;
        frameLayout2.addView(b7, dve.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, nd6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (nd6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (nd6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (nd6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (nd6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        flb flbVar = new flb(this, context, wqbVar);
        flbVar.addView(tableRow);
        flbVar.addView(tableRow2);
        flbVar.addView(tableRow3);
        flbVar.addView(tableRow4);
        flbVar.addView(tableRow5);
        if (nd6.a0) {
            z = true;
            flbVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            flbVar.setColumnShrinkable(1, true);
        }
        addView(flbVar, dve.c(-2.0f, -1));
        flbVar.setOutlineProvider(new yj((byte) 18));
        flbVar.setClipToOutline(z);
        setPaddingRelative(hm.L(14.0f), hm.L(18.0f), hm.L(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        wqb wqbVar = this.n;
        if (z) {
            textView = new n86(getContext(), wqbVar);
            asb.G(textView, brb.J6, wqbVar);
            i = brb.m5;
        } else {
            textView = new TextView(getContext());
            i = brb.j5;
        }
        asb.X(textView, i, wqbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(nd6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
            return textView;
        }
        textView.setTypeface(hm.o());
        textView.setText(str);
        asb.h(brb.e7, wqbVar, textView);
        textView.setPadding(hm.L(nd6.a0 ? 32.0f : 12.0f), hm.L(11.0f), hm.L(nd6.a0 ? 12.0f : 32.0f), hm.L(11.0f));
        return textView;
    }
}
