// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sl6 extends de0 {
    public final /* synthetic */ trb H;
    public final /* synthetic */ ul6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl6(ul6 ul6Var, Context context, trb trbVar) {
        super(context);
        this.I = ul6Var;
        this.H = trbVar;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        ul6 ul6Var = this.I;
        mab mabVar = ul6Var.O;
        if (ul6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = hl.M(1.0f);
        mabVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        mabVar.a = false;
        mabVar.b = false;
        mabVar.v = true;
        mabVar.o = false;
        mabVar.J = this.H;
        TL_stories.StoryItem storyItem = ul6Var.r;
        mabVar.d = storyItem;
        pab.h(storyItem.dialogId, canvas, this.a, mabVar);
    }
}
