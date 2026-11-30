// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qpc extends jh5 {
    public final /* synthetic */ byte X0 = 1;
    public final Object Y0;
    public final Object Z0;

    public qpc(Activity activity) {
        super(activity, 3);
        this.Y0 = new j49[2];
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
            ((j49[]) this.Y0)[i] = new j49(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, gl.M(24.0f), gl.M(24.0f));
            ((j49[]) this.Y0)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ch2(((j49[]) this.Y0)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) sc6.M0(i == 0 ? 2131749044 : 2131749045, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // jh5
    public final void c(Canvas canvas, float f) {
        switch (this.X0) {
            case 0:
                Paint paint = (Paint) this.Y0;
                bmc bmcVar = (bmc) this.Z0;
                paint.setShader(bmcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), bmcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (bmcVar.e) {
                    paint.setShader(((Paint) bmcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // jh5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.X0) {
            case 0:
                ((bmc) this.Z0).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // jh5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.X0) {
            case 1:
                j49[] j49VarArr = (j49[]) this.Y0;
                return (j49VarArr != null && (drawable == j49VarArr[0] || drawable == j49VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public qpc(Activity activity, int i, bmc bmcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.Y0 = paint;
        this.Z0 = bmcVar;
        bmcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
