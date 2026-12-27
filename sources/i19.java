// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i19 extends x09 {
    public final /* synthetic */ byte r = 1;
    public final /* synthetic */ on9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i19(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override // x09, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bqd bqdVar;
        boolean o;
        bqd bqdVar2;
        byte b = this.r;
        on9 on9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = an.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                j19 j19Var = (j19) ((zc) on9Var).d;
                j19Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, j19Var.Y1);
                canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), j19Var.j2.f);
                super.dispatchDraw(canvas);
                break;
            default:
                float M = an.M(10.0f);
                RectF rectF2 = an.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) on9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                bqdVar = ((e) premiumPreviewFragment).resourceProvider;
                if (bqdVar != null) {
                    bqdVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = bqdVar2.a();
                } else {
                    o = fqd.I.o();
                }
                if (o) {
                    float M2 = an.M(1.0f);
                    premiumPreviewFragment.U.setStrokeWidth(M2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = M2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i19(zc zcVar, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.s = zcVar;
    }
}
