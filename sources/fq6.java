// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fq6 extends mf0 {
    public final /* synthetic */ cyb H;
    public final /* synthetic */ hq6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq6(hq6 hq6Var, Context context, cyb cybVar) {
        super(context);
        this.I = hq6Var;
        this.H = cybVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        hq6 hq6Var = this.I;
        rgb rgbVar = hq6Var.O;
        if (hq6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        rgbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        rgbVar.a = false;
        rgbVar.b = false;
        rgbVar.v = true;
        rgbVar.o = false;
        rgbVar.J = this.H;
        TL_stories.StoryItem storyItem = hq6Var.r;
        rgbVar.d = storyItem;
        ugb.h(storyItem.dialogId, canvas, this.a, rgbVar);
    }
}
