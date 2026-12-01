// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class knb extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ne0 f;
    public final ne0 h;
    public final ysb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public knb(Context context, ysb ysbVar) {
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
        this.n = ysbVar;
        TextView b = b(ve6.M0(2131753508, null), false);
        TextView b2 = b(ve6.M0(2131753164, null), false);
        TextView b3 = b(ve6.M0(2131753486, null), false);
        TextView b4 = b(ve6.M0(2131753307, null), false);
        TextView b5 = b(ve6.M0(2131753525, null), false);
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
        boolean z2 = ve6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(ne0Var, uxe.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = ve6.a0;
        frameLayout.addView(b6, uxe.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, ve6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (ve6.a0) {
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
        boolean z4 = ve6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(ne0Var2, uxe.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = ve6.a0;
        frameLayout2.addView(b7, uxe.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, ve6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (ve6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (ve6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (ve6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (ve6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        inb inbVar = new inb(this, context, ysbVar);
        inbVar.addView(tableRow);
        inbVar.addView(tableRow2);
        inbVar.addView(tableRow3);
        inbVar.addView(tableRow4);
        inbVar.addView(tableRow5);
        if (ve6.a0) {
            z = true;
            inbVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            inbVar.setColumnShrinkable(1, true);
        }
        addView(inbVar, uxe.c(-2.0f, -1));
        inbVar.setOutlineProvider(new xi((byte) 18));
        inbVar.setClipToOutline(z);
        setPaddingRelative(gl.M(14.0f), gl.M(18.0f), gl.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        ysb ysbVar = this.n;
        if (z) {
            textView = new t96(getContext(), ysbVar);
            aub.G(textView, ctb.J6, ysbVar);
            i = ctb.m5;
        } else {
            textView = new TextView(getContext());
            i = ctb.j5;
        }
        aub.X(textView, i, ysbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(ve6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(gl.o());
        textView.setText(str);
        aub.h(ctb.e7, ysbVar, textView);
        textView.setPadding(gl.M(ve6.a0 ? 32.0f : 12.0f), gl.M(11.0f), gl.M(ve6.a0 ? 12.0f : 32.0f), gl.M(11.0f));
        return textView;
    }
}
