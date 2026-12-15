// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class t1d extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ w1d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1d(w1d w1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = w1dVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // jo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 17;
        w1d w1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = w1dVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, w1dVar.V / c) : 1.0f) - a) * w1dVar.U) + a;
                w1dVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - w1dVar.U) * w1dVar.g0.e(false, w1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                w1dVar.c(e, new f3c(drawable, b2), new iwc(this, canvas, (byte) 13));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - w1dVar.U) * w1dVar.g0.e(false, w1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                w1dVar.c(e2, new f3c(drawable2, b2), new iwc(this, canvas, (byte) 14));
                break;
        }
    }
}
