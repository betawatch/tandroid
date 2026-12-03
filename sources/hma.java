// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hma extends kn4 {
    public final /* synthetic */ ula V;
    public final /* synthetic */ toa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hma(toa toaVar, Context context, ula ulaVar) {
        super(context, null);
        this.W = toaVar;
        this.V = ulaVar;
    }

    @Override // kn4
    public final int getColumnsCount() {
        return this.W.p1[toa.j0(this.V.F) ? 1 : 0];
    }

    @Override // kn4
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
                } else if (toa.j0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // kn4, android.view.View
    public final void onDraw(Canvas canvas) {
        toa toaVar = this.W;
        Paint paint = toaVar.W0;
        paint.setColor(toaVar.c0(wtb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
