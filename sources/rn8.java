// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.y;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rn8 extends hn8 {
    public final /* synthetic */ byte r = 1;
    public final /* synthetic */ z79 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn8(y yVar, Context context) {
        super(context, null);
        this.s = yVar;
    }

    @Override // hn8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ave aveVar;
        boolean o;
        ave aveVar2;
        byte b = this.r;
        z79 z79Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = pm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                sn8 sn8Var = (sn8) ((xc) z79Var).d;
                sn8Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, sn8Var.Y1);
                canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), sn8Var.j2.f);
                super.dispatchDraw(canvas);
                break;
            default:
                float M = pm.M(10.0f);
                RectF rectF2 = pm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((y) z79Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                aveVar = ((e) premiumPreviewFragment).resourceProvider;
                if (aveVar != null) {
                    aveVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = aveVar2.a();
                } else {
                    o = eve.I.o();
                }
                if (o) {
                    float M2 = pm.M(1.0f);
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
    public rn8(xc xcVar, Context context, ave aveVar) {
        super(context, aveVar);
        this.s = xcVar;
    }
}
