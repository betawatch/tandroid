// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class lm9 extends ql9 implements evb, ltb {
    public final hvb n;
    public final Paint r;
    public final Paint s;
    public co9 w;
    public boolean x;

    public lm9(Context context, hvb hvbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = hvbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.ml));
        hashSet.add(Integer.valueOf(lvb.lg));
    }

    @Override // ql9
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        return getMeasuredWidth() - (this.x ? this.c : 0);
    }

    public kl0 getRow() {
        return this.a;
    }

    @Override // ltb
    public final void k(ArrayList arrayList) {
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        arrayList.add(i6f.a((i + g) - pl.M(12.0f), 0, pl.M(12.0f) + (g() - g), pl.M(12.0f)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        mtb textSelectionHelper;
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        co9 co9Var = this.w;
        if (co9Var != null && (textSelectionHelper = co9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - pl.M(12.0f), 0.0f, pl.M(12.0f) + g2, pl.M(12.0f), pl.M(6.0f), pl.M(6.0f), this.s);
                float M = (pl.M(12.0f) - pl.M(1.0f)) / 2.0f;
                RectF rectF = pl.P;
                rectF.set(i2, M, g2, pl.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, pl.M(0.5f), pl.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (pl.M(12.0f) - pl.M(1.0f)) / 2.0f;
        RectF rectF2 = pl.P;
        rectF2.set(i2, M2, g2, pl.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, pl.M(0.5f), pl.M(0.5f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(12.0f));
    }

    @Override // evb
    public final void updateColors() {
        int i = lvb.ml;
        hvb hvbVar = this.n;
        this.r.setColor(lvb.v0(i, hvbVar));
        this.s.setColor(lvb.v0(lvb.lg, hvbVar));
    }
}
