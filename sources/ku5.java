// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ku5 extends wf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;
    public final /* synthetic */ FrameLayout M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ku5(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context);
        this.K = b;
        this.M = frameLayout;
        this.L = obj;
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                super.onDraw(canvas);
                s sVar = (s) this.M;
                if (sVar.s0) {
                    float min = sVar.Z1 != null ? 0.0f : Math.min(getWidth(), getHeight()) * 0.5f;
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF, min, min, (Paint) this.L);
                    break;
                }
                break;
            case 1:
                nn6 nn6Var = (nn6) this.M;
                f9b f9bVar = nn6Var.R;
                if (nn6Var.r == null) {
                    super.onDraw(canvas);
                    break;
                } else {
                    float M = pm.M(1.0f);
                    f9bVar.F.set(M, M, getMeasuredWidth() - r1, getMeasuredHeight() - r1);
                    f9bVar.a = false;
                    f9bVar.b = false;
                    f9bVar.v = true;
                    f9bVar.o = false;
                    f9bVar.J = (wue) this.L;
                    e0d e0dVar = nn6Var.r;
                    f9bVar.d = e0dVar;
                    h9b.h(e0dVar.dialogId, canvas, this.a, f9bVar);
                    break;
                }
            default:
                u4b u4bVar = (u4b) this.M;
                f9b f9bVar2 = u4bVar.r;
                r4b r4bVar = u4bVar.w;
                if (r4bVar != null && (r4bVar.a instanceof ppc)) {
                    float M2 = pm.M(1.0f);
                    f9bVar2.F.set(M2, M2, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
                    f9bVar2.a = false;
                    f9bVar2.b = false;
                    f9bVar2.v = true;
                    f9bVar2.o = false;
                    f9bVar2.z = 1;
                    f9bVar2.J = (wue) this.L;
                    h9b.h(0L, canvas, this.a, f9bVar2);
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
        }
    }
}
