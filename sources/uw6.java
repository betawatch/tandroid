// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uw6 extends yg0 {
    public final /* synthetic */ z6c K;
    public final /* synthetic */ ww6 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw6(ww6 ww6Var, Context context, z6c z6cVar) {
        super(context);
        this.L = ww6Var;
        this.K = z6cVar;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        ww6 ww6Var = this.L;
        ipb ipbVar = ww6Var.R;
        if (ww6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = cn.M(1.0f);
        ipbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        ipbVar.a = false;
        ipbVar.b = false;
        ipbVar.v = true;
        ipbVar.o = false;
        ipbVar.J = this.K;
        TL_stories.StoryItem storyItem = ww6Var.r;
        ipbVar.d = storyItem;
        lpb.h(storyItem.dialogId, canvas, this.a, ipbVar);
    }
}
