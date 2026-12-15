// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cq6 extends mf0 {
    public final /* synthetic */ yxb H;
    public final /* synthetic */ eq6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq6(eq6 eq6Var, Context context, yxb yxbVar) {
        super(context);
        this.I = eq6Var;
        this.H = yxbVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        eq6 eq6Var = this.I;
        ogb ogbVar = eq6Var.O;
        if (eq6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        ogbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        ogbVar.a = false;
        ogbVar.b = false;
        ogbVar.v = true;
        ogbVar.o = false;
        ogbVar.J = this.H;
        TL_stories.StoryItem storyItem = eq6Var.r;
        ogbVar.d = storyItem;
        rgb.h(storyItem.dialogId, canvas, this.a, ogbVar);
    }
}
