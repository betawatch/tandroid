// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class i1d extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ l1d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1d(l1d l1dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = l1dVar;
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
        l1d l1dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = l1dVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, l1dVar.V / c) : 1.0f) - a) * l1dVar.U) + a;
                l1dVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - l1dVar.U) * l1dVar.g0.e(false, l1dVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                l1dVar.c(e, new v2c(drawable, b2), new qxc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - l1dVar.U) * l1dVar.g0.e(false, l1dVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                l1dVar.c(e2, new v2c(drawable2, b2), new qxc(this, canvas, (byte) 13));
                break;
        }
    }
}
