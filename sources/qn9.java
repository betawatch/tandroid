// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qn9 extends vm9 implements fwb, oub {
    public final iwb n;
    public final Paint r;
    public final Paint s;
    public hp9 w;
    public boolean x;

    public qn9(Context context, iwb iwbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = iwbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.kl));
        hashSet.add(Integer.valueOf(nwb.lg));
    }

    @Override // vm9
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        return getMeasuredWidth() - (this.x ? this.c : 0);
    }

    public vl0 getRow() {
        return this.a;
    }

    @Override // oub
    public final void j(ArrayList arrayList) {
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        arrayList.add(i7f.a((i + g) - bm.M(12.0f), 0, bm.M(12.0f) + (g() - g), bm.M(12.0f)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        pub textSelectionHelper;
        int i = this.x ? 0 : this.c;
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        hp9 hp9Var = this.w;
        if (hp9Var != null && (textSelectionHelper = hp9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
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

    @Override // fwb
    public final void updateColors() {
        int i = nwb.kl;
        iwb iwbVar = this.n;
        this.r.setColor(nwb.w0(i, iwbVar));
        this.s.setColor(nwb.w0(nwb.lg, iwbVar));
    }
}
