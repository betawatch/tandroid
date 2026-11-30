// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nka extends ul4 {
    public final /* synthetic */ aka V;
    public final /* synthetic */ yma W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nka(yma ymaVar, Context context, aka akaVar) {
        super(context, null);
        this.W = ymaVar;
        this.V = akaVar;
    }

    @Override // ul4
    public final int getColumnsCount() {
        return this.W.p1[yma.j0(this.V.F) ? 1 : 0];
    }

    @Override // ul4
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
                } else if (yma.j0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // ul4, android.view.View
    public final void onDraw(Canvas canvas) {
        yma ymaVar = this.W;
        Paint paint = ymaVar.W0;
        paint.setColor(ymaVar.c0(xrb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
