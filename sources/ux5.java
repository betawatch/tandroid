// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ux5 extends cg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;
    public final /* synthetic */ FrameLayout M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux5(FrameLayout frameLayout, Context context, Object obj, byte b) {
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
                if (sVar.s0) {
                    float min = sVar.Z1 != null ? 0.0f : Math.min(getWidth(), getHeight()) * 0.5f;
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF, min, min, (Paint) this.L);
                    break;
                }
                break;
            default:
                tbb tbbVar = (tbb) this.M;
                jgb jgbVar = tbbVar.r;
                qbb qbbVar = tbbVar.w;
                if (qbbVar != null && (qbbVar.a instanceof tmc)) {
                    float M = nm.M(1.0f);
                    jgbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
                    jgbVar.a = false;
                    jgbVar.b = false;
                    jgbVar.v = true;
                    jgbVar.o = false;
                    jgbVar.z = 1;
                    jgbVar.J = (ule) this.L;
                    mgb.h(0L, canvas, this.a, jgbVar);
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
        }
    }
}
