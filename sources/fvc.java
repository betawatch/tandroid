// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fvc extends xl5 {
    public final /* synthetic */ byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public fvc(Activity activity) {
        super(activity, 3);
        this.m1 = new z99[2];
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
            ((z99[]) this.m1)[i] = new z99(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, am.M(24.0f), am.M(24.0f));
            ((z99[]) this.m1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new si2(((z99[]) this.m1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) jh6.M0(i == 0 ? 2131749028 : 2131749029, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // xl5
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                rrc rrcVar = (rrc) this.n1;
                paint.setShader(rrcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), rrcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (rrcVar.e) {
                    paint.setShader(((Paint) rrcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // xl5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.l1) {
            case 0:
                ((rrc) this.n1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // xl5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.l1) {
            case 1:
                z99[] z99VarArr = (z99[]) this.m1;
                return (z99VarArr != null && (drawable == z99VarArr[0] || drawable == z99VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public fvc(Activity activity, int i, rrc rrcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = rrcVar;
        rrcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
