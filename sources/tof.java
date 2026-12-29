// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class tof extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vof b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tof(vof vofVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vofVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        vof vofVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                vofVar.j(canvas, rectF, vofVar.m0 ? -1 : vofVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                vofVar.e(canvas, rectF2, vofVar.m0 ? -1 : vofVar.n0, 1.0f);
                break;
        }
    }
}
