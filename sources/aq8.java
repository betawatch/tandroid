// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class aq8 extends pp8 {
    public final /* synthetic */ byte r = 1;
    public final /* synthetic */ tb9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override // pp8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        atb atbVar;
        boolean o;
        atb atbVar2;
        byte b = this.r;
        tb9 tb9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                bq8 bq8Var = (bq8) ((zx0) tb9Var).d;
                bq8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, bq8Var.V1);
                canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), bq8Var.g2.f);
                super.dispatchDraw(canvas);
                break;
            default:
                float M = gl.M(10.0f);
                RectF rectF2 = gl.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) tb9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                atbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (atbVar != null) {
                    atbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = atbVar2.b();
                } else {
                    o = etb.I.o();
                }
                if (o) {
                    float M2 = gl.M(1.0f);
                    premiumPreviewFragment.R.setStrokeWidth(M2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = M2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.R);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq8(zx0 zx0Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.s = zx0Var;
    }
}
