// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ei9 extends jh9 implements hqb, pob {
    public final kqb n;
    public final Paint r;
    public final Paint s;
    public vj9 w;
    public boolean x;

    public ei9(Context context, kqb kqbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = kqbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.ml));
        hashSet.add(Integer.valueOf(pqb.lg));
    }

    @Override // jh9
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        return getMeasuredWidth() - (this.x ? this.c : 0);
    }

    public mk0 getRow() {
        return this.a;
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        arrayList.add(q0f.a((i + g) - gl.M(12.0f), 0, gl.M(12.0f) + (g() - g), gl.M(12.0f)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        qob textSelectionHelper;
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        vj9 vj9Var = this.w;
        if (vj9Var != null && (textSelectionHelper = vj9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - gl.M(12.0f), 0.0f, gl.M(12.0f) + g2, gl.M(12.0f), gl.M(6.0f), gl.M(6.0f), this.s);
                float M = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
                RectF rectF = gl.P;
                rectF.set(i2, M, g2, gl.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, gl.M(0.5f), gl.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (gl.M(12.0f) - gl.M(1.0f)) / 2.0f;
        RectF rectF2 = gl.P;
        rectF2.set(i2, M2, g2, gl.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, gl.M(0.5f), gl.M(0.5f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(12.0f));
    }

    @Override // hqb
    public final void updateColors() {
        int i = pqb.ml;
        kqb kqbVar = this.n;
        this.r.setColor(pqb.v0(i, kqbVar));
        this.s.setColor(pqb.v0(pqb.lg, kqbVar));
    }
}
