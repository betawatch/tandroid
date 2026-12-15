// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mxc extends xm5 {
    public final /* synthetic */ byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public mxc(Activity activity) {
        super(activity, 3);
        this.m1 = new gb9[2];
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
            ((gb9[]) this.m1)[i] = new gb9(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, bm.M(24.0f), bm.M(24.0f));
            ((gb9[]) this.m1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ej2(((gb9[]) this.m1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(i == 0 ? 2131749019 : 2131749020, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // xm5
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                wtc wtcVar = (wtc) this.n1;
                paint.setShader(wtcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), wtcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (wtcVar.e) {
                    paint.setShader(((Paint) wtcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // xm5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.l1) {
            case 0:
                ((wtc) this.n1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // xm5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.l1) {
            case 1:
                gb9[] gb9VarArr = (gb9[]) this.m1;
                return (gb9VarArr != null && (drawable == gb9VarArr[0] || drawable == gb9VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public mxc(Activity activity, int i, wtc wtcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = wtcVar;
        wtcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
