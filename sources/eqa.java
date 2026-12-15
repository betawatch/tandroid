// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class eqa extends ro4 {
    public final /* synthetic */ rpa V;
    public final /* synthetic */ rsa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqa(rsa rsaVar, Context context, ayb aybVar, rpa rpaVar) {
        super(context, aybVar);
        this.W = rsaVar;
        this.V = rpaVar;
    }

    @Override // ro4
    public final int getColumnsCount() {
        return this.W.p1[rsa.m0(this.V.F) ? 1 : 0];
    }

    @Override // ro4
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
                } else if (rsa.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // ro4, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        rsa rsaVar = this.W;
        Paint paint = rsaVar.W0;
        if (rsaVar.e2 == null) {
            paint.setColor(rsaVar.e0(eyb.X5));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
