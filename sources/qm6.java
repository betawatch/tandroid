// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qm6 extends ne0 {
    public final /* synthetic */ ysb H;
    public final /* synthetic */ sm6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm6(sm6 sm6Var, Context context, ysb ysbVar) {
        super(context);
        this.I = sm6Var;
        this.H = ysbVar;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        sm6 sm6Var = this.I;
        qbb qbbVar = sm6Var.O;
        if (sm6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = gl.M(1.0f);
        qbbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        qbbVar.a = false;
        qbbVar.b = false;
        qbbVar.v = true;
        qbbVar.o = false;
        qbbVar.J = this.H;
        TL_stories.StoryItem storyItem = sm6Var.r;
        qbbVar.d = storyItem;
        tbb.h(storyItem.dialogId, canvas, this.a, qbbVar);
    }
}
