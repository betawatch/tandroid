// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ls5 extends vf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;
    public final /* synthetic */ FrameLayout M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ls5(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context);
        this.K = b;
        this.M = frameLayout;
        this.L = obj;
    }

    @Override // vf0, android.view.View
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
                il6 il6Var = (il6) this.M;
                a4b a4bVar = il6Var.R;
                if (il6Var.r == null) {
                    super.onDraw(canvas);
                    break;
                } else {
                    float M = pm.M(1.0f);
                    a4bVar.F.set(M, M, getMeasuredWidth() - r1, getMeasuredHeight() - r1);
                    a4bVar.a = false;
                    a4bVar.b = false;
                    a4bVar.v = true;
                    a4bVar.o = false;
                    a4bVar.J = (ave) this.L;
                    i0d i0dVar = il6Var.r;
                    a4bVar.d = i0dVar;
                    c4b.h(i0dVar.dialogId, canvas, this.a, a4bVar);
                    break;
                }
            default:
                uza uzaVar = (uza) this.M;
                a4b a4bVar2 = uzaVar.r;
                rza rzaVar = uzaVar.w;
                if (rzaVar != null && (rzaVar.a instanceof yoc)) {
                    float M2 = pm.M(1.0f);
                    a4bVar2.F.set(M2, M2, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
                    a4bVar2.a = false;
                    a4bVar2.b = false;
                    a4bVar2.v = true;
                    a4bVar2.o = false;
                    a4bVar2.z = 1;
                    a4bVar2.J = (ave) this.L;
                    c4b.h(0L, canvas, this.a, a4bVar2);
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
        }
    }
}
