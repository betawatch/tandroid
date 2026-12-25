// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hdd extends kp {
    public final /* synthetic */ byte s;
    public final /* synthetic */ kdd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hdd(kdd kddVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = kddVar;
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
        byte b2 = 29;
        kdd kddVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = kddVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, kddVar.c0 / c) : 1.0f) - a) * kddVar.b0) + a;
                kddVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - kddVar.b0) * kddVar.k0.f(false, kddVar.i0);
                jp drawable = getDrawable();
                Objects.requireNonNull(drawable);
                kddVar.c(f, new p0c(drawable, b2), new l9d(this, canvas, (byte) 13));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - kddVar.b0) * kddVar.k0.f(false, kddVar.i0);
                jp drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                kddVar.c(f2, new p0c(drawable2, b2), new l9d(this, canvas, (byte) 14));
                break;
        }
    }
}
