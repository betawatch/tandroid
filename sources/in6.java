// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class in6 extends af0 {
    public final /* synthetic */ rtb H;
    public final /* synthetic */ kn6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in6(kn6 kn6Var, Context context, rtb rtbVar) {
        super(context);
        this.I = kn6Var;
        this.H = rtbVar;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        kn6 kn6Var = this.I;
        jcb jcbVar = kn6Var.O;
        if (kn6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = ol.M(1.0f);
        jcbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        jcbVar.a = false;
        jcbVar.b = false;
        jcbVar.v = true;
        jcbVar.o = false;
        jcbVar.J = this.H;
        TL_stories.StoryItem storyItem = kn6Var.r;
        jcbVar.d = storyItem;
        mcb.h(storyItem.dialogId, canvas, this.a, jcbVar);
    }
}
