// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m1c extends FrameLayout {
    public final TableRow H;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final yg0 f;
    public final yg0 h;
    public final z6c n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public m1c(Context context, z6c z6cVar) {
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
        this.n = z6cVar;
        TextView b = b(uo6.M0(2131753478, null), false);
        TextView b2 = b(uo6.M0(2131753134, null), false);
        TextView b3 = b(uo6.M0(2131753456, null), false);
        TextView b4 = b(uo6.M0(2131753277, null), false);
        TextView b5 = b(uo6.M0(2131753495, null), false);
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
        yg0 yg0Var = new yg0(context);
        this.f = yg0Var;
        yg0Var.setRoundRadius(cn.M(12.0f));
        yg0 yg0Var2 = new yg0(context);
        this.h = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = uo6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(yg0Var, eff.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = uo6.a0;
        frameLayout.addView(b6, eff.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, uo6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (uo6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = uo6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(yg0Var2, eff.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = uo6.a0;
        frameLayout2.addView(b7, eff.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, uo6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (uo6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (uo6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.H = tableRow4;
        if (uo6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (uo6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        k1c k1cVar = new k1c(this, context, z6cVar);
        k1cVar.addView(tableRow);
        k1cVar.addView(tableRow2);
        k1cVar.addView(tableRow3);
        k1cVar.addView(tableRow4);
        k1cVar.addView(tableRow5);
        if (uo6.a0) {
            z = true;
            k1cVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            k1cVar.setColumnShrinkable(1, true);
        }
        addView(k1cVar, eff.c(-2.0f, -1));
        k1cVar.setOutlineProvider(new tk((byte) 16));
        k1cVar.setClipToOutline(z);
        setPaddingRelative(cn.M(14.0f), cn.M(18.0f), cn.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        z6c z6cVar = this.n;
        if (z) {
            textView = new tj6(getContext(), z6cVar);
            f8c.G(textView, d7c.D6, z6cVar);
            i = d7c.g5;
        } else {
            textView = new TextView(getContext());
            i = d7c.d5;
        }
        f8c.X(textView, i, z6cVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(uo6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(cn.o());
        textView.setText(str);
        f8c.h(d7c.Y6, z6cVar, textView);
        textView.setPadding(cn.M(uo6.a0 ? 32.0f : 12.0f), cn.M(11.0f), cn.M(uo6.a0 ? 12.0f : 32.0f), cn.M(11.0f));
        return textView;
    }
}
