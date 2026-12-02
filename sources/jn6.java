// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jn6 extends af0 {
    public final /* synthetic */ stb H;
    public final /* synthetic */ ln6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn6(ln6 ln6Var, Context context, stb stbVar) {
        super(context);
        this.I = ln6Var;
        this.H = stbVar;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        ln6 ln6Var = this.I;
        kcb kcbVar = ln6Var.O;
        if (ln6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = ol.M(1.0f);
        kcbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        kcbVar.a = false;
        kcbVar.b = false;
        kcbVar.v = true;
        kcbVar.o = false;
        kcbVar.J = this.H;
        TL_stories.StoryItem storyItem = ln6Var.r;
        kcbVar.d = storyItem;
        ncb.h(storyItem.dialogId, canvas, this.a, kcbVar);
    }
}
