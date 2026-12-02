// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tla extends rm4 {
    public final /* synthetic */ gla V;
    public final /* synthetic */ foa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tla(foa foaVar, Context context, gla glaVar) {
        super(context, null);
        this.W = foaVar;
        this.V = glaVar;
    }

    @Override // rm4
    public final int getColumnsCount() {
        return this.W.p1[foa.j0(this.V.F) ? 1 : 0];
    }

    @Override // rm4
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
                } else if (foa.j0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // rm4, android.view.View
    public final void onDraw(Canvas canvas) {
        foa foaVar = this.W;
        Paint paint = foaVar.W0;
        paint.setColor(foaVar.c0(etb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
