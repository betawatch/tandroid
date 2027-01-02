// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uwf extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wwf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uwf(wwf wwfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wwfVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        wwf wwfVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                wwfVar.j(canvas, rectF, wwfVar.m0 ? -1 : wwfVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = pm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                wwfVar.e(canvas, rectF2, wwfVar.m0 ? -1 : wwfVar.n0, 1.0f);
                break;
        }
    }
}
