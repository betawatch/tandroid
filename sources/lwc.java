// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class lwc extends hn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ owc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lwc(owc owcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = owcVar;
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
        byte b2 = 17;
        owc owcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = owcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, owcVar.V / c) : 1.0f) - a) * owcVar.U) + a;
                owcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - owcVar.U) * owcVar.g0.e(false, owcVar.e0);
                gn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                owcVar.c(e, new yxb(drawable, b2), new roc(this, canvas, (byte) 20));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - owcVar.U) * owcVar.g0.e(false, owcVar.e0);
                gn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                owcVar.c(e2, new yxb(drawable2, b2), new roc(this, canvas, (byte) 21));
                break;
        }
    }
}
