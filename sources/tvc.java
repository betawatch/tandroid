// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class tvc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vvc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tvc(vvc vvcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vvcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        vvc vvcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                vvcVar.j(canvas, rectF, vvcVar.j0 ? -1 : vvcVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = ul.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                vvcVar.e(canvas, rectF2, vvcVar.j0 ? -1 : vvcVar.k0, 1.0f);
                break;
        }
    }
}
