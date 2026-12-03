// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ima extends ln4 {
    public final /* synthetic */ vla V;
    public final /* synthetic */ uoa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ima(uoa uoaVar, Context context, vla vlaVar) {
        super(context, null);
        this.W = uoaVar;
        this.V = vlaVar;
    }

    @Override // ln4
    public final int getColumnsCount() {
        return this.W.p1[uoa.j0(this.V.F) ? 1 : 0];
    }

    @Override // ln4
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
                } else if (uoa.j0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // ln4, android.view.View
    public final void onDraw(Canvas canvas) {
        uoa uoaVar = this.W;
        Paint paint = uoaVar.W0;
        paint.setColor(uoaVar.c0(xtb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
