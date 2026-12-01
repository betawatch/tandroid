// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pm6 extends ne0 {
    public final /* synthetic */ atb H;
    public final /* synthetic */ rm6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm6(rm6 rm6Var, Context context, atb atbVar) {
        super(context);
        this.I = rm6Var;
        this.H = atbVar;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        rm6 rm6Var = this.I;
        sbb sbbVar = rm6Var.O;
        if (rm6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = gl.M(1.0f);
        sbbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        sbbVar.a = false;
        sbbVar.b = false;
        sbbVar.v = true;
        sbbVar.o = false;
        sbbVar.J = this.H;
        TL_stories.StoryItem storyItem = rm6Var.r;
        sbbVar.d = storyItem;
        vbb.h(storyItem.dialogId, canvas, this.a, sbbVar);
    }
}
