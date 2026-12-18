// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.SparseArray;
import android.widget.ImageView;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class r09 extends ImageView {
    public static final /* synthetic */ int P = 0;
    public Paint H;
    public ImageReceiver I;
    public rm J;
    public float K;
    public boolean L;
    public boolean M;
    public lg1 N;
    public Integer O;
    public final byte a;
    public final float[] b;
    public final vcb c;
    public final f6c d;
    public boolean e;
    public final float f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public LinearGradient w;
    Path x;
    public Paint y;

    /* JADX WARN: Multi-variable type inference failed */
    public r09(int i, f6c f6cVar, Context context) {
        super(context);
        this.b = new float[3];
        this.f = 1.0f;
        this.h = false;
        this.n = -1;
        this.w = null;
        this.x = new Path();
        this.y = new Paint(1);
        this.K = 1.0f;
        this.a = i;
        this.d = f6cVar;
        setImageResource(i == 0 ? R.drawable.msg_premium_lock2 : R.drawable.msg_mini_premiumlock);
        if (i == 0) {
            vcb vcbVar = new vcb(5);
            this.c = vcbVar;
            vcbVar.g();
            vcbVar.L = false;
            vcbVar.s = (byte) 4;
            vcbVar.t = (byte) 4;
            vcbVar.r = (byte) 2;
            vcbVar.o = 0.1f;
            vcbVar.c();
            return;
        }
        if (i == 2) {
            this.f = 0.8f;
            this.y.setColor(j6c.v0(null, j6c.U6, false));
        } else if (i == 3) {
            setScaleType(ImageView.ScaleType.CENTER);
            setImageResource(R.drawable.msg_archive_hide);
        } else if (i == 4) {
            setScaleType(ImageView.ScaleType.CENTER);
            setImageResource(R.drawable.msg_limit_pin);
        }
    }

    public final void a() {
        if (!this.e || getMeasuredHeight() == 0 || getMeasuredWidth() == 0) {
            return;
        }
        int i = this.n;
        float[] fArr = this.b;
        Color.colorToHSV(i, fArr);
        fArr[1] = fArr[1] * 1.0f;
        if (fArr[2] > 0.7f) {
            fArr[2] = 0.7f;
        }
        int HSVToColor = Color.HSVToColor(fArr);
        int i2 = j6c.X5;
        f6c f6cVar = this.d;
        int f = lq2.f(0.5f, HSVToColor, j6c.u0(i2, f6cVar));
        int f2 = lq2.f(0.4f, HSVToColor, j6c.u0(i2, f6cVar));
        if (this.w != null && this.r == f2 && this.s == f) {
            return;
        }
        if (this.M) {
            Paint paint = this.y;
            this.H = paint;
            paint.setAlpha(v18.d4);
            this.K = 0.0f;
        }
        this.y = new Paint(1);
        float measuredHeight = getMeasuredHeight();
        this.r = f2;
        this.s = f;
        LinearGradient linearGradient = new LinearGradient(0.0f, measuredHeight, 0.0f, 0.0f, new int[]{f2, f}, (float[]) null, Shader.TileMode.CLAMP);
        this.w = linearGradient;
        this.y.setShader(linearGradient);
        invalidate();
    }

    public ImageReceiver getImageReceiver() {
        return this.I;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        if (this.a != 0) {
            a();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        Paint paint = this.y;
        if (paint != null && this.a != 2) {
            paint.setShader(null);
            this.y = null;
        }
        this.w = null;
        this.M = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        im imVar;
        if (this.L) {
            ImageReceiver imageReceiver = this.I;
            if (imageReceiver == null || imageReceiver.m() == null) {
                rm rmVar = this.J;
                if (rmVar != null) {
                    SparseArray sparseArray = rm.r;
                    long h = rmVar.h();
                    if (h != 0) {
                        HashMap hashMap = rm.x;
                        if (hashMap == null) {
                            hashMap = new HashMap();
                            rm.x = hashMap;
                        }
                        Integer num = (Integer) hashMap.get(Long.valueOf(h));
                        if (num == null && (imVar = rmVar.k) != null && imVar.m() != null) {
                            HashMap hashMap2 = rm.x;
                            Long valueOf = Long.valueOf(h);
                            Integer valueOf2 = Integer.valueOf(cm.J0(rmVar.k.m()));
                            hashMap2.put(valueOf, valueOf2);
                            num = valueOf2;
                        }
                        if (num != null) {
                            i = num.intValue();
                            if (i == 0) {
                                this.L = false;
                                setColor(i);
                            } else {
                                invalidate();
                            }
                        }
                    }
                    i = 0;
                    if (i == 0) {
                    }
                } else {
                    invalidate();
                }
            } else {
                this.L = false;
                setColor(cm.J0(this.I.m()));
            }
        }
        Paint paint = this.y;
        if (paint != null) {
            byte b = this.a;
            if (b == 2) {
                float measuredWidth = getMeasuredWidth() / 2.0f;
                canvas.drawCircle(measuredWidth, getMeasuredHeight() / 2.0f, measuredWidth, this.y);
            } else if (b == 0) {
                if (this.n != 0) {
                    canvas.drawPath(this.x, paint);
                } else {
                    q09.d().f(-cm.M(24.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas.drawPath(this.x, q09.d().e());
                }
                lg1 lg1Var = this.N;
                if (lg1Var == null) {
                    lg1Var = new lg1();
                    this.N = lg1Var;
                }
                lg1Var.f = getMeasuredWidth() / 2;
                lg1 lg1Var2 = this.N;
                lg1Var2.k = false;
                Path path = this.x;
                lg1Var2.c(this);
                canvas.drawPath(path, lg1Var2.a);
                if (lg1Var2.k) {
                    canvas.drawPath(path, lg1Var2.c);
                }
                canvas.save();
                canvas.clipPath(this.x);
                this.c.d(canvas);
                canvas.restore();
                invalidate();
            } else {
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                if (this.H == null) {
                    this.K = 1.0f;
                }
                float f = this.K;
                Paint paint2 = this.y;
                if (f != 1.0f) {
                    paint2.setAlpha((int) (f * 255.0f));
                    canvas.drawCircle(measuredWidth2, measuredHeight, measuredWidth2, this.H);
                    canvas.drawCircle(measuredWidth2, measuredHeight, measuredWidth2, this.y);
                    float f2 = this.K + 0.10666667f;
                    this.K = f2;
                    if (f2 > 1.0f) {
                        this.K = 1.0f;
                        this.H = null;
                    }
                    invalidate();
                    this.y.setAlpha(v18.d4);
                } else {
                    canvas.drawCircle(measuredWidth2, measuredHeight, measuredWidth2, paint2);
                }
            }
        }
        float f3 = this.f;
        boolean z = f3 != 1.0f;
        if (z) {
            canvas.save();
            canvas.scale(f3, f3, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        }
        super.onDraw(canvas);
        if (z) {
            canvas.restore();
        }
        this.M = true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a != 0) {
            a();
            return;
        }
        this.x.rewind();
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.x;
        float width = rectF.width() / 2.0f;
        float centerY = rectF.centerY();
        float width2 = rectF.width() / 2.0f;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(width, centerY, width2, direction);
        rectF.set((getMeasuredWidth() / 2.0f) + cm.M(2.5f), cm.O(5.7f) + (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.O(0.2f), getMeasuredHeight());
        this.x.addRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), direction);
        this.x.close();
        vcb vcbVar = this.c;
        vcbVar.a.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        vcbVar.a.inset(cm.M(6.0f), cm.M(6.0f));
    }

    public void setAnimatedEmojiDrawable(rm rmVar) {
        this.J = rmVar;
        if (rmVar != null) {
            this.L = true;
            invalidate();
        }
    }

    public void setBlendWithColor(Integer num) {
        this.O = num;
    }

    public void setColor(int i) {
        this.h = true;
        Integer num = this.O;
        if (num != null) {
            i = j6c.s(i, num.intValue());
        }
        if (this.n != i) {
            this.n = i;
            byte b = this.a;
            if (b == 0 || b == 2) {
                Paint paint = this.y;
                if (paint != null) {
                    paint.setColor(i);
                }
            } else {
                a();
            }
            invalidate();
        }
    }

    public void setImageReceiver(ImageReceiver imageReceiver) {
        this.I = imageReceiver;
        if (imageReceiver != null) {
            this.L = true;
            invalidate();
        }
    }

    public void setLocked(boolean z) {
        if (this.a != 0) {
            setImageResource(z ? R.drawable.msg_mini_premiumlock : R.drawable.msg_mini_stickerstar);
        }
    }
}
