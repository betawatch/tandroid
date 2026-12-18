// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ecd extends ko {
    public final /* synthetic */ byte s;
    public final /* synthetic */ hcd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ecd(hcd hcdVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = hcdVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // ko, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 23;
        hcd hcdVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = hcdVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, hcdVar.c0 / c) : 1.0f) - a) * hcdVar.b0) + a;
                hcdVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - hcdVar.b0) * hcdVar.k0.e(false, hcdVar.i0);
                jo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                hcdVar.c(e, new t6c(drawable, b2), new mad(this, canvas, (byte) 4));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - hcdVar.b0) * hcdVar.k0.e(false, hcdVar.i0);
                jo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                hcdVar.c(e2, new t6c(drawable2, b2), new mad(this, canvas, (byte) 5));
                break;
        }
    }
}
