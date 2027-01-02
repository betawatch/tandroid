// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class dg9 extends lf9 implements xue, ete {
    public final ave n;
    public final Paint r;
    public final Paint s;
    public qh9 w;
    public boolean x;

    public dg9(Context context, ave aveVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = aveVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.el));
        hashSet.add(Integer.valueOf(eve.fg));
    }

    @Override // lf9
    public final void e(int i) {
        invalidate();
    }

    public em0 getRow() {
        return this.a;
    }

    public final int h() {
        return getMeasuredWidth() - (this.x ? this.c : 0);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        int i = this.x ? 0 : this.c;
        int h = (h() - i) / 4;
        arrayList.add(g8i.a((i + h) - pm.M(12.0f), 0, pm.M(12.0f) + (h() - h), pm.M(12.0f)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        fte textSelectionHelper;
        int i = this.x ? 0 : this.c;
        int h = (h() - i) / 4;
        int i2 = i + h;
        int h2 = h() - h;
        qh9 qh9Var = this.w;
        if (qh9Var != null && (textSelectionHelper = qh9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - pm.M(12.0f), 0.0f, pm.M(12.0f) + h2, pm.M(12.0f), pm.M(6.0f), pm.M(6.0f), this.s);
                float M = (pm.M(12.0f) - pm.M(1.0f)) / 2.0f;
                RectF rectF = pm.P;
                rectF.set(i2, M, h2, pm.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, pm.M(0.5f), pm.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (pm.M(12.0f) - pm.M(1.0f)) / 2.0f;
        RectF rectF2 = pm.P;
        rectF2.set(i2, M2, h2, pm.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, pm.M(0.5f), pm.M(0.5f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(12.0f));
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.el;
        ave aveVar = this.n;
        this.r.setColor(eve.u0(i, aveVar));
        this.s.setColor(eve.u0(eve.fg, aveVar));
    }
}
