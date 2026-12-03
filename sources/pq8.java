// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pq8 extends eq8 {
    public final /* synthetic */ byte r = 0;
    public final /* synthetic */ lc9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override // eq8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        stb stbVar;
        boolean o;
        stb stbVar2;
        byte b = this.r;
        lc9 lc9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = ol.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                qq8 qq8Var = (qq8) ((ly0) lc9Var).d;
                qq8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, qq8Var.V1);
                canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), qq8Var.g2.f);
                super.dispatchDraw(canvas);
                break;
            default:
                float M = ol.M(10.0f);
                RectF rectF2 = ol.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) lc9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                stbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (stbVar != null) {
                    stbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = stbVar2.b();
                } else {
                    o = xtb.I.o();
                }
                if (o) {
                    float M2 = ol.M(1.0f);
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
    public pq8(ly0 ly0Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.s = ly0Var;
    }
}
