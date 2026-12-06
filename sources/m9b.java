// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m9b extends gf0 {
    public final /* synthetic */ nvb H;
    public final /* synthetic */ o9b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9b(o9b o9bVar, Context context, nvb nvbVar) {
        super(context);
        this.I = o9bVar;
        this.H = nvbVar;
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        o9b o9bVar = this.I;
        jeb jebVar = o9bVar.r;
        i9b i9bVar = o9bVar.w;
        if (i9bVar == null || !(i9bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = ul.M(1.0f);
        jebVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        jebVar.a = false;
        jebVar.b = false;
        jebVar.v = true;
        jebVar.o = false;
        jebVar.z = 1;
        jebVar.J = this.H;
        meb.h(0L, canvas, this.a, jebVar);
    }
}
