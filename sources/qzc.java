// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class qzc extends io {
    public final /* synthetic */ byte s;
    public final /* synthetic */ tzc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qzc(tzc tzcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = tzcVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // io, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 18;
        tzc tzcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = tzcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, tzcVar.V / c) : 1.0f) - a) * tzcVar.U) + a;
                tzcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - tzcVar.U) * tzcVar.g0.e(false, tzcVar.e0);
                ho drawable = getDrawable();
                Objects.requireNonNull(drawable);
                tzcVar.c(e, new cyb(drawable, b2), new xvc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - tzcVar.U) * tzcVar.g0.e(false, tzcVar.e0);
                ho drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                tzcVar.c(e2, new cyb(drawable2, b2), new xvc(this, canvas, (byte) 13));
                break;
        }
    }
}
