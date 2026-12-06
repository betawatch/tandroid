// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ao6 extends gf0 {
    public final /* synthetic */ nvb H;
    public final /* synthetic */ co6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao6(co6 co6Var, Context context, nvb nvbVar) {
        super(context);
        this.I = co6Var;
        this.H = nvbVar;
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        co6 co6Var = this.I;
        jeb jebVar = co6Var.O;
        if (co6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = ul.M(1.0f);
        jebVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        jebVar.a = false;
        jebVar.b = false;
        jebVar.v = true;
        jebVar.o = false;
        jebVar.J = this.H;
        TL_stories.StoryItem storyItem = co6Var.r;
        jebVar.d = storyItem;
        meb.h(storyItem.dialogId, canvas, this.a, jebVar);
    }
}
