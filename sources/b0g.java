// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class b0g extends xo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ e0g w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0g(e0g e0gVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = e0gVar;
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
        e0g e0gVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = e0gVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, e0gVar.c0 / c) : 1.0f) - a) * e0gVar.b0) + a;
                e0gVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - e0gVar.b0) * e0gVar.k0.f(false, e0gVar.i0);
                wo drawable = getDrawable();
                Objects.requireNonNull(drawable);
                e0gVar.c(f, new epf(drawable, b2), new nsf(this, canvas, (byte) 21));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - e0gVar.b0) * e0gVar.k0.f(false, e0gVar.i0);
                wo drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                e0gVar.c(f2, new epf(drawable2, b2), new nsf(this, canvas, (byte) 22));
                break;
        }
    }
}
