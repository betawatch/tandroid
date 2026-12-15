// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dq6 extends mf0 {
    public final /* synthetic */ ayb H;
    public final /* synthetic */ fq6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq6(fq6 fq6Var, Context context, ayb aybVar) {
        super(context);
        this.I = fq6Var;
        this.H = aybVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        fq6 fq6Var = this.I;
        pgb pgbVar = fq6Var.O;
        if (fq6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        pgbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        pgbVar.a = false;
        pgbVar.b = false;
        pgbVar.v = true;
        pgbVar.o = false;
        pgbVar.J = this.H;
        TL_stories.StoryItem storyItem = fq6Var.r;
        pgbVar.d = storyItem;
        sgb.h(storyItem.dialogId, canvas, this.a, pgbVar);
    }
}
