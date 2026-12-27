// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uk8 extends View implements hrd {
    public final krd a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public tk8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public qhe w;
    public tk8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public uk8(int i, int i2, krd krdVar, Context context) {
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
        this.a = krdVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            tk8[] tk8VarArr = this.f;
            if (i2 >= tk8VarArr.length) {
                return;
            }
            tk8 tk8Var = tk8VarArr[i2];
            boolean z2 = tk8Var.o == i;
            tk8Var.m = z2;
            if (!z) {
                tk8Var.n.g(z2, true);
            }
            tk8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                tk8[] tk8VarArr = this.f;
                if (i >= tk8VarArr.length) {
                    break;
                }
                tk8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = ord.u0(ord.X6, this.a);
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
        tk8 tk8Var;
        tk8 tk8Var2;
        qhe qheVar;
        qhe qheVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                tk8[] tk8VarArr = this.f;
                if (i >= tk8VarArr.length) {
                    break;
                }
                if (tk8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    tk8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = tk8Var;
                if (tk8Var != null) {
                    tk8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                tk8 tk8Var3 = this.x;
                if (tk8Var3 != tk8Var) {
                    if (tk8Var3 != null) {
                        tk8Var3.l.c(false);
                    }
                    if (tk8Var != null) {
                        tk8Var.l.c(true);
                    }
                    if (this.x != null && tk8Var != null && (qheVar2 = this.w) != null) {
                        qheVar2.a(Integer.valueOf(tk8Var.o));
                    }
                    this.x = tk8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (tk8Var2 = this.x) != null && (qheVar = this.w) != null) {
                    qheVar.a(Integer.valueOf(tk8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        tk8[] tk8VarArr2 = this.f;
                        if (i2 >= tk8VarArr2.length) {
                            break;
                        }
                        tk8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        tk8Var = null;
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
        kq7 w1 = kq7.w1(this.d);
        byte b = this.c;
        bq7 bq7Var = b == 1 ? w1.K3 : w1.L3;
        int size2 = bq7Var == null ? 0 : bq7Var.c.size();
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
        tk8[] tk8VarArr = this.f;
        if (tk8VarArr == null || tk8VarArr.length != size2) {
            this.f = new tk8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new tk8(this);
                if (b == b2) {
                    tk8 tk8Var = this.f[i5];
                    int i6 = this.h[i5];
                    tk8Var.o = i6;
                    tk8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = ord.W7;
                    } else {
                        int[] iArr = ord.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = ord.u0(i3, this.a);
                    tk8Var.g = false;
                    tk8Var.f = false;
                    tk8Var.a.setColor(u0);
                } else if (bq7Var != null) {
                    ArrayList arrayList = bq7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((aq7) arrayList.get(i5)).c;
                        this.f[i5].b((aq7) arrayList.get(i5));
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
                tk8 tk8Var2 = this.f[i7];
                boolean z2 = tk8Var2.o == this.s ? z : false;
                tk8Var2.m = z2;
                boolean z3 = z;
                tk8Var2.n.g(z2, z3);
                tk8Var2.r.invalidate();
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

    public void setOnColorClick(qhe qheVar) {
        this.w = qheVar;
    }

    @Override // hrd
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        kq7 w1 = kq7.w1(this.d);
        byte b = this.c;
        bq7 bq7Var = b == 1 ? w1.K3 : w1.L3;
        int i2 = 0;
        while (true) {
            tk8[] tk8VarArr = this.f;
            if (i2 >= tk8VarArr.length) {
                invalidate();
                return;
            }
            krd krdVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                tk8 tk8Var = tk8VarArr[i2];
                int i3 = iArr[i2];
                tk8Var.o = i3;
                tk8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = ord.W7;
                } else {
                    int[] iArr2 = ord.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = ord.u0(i, krdVar);
                tk8Var.g = false;
                tk8Var.f = false;
                tk8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                tk8 tk8Var2 = tk8VarArr[i2];
                int i4 = iArr[i2];
                tk8Var2.o = i4;
                int u02 = ord.u0(ord.l8[i4], krdVar);
                tk8Var2.g = false;
                tk8Var2.f = false;
                tk8Var2.a.setColor(u02);
            } else if (bq7Var != null) {
                ArrayList arrayList = bq7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((aq7) arrayList.get(i2)).c;
                    this.f[i2].b((aq7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
