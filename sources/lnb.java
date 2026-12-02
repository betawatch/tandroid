// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class lnb extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ne0 f;
    public final ne0 h;
    public final atb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public lnb(Context context, atb atbVar) {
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
        this.n = atbVar;
        TextView b = b(ue6.M0(2131753508, null), false);
        TextView b2 = b(ue6.M0(2131753164, null), false);
        TextView b3 = b(ue6.M0(2131753486, null), false);
        TextView b4 = b(ue6.M0(2131753307, null), false);
        TextView b5 = b(ue6.M0(2131753525, null), false);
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
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        ne0Var.setRoundRadius(gl.M(12.0f));
        ne0 ne0Var2 = new ne0(context);
        this.h = ne0Var2;
        ne0Var2.setRoundRadius(gl.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = ue6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(ne0Var, vxe.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = ue6.a0;
        frameLayout.addView(b6, vxe.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, ue6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (ue6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = ue6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(ne0Var2, vxe.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = ue6.a0;
        frameLayout2.addView(b7, vxe.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, ue6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (ue6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (ue6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (ue6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (ue6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        jnb jnbVar = new jnb(this, context, atbVar);
        jnbVar.addView(tableRow);
        jnbVar.addView(tableRow2);
        jnbVar.addView(tableRow3);
        jnbVar.addView(tableRow4);
        jnbVar.addView(tableRow5);
        if (ue6.a0) {
            z = true;
            jnbVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            jnbVar.setColumnShrinkable(1, true);
        }
        addView(jnbVar, vxe.c(-2.0f, -1));
        jnbVar.setOutlineProvider(new xi((byte) 18));
        jnbVar.setClipToOutline(z);
        setPaddingRelative(gl.M(14.0f), gl.M(18.0f), gl.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        atb atbVar = this.n;
        if (z) {
            textView = new t96(getContext(), atbVar);
            cub.G(textView, etb.J6, atbVar);
            i = etb.m5;
        } else {
            textView = new TextView(getContext());
            i = etb.j5;
        }
        cub.X(textView, i, atbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(ue6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(gl.o());
        textView.setText(str);
        cub.h(etb.e7, atbVar, textView);
        textView.setPadding(gl.M(ue6.a0 ? 32.0f : 12.0f), gl.M(11.0f), gl.M(ue6.a0 ? 12.0f : 32.0f), gl.M(11.0f));
        return textView;
    }
}
