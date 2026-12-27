// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jza extends it4 {
    public final /* synthetic */ yya b0;
    public final /* synthetic */ s1b c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jza(s1b s1bVar, Context context, krd krdVar, yya yyaVar) {
        super(context, krdVar);
        this.c0 = s1bVar;
        this.b0 = yyaVar;
    }

    @Override // it4
    public final int getColumnsCount() {
        return this.c0.f1[s1b.m0(this.b0.y) ? 1 : 0];
    }

    @Override // it4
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
                } else if (s1b.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // it4, android.view.View
    public final void onDraw(Canvas canvas) {
        s1b s1bVar = this.c0;
        Paint paint = s1bVar.K0;
        paint.setColor(s1bVar.d0(ord.X5));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
