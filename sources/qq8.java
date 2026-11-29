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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qq8 extends TextView {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq8(jnc jncVar, Context context) {
        super(context);
        this.d = jncVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[jncVar.e.length];
        lj7 lj7Var = jncVar.S;
        lj7Var.setBounds(0, 0, 80, 80);
        lj7 lj7Var2 = jncVar.T;
        lj7Var2.setBounds(0, 0, 80, 80);
        eq eqVar = jncVar.Q;
        eqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        eq eqVar2 = jncVar.R;
        eqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        lj7Var.setAlpha(op7.d4);
        lj7Var2.setAlpha(op7.d4);
        Canvas canvas = (Canvas) eqVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) eqVar2.b).drawColor(0, mode);
        lj7Var.draw((Canvas) eqVar.b);
        lj7Var2.draw((Canvas) eqVar2.b);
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
                jnc jncVar = (jnc) frameLayout;
                qq8 qq8Var = jncVar.c;
                jncVar.Q.j(-getX(), -getY(), jncVar.getWidth() - getX(), jncVar.getHeight() - getY());
                jncVar.R.j(-getX(), -getY(), jncVar.getWidth() - getX(), jncVar.getHeight() - getY());
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[jncVar.w].setAlpha(op7.d4);
                float L = hm.L(8.0f) + ((int) ((1.0f - jncVar.E) * (hm.L(26.0f) - hm.L(8.0f))));
                canvas.drawRoundRect(rectF, L, L, paintArr[jncVar.w]);
                float f = jncVar.s;
                if (f > 0.0f && (i = jncVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, L, L, paintArr[jncVar.w + 1]);
                }
                float f2 = jncVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, L, L, paint);
                }
                super.onDraw(canvas);
                if (jncVar.P) {
                    canvas.drawText(nd6.M0(2131742860, null), getWidth() / 2, (int) ((getHeight() / 2) - ((qq8Var.getPaint().ascent() + qq8Var.getPaint().descent()) / 2.0f)), qq8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                hpc hpcVar = (hpc) frameLayout;
                mmc mmcVar = (mmc) obj;
                mmcVar.d(((View) hpcVar.getParent()).getX() + hpcVar.getX() + ((View) getParent()).getX() + getX(), ((View) hpcVar.getParent()).getY() + hpcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, hm.L(16.0f), hm.L(16.0f), mmcVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                jnc jncVar = (jnc) this.d;
                eq eqVar = jncVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) eqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) jncVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) eqVar.a;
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
    public qq8(hpc hpcVar, Activity activity, mmc mmcVar) {
        super(activity);
        this.d = hpcVar;
        this.c = mmcVar;
        this.b = new RectF();
        mmcVar.a(this);
    }
}
