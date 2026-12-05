// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class un6 extends bf0 {
    public final /* synthetic */ hvb H;
    public final /* synthetic */ wn6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un6(wn6 wn6Var, Context context, hvb hvbVar) {
        super(context);
        this.I = wn6Var;
        this.H = hvbVar;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        wn6 wn6Var = this.I;
        aeb aebVar = wn6Var.O;
        if (wn6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = pl.M(1.0f);
        aebVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        aebVar.a = false;
        aebVar.b = false;
        aebVar.v = true;
        aebVar.o = false;
        aebVar.J = this.H;
        TL_stories.StoryItem storyItem = wn6Var.r;
        aebVar.d = storyItem;
        deb.h(storyItem.dialogId, canvas, this.a, aebVar);
    }
}
