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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hf0 extends GradientDrawable {
    public final int[] a;
    public final pt b;
    public final pt c;
    public final pt d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public hf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new pt(0);
        this.c = new pt(0);
        this.d = new pt(0);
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
        switch (ff0.a[orientation.ordinal()]) {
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
            qr3 qr3Var = Utilities.e;
            Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
            qr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                qr3Var.a(runnable);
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

    public final gf0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        pt ptVar = this.b;
        int i = ptVar.c;
        int i2 = 0;
        while (true) {
            pt ptVar2 = this.d;
            if (i2 >= i) {
                gf0 gf0Var = (gf0) ptVar2.remove(viewGroup);
                if (gf0Var != null) {
                    gf0Var.dispose();
                }
                sx5 sx5Var = new sx5(width, height);
                ptVar.put(sx5Var, null);
                this.c.put(sx5Var, Boolean.TRUE);
                final df0 g = g(new sx5[]{sx5Var}, new ef0(this, viewGroup), 0L);
                gf0 gf0Var2 = (gf0) ptVar2.put(viewGroup, new gf0() { // from class: bf0
                    @Override // gf0
                    public final void dispose() {
                        hf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return gf0Var2;
            }
            sx5 sx5Var2 = (sx5) ptVar.f(i2);
            if (sx5Var2.a == width && sx5Var2.b == height) {
                Bitmap bitmap = (Bitmap) ptVar.i(i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                } else {
                    super.draw(canvas);
                }
                return (gf0) ptVar2.get(viewGroup);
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
        pt ptVar = this.b;
        int i = ptVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            sx5 sx5Var = (sx5) ptVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - sx5Var.b, 2.0d) + Math.pow(width - sx5Var.a, 2.0d));
            if (sqrt >= f2 || (bitmap = (Bitmap) ptVar.i(i2)) == null || ((bool = (Boolean) this.c.get(sx5Var)) != null && bool.booleanValue())) {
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

    public final /* synthetic */ void e(Runnable[] runnableArr, Bitmap bitmap, sx5 sx5Var, int i, h3e[] h3eVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        pt ptVar = this.b;
        if (bitmap != null) {
            ptVar.put(sx5Var, bitmap);
        } else {
            ptVar.remove(sx5Var);
            this.c.remove(sx5Var);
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
        h3e h3eVar = h3eVarArr[0];
        if (h3eVar != null) {
            h3eVar.b(sx5Var.a, sx5Var.b);
            if (z) {
                return;
            }
            h3eVarArr[0].a();
            h3eVarArr[0] = null;
        }
    }

    public final df0 f(rjd rjdVar, h3e h3eVar, long j) {
        sx5[] sx5VarArr = (sx5[]) rjdVar.a;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(sx5VarArr.length);
            for (sx5 sx5Var : sx5VarArr) {
                pt ptVar = this.b;
                if (!ptVar.containsKey(sx5Var)) {
                    ptVar.put(sx5Var, null);
                    arrayList.add(sx5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((sx5[]) arrayList.toArray(new sx5[0]), h3eVar, j);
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

    public final df0 g(sx5[] sx5VarArr, h3e h3eVar, long j) {
        hf0 hf0Var;
        if (sx5VarArr.length == 0) {
            return null;
        }
        h3e[] h3eVarArr = {h3eVar};
        Runnable[] runnableArr = new Runnable[sx5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < sx5VarArr.length) {
            sx5 sx5Var = sx5VarArr[i];
            if (sx5Var.a == 0 || sx5Var.b == 0) {
                hf0Var = this;
            } else {
                qr3 qr3Var = Utilities.e;
                hf0Var = this;
                cf0 cf0Var = new cf0(hf0Var, sx5Var, runnableArr, i, h3eVarArr);
                runnableArr[i] = cf0Var;
                qr3Var.c(cf0Var, j);
            }
            i++;
            this = hf0Var;
        }
        return new df0(this, h3eVarArr, runnableArr, sx5VarArr);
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
