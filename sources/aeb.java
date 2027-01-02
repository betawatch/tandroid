// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aeb extends Drawable {
    public static float u;
    public static float v;
    public static long w;
    public static hja x;
    public static WeakReference y;
    public Paint c;
    public int d;
    public int e;
    public Bitmap f;
    public Canvas g;
    public LinearGradient h;
    public Matrix i;
    public ImageReceiver j;
    public int k;
    public int l;
    public Integer m;
    public ave n;
    public float o;
    public static final int[] t = new int[2];
    public static boolean z = a3i.e(32);
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public float p = 1.0f;
    public final SparseArray q = new SparseArray();
    public boolean r = true;
    public boolean s = false;

    public final void a(Object obj, Paint paint) {
        this.a.add(obj);
        this.b.put(obj, new Paint(paint));
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final aeb clone() {
        aeb aebVar = new aeb();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                aebVar.d = this.d;
                aebVar.e = this.e;
                return aebVar;
            }
            aebVar.a.add(arrayList.get(i));
            Paint paint = (Paint) this.b.get(arrayList.get(i));
            if (paint != null) {
                Paint paint2 = new Paint();
                paint2.setColor(paint.getColor());
                paint2.setStrokeCap(paint.getStrokeCap());
                paint2.setStrokeJoin(paint.getStrokeJoin());
                paint2.setStrokeWidth(paint.getStrokeWidth());
                paint2.setStyle(paint.getStyle());
                aebVar.b.put(arrayList.get(i), paint2);
            }
            i++;
        }
    }

    public final void c(int i, ave aveVar) {
        this.l = i;
        this.n = aveVar;
    }

    public final void d(float f, int i, ave aveVar) {
        Shader bitmapShader;
        Integer num = this.m;
        int u0 = num == null ? eve.u0(i, aveVar) : num.intValue();
        this.n = aveVar;
        if (this.k != u0) {
            this.o = f;
            this.l = i;
            this.k = u0;
            v = pm.q.x << 1;
            boolean z2 = z;
            HashMap hashMap = this.b;
            if (!z2) {
                int p = im2.p(u0, 70);
                for (Paint paint : hashMap.values()) {
                    paint.setShader(null);
                    paint.setColor(p);
                }
                return;
            }
            float M = pm.M(180.0f) / v;
            int argb = Color.argb((int) ((Color.alpha(u0) / 2) * this.o), Color.red(u0), Color.green(u0), Color.blue(u0));
            float f2 = (1.0f - M) / 2.0f;
            float f3 = M / 2.0f;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.h = new LinearGradient(0.0f, 0.0f, v, 0.0f, new int[]{0, 0, argb, 0, 0}, new float[]{0.0f, f2 - f3, f2, f3 + f2, 1.0f}, tileMode);
            if (Build.VERSION.SDK_INT >= 28) {
                bitmapShader = new LinearGradient(0.0f, 0.0f, v, 0.0f, new int[]{argb, argb}, (float[]) null, tileMode);
            } else {
                if (this.f == null) {
                    this.f = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                    this.g = new Canvas(this.f);
                }
                this.g.drawColor(argb);
                bitmapShader = new BitmapShader(this.f, tileMode, tileMode);
            }
            Matrix matrix = new Matrix();
            this.i = matrix;
            this.h.setLocalMatrix(matrix);
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Paint) it.next()).setShader(new ComposeShader(this.h, bitmapShader, PorterDuff.Mode.ADD));
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        long currentTimeMillis = System.currentTimeMillis();
        float f = getBounds().left;
        float f2 = getBounds().top;
        float width = getBounds().width();
        float height = getBounds().height();
        int i2 = this.l;
        if (i2 >= 0) {
            d(this.o, i2, this.n);
        }
        float f3 = ((int) width) / this.d;
        float f4 = ((int) height) / this.e;
        float max = this.r ? Math.max(f3, f4) : Math.min(f3, f4);
        if (this.h != null && v > 0.0f && z) {
            if (x == null || y.get() == this) {
                long j = currentTimeMillis - w;
                if (j > 64) {
                    j = 64;
                }
                if (j < 0) {
                    j = 0;
                }
                w = currentTimeMillis;
                u = tm6.f(j, v, 1800.0f, u);
                while (true) {
                    float f5 = u;
                    float f6 = v;
                    if (f5 < f6 / 2.0f) {
                        break;
                    } else {
                        u = f5 - f6;
                    }
                }
                y = new WeakReference(this);
                hja hjaVar = x;
                if (hjaVar != null) {
                    pm.r(hjaVar);
                }
                hja hjaVar2 = new hja((byte) 9);
                x = hjaVar2;
                pm.i3(hjaVar2, ((int) (1000.0f / pm.r)) - 1);
            }
            ImageReceiver imageReceiver = this.j;
            if (imageReceiver != null) {
                View view = imageReceiver.e;
                int[] iArr = t;
                if (view != null) {
                    view.getLocationInWindow(iArr);
                }
                i = iArr[0];
            } else {
                i = 0;
            }
            Matrix matrix = this.i;
            if (matrix != null) {
                matrix.reset();
                this.i.postTranslate(((-i) + u) - f, 0.0f);
                float f7 = 1.0f / max;
                this.i.postScale(f7, f7);
                this.h.setLocalMatrix(this.i);
                ImageReceiver imageReceiver2 = this.j;
                if (imageReceiver2 != null) {
                    imageReceiver2.invalidate();
                }
            }
        }
        canvas.save();
        canvas.translate(f, f2);
        if (!this.r || this.s) {
            canvas.translate(b50.c(this.d, max, width, 2.0f), b50.c(this.e, max, height, 2.0f));
        }
        canvas.scale(max, max);
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            if (obj instanceof Matrix) {
                canvas.save();
                canvas.concat((Matrix) obj);
            } else if (obj == null) {
                canvas.restore();
            } else {
                Paint paint = (Paint) this.q.get(i3);
                if (paint == null) {
                    paint = this.c;
                }
                if (paint == null) {
                    paint = (Paint) this.b.get(obj);
                }
                Paint paint2 = paint;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (this.p * alpha));
                if (obj instanceof Path) {
                    canvas.drawPath((Path) obj, paint2);
                } else if (obj instanceof Rect) {
                    canvas.drawRect((Rect) obj, paint2);
                } else if (obj instanceof RectF) {
                    canvas.drawRect((RectF) obj, paint2);
                } else if (obj instanceof udb) {
                    udb udbVar = (udb) obj;
                    canvas.drawLine(udbVar.a, udbVar.b, udbVar.c, udbVar.d, paint2);
                } else if (obj instanceof tdb) {
                    tdb tdbVar = (tdb) obj;
                    canvas.drawCircle(tdbVar.a, tdbVar.b, tdbVar.c, paint2);
                } else if (obj instanceof vdb) {
                    canvas.drawOval(((vdb) obj).a, paint2);
                } else if (obj instanceof xdb) {
                    xdb xdbVar = (xdb) obj;
                    RectF rectF = xdbVar.a;
                    float f8 = xdbVar.b;
                    canvas.drawRoundRect(rectF, f8, f8, paint2);
                }
                paint2.setAlpha(alpha);
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.p = i / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
