// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ivc extends in {
    public final /* synthetic */ byte s;
    public final /* synthetic */ lvc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ivc(lvc lvcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = lvcVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // in, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 16;
        lvc lvcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = lvcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, lvcVar.V / c) : 1.0f) - a) * lvcVar.U) + a;
                lvcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - lvcVar.U) * lvcVar.g0.e(false, lvcVar.e0);
                hn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                lvcVar.c(e, new dxb(drawable, b2), new nnc(this, canvas, (byte) 20));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - lvcVar.U) * lvcVar.g0.e(false, lvcVar.e0);
                hn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                lvcVar.c(e2, new dxb(drawable2, b2), new nnc(this, canvas, (byte) 21));
                break;
        }
    }
}
