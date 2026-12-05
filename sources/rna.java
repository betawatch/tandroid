// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rna extends vn4 {
    public final /* synthetic */ ena V;
    public final /* synthetic */ bqa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rna(bqa bqaVar, Context context, ena enaVar) {
        super(context, null);
        this.W = bqaVar;
        this.V = enaVar;
    }

    @Override // vn4
    public final int getColumnsCount() {
        return this.W.p1[bqa.m0(this.V.F) ? 1 : 0];
    }

    @Override // vn4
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
                } else if (bqa.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override // vn4, android.view.View
    public final void onDraw(Canvas canvas) {
        bqa bqaVar = this.W;
        Paint paint = bqaVar.W0;
        paint.setColor(bqaVar.e0(lvb.d6));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
