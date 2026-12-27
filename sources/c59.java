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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c59 extends TextView {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c59(sqe sqeVar, Context context) {
        super(context);
        this.d = sqeVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[sqeVar.e.length];
        zu7 zu7Var = sqeVar.V;
        zu7Var.setBounds(0, 0, 80, 80);
        zu7 zu7Var2 = sqeVar.W;
        zu7Var2.setBounds(0, 0, 80, 80);
        dr drVar = sqeVar.T;
        drVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        dr drVar2 = sqeVar.U;
        drVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        zu7Var.x = e38.d4;
        zu7Var2.x = e38.d4;
        Canvas canvas = (Canvas) drVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) drVar2.b).drawColor(0, mode);
        zu7Var.draw((Canvas) drVar.b);
        zu7Var2.draw((Canvas) drVar2.b);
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
                sqe sqeVar = (sqe) frameLayout;
                c59 c59Var = sqeVar.c;
                sqeVar.T.j(-getX(), -getY(), sqeVar.getWidth() - getX(), sqeVar.getHeight() - getY());
                sqeVar.U.j(-getX(), -getY(), sqeVar.getWidth() - getX(), sqeVar.getHeight() - getY());
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[sqeVar.w].setAlpha(e38.d4);
                float M = an.M(8.0f) + ((int) ((1.0f - sqeVar.H) * (an.M(26.0f) - an.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[sqeVar.w]);
                float f = sqeVar.s;
                if (f > 0.0f && (i = sqeVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[sqeVar.w + 1]);
                }
                float f2 = sqeVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (sqeVar.S) {
                    canvas.drawText(qo6.M0(2131742685, null), getWidth() / 2, (int) ((getHeight() / 2) - ((c59Var.getPaint().ascent() + c59Var.getPaint().descent()) / 2.0f)), c59Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                use useVar = (use) frameLayout;
                upe upeVar = (upe) obj;
                upeVar.d(((View) useVar.getParent()).getX() + useVar.getX() + ((View) getParent()).getX() + getX(), ((View) useVar.getParent()).getY() + useVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, an.M(16.0f), an.M(16.0f), upeVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                sqe sqeVar = (sqe) this.d;
                dr drVar = sqeVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) drVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) sqeVar.U.a;
                        } else {
                            paintArr[i5] = (Paint) drVar.a;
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
    public c59(use useVar, Activity activity, upe upeVar) {
        super(activity);
        this.d = useVar;
        this.c = upeVar;
        this.b = new RectF();
        upeVar.a(this);
    }
}
