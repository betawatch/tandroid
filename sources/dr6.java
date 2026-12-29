// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dr6 extends cg0 {
    public final /* synthetic */ ule K;
    public final /* synthetic */ fr6 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr6(fr6 fr6Var, Context context, ule uleVar) {
        super(context);
        this.L = fr6Var;
        this.K = uleVar;
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        fr6 fr6Var = this.L;
        jgb jgbVar = fr6Var.R;
        if (fr6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = nm.M(1.0f);
        jgbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        jgbVar.a = false;
        jgbVar.b = false;
        jgbVar.v = true;
        jgbVar.o = false;
        jgbVar.J = this.K;
        TL_stories.StoryItem storyItem = fr6Var.r;
        jgbVar.d = storyItem;
        mgb.h(storyItem.dialogId, canvas, this.a, jgbVar);
    }
}
