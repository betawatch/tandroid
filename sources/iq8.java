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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class iq8 extends ImageView {
    public static final /* synthetic */ int M = 0;
    public Paint E;
    public ImageReceiver F;
    public em G;
    public float H;
    public boolean I;
    public boolean J;
    public hf1 K;
    public Integer L;
    public final byte a;
    public final float[] b;
    public final w0b c;
    public final stb d;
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
    public iq8(int i, stb stbVar, Context context) {
        super(context);
        this.b = new float[3];
        this.f = 1.0f;
        this.h = false;
        this.n = -1;
        this.w = null;
        this.x = new Path();
        this.y = new Paint(1);
        this.H = 1.0f;
        this.a = i;
        this.d = stbVar;
        setImageResource(i == 0 ? R.drawable.msg_premium_lock2 : R.drawable.msg_mini_premiumlock);
        if (i == 0) {
            w0b w0bVar = new w0b(5);
            this.c = w0bVar;
            w0bVar.g();
            w0bVar.L = false;
            w0bVar.s = (byte) 4;
            w0bVar.t = (byte) 4;
            w0bVar.r = (byte) 2;
            w0bVar.o = 0.1f;
            w0bVar.c();
            return;
        }
        if (i == 2) {
            this.f = 0.8f;
            this.y.setColor(wtb.w0(null, wtb.a7, false));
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
        int i2 = wtb.d6;
        stb stbVar = this.d;
        int f = mo2.f(0.5f, HSVToColor, wtb.v0(i2, stbVar));
        int f2 = mo2.f(0.4f, HSVToColor, wtb.v0(i2, stbVar));
        if (this.w != null && this.r == f2 && this.s == f) {
            return;
        }
        if (this.J) {
            Paint paint = this.y;
            this.E = paint;
            paint.setAlpha(es7.d4);
            this.H = 0.0f;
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
        return this.F;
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
        this.J = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        vl vlVar;
        if (this.I) {
            ImageReceiver imageReceiver = this.F;
            if (imageReceiver == null || imageReceiver.n() == null) {
                em emVar = this.G;
                if (emVar != null) {
                    SparseArray sparseArray = em.r;
                    long h = emVar.h();
                    if (h != 0) {
                        HashMap hashMap = em.x;
                        if (hashMap == null) {
                            hashMap = new HashMap();
                            em.x = hashMap;
                        }
                        Integer num = (Integer) hashMap.get(Long.valueOf(h));
                        if (num == null && (vlVar = emVar.k) != null && vlVar.n() != null) {
                            HashMap hashMap2 = em.x;
                            Long valueOf = Long.valueOf(h);
                            Integer valueOf2 = Integer.valueOf(pl.J0(emVar.k.n()));
                            hashMap2.put(valueOf, valueOf2);
                            num = valueOf2;
                        }
                        if (num != null) {
                            i = num.intValue();
                            if (i == 0) {
                                this.I = false;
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
                this.I = false;
                setColor(pl.J0(this.F.n()));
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
                    hq8.d().f(-pl.M(24.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas.drawPath(this.x, hq8.d().e());
                }
                hf1 hf1Var = this.K;
                if (hf1Var == null) {
                    hf1Var = new hf1();
                    this.K = hf1Var;
                }
                hf1Var.f = getMeasuredWidth() / 2;
                hf1 hf1Var2 = this.K;
                hf1Var2.k = false;
                Path path = this.x;
                hf1Var2.c(this);
                canvas.drawPath(path, hf1Var2.a);
                if (hf1Var2.k) {
                    canvas.drawPath(path, hf1Var2.c);
                }
                canvas.save();
                canvas.clipPath(this.x);
                this.c.d(canvas);
                canvas.restore();
                invalidate();
            } else {
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                if (this.E == null) {
                    this.H = 1.0f;
                }
                float f = this.H;
                Paint paint2 = this.y;
                if (f != 1.0f) {
                    paint2.setAlpha((int) (f * 255.0f));
                    canvas.drawCircle(measuredWidth2, measuredHeight, measuredWidth2, this.E);
                    canvas.drawCircle(measuredWidth2, measuredHeight, measuredWidth2, this.y);
                    float f2 = this.H + 0.10666667f;
                    this.H = f2;
                    if (f2 > 1.0f) {
                        this.H = 1.0f;
                        this.E = null;
                    }
                    invalidate();
                    this.y.setAlpha(es7.d4);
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
        this.J = true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a != 0) {
            a();
            return;
        }
        this.x.rewind();
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.x;
        float width = rectF.width() / 2.0f;
        float centerY = rectF.centerY();
        float width2 = rectF.width() / 2.0f;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(width, centerY, width2, direction);
        rectF.set((getMeasuredWidth() / 2.0f) + pl.M(2.5f), pl.O(5.7f) + (getMeasuredHeight() / 2.0f), getMeasuredWidth() - pl.O(0.2f), getMeasuredHeight());
        this.x.addRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), direction);
        this.x.close();
        w0b w0bVar = this.c;
        w0bVar.a.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        w0bVar.a.inset(pl.M(6.0f), pl.M(6.0f));
    }

    public void setAnimatedEmojiDrawable(em emVar) {
        this.G = emVar;
        if (emVar != null) {
            this.I = true;
            invalidate();
        }
    }

    public void setBlendWithColor(Integer num) {
        this.L = num;
    }

    public void setColor(int i) {
        this.h = true;
        Integer num = this.L;
        if (num != null) {
            i = wtb.v(i, num.intValue());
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
        this.F = imageReceiver;
        if (imageReceiver != null) {
            this.I = true;
            invalidate();
        }
    }

    public void setLocked(boolean z) {
        if (this.a != 0) {
            setImageResource(z ? R.drawable.msg_mini_premiumlock : R.drawable.msg_mini_stickerstar);
        }
    }
}
