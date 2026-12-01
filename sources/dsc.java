// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dsc extends lj5 {
    public final /* synthetic */ byte X0 = 1;
    public final Object Y0;
    public final Object Z0;

    public dsc(Activity activity) {
        super(activity, 3);
        this.Y0 = new r69[2];
        this.Z0 = new int[2];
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
            ((r69[]) this.Y0)[i] = new r69(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, gl.M(24.0f), gl.M(24.0f));
            ((r69[]) this.Y0)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new wh2(((r69[]) this.Y0)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) ve6.M0(i == 0 ? 2131749044 : 2131749045, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // lj5
    public final void c(Canvas canvas, float f) {
        switch (this.X0) {
            case 0:
                Paint paint = (Paint) this.Y0;
                noc nocVar = (noc) this.Z0;
                paint.setShader(nocVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), nocVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (nocVar.e) {
                    paint.setShader(((Paint) nocVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // lj5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.X0) {
            case 0:
                ((noc) this.Z0).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // lj5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.X0) {
            case 1:
                r69[] r69VarArr = (r69[]) this.Y0;
                return (r69VarArr != null && (drawable == r69VarArr[0] || drawable == r69VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public dsc(Activity activity, int i, noc nocVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.Y0 = paint;
        this.Z0 = nocVar;
        nocVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
