// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class t8 extends TextView {
    public final /* synthetic */ byte a = 5;
    public final Object b;
    public final Object c;

    public t8(Activity activity, roc rocVar) {
        super(activity);
        this.b = new RectF();
        this.c = rocVar;
        rocVar.a(this);
        setText(ue6.M0(2131742942, null));
        setContentDescription(ue6.M0(2131742942, null));
        setTextColor(-1);
        setTypeface(gl.o());
        setPadding(gl.M(14.0f), gl.M(4.0f), gl.M(14.0f), gl.M(4.0f));
    }

    public final void a() {
        ae6 ae6Var = (ae6) this.c;
        j96 j96Var = (j96) this.b;
        if (j96Var == null || ae6Var == null) {
            return;
        }
        j96Var.rewind();
        if (getLayout() != null && getLayout().getText() != null) {
            j96Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
            getLayout().getSelectionPath(0, getLayout().getText().length(), j96Var);
        }
        ae6Var.k();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                Paint paint = (Paint) obj2;
                int M = gl.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, gl.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(etb.p1(0.45f, etb.v0(etb.y6, ((rr0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + gl.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + gl.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = gl.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, gl.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(etb.p1(0.45f, etb.v0(etb.y6, (atb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + gl.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + gl.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = etb.z6;
                o76 o76Var = ((m76) obj).e;
                int i2 = o76.N2;
                paint3.setColor(etb.p1(0.8f, etb.v0(i, o76Var.H0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - gl.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + gl.M(8.0f), height, getWidth(), height, paint3);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((u8) obj).b.draw(canvas);
                super.draw(canvas);
                break;
            case 6:
                ((yu5) obj).h.draw(canvas);
                super.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 10:
                super.onDetachedFromWindow();
                ((ae6) this.c).b = -1L;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                if (((u8) obj).x) {
                    RectF rectF = gl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((te1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
                    invalidate();
                    break;
                }
                break;
            case 1:
            case 2:
            case 7:
            default:
                super.onDraw(canvas);
                break;
            case 3:
                Paint paint = (Paint) obj2;
                paint.setColor(((ap2) obj).getThemedColor(etb.Fi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - gl.M(14.0f), getWidth(), gl.M(14.0f) + (getHeight() / 2.0f), gl.M(14.0f), gl.M(14.0f), paint);
                super.onDraw(canvas);
                break;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(etb.v0(etb.Fi, ((vz2) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - gl.M(14.0f), getWidth(), (getHeight() / 2.0f) + gl.M(14.0f), gl.M(14.0f), gl.M(14.0f), paint2);
                super.onDraw(canvas);
                break;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                roc rocVar = (roc) obj;
                rocVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), rocVar.b());
                super.onDraw(canvas);
                break;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = gl.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((te1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                break;
            case 8:
                RectF rectF4 = gl.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                ss8 ss8Var = (ss8) obj;
                paintArr[ss8Var.y].setAlpha(or7.d4);
                canvas.drawRoundRect(rectF4, gl.M(6.0f), gl.M(6.0f), paintArr[ss8Var.y]);
                float f = ss8Var.x;
                if (f > 0.0f && (i = ss8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, gl.M(6.0f), gl.M(6.0f), paintArr[ss8Var.y + 1]);
                }
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint3 = (Paint) obj2;
                xk0 xk0Var = ((er9) obj).y;
                if (xk0Var != null && xk0Var.c > 0 && xk0Var.d == 0 && !xk0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), gl.O(4.3f) / 2.0f, paint3);
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 6:
                if (View.MeasureSpec.getSize(i) <= gl.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 10:
                super.onMeasure(i, i2);
                a();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                u8 u8Var = (u8) obj2;
                u8Var.b.setBounds(0, 0, i, i2);
                u8Var.b.setCornerRadius(Math.min(i, i2) / 2.0f);
                ((te1) obj).f = i;
                break;
            case 6:
                super.onSizeChanged(i, i2, i3, i4);
                yu5 yu5Var = (yu5) obj2;
                yu5Var.h.setBounds(0, 0, i, i2);
                yu5Var.h.setCornerRadius(Math.min(i, i2) / 2.0f);
                ((te1) obj).f = i;
                break;
            case 8:
                boolean z = ((ss8) obj2).E;
                Paint[] paintArr = (Paint[]) obj;
                super.onSizeChanged(i, i2, i3, i4);
                for (int i7 = 0; i7 < paintArr.length; i7++) {
                    int i8 = -9015575;
                    if (i7 == 0) {
                        if (z) {
                            i8 = -8919716;
                            i5 = -11089922;
                            i6 = 0;
                            paintArr[i7].setShader(i6 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5, i6}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5}, (float[]) null, Shader.TileMode.CLAMP));
                        }
                    } else if (i7 != 1 || !z) {
                        i5 = -1026983;
                        i6 = -1792170;
                        paintArr[i7].setShader(i6 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5, i6}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    i5 = -9015575;
                    i8 = -11033346;
                    i6 = 0;
                    paintArr[i7].setShader(i6 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5, i6}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5}, (float[]) null, Shader.TileMode.CLAMP));
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 10:
                super.setText(charSequence, bufferType);
                a();
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    @Override // android.widget.TextView
    public final void setTextColor(int i) {
        switch (this.a) {
            case 10:
                super.setTextColor(etb.p1(0.2f, i));
                ((ae6) this.c).g(etb.p1(0.03f, i), etb.p1(0.175f, i), etb.p1(0.2f, i), etb.p1(0.45f, i));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(ss8 ss8Var, Context context) {
        super(context);
        this.c = ss8Var;
        this.b = new Paint[ss8Var.f.length];
        int i = 0;
        while (true) {
            Paint[] paintArr = (Paint[]) this.b;
            if (i >= paintArr.length) {
                return;
            }
            paintArr[i] = new Paint(1);
            i++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(er9 er9Var, Context context) {
        super(context);
        this.c = er9Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(vz2 vz2Var, Context context) {
        super(context);
        this.c = vz2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(ap2 ap2Var, Context context) {
        super(context);
        this.c = ap2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(yu5 yu5Var, Context context) {
        super(context);
        this.c = yu5Var;
        te1 te1Var = new te1();
        this.b = te1Var;
        te1Var.k = false;
        te1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(u8 u8Var, Context context) {
        super(context);
        this.c = u8Var;
        te1 te1Var = new te1();
        this.b = te1Var;
        te1Var.k = false;
        te1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(rr0 rr0Var, Context context) {
        super(context);
        this.c = rr0Var;
        this.b = new Paint(1);
    }

    public t8(Context context) {
        super(context);
        j96 j96Var = new j96(true);
        this.b = j96Var;
        ae6 ae6Var = new ae6();
        this.c = ae6Var;
        ae6Var.l(j96Var);
        ae6Var.u = 0.65f;
        ae6Var.j(4.0f);
        setBackground(ae6Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(Context context, atb atbVar) {
        super(context);
        this.c = atbVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(m76 m76Var, Context context) {
        super(context);
        this.c = m76Var;
        this.b = new Paint(1);
    }
}
