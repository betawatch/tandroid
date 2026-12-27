// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qw6 extends vg0 {
    public final /* synthetic */ krd K;
    public final /* synthetic */ sw6 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw6(sw6 sw6Var, Context context, krd krdVar) {
        super(context);
        this.L = sw6Var;
        this.K = krdVar;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        sw6 sw6Var = this.L;
        aqb aqbVar = sw6Var.R;
        if (sw6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = an.M(1.0f);
        aqbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        aqbVar.a = false;
        aqbVar.b = false;
        aqbVar.v = true;
        aqbVar.o = false;
        aqbVar.J = this.K;
        TL_stories.StoryItem storyItem = sw6Var.r;
        aqbVar.d = storyItem;
        dqb.h(storyItem.dialogId, canvas, this.a, aqbVar);
    }
}
