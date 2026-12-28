// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class lof extends vo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ oof w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lof(oof oofVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = oofVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // vo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 29;
        oof oofVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = oofVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, oofVar.c0 / c) : 1.0f) - a) * oofVar.b0) + a;
                oofVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - oofVar.b0) * oofVar.k0.f(false, oofVar.i0);
                uo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                oofVar.c(f, new uce(drawable, b2), new qkf(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - oofVar.b0) * oofVar.k0.f(false, oofVar.i0);
                uo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                oofVar.c(f2, new uce(drawable2, b2), new qkf(this, canvas, (byte) 13));
                break;
        }
    }
}
