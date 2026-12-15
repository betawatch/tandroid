// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aqa extends oo4 {
    public final /* synthetic */ npa V;
    public final /* synthetic */ nsa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqa(nsa nsaVar, Context context, rxb rxbVar, npa npaVar) {
        super(context, rxbVar);
        this.W = nsaVar;
        this.V = npaVar;
    }

    @Override // oo4
    public final int getColumnsCount() {
        return this.W.p1[nsa.m0(this.V.F) ? 1 : 0];
    }

    @Override // oo4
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
                } else if (nsa.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // oo4, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        nsa nsaVar = this.W;
        Paint paint = nsaVar.W0;
        if (nsaVar.e2 == null) {
            paint.setColor(nsaVar.e0(vxb.X5));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
