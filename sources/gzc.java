// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class gzc extends ao {
    public final /* synthetic */ byte s;
    public final /* synthetic */ jzc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gzc(jzc jzcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = jzcVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // ao, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 16;
        jzc jzcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = jzcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, jzcVar.V / c) : 1.0f) - a) * jzcVar.U) + a;
                jzcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - jzcVar.U) * jzcVar.g0.e(false, jzcVar.e0);
                zn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                jzcVar.c(e, new a1c(drawable, b2), new pxc(this, canvas, (byte) 2));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - jzcVar.U) * jzcVar.g0.e(false, jzcVar.e0);
                zn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                jzcVar.c(e2, new a1c(drawable2, b2), new pxc(this, canvas, (byte) 3));
                break;
        }
    }
}
