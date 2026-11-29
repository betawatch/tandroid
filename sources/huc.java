// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class huc extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ kuc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ huc(kuc kucVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = kucVar;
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
        byte b2 = 19;
        kuc kucVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = kucVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, kucVar.V / c) : 1.0f) - a) * kucVar.U) + a;
                kucVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - kucVar.U) * kucVar.g0.e(false, kucVar.e0);
                io drawable = getDrawable();
                Objects.requireNonNull(drawable);
                kucVar.c(e, new lrb(drawable, b2), new xmc((Object) this, (Object) canvas, (byte) 17));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - kucVar.U) * kucVar.g0.e(false, kucVar.e0);
                io drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                kucVar.c(e2, new lrb(drawable2, b2), new xmc((Object) this, (Object) canvas, (byte) 18));
                break;
        }
    }
}
