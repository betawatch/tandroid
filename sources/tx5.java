// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tx5 extends cg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;
    public final /* synthetic */ FrameLayout M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx5(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context);
        this.K = b;
        this.M = frameLayout;
        this.L = obj;
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                super.onDraw(canvas);
                s sVar = (s) this.M;
                if (sVar.r0) {
                    float min = sVar.Y1 != null ? 0.0f : Math.min(getWidth(), getHeight()) * 0.5f;
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF, min, min, (Paint) this.L);
                    break;
                }
                break;
            default:
                aab aabVar = (aab) this.M;
                qeb qebVar = aabVar.r;
                x9b x9bVar = aabVar.w;
                if (x9bVar != null && (x9bVar.a instanceof bkc)) {
                    float M = nm.M(1.0f);
                    qebVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
                    qebVar.a = false;
                    qebVar.b = false;
                    qebVar.v = true;
                    qebVar.o = false;
                    qebVar.z = 1;
                    qebVar.J = (wie) this.L;
                    teb.h(0L, canvas, this.a, qebVar);
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
        }
    }
}
