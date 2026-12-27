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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pg0 extends GradientDrawable {
    public final int[] a;
    public final pu b;
    public final pu c;
    public final pu d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public pg0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new pu(0);
        this.c = new pu(0);
        this.d = new pu(0);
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
        switch (ng0.a[orientation.ordinal()]) {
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
            iv3 iv3Var = Utilities.e;
            Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
            iv3Var.getClass();
            for (Runnable runnable : runnableArr) {
                iv3Var.a(runnable);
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

    public final og0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        pu puVar = this.b;
        int i = puVar.c;
        int i2 = 0;
        while (true) {
            pu puVar2 = this.d;
            if (i2 >= i) {
                og0 og0Var = (og0) puVar2.remove(viewGroup);
                if (og0Var != null) {
                    og0Var.dispose();
                }
                x36 x36Var = new x36(width, height);
                puVar.put(x36Var, null);
                this.c.put(x36Var, Boolean.TRUE);
                final lg0 g = g(new x36[]{x36Var}, new mg0(this, viewGroup), 0L);
                og0 og0Var2 = (og0) puVar2.put(viewGroup, new og0() { // from class: jg0
                    @Override // og0
                    public final void dispose() {
                        pg0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return og0Var2;
            }
            x36 x36Var2 = (x36) puVar.f(i2);
            if (x36Var2.a == width && x36Var2.b == height) {
                Bitmap bitmap = (Bitmap) puVar.i(i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                } else {
                    super.draw(canvas);
                }
                return (og0) puVar2.get(viewGroup);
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
        pu puVar = this.b;
        int i = puVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            x36 x36Var = (x36) puVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - x36Var.b, 2.0d) + Math.pow(width - x36Var.a, 2.0d));
            if (sqrt >= f2 || (bitmap = (Bitmap) puVar.i(i2)) == null || ((bool = (Boolean) this.c.get(x36Var)) != null && bool.booleanValue())) {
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

    public final /* synthetic */ void e(Runnable[] runnableArr, Bitmap bitmap, x36 x36Var, int i, zyf[] zyfVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        pu puVar = this.b;
        if (bitmap != null) {
            puVar.put(x36Var, bitmap);
        } else {
            puVar.remove(x36Var);
            this.c.remove(x36Var);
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
        zyf zyfVar = zyfVarArr[0];
        if (zyfVar != null) {
            zyfVar.b(x36Var.a, x36Var.b);
            if (z) {
                return;
            }
            zyfVarArr[0].a();
            zyfVarArr[0] = null;
        }
    }

    public final lg0 f(xef xefVar, zyf zyfVar, long j) {
        x36[] x36VarArr = (x36[]) xefVar.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(x36VarArr.length);
            for (x36 x36Var : x36VarArr) {
                pu puVar = this.b;
                if (!puVar.containsKey(x36Var)) {
                    puVar.put(x36Var, null);
                    arrayList.add(x36Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((x36[]) arrayList.toArray(new x36[0]), zyfVar, j);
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

    public final lg0 g(x36[] x36VarArr, zyf zyfVar, long j) {
        pg0 pg0Var;
        if (x36VarArr.length == 0) {
            return null;
        }
        zyf[] zyfVarArr = {zyfVar};
        Runnable[] runnableArr = new Runnable[x36VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < x36VarArr.length) {
            x36 x36Var = x36VarArr[i];
            if (x36Var.a == 0 || x36Var.b == 0) {
                pg0Var = this;
            } else {
                iv3 iv3Var = Utilities.e;
                pg0Var = this;
                kg0 kg0Var = new kg0(pg0Var, x36Var, runnableArr, i, zyfVarArr);
                runnableArr[i] = kg0Var;
                iv3Var.c(kg0Var, j);
            }
            i++;
            this = pg0Var;
        }
        return new lg0(this, zyfVarArr, runnableArr, x36VarArr);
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
