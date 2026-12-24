// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class nq9 extends sp9 implements h0c, pyb {
    public final k0c n;
    public final Paint r;
    public final Paint s;
    public hs9 w;
    public boolean x;

    public nq9(Context context, k0c k0cVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = k0cVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.el));
        hashSet.add(Integer.valueOf(p0c.fg));
    }

    @Override // sp9
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        return getMeasuredWidth() - (this.x ? this.c : 0);
    }

    public vl0 getRow() {
        return this.a;
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        arrayList.add(ncf.a((i + g) - bm.M(12.0f), 0, bm.M(12.0f) + (g() - g), bm.M(12.0f)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        qyb textSelectionHelper;
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        hs9 hs9Var = this.w;
        if (hs9Var != null && (textSelectionHelper = hs9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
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

    @Override // h0c
    public final void updateColors() {
        int i = p0c.el;
        k0c k0cVar = this.n;
        this.r.setColor(p0c.u0(i, k0cVar));
        this.s.setColor(p0c.u0(p0c.fg, k0cVar));
    }
}
