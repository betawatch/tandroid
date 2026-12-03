// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class hxc extends un {
    public final /* synthetic */ byte s;
    public final /* synthetic */ kxc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hxc(kxc kxcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = kxcVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // un, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 16;
        kxc kxcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = kxcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, kxcVar.V / c) : 1.0f) - a) * kxcVar.U) + a;
                kxcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - kxcVar.U) * kxcVar.g0.e(false, kxcVar.e0);
                tn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                kxcVar.c(e, new dzb(drawable, b2), new imc(this, canvas, (byte) 21));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - kxcVar.U) * kxcVar.g0.e(false, kxcVar.e0);
                tn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                kxcVar.c(e2, new dzb(drawable2, b2), new imc(this, canvas, (byte) 22));
                break;
        }
    }
}
