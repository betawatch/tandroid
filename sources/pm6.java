// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
