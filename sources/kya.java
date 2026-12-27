// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kya extends ht4 {
    public final /* synthetic */ zxa b0;
    public final /* synthetic */ t0b c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kya(t0b t0bVar, Context context, bqd bqdVar, zxa zxaVar) {
        super(context, bqdVar);
        this.c0 = t0bVar;
        this.b0 = zxaVar;
    }

    @Override // ht4
    public final int getColumnsCount() {
        return this.c0.f1[t0b.m0(this.b0.y) ? 1 : 0];
    }

    @Override // ht4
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
                } else if (t0b.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // ht4, android.view.View
    public final void onDraw(Canvas canvas) {
        t0b t0bVar = this.c0;
        Paint paint = t0bVar.K0;
        paint.setColor(t0bVar.d0(fqd.X5));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
