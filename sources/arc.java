// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class arc extends ni5 {
    public final /* synthetic */ byte X0 = 1;
    public final Object Y0;
    public final Object Z0;

    public arc(Activity activity) {
        super(activity, 3);
        this.Y0 = new p59[2];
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
            ((p59[]) this.Y0)[i] = new p59(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, hl.M(24.0f), hl.M(24.0f));
            ((p59[]) this.Y0)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new dh2(((p59[]) this.Y0)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) xd6.M0(i == 0 ? 2131749044 : 2131749045, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // ni5
    public final void c(Canvas canvas, float f) {
        switch (this.X0) {
            case 0:
                Paint paint = (Paint) this.Y0;
                jnc jncVar = (jnc) this.Z0;
                paint.setShader(jncVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), jncVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (jncVar.e) {
                    paint.setShader(((Paint) jncVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // ni5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.X0) {
            case 0:
                ((jnc) this.Z0).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ni5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.X0) {
            case 1:
                p59[] p59VarArr = (p59[]) this.Y0;
                return (p59VarArr != null && (drawable == p59VarArr[0] || drawable == p59VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public arc(Activity activity, int i, jnc jncVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.Y0 = paint;
        this.Z0 = jncVar;
        jncVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
