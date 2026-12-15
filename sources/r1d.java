// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class r1d extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ u1d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1d(u1d u1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = u1dVar;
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
        u1d u1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = u1dVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, u1dVar.V / c) : 1.0f) - a) * u1dVar.U) + a;
                u1dVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - u1dVar.U) * u1dVar.g0.e(false, u1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                u1dVar.c(e, new d3c(drawable, b2), new xxc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - u1dVar.U) * u1dVar.g0.e(false, u1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                u1dVar.c(e2, new d3c(drawable2, b2), new xxc(this, canvas, (byte) 13));
                break;
        }
    }
}
