// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tj8 extends View implements ypd {
    public final bqd a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public sj8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public ege w;
    public sj8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public tj8(int i, int i2, bqd bqdVar, Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.h = new int[]{5, 3, 1, 0, 2, 4, 6, -1};
        this.n = new Paint(1);
        this.r = true;
        this.s = 0;
        this.c = i;
        this.d = i2;
        this.a = bqdVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            sj8[] sj8VarArr = this.f;
            if (i2 >= sj8VarArr.length) {
                return;
            }
            sj8 sj8Var = sj8VarArr[i2];
            boolean z2 = sj8Var.o == i;
            sj8Var.m = z2;
            if (!z) {
                sj8Var.n.g(z2, true);
            }
            sj8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                sj8[] sj8VarArr = this.f;
                if (i >= sj8VarArr.length) {
                    break;
                }
                sj8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = fqd.u0(fqd.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(an.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - an.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sj8 sj8Var;
        sj8 sj8Var2;
        ege egeVar;
        ege egeVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                sj8[] sj8VarArr = this.f;
                if (i >= sj8VarArr.length) {
                    break;
                }
                if (sj8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    sj8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = sj8Var;
                if (sj8Var != null) {
                    sj8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                sj8 sj8Var3 = this.x;
                if (sj8Var3 != sj8Var) {
                    if (sj8Var3 != null) {
                        sj8Var3.l.c(false);
                    }
                    if (sj8Var != null) {
                        sj8Var.l.c(true);
                    }
                    if (this.x != null && sj8Var != null && (egeVar2 = this.w) != null) {
                        egeVar2.a(Integer.valueOf(sj8Var.o));
                    }
                    this.x = sj8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (sj8Var2 = this.x) != null && (egeVar = this.w) != null) {
                    egeVar.a(Integer.valueOf(sj8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        sj8[] sj8VarArr2 = this.f;
                        if (i2 >= sj8VarArr2.length) {
                            break;
                        }
                        sj8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        sj8Var = null;
        if (motionEvent.getAction() != 0) {
        }
        return true;
    }

    public int getColorId() {
        return this.s;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        wp7 w1 = wp7.w1(this.d);
        byte b = this.c;
        np7 np7Var = b == 1 ? w1.K3 : w1.L3;
        int size2 = np7Var == null ? 0 : np7Var.c.size();
        int i4 = 8;
        byte b2 = 2;
        if (b == 2) {
            size2 = 8;
        }
        if (b != 2 && b == 1) {
            i4 = 7;
        }
        float f = size;
        float f2 = i4;
        float f3 = i4 + 1;
        float min = Math.min(an.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, an.M(8.0f));
        float min3 = Math.min(0.31578946f * min, an.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        sj8[] sj8VarArr = this.f;
        if (sj8VarArr == null || sj8VarArr.length != size2) {
            this.f = new sj8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new sj8(this);
                if (b == b2) {
                    sj8 sj8Var = this.f[i5];
                    int i6 = this.h[i5];
                    sj8Var.o = i6;
                    sj8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = fqd.W7;
                    } else {
                        int[] iArr = fqd.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = fqd.u0(i3, this.a);
                    sj8Var.g = false;
                    sj8Var.f = false;
                    sj8Var.a.setColor(u0);
                } else if (np7Var != null) {
                    ArrayList arrayList = np7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((mp7) arrayList.get(i5)).c;
                        this.f[i5].b((mp7) arrayList.get(i5));
                    }
                }
                i5++;
                b2 = 2;
            }
        }
        float f4 = ((f - ((f3 * min2) + (f2 * min))) / 2.0f) + min2;
        if (this.f != null) {
            int i7 = 0;
            float f5 = f4;
            float f6 = min3;
            while (i7 < this.f.length) {
                RectF rectF = an.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                sj8 sj8Var2 = this.f[i7];
                boolean z2 = sj8Var2.o == this.s ? z : false;
                sj8Var2.m = z2;
                boolean z3 = z;
                sj8Var2.n.g(z2, z3);
                sj8Var2.r.invalidate();
                if (i7 % i4 == i4 - 1) {
                    f6 += min + min3;
                    f5 = f4;
                } else {
                    f5 = min + min2 + f5;
                }
                i7++;
                z = z3;
            }
        }
    }

    public void setCloseAsLock(boolean z) {
        this.e = z;
    }

    public void setDivider(boolean z) {
        this.r = z;
        invalidate();
    }

    public void setOnColorClick(ege egeVar) {
        this.w = egeVar;
    }

    @Override // ypd
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        wp7 w1 = wp7.w1(this.d);
        byte b = this.c;
        np7 np7Var = b == 1 ? w1.K3 : w1.L3;
        int i2 = 0;
        while (true) {
            sj8[] sj8VarArr = this.f;
            if (i2 >= sj8VarArr.length) {
                invalidate();
                return;
            }
            bqd bqdVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                sj8 sj8Var = sj8VarArr[i2];
                int i3 = iArr[i2];
                sj8Var.o = i3;
                sj8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = fqd.W7;
                } else {
                    int[] iArr2 = fqd.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = fqd.u0(i, bqdVar);
                sj8Var.g = false;
                sj8Var.f = false;
                sj8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                sj8 sj8Var2 = sj8VarArr[i2];
                int i4 = iArr[i2];
                sj8Var2.o = i4;
                int u02 = fqd.u0(fqd.l8[i4], bqdVar);
                sj8Var2.g = false;
                sj8Var2.f = false;
                sj8Var2.a.setColor(u02);
            } else if (np7Var != null) {
                ArrayList arrayList = np7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((mp7) arrayList.get(i2)).c;
                    this.f[i2].b((mp7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
