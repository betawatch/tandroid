// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rr8 extends TextView {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr8(hoc hocVar, Context context) {
        super(context);
        this.d = hocVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[hocVar.e.length];
        sj7 sj7Var = hocVar.S;
        sj7Var.setBounds(0, 0, 80, 80);
        sj7 sj7Var2 = hocVar.T;
        sj7Var2.setBounds(0, 0, 80, 80);
        ep epVar = hocVar.Q;
        epVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        ep epVar2 = hocVar.R;
        epVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        sj7Var.setAlpha(lq7.d4);
        sj7Var2.setAlpha(lq7.d4);
        Canvas canvas = (Canvas) epVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) epVar2.b).drawColor(0, mode);
        sj7Var.draw((Canvas) epVar.b);
        sj7Var2.draw((Canvas) epVar2.b);
        paint.setColor(-1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        FrameLayout frameLayout = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Paint paint = (Paint) obj2;
                hoc hocVar = (hoc) frameLayout;
                rr8 rr8Var = hocVar.c;
                hocVar.Q.j(-getX(), -getY(), hocVar.getWidth() - getX(), hocVar.getHeight() - getY());
                hocVar.R.j(-getX(), -getY(), hocVar.getWidth() - getX(), hocVar.getHeight() - getY());
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[hocVar.w].setAlpha(lq7.d4);
                float M = hl.M(8.0f) + ((int) ((1.0f - hocVar.E) * (hl.M(26.0f) - hl.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[hocVar.w]);
                float f = hocVar.s;
                if (f > 0.0f && (i = hocVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[hocVar.w + 1]);
                }
                float f2 = hocVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (hocVar.P) {
                    canvas.drawText(xd6.M0(2131742884, null), getWidth() / 2, (int) ((getHeight() / 2) - ((rr8Var.getPaint().ascent() + rr8Var.getPaint().descent()) / 2.0f)), rr8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                hqc hqcVar = (hqc) frameLayout;
                jnc jncVar = (jnc) obj;
                jncVar.d(((View) hqcVar.getParent()).getX() + hqcVar.getX() + ((View) getParent()).getX() + getX(), ((View) hqcVar.getParent()).getY() + hqcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, hl.M(16.0f), hl.M(16.0f), jncVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                hoc hocVar = (hoc) this.d;
                ep epVar = hocVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) epVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) hocVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) epVar.a;
                        }
                        i5++;
                    }
                }
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr8(hqc hqcVar, Activity activity, jnc jncVar) {
        super(activity);
        this.d = hqcVar;
        this.c = jncVar;
        this.b = new RectF();
        jncVar.a(this);
    }
}
