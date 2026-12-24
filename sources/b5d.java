// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class b5d extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ f5d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5d(f5d f5dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = f5dVar;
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
        byte b2 = 25;
        f5d f5dVar = this.w;
        byte b3 = 0;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = f5dVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, f5dVar.W / c) : 1.0f) - a) * f5dVar.V) + a;
                f5dVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - f5dVar.V) * f5dVar.h0.f(false, f5dVar.f0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                f5dVar.c(f, new ztb(drawable, b2), new dtc(this, canvas, (byte) 29));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - f5dVar.V) * f5dVar.h0.f(false, f5dVar.f0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                f5dVar.c(f2, new ztb(drawable2, b2), new c5d(this, canvas, b3));
                break;
        }
    }
}
