// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class sed extends kp {
    public final /* synthetic */ byte s;
    public final /* synthetic */ ved w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sed(ved vedVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = vedVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // kp, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ved vedVar = this.w;
        byte b2 = 0;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = vedVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, vedVar.c0 / c) : 1.0f) - a) * vedVar.b0) + a;
                vedVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - vedVar.b0) * vedVar.k0.f(false, vedVar.i0);
                jp drawable = getDrawable();
                Objects.requireNonNull(drawable);
                vedVar.c(f, new red(drawable, b2), new a9d(this, canvas, (byte) 15));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - vedVar.b0) * vedVar.k0.f(false, vedVar.i0);
                jp drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                vedVar.c(f2, new red(drawable2, b2), new a9d(this, canvas, (byte) 16));
                break;
        }
    }
}
