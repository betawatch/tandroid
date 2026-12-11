// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gp6 extends lf0 {
    public final /* synthetic */ ewb H;
    public final /* synthetic */ ip6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp6(ip6 ip6Var, Context context, ewb ewbVar) {
        super(context);
        this.I = ip6Var;
        this.H = ewbVar;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        ip6 ip6Var = this.I;
        zeb zebVar = ip6Var.O;
        if (ip6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = am.M(1.0f);
        zebVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        zebVar.a = false;
        zebVar.b = false;
        zebVar.v = true;
        zebVar.o = false;
        zebVar.J = this.H;
        TL_stories.StoryItem storyItem = ip6Var.r;
        zebVar.d = storyItem;
        cfb.h(storyItem.dialogId, canvas, this.a, zebVar);
    }
}
