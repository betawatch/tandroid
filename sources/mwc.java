// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class mwc extends hn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ pwc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mwc(pwc pwcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = pwcVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // hn, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 16;
        pwc pwcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = pwcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, pwcVar.V / c) : 1.0f) - a) * pwcVar.U) + a;
                pwcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - pwcVar.U) * pwcVar.g0.e(false, pwcVar.e0);
                gn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                pwcVar.c(e, new lyb(drawable, b2), new olc(this, canvas, (byte) 21));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - pwcVar.U) * pwcVar.g0.e(false, pwcVar.e0);
                gn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                pwcVar.c(e2, new lyb(drawable2, b2), new olc(this, canvas, (byte) 22));
                break;
        }
    }
}
