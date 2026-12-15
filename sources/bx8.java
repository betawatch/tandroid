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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bx8 extends TextView {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx8(uuc uucVar, Context context) {
        super(context);
        this.d = uucVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[uucVar.e.length];
        ao7 ao7Var = uucVar.S;
        ao7Var.setBounds(0, 0, 80, 80);
        ao7 ao7Var2 = uucVar.T;
        ao7Var2.setBounds(0, 0, 80, 80);
        eq eqVar = uucVar.Q;
        eqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        eq eqVar2 = uucVar.R;
        eqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        ao7Var.x = uv7.d4;
        ao7Var2.x = uv7.d4;
        Canvas canvas = (Canvas) eqVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) eqVar2.b).drawColor(0, mode);
        ao7Var.draw((Canvas) eqVar.b);
        ao7Var2.draw((Canvas) eqVar2.b);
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
                uuc uucVar = (uuc) frameLayout;
                bx8 bx8Var = uucVar.c;
                uucVar.Q.j(-getX(), -getY(), uucVar.getWidth() - getX(), uucVar.getHeight() - getY());
                uucVar.R.j(-getX(), -getY(), uucVar.getWidth() - getX(), uucVar.getHeight() - getY());
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[uucVar.w].setAlpha(uv7.d4);
                float M = bm.M(8.0f) + ((int) ((1.0f - uucVar.E) * (bm.M(26.0f) - bm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[uucVar.w]);
                float f = uucVar.s;
                if (f > 0.0f && (i = uucVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[uucVar.w + 1]);
                }
                float f2 = uucVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (uucVar.P) {
                    canvas.drawText(ki6.M0(2131742794, null), getWidth() / 2, (int) ((getHeight() / 2) - ((bx8Var.getPaint().ascent() + bx8Var.getPaint().descent()) / 2.0f)), bx8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                swc swcVar = (swc) frameLayout;
                wtc wtcVar = (wtc) obj;
                wtcVar.d(((View) swcVar.getParent()).getX() + swcVar.getX() + ((View) getParent()).getX() + getX(), ((View) swcVar.getParent()).getY() + swcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), wtcVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                uuc uucVar = (uuc) this.d;
                eq eqVar = uucVar.Q;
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
                            paintArr[i5] = (Paint) uucVar.R.a;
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
    public bx8(swc swcVar, Activity activity, wtc wtcVar) {
        super(activity);
        this.d = swcVar;
        this.c = wtcVar;
        this.b = new RectF();
        wtcVar.a(this);
    }
}
