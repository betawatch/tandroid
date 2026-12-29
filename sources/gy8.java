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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gy8 extends TextView {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy8(flf flfVar, Context context) {
        super(context);
        this.d = flfVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[flfVar.e.length];
        bp7 bp7Var = flfVar.V;
        bp7Var.setBounds(0, 0, 80, 80);
        bp7 bp7Var2 = flfVar.W;
        bp7Var2.setBounds(0, 0, 80, 80);
        qq qqVar = flfVar.T;
        qqVar.l(0.0f, 0.0f, 80.0f, 80.0f);
        qq qqVar2 = flfVar.U;
        qqVar2.l(0.0f, 0.0f, 80.0f, 80.0f);
        bp7Var.x = ex7.d4;
        bp7Var2.x = ex7.d4;
        Canvas canvas = (Canvas) qqVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) qqVar2.b).drawColor(0, mode);
        bp7Var.draw((Canvas) qqVar.b);
        bp7Var2.draw((Canvas) qqVar2.b);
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
                flf flfVar = (flf) frameLayout;
                gy8 gy8Var = flfVar.c;
                flfVar.T.l(-getX(), -getY(), flfVar.getWidth() - getX(), flfVar.getHeight() - getY());
                flfVar.U.l(-getX(), -getY(), flfVar.getWidth() - getX(), flfVar.getHeight() - getY());
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[flfVar.w].setAlpha(ex7.d4);
                float M = nm.M(8.0f) + ((int) ((1.0f - flfVar.H) * (nm.M(26.0f) - nm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[flfVar.w]);
                float f = flfVar.s;
                if (f > 0.0f && (i = flfVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[flfVar.w + 1]);
                }
                float f2 = flfVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (flfVar.S) {
                    canvas.drawText(fj6.M0(2131742650, null), getWidth() / 2, (int) ((getHeight() / 2) - ((gy8Var.getPaint().ascent() + gy8Var.getPaint().descent()) / 2.0f)), gy8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                bnf bnfVar = (bnf) frameLayout;
                gkf gkfVar = (gkf) obj;
                gkfVar.d(((View) bnfVar.getParent()).getX() + bnfVar.getX() + ((View) getParent()).getX() + getX(), ((View) bnfVar.getParent()).getY() + bnfVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, nm.M(16.0f), nm.M(16.0f), gkfVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                flf flfVar = (flf) this.d;
                qq qqVar = flfVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) qqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) flfVar.U.a;
                        } else {
                            paintArr[i5] = (Paint) qqVar.a;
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
    public gy8(bnf bnfVar, Activity activity, gkf gkfVar) {
        super(activity);
        this.d = bnfVar;
        this.c = gkfVar;
        this.b = new RectF();
        gkfVar.a(this);
    }
}
