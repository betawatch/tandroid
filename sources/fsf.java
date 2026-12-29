// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fsf extends vo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ isf w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fsf(isf isfVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = isfVar;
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
        byte b2 = 4;
        isf isfVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = isfVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, isfVar.c0 / c) : 1.0f) - a) * isfVar.b0) + a;
                isfVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - isfVar.b0) * isfVar.k0.f(false, isfVar.i0);
                uo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                isfVar.c(f, new nhf(drawable, b2), new lkf(this, canvas, (byte) 19));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - isfVar.b0) * isfVar.k0.f(false, isfVar.i0);
                uo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                isfVar.c(f2, new nhf(drawable2, b2), new lkf(this, canvas, (byte) 20));
                break;
        }
    }
}
