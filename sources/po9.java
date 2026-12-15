// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class po9 extends un9 implements vxb, ewb {
    public final yxb n;
    public final Paint r;
    public final Paint s;
    public jq9 w;
    public boolean x;

    public po9(Context context, yxb yxbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = yxbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.el));
        hashSet.add(Integer.valueOf(cyb.fg));
    }

    @Override // un9
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        return getMeasuredWidth() - (this.x ? this.c : 0);
    }

    public wl0 getRow() {
        return this.a;
    }

    @Override // ewb
    public final void j(ArrayList arrayList) {
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        arrayList.add(d9f.a((i + g) - bm.M(12.0f), 0, bm.M(12.0f) + (g() - g), bm.M(12.0f)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        fwb textSelectionHelper;
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        jq9 jq9Var = this.w;
        if (jq9Var != null && (textSelectionHelper = jq9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int T = RecyclerView.T(this);
            if (T >= 0 && T >= textSelectionHelper.p0 && T <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - bm.M(12.0f), 0.0f, bm.M(12.0f) + g2, bm.M(12.0f), bm.M(6.0f), bm.M(6.0f), this.s);
                float M = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
                RectF rectF = bm.P;
                rectF.set(i2, M, g2, bm.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, bm.M(0.5f), bm.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (bm.M(12.0f) - bm.M(1.0f)) / 2.0f;
        RectF rectF2 = bm.P;
        rectF2.set(i2, M2, g2, bm.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, bm.M(0.5f), bm.M(0.5f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(12.0f));
    }

    @Override // vxb
    public final void updateColors() {
        int i = cyb.el;
        yxb yxbVar = this.n;
        this.r.setColor(cyb.u0(i, yxbVar));
        this.s.setColor(cyb.u0(cyb.fg, yxbVar));
    }
}
