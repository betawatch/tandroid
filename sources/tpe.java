// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tpe extends FrameLayout {
    public final TableRow H;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final vf0 f;
    public final vf0 h;
    public final ave n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public tpe(Context context, ave aveVar) {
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
        this.n = aveVar;
        TextView b = b(md6.M0(2131753478, null), false);
        TextView b2 = b(md6.M0(2131753134, null), false);
        TextView b3 = b(md6.M0(2131753456, null), false);
        TextView b4 = b(md6.M0(2131753277, null), false);
        TextView b5 = b(md6.M0(2131753495, null), false);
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
        vf0 vf0Var = new vf0(context);
        this.f = vf0Var;
        vf0Var.setRoundRadius(pm.M(12.0f));
        vf0 vf0Var2 = new vf0(context);
        this.h = vf0Var2;
        vf0Var2.setRoundRadius(pm.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = md6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(vf0Var, f2i.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = md6.a0;
        frameLayout.addView(b6, f2i.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, md6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (md6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = md6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(vf0Var2, f2i.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = md6.a0;
        frameLayout2.addView(b7, f2i.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, md6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (md6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (md6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.H = tableRow4;
        if (md6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (md6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        rpe rpeVar = new rpe(this, context, aveVar);
        rpeVar.addView(tableRow);
        rpeVar.addView(tableRow2);
        rpeVar.addView(tableRow3);
        rpeVar.addView(tableRow4);
        rpeVar.addView(tableRow5);
        if (md6.a0) {
            z = true;
            rpeVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            rpeVar.setColumnShrinkable(1, true);
        }
        addView(rpeVar, f2i.c(-2.0f, -1));
        rpeVar.setOutlineProvider(new jk((byte) 19));
        rpeVar.setClipToOutline(z);
        setPaddingRelative(pm.M(14.0f), pm.M(18.0f), pm.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        ave aveVar = this.n;
        if (z) {
            textView = new x76(getContext(), aveVar);
            fwe.G(textView, eve.D6, aveVar);
            i = eve.g5;
        } else {
            textView = new TextView(getContext());
            i = eve.d5;
        }
        fwe.X(textView, i, aveVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(md6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(pm.o());
        textView.setText(str);
        fwe.h(eve.Y6, aveVar, textView);
        textView.setPadding(pm.M(md6.a0 ? 32.0f : 12.0f), pm.M(11.0f), pm.M(md6.a0 ? 12.0f : 32.0f), pm.M(11.0f));
        return textView;
    }
}
