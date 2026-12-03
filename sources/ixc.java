// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class ixc extends un {
    public final /* synthetic */ byte s;
    public final /* synthetic */ lxc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ixc(lxc lxcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = lxcVar;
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
        lxc lxcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = lxcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, lxcVar.V / c) : 1.0f) - a) * lxcVar.U) + a;
                lxcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - lxcVar.U) * lxcVar.g0.e(false, lxcVar.e0);
                tn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                lxcVar.c(e, new ezb(drawable, b2), new jmc(this, canvas, (byte) 21));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - lxcVar.U) * lxcVar.g0.e(false, lxcVar.e0);
                tn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                lxcVar.c(e2, new ezb(drawable2, b2), new jmc(this, canvas, (byte) 22));
                break;
        }
    }
}
