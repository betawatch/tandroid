// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ixb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ jyb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ixb(jyb jybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = jybVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = jybVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        jyb jybVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ixb ixbVar = jybVar.F0;
                zxb zxbVar = jybVar.z0;
                kxb kxbVar = jybVar.a;
                svb.s(ixbVar, zxbVar, kxbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar.e("paintChatActionBackground"));
                if (svb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ixb ixbVar2 = jybVar.G0;
                zxb zxbVar2 = jybVar.z0;
                kxb kxbVar2 = jybVar.a;
                svb.s(ixbVar2, zxbVar2, kxbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar2.e("paintChatActionBackground"));
                if (svb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar2.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
