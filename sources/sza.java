// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sza extends pt4 {
    public final /* synthetic */ hza b0;
    public final /* synthetic */ a2b c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sza(a2b a2bVar, Context context, h8c h8cVar, hza hzaVar) {
        super(context, h8cVar);
        this.c0 = a2bVar;
        this.b0 = hzaVar;
    }

    @Override // pt4
    public final int getColumnsCount() {
        return this.c0.f1[a2b.m0(this.b0.y) ? 1 : 0];
    }

    @Override // pt4
    public final int getViewType() {
        setIsSingleCell(false);
        int i = this.b0.y;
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
                    if (this.c0.z0.getTabsCount() == 1) {
                        setIsSingleCell(true);
                        return 1;
                    }
                } else if (a2b.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // pt4, android.view.View
    public final void onDraw(Canvas canvas) {
        a2b a2bVar = this.c0;
        Paint paint = a2bVar.K0;
        paint.setColor(a2bVar.d0(l8c.X5));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
