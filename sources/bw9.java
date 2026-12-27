// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bw9 extends gv9 implements ypd, god {
    public final bqd n;
    public final Paint r;
    public final Paint s;
    public ux9 w;
    public boolean x;

    public bw9(Context context, bqd bqdVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = bqdVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.el));
        hashSet.add(Integer.valueOf(fqd.fg));
    }

    @Override // gv9
    public final void e(int i) {
        invalidate();
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        int i = this.x ? 0 : this.c;
        int h = (h() - i) / 4;
        arrayList.add(f4h.a((i + h) - an.M(12.0f), 0, an.M(12.0f) + (h() - h), an.M(12.0f)));
    }

    public jn0 getRow() {
        return this.a;
    }

    public final int h() {
        return getMeasuredWidth() - (this.x ? this.c : 0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        hod textSelectionHelper;
        int i = this.x ? 0 : this.c;
        int h = (h() - i) / 4;
        int i2 = i + h;
        int h2 = h() - h;
        ux9 ux9Var = this.w;
        if (ux9Var != null && (textSelectionHelper = ux9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - an.M(12.0f), 0.0f, an.M(12.0f) + h2, an.M(12.0f), an.M(6.0f), an.M(6.0f), this.s);
                float M = (an.M(12.0f) - an.M(1.0f)) / 2.0f;
                RectF rectF = an.P;
                rectF.set(i2, M, h2, an.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, an.M(0.5f), an.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (an.M(12.0f) - an.M(1.0f)) / 2.0f;
        RectF rectF2 = an.P;
        rectF2.set(i2, M2, h2, an.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, an.M(0.5f), an.M(0.5f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(12.0f));
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.el;
        bqd bqdVar = this.n;
        this.r.setColor(fqd.u0(i, bqdVar));
        this.s.setColor(fqd.u0(fqd.fg, bqdVar));
    }
}
