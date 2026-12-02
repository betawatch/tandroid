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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lt8 extends TextView {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt8(kqc kqcVar, Context context) {
        super(context);
        this.d = kqcVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[kqcVar.e.length];
        nl7 nl7Var = kqcVar.S;
        nl7Var.setBounds(0, 0, 80, 80);
        nl7 nl7Var2 = kqcVar.T;
        nl7Var2.setBounds(0, 0, 80, 80);
        qp qpVar = kqcVar.Q;
        qpVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        qp qpVar2 = kqcVar.R;
        qpVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        nl7Var.t = es7.d4;
        nl7Var2.t = es7.d4;
        Canvas canvas = (Canvas) qpVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) qpVar2.b).drawColor(0, mode);
        nl7Var.draw((Canvas) qpVar.b);
        nl7Var2.draw((Canvas) qpVar2.b);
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
                kqc kqcVar = (kqc) frameLayout;
                lt8 lt8Var = kqcVar.c;
                kqcVar.Q.j(-getX(), -getY(), kqcVar.getWidth() - getX(), kqcVar.getHeight() - getY());
                kqcVar.R.j(-getX(), -getY(), kqcVar.getWidth() - getX(), kqcVar.getHeight() - getY());
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[kqcVar.w].setAlpha(es7.d4);
                float M = ol.M(8.0f) + ((int) ((1.0f - kqcVar.E) * (ol.M(26.0f) - ol.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[kqcVar.w]);
                float f = kqcVar.s;
                if (f > 0.0f && (i = kqcVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[kqcVar.w + 1]);
                }
                float f2 = kqcVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (kqcVar.P) {
                    canvas.drawText(pf6.M0(2131742878, null), getWidth() / 2, (int) ((getHeight() / 2) - ((lt8Var.getPaint().ascent() + lt8Var.getPaint().descent()) / 2.0f)), lt8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                hsc hscVar = (hsc) frameLayout;
                mpc mpcVar = (mpc) obj;
                mpcVar.d(((View) hscVar.getParent()).getX() + hscVar.getX() + ((View) getParent()).getX() + getX(), ((View) hscVar.getParent()).getY() + hscVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, ol.M(16.0f), ol.M(16.0f), mpcVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                kqc kqcVar = (kqc) this.d;
                qp qpVar = kqcVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) qpVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) kqcVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) qpVar.a;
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
    public lt8(hsc hscVar, Activity activity, mpc mpcVar) {
        super(activity);
        this.d = hscVar;
        this.c = mpcVar;
        this.b = new RectF();
        mpcVar.a(this);
    }
}
