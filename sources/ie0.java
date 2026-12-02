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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ie0 extends GradientDrawable {
    public final int[] a;
    public final os b;
    public final os c;
    public final os d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public ie0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new os(0);
        this.c = new os(0);
        this.d = new os(0);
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
        switch (ge0.a[orientation.ordinal()]) {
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
            zp3 zp3Var = Utilities.e;
            Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
            zp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                zp3Var.a(runnable);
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

    public final he0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        os osVar = this.b;
        int i = osVar.c;
        int i2 = 0;
        while (true) {
            os osVar2 = this.d;
            if (i2 >= i) {
                he0 he0Var = (he0) osVar2.remove(viewGroup);
                if (he0Var != null) {
                    he0Var.dispose();
                }
                lu5 lu5Var = new lu5(width, height);
                osVar.put(lu5Var, null);
                this.c.put(lu5Var, Boolean.TRUE);
                final ee0 g = g(new lu5[]{lu5Var}, new fe0(this, viewGroup), 0L);
                he0 he0Var2 = (he0) osVar2.put(viewGroup, new he0() { // from class: ce0
                    @Override // he0
                    public final void dispose() {
                        ie0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return he0Var2;
            }
            lu5 lu5Var2 = (lu5) osVar.f(i2);
            if (lu5Var2.a == width && lu5Var2.b == height) {
                Bitmap bitmap = (Bitmap) osVar.i(i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                } else {
                    super.draw(canvas);
                }
                return (he0) osVar2.get(viewGroup);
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
        os osVar = this.b;
        int i = osVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            lu5 lu5Var = (lu5) osVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - lu5Var.b, 2.0d) + Math.pow(width - lu5Var.a, 2.0d));
            if (sqrt >= f2 || (bitmap = (Bitmap) osVar.i(i2)) == null || ((bool = (Boolean) this.c.get(lu5Var)) != null && bool.booleanValue())) {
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

    public final /* synthetic */ void e(Runnable[] runnableArr, Bitmap bitmap, lu5 lu5Var, int i, kyd[] kydVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        os osVar = this.b;
        if (bitmap != null) {
            osVar.put(lu5Var, bitmap);
        } else {
            osVar.remove(lu5Var);
            this.c.remove(lu5Var);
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
        kyd kydVar = kydVarArr[0];
        if (kydVar != null) {
            kydVar.b(lu5Var.a, lu5Var.b);
            if (z) {
                return;
            }
            kydVarArr[0].a();
            kydVarArr[0] = null;
        }
    }

    public final ee0 f(xl6 xl6Var, kyd kydVar, long j) {
        lu5[] lu5VarArr = (lu5[]) xl6Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(lu5VarArr.length);
            for (lu5 lu5Var : lu5VarArr) {
                os osVar = this.b;
                if (!osVar.containsKey(lu5Var)) {
                    osVar.put(lu5Var, null);
                    arrayList.add(lu5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((lu5[]) arrayList.toArray(new lu5[0]), kydVar, j);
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

    public final ee0 g(lu5[] lu5VarArr, kyd kydVar, long j) {
        ie0 ie0Var;
        if (lu5VarArr.length == 0) {
            return null;
        }
        kyd[] kydVarArr = {kydVar};
        Runnable[] runnableArr = new Runnable[lu5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < lu5VarArr.length) {
            lu5 lu5Var = lu5VarArr[i];
            if (lu5Var.a == 0 || lu5Var.b == 0) {
                ie0Var = this;
            } else {
                zp3 zp3Var = Utilities.e;
                ie0Var = this;
                de0 de0Var = new de0(ie0Var, lu5Var, runnableArr, i, kydVarArr);
                runnableArr[i] = de0Var;
                zp3Var.d(de0Var, j);
            }
            i++;
            this = ie0Var;
        }
        return new ee0(this, kydVarArr, runnableArr, lu5VarArr);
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
