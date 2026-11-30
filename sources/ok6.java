// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ok6 extends de0 {
    public final /* synthetic */ kqb H;
    public final /* synthetic */ qk6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok6(qk6 qk6Var, Context context, kqb kqbVar) {
        super(context);
        this.I = qk6Var;
        this.H = kqbVar;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        qk6 qk6Var = this.I;
        f9b f9bVar = qk6Var.O;
        if (qk6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = gl.M(1.0f);
        f9bVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        f9bVar.a = false;
        f9bVar.b = false;
        f9bVar.v = true;
        f9bVar.o = false;
        f9bVar.J = this.H;
        TL_stories.StoryItem storyItem = qk6Var.r;
        f9bVar.d = storyItem;
        i9b.h(storyItem.dialogId, canvas, this.a, f9bVar);
    }
}
