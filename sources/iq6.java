// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iq6 extends cg0 {
    public final /* synthetic */ wie K;
    public final /* synthetic */ kq6 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq6(kq6 kq6Var, Context context, wie wieVar) {
        super(context);
        this.L = kq6Var;
        this.K = wieVar;
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        kq6 kq6Var = this.L;
        qeb qebVar = kq6Var.R;
        if (kq6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = nm.M(1.0f);
        qebVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        qebVar.a = false;
        qebVar.b = false;
        qebVar.v = true;
        qebVar.o = false;
        qebVar.J = this.K;
        TL_stories.StoryItem storyItem = kq6Var.r;
        qebVar.d = storyItem;
        teb.h(storyItem.dialogId, canvas, this.a, qebVar);
    }
}
