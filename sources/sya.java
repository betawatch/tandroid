// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sya extends nt4 {
    public final /* synthetic */ hya b0;
    public final /* synthetic */ a1b c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sya(a1b a1bVar, Context context, z6c z6cVar, hya hyaVar) {
        super(context, z6cVar);
        this.c0 = a1bVar;
        this.b0 = hyaVar;
    }

    @Override // nt4
    public final int getColumnsCount() {
        return this.c0.f1[a1b.m0(this.b0.y) ? 1 : 0];
    }

    @Override // nt4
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
                } else if (a1b.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // nt4, android.view.View
    public final void onDraw(Canvas canvas) {
        a1b a1bVar = this.c0;
        Paint paint = a1bVar.K0;
        paint.setColor(a1bVar.d0(d7c.X5));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
