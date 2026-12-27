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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d49 extends TextView {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d49(dpe dpeVar, Context context) {
        super(context);
        this.d = dpeVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[dpeVar.e.length];
        lu7 lu7Var = dpeVar.V;
        lu7Var.setBounds(0, 0, 80, 80);
        lu7 lu7Var2 = dpeVar.W;
        lu7Var2.setBounds(0, 0, 80, 80);
        dr drVar = dpeVar.T;
        drVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        dr drVar2 = dpeVar.U;
        drVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        lu7Var.x = q28.d4;
        lu7Var2.x = q28.d4;
        Canvas canvas = (Canvas) drVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) drVar2.b).drawColor(0, mode);
        lu7Var.draw((Canvas) drVar.b);
        lu7Var2.draw((Canvas) drVar2.b);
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
                dpe dpeVar = (dpe) frameLayout;
                d49 d49Var = dpeVar.c;
                dpeVar.T.j(-getX(), -getY(), dpeVar.getWidth() - getX(), dpeVar.getHeight() - getY());
                dpeVar.U.j(-getX(), -getY(), dpeVar.getWidth() - getX(), dpeVar.getHeight() - getY());
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[dpeVar.w].setAlpha(q28.d4);
                float M = an.M(8.0f) + ((int) ((1.0f - dpeVar.H) * (an.M(26.0f) - an.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[dpeVar.w]);
                float f = dpeVar.s;
                if (f > 0.0f && (i = dpeVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[dpeVar.w + 1]);
                }
                float f2 = dpeVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (dpeVar.S) {
                    canvas.drawText(oo6.M0(2131742685, null), getWidth() / 2, (int) ((getHeight() / 2) - ((d49Var.getPaint().ascent() + d49Var.getPaint().descent()) / 2.0f)), d49Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                fre freVar = (fre) frameLayout;
                foe foeVar = (foe) obj;
                foeVar.d(((View) freVar.getParent()).getX() + freVar.getX() + ((View) getParent()).getX() + getX(), ((View) freVar.getParent()).getY() + freVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, an.M(16.0f), an.M(16.0f), foeVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                dpe dpeVar = (dpe) this.d;
                dr drVar = dpeVar.T;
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
                            paintArr[i5] = (Paint) dpeVar.U.a;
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
    public d49(fre freVar, Activity activity, foe foeVar) {
        super(activity);
        this.d = freVar;
        this.c = foeVar;
        this.b = new RectF();
        foeVar.a(this);
    }
}
