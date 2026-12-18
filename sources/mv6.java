// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mv6 extends xf0 {
    public final /* synthetic */ f6c K;
    public final /* synthetic */ ov6 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv6(ov6 ov6Var, Context context, f6c f6cVar) {
        super(context);
        this.L = ov6Var;
        this.K = f6cVar;
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        ov6 ov6Var = this.L;
        job jobVar = ov6Var.R;
        if (ov6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = cm.M(1.0f);
        jobVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        jobVar.a = false;
        jobVar.b = false;
        jobVar.v = true;
        jobVar.o = false;
        jobVar.J = this.K;
        TL_stories.StoryItem storyItem = ov6Var.r;
        jobVar.d = storyItem;
        mob.h(storyItem.dialogId, canvas, this.a, jobVar);
    }
}
