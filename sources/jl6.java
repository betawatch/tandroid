// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jl6 extends df0 {
    public final /* synthetic */ wqb H;
    public final /* synthetic */ ll6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl6(ll6 ll6Var, Context context, wqb wqbVar) {
        super(context);
        this.I = ll6Var;
        this.H = wqbVar;
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        ll6 ll6Var = this.I;
        n9b n9bVar = ll6Var.O;
        if (ll6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float L = hm.L(1.0f);
        n9bVar.F.set(L, L, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        n9bVar.a = false;
        n9bVar.b = false;
        n9bVar.v = true;
        n9bVar.o = false;
        n9bVar.J = this.H;
        TL_stories.StoryItem storyItem = ll6Var.r;
        n9bVar.d = storyItem;
        q9b.h(storyItem.dialogId, canvas, this.a, n9bVar);
    }
}
