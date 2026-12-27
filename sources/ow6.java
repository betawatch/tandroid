// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ow6 extends vg0 {
    public final /* synthetic */ bqd K;
    public final /* synthetic */ qw6 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow6(qw6 qw6Var, Context context, bqd bqdVar) {
        super(context);
        this.L = qw6Var;
        this.K = bqdVar;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        qw6 qw6Var = this.L;
        bpb bpbVar = qw6Var.R;
        if (qw6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = an.M(1.0f);
        bpbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        bpbVar.a = false;
        bpbVar.b = false;
        bpbVar.v = true;
        bpbVar.o = false;
        bpbVar.J = this.K;
        TL_stories.StoryItem storyItem = qw6Var.r;
        bpbVar.d = storyItem;
        epb.h(storyItem.dialogId, canvas, this.a, bpbVar);
    }
}
