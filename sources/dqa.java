// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dqa extends qo4 {
    public final /* synthetic */ qpa V;
    public final /* synthetic */ qsa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqa(qsa qsaVar, Context context, yxb yxbVar, qpa qpaVar) {
        super(context, yxbVar);
        this.W = qsaVar;
        this.V = qpaVar;
    }

    @Override // qo4
    public final int getColumnsCount() {
        return this.W.p1[qsa.m0(this.V.F) ? 1 : 0];
    }

    @Override // qo4
    public final int getViewType() {
        setIsSingleCell(false);
        int i = this.V.F;
        if (i == 0 || i == 5) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i != 2 && i != 4) {
            if (i == 3) {
                return 5;
            }
            if (i != 7) {
                if (i == 6) {
                    if (this.W.L0.getTabsCount() == 1) {
                        setIsSingleCell(true);
                        return 1;
                    }
                } else if (qsa.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // qo4, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        qsa qsaVar = this.W;
        Paint paint = qsaVar.W0;
        if (qsaVar.e2 == null) {
            paint.setColor(qsaVar.e0(cyb.X5));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
