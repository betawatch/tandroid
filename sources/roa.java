// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class roa extends ao4 {
    public final /* synthetic */ eoa V;
    public final /* synthetic */ era W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public roa(era eraVar, Context context, ewb ewbVar, eoa eoaVar) {
        super(context, ewbVar);
        this.W = eraVar;
        this.V = eoaVar;
    }

    @Override // ao4
    public final int getColumnsCount() {
        return this.W.p1[era.m0(this.V.F) ? 1 : 0];
    }

    @Override // ao4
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
                } else if (era.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // ao4, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        era eraVar = this.W;
        Paint paint = eraVar.W0;
        if (eraVar.e2 == null) {
            paint.setColor(eraVar.e0(jwb.d6));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
