// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jma extends mn4 {
    public final /* synthetic */ wla V;
    public final /* synthetic */ uoa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jma(uoa uoaVar, Context context, wla wlaVar) {
        super(context, null);
        this.W = uoaVar;
        this.V = wlaVar;
    }

    @Override // mn4
    public final int getColumnsCount() {
        return this.W.p1[uoa.m0(this.V.F) ? 1 : 0];
    }

    @Override // mn4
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
                } else if (uoa.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // mn4, android.view.View
    public final void onDraw(Canvas canvas) {
        uoa uoaVar = this.W;
        Paint paint = uoaVar.W0;
        paint.setColor(uoaVar.e0(wtb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
