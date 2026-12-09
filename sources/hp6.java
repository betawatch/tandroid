// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hp6 extends lf0 {
    public final /* synthetic */ iwb H;
    public final /* synthetic */ jp6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp6(jp6 jp6Var, Context context, iwb iwbVar) {
        super(context);
        this.I = jp6Var;
        this.H = iwbVar;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        jp6 jp6Var = this.I;
        efb efbVar = jp6Var.O;
        if (jp6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        efbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        efbVar.a = false;
        efbVar.b = false;
        efbVar.v = true;
        efbVar.o = false;
        efbVar.J = this.H;
        TL_stories.StoryItem storyItem = jp6Var.r;
        efbVar.d = storyItem;
        hfb.h(storyItem.dialogId, canvas, this.a, efbVar);
    }
}
