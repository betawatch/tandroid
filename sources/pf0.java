// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pf0 extends GradientDrawable {
    public final int[] a;
    public final cu b;
    public final cu c;
    public final cu d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public pf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new cu(0);
        this.c = new cu(0);
        this.d = new cu(0);
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.g = false;
        setDither(true);
        this.a = iArr;
        paint.setDither(true);
    }

    public static GradientDrawable.Orientation c(int i) {
        return i != 0 ? i != 90 ? i != 135 ? i != 180 ? i != 225 ? i != 270 ? i != 315 ? GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.RIGHT_LEFT : GradientDrawable.Orientation.TR_BL : GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.TL_BR : GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public static Rect d(GradientDrawable.Orientation orientation, int i, int i2) {
        Rect rect = new Rect();
        switch (nf0.a[orientation.ordinal()]) {
            case 1:
                int i3 = i / 2;
                rect.left = i3;
                rect.top = 0;
                rect.right = i3;
                rect.bottom = i2;
                break;
            case 2:
                rect.left = i;
                rect.top = 0;
                rect.right = 0;
                rect.bottom = i2;
                break;
            case 3:
                rect.left = i;
                int i4 = i2 / 2;
                rect.top = i4;
                rect.right = 0;
                rect.bottom = i4;
                break;
            case 4:
                rect.left = i;
                rect.top = i2;
                rect.right = 0;
                rect.bottom = 0;
                break;
            case 5:
                int i5 = i / 2;
                rect.left = i5;
                rect.top = i2;
                rect.right = i5;
                rect.bottom = 0;
                break;
            case 6:
                rect.left = 0;
                rect.top = i2;
                rect.right = i;
                rect.bottom = 0;
                break;
            case 7:
                rect.left = 0;
                int i6 = i2 / 2;
                rect.top = i6;
                rect.right = i;
                rect.bottom = i6;
                break;
            default:
                rect.left = 0;
                rect.top = 0;
                rect.right = i;
                rect.bottom = i2;
                break;
        }
        return rect;
    }

    public final void a() {
        if (this.g) {
            return;
        }
        for (int size = this.e.size() - 1; size >= 0; size--) {
            kp3 kp3Var = Utilities.e;
            Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
            kp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                kp3Var.a(runnable);
            }
        }
        for (int i = this.b.c - 1; i >= 0; i--) {
            Bitmap bitmap = (Bitmap) this.b.g(i);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.c.clear();
        this.d.clear();
        this.g = true;
    }

    public final of0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        cu cuVar = this.b;
        int i = cuVar.c;
        int i2 = 0;
        while (true) {
            cu cuVar2 = this.d;
            if (i2 >= i) {
                of0 of0Var = (of0) cuVar2.remove(viewGroup);
                if (of0Var != null) {
                    of0Var.dispose();
                }
                dt5 dt5Var = new dt5(width, height);
                cuVar.put(dt5Var, null);
                this.c.put(dt5Var, Boolean.TRUE);
                final lf0 g = g(new dt5[]{dt5Var}, new mf0(this, viewGroup), 0L);
                of0 of0Var2 = (of0) cuVar2.put(viewGroup, new of0() { // from class: jf0
                    @Override // of0
                    public final void dispose() {
                        pf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return of0Var2;
            }
            dt5 dt5Var2 = (dt5) cuVar.f(i2);
            if (dt5Var2.a == width && dt5Var2.b == height) {
                Bitmap bitmap = (Bitmap) cuVar.i(i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                } else {
                    super.draw(canvas);
                }
                return (of0) cuVar2.get(viewGroup);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        Boolean bool;
        if (this.g) {
            super.draw(canvas);
            return;
        }
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        cu cuVar = this.b;
        int i = cuVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            dt5 dt5Var = (dt5) cuVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - dt5Var.b, 2.0d) + Math.pow(width - dt5Var.a, 2.0d));
            if (sqrt >= f2 || (bitmap = (Bitmap) cuVar.i(i2)) == null || ((bool = (Boolean) this.c.get(dt5Var)) != null && bool.booleanValue())) {
                f = f2;
            } else {
                bitmap2 = bitmap;
                f = sqrt;
            }
        }
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, bounds, this.f);
        } else {
            super.draw(canvas);
        }
    }

    public final /* synthetic */ void e(Runnable[] runnableArr, Bitmap bitmap, dt5 dt5Var, int i, i2h[] i2hVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        cu cuVar = this.b;
        if (bitmap != null) {
            cuVar.put(dt5Var, bitmap);
        } else {
            cuVar.remove(dt5Var);
            this.c.remove(dt5Var);
        }
        runnableArr[i] = null;
        boolean z = true;
        if (runnableArr.length > 1) {
            for (Runnable runnable : runnableArr) {
                if (runnable != null) {
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            arrayList.remove(runnableArr);
        }
        i2h i2hVar = i2hVarArr[0];
        if (i2hVar != null) {
            i2hVar.b(dt5Var.a, dt5Var.b);
            if (z) {
                return;
            }
            i2hVarArr[0].a();
            i2hVarArr[0] = null;
        }
    }

    public final lf0 f(mm9 mm9Var, i2h i2hVar, long j) {
        dt5[] dt5VarArr = (dt5[]) mm9Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(dt5VarArr.length);
            for (dt5 dt5Var : dt5VarArr) {
                cu cuVar = this.b;
                if (!cuVar.containsKey(dt5Var)) {
                    cuVar.put(dt5Var, null);
                    arrayList.add(dt5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((dt5[]) arrayList.toArray(new dt5[0]), i2hVar, j);
            }
        }
        return null;
    }

    public final void finalize() {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    public final lf0 g(dt5[] dt5VarArr, i2h i2hVar, long j) {
        pf0 pf0Var;
        if (dt5VarArr.length == 0) {
            return null;
        }
        i2h[] i2hVarArr = {i2hVar};
        Runnable[] runnableArr = new Runnable[dt5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < dt5VarArr.length) {
            dt5 dt5Var = dt5VarArr[i];
            if (dt5Var.a == 0 || dt5Var.b == 0) {
                pf0Var = this;
            } else {
                kp3 kp3Var = Utilities.e;
                pf0Var = this;
                kf0 kf0Var = new kf0(pf0Var, dt5Var, runnableArr, i, i2hVarArr);
                runnableArr[i] = kf0Var;
                kp3Var.c(kf0Var, j);
            }
            i++;
            this = pf0Var;
        }
        return new lf0(this, i2hVarArr, runnableArr, dt5VarArr);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        super.setAlpha(i);
        this.f.setAlpha(i);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f.setColorFilter(colorFilter);
    }
}
