// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aq6 extends mf0 {
    public final /* synthetic */ rxb H;
    public final /* synthetic */ cq6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq6(cq6 cq6Var, Context context, rxb rxbVar) {
        super(context);
        this.I = cq6Var;
        this.H = rxbVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        cq6 cq6Var = this.I;
        lgb lgbVar = cq6Var.O;
        if (cq6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        lgbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        lgbVar.a = false;
        lgbVar.b = false;
        lgbVar.v = true;
        lgbVar.o = false;
        lgbVar.J = this.H;
        TL_stories.StoryItem storyItem = cq6Var.r;
        lgbVar.d = storyItem;
        ogb.h(storyItem.dialogId, canvas, this.a, lgbVar);
    }
}
