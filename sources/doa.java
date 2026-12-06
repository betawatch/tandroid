// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class doa extends wn4 {
    public final /* synthetic */ qna V;
    public final /* synthetic */ oqa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(oqa oqaVar, Context context, nvb nvbVar, qna qnaVar) {
        super(context, nvbVar);
        this.W = oqaVar;
        this.V = qnaVar;
    }

    @Override // wn4
    public final int getColumnsCount() {
        return this.W.p1[oqa.m0(this.V.F) ? 1 : 0];
    }

    @Override // wn4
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
                } else if (oqa.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // wn4, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        oqa oqaVar = this.W;
        Paint paint = oqaVar.W0;
        if (oqaVar.e2 == null) {
            paint.setColor(oqaVar.e0(svb.d6));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
