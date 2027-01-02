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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dq8 extends TextView {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq8(gtf gtfVar, Context context) {
        super(context);
        this.d = gtfVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[gtfVar.e.length];
        gi7 gi7Var = gtfVar.V;
        gi7Var.setBounds(0, 0, 80, 80);
        gi7 gi7Var2 = gtfVar.W;
        gi7Var2.setBounds(0, 0, 80, 80);
        sq sqVar = gtfVar.T;
        sqVar.m(0.0f, 0.0f, 80.0f, 80.0f);
        sq sqVar2 = gtfVar.U;
        sqVar2.m(0.0f, 0.0f, 80.0f, 80.0f);
        gi7Var.x = jq7.d4;
        gi7Var2.x = jq7.d4;
        Canvas canvas = (Canvas) sqVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) sqVar2.b).drawColor(0, mode);
        gi7Var.draw((Canvas) sqVar.b);
        gi7Var2.draw((Canvas) sqVar2.b);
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
                gtf gtfVar = (gtf) frameLayout;
                dq8 dq8Var = gtfVar.c;
                gtfVar.T.m(-getX(), -getY(), gtfVar.getWidth() - getX(), gtfVar.getHeight() - getY());
                gtfVar.U.m(-getX(), -getY(), gtfVar.getWidth() - getX(), gtfVar.getHeight() - getY());
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[gtfVar.w].setAlpha(jq7.d4);
                float M = pm.M(8.0f) + ((int) ((1.0f - gtfVar.H) * (pm.M(26.0f) - pm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[gtfVar.w]);
                float f = gtfVar.s;
                if (f > 0.0f && (i = gtfVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[gtfVar.w + 1]);
                }
                float f2 = gtfVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (gtfVar.S) {
                    canvas.drawText(md6.M0(2131742586, null), getWidth() / 2, (int) ((getHeight() / 2) - ((dq8Var.getPaint().ascent() + dq8Var.getPaint().descent()) / 2.0f)), dq8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                cvf cvfVar = (cvf) frameLayout;
                isf isfVar = (isf) obj;
                isfVar.d(((View) cvfVar.getParent()).getX() + cvfVar.getX() + ((View) getParent()).getX() + getX(), ((View) cvfVar.getParent()).getY() + cvfVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, pm.M(16.0f), pm.M(16.0f), isfVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                gtf gtfVar = (gtf) this.d;
                sq sqVar = gtfVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) sqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) gtfVar.U.a;
                        } else {
                            paintArr[i5] = (Paint) sqVar.a;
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
    public dq8(cvf cvfVar, Activity activity, isf isfVar) {
        super(activity);
        this.d = cvfVar;
        this.c = isfVar;
        this.b = new RectF();
        isfVar.a(this);
    }
}
