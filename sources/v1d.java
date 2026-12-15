// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class v1d extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ y1d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v1d(y1d y1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = y1dVar;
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
        y1d y1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = y1dVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, y1dVar.V / c) : 1.0f) - a) * y1dVar.U) + a;
                y1dVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - y1dVar.U) * y1dVar.g0.e(false, y1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                y1dVar.c(e, new h3c(drawable, b2), new kwc(this, canvas, (byte) 13));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - y1dVar.U) * y1dVar.g0.e(false, y1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                y1dVar.c(e2, new h3c(drawable2, b2), new kwc(this, canvas, (byte) 14));
                break;
        }
    }
}
