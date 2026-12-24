// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t0d extends in5 {
    public final /* synthetic */ byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public t0d(Activity activity) {
        super(activity, 3);
        this.m1 = new cd9[2];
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
            ((cd9[]) this.m1)[i] = new cd9(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, bm.M(24.0f), bm.M(24.0f));
            ((cd9[]) this.m1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ej2(((cd9[]) this.m1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) wi6.M0(i == 0 ? 2131748970 : 2131748971, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // in5
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                dxc dxcVar = (dxc) this.n1;
                paint.setShader(dxcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), dxcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (dxcVar.e) {
                    paint.setShader(((Paint) dxcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // in5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.l1) {
            case 0:
                ((dxc) this.n1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // in5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.l1) {
            case 1:
                cd9[] cd9VarArr = (cd9[]) this.m1;
                return (cd9VarArr != null && (drawable == cd9VarArr[0] || drawable == cd9VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public t0d(Activity activity, int i, dxc dxcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = dxcVar;
        dxcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
