// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class f0g extends xo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ i0g w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0g(i0g i0gVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = i0gVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // xo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 5;
        i0g i0gVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = i0gVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, i0gVar.c0 / c) : 1.0f) - a) * i0gVar.b0) + a;
                i0gVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - i0gVar.b0) * i0gVar.k0.f(false, i0gVar.i0);
                wo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                i0gVar.c(f, new gpf(drawable, b2), new psf(this, canvas, (byte) 19));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - i0gVar.b0) * i0gVar.k0.f(false, i0gVar.i0);
                wo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                i0gVar.c(f2, new gpf(drawable2, b2), new psf(this, canvas, (byte) 20));
                break;
        }
    }
}
