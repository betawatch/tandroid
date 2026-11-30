// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hja extends pl4 {
    public final /* synthetic */ uia V;
    public final /* synthetic */ sla W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hja(sla slaVar, Context context, uia uiaVar) {
        super(context, null);
        this.W = slaVar;
        this.V = uiaVar;
    }

    @Override // pl4
    public final int getColumnsCount() {
        return this.W.p1[sla.j0(this.V.F) ? 1 : 0];
    }

    @Override // pl4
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
                } else if (sla.j0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // pl4, android.view.View
    public final void onDraw(Canvas canvas) {
        sla slaVar = this.W;
        Paint paint = slaVar.W0;
        paint.setColor(slaVar.c0(pqb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
