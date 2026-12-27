// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kwe extends ip {
    public final /* synthetic */ byte s;
    public final /* synthetic */ nwe w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kwe(nwe nweVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = nweVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // ip, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 29;
        nwe nweVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = nweVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, nweVar.c0 / c) : 1.0f) - a) * nweVar.b0) + a;
                nweVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - nweVar.b0) * nweVar.k0.f(false, nweVar.i0);
                hp drawable = getDrawable();
                Objects.requireNonNull(drawable);
                nweVar.c(f, new tjd(drawable, b2), new pse(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - nweVar.b0) * nweVar.k0.f(false, nweVar.i0);
                hp drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                nweVar.c(f2, new tjd(drawable2, b2), new pse(this, canvas, (byte) 13));
                break;
        }
    }
}
