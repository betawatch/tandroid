// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class mue extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oue b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mue(oue oueVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = oueVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        oue oueVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                oueVar.j(canvas, rectF, oueVar.m0 ? -1 : oueVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = an.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                oueVar.e(canvas, rectF2, oueVar.m0 ? -1 : oueVar.n0, 1.0f);
                break;
        }
    }
}
