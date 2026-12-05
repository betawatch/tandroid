// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class puc extends ok5 {
    public final /* synthetic */ byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public puc(Activity activity) {
        super(activity, 3);
        this.m1 = new u89[2];
        this.n1 = new int[2];
        q(true);
        this.L = Layout.Alignment.ALIGN_NORMAL;
        this.d = 3200L;
        this.U = true;
        this.e = true;
        n(8.0f, 6.0f, 10.0f, 6.0f);
        this.v0 = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (i < 2) {
            ((u89[]) this.m1)[i] = new u89(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, pl.M(24.0f), pl.M(24.0f));
            ((u89[]) this.m1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ji2(((u89[]) this.m1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) ag6.M0(i == 0 ? 2131749044 : 2131749045, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // ok5
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                brc brcVar = (brc) this.n1;
                paint.setShader(brcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), brcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (brcVar.e) {
                    paint.setShader(((Paint) brcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // ok5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.l1) {
            case 0:
                ((brc) this.n1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ok5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.l1) {
            case 1:
                u89[] u89VarArr = (u89[]) this.m1;
                return (u89VarArr != null && (drawable == u89VarArr[0] || drawable == u89VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public puc(Activity activity, int i, brc brcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = brcVar;
        brcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
