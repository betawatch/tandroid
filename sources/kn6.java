// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kn6 extends bf0 {
    public final /* synthetic */ stb H;
    public final /* synthetic */ mn6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn6(mn6 mn6Var, Context context, stb stbVar) {
        super(context);
        this.I = mn6Var;
        this.H = stbVar;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        mn6 mn6Var = this.I;
        lcb lcbVar = mn6Var.O;
        if (mn6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = pl.M(1.0f);
        lcbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        lcbVar.a = false;
        lcbVar.b = false;
        lcbVar.v = true;
        lcbVar.o = false;
        lcbVar.J = this.H;
        TL_stories.StoryItem storyItem = mn6Var.r;
        lcbVar.d = storyItem;
        ocb.h(storyItem.dialogId, canvas, this.a, lcbVar);
    }
}
