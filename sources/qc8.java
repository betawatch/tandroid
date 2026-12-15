// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qc8 extends View implements oxb {
    public final rxb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public pc8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public qmc w;
    public pc8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public qc8(int i, int i2, rxb rxbVar, Context context) {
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
        this.a = rxbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            pc8[] pc8VarArr = this.f;
            if (i2 >= pc8VarArr.length) {
                return;
            }
            pc8 pc8Var = pc8VarArr[i2];
            boolean z2 = pc8Var.o == i;
            pc8Var.m = z2;
            if (!z) {
                pc8Var.n.f(z2, true);
            }
            pc8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                pc8[] pc8VarArr = this.f;
                if (i >= pc8VarArr.length) {
                    break;
                }
                pc8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = vxb.u0(vxb.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(bm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pc8 pc8Var;
        pc8 pc8Var2;
        qmc qmcVar;
        qmc qmcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                pc8[] pc8VarArr = this.f;
                if (i >= pc8VarArr.length) {
                    break;
                }
                if (pc8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    pc8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = pc8Var;
                if (pc8Var != null) {
                    pc8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                pc8 pc8Var3 = this.x;
                if (pc8Var3 != pc8Var) {
                    if (pc8Var3 != null) {
                        pc8Var3.l.c(false);
                    }
                    if (pc8Var != null) {
                        pc8Var.l.c(true);
                    }
                    if (this.x != null && pc8Var != null && (qmcVar2 = this.w) != null) {
                        qmcVar2.a(Integer.valueOf(pc8Var.o));
                    }
                    this.x = pc8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (pc8Var2 = this.x) != null && (qmcVar = this.w) != null) {
                    qmcVar.a(Integer.valueOf(pc8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        pc8[] pc8VarArr2 = this.f;
                        if (i2 >= pc8VarArr2.length) {
                            break;
                        }
                        pc8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        pc8Var = null;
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
        ij7 s1 = ij7.s1(this.d);
        byte b = this.c;
        yi7 yi7Var = b == 1 ? s1.H3 : s1.I3;
        int size2 = yi7Var == null ? 0 : yi7Var.c.size();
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
        float min = Math.min(bm.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, bm.M(8.0f));
        float min3 = Math.min(0.31578946f * min, bm.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        pc8[] pc8VarArr = this.f;
        if (pc8VarArr == null || pc8VarArr.length != size2) {
            this.f = new pc8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new pc8(this);
                if (b == b2) {
                    pc8 pc8Var = this.f[i5];
                    int i6 = this.h[i5];
                    pc8Var.o = i6;
                    pc8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = vxb.W7;
                    } else {
                        int[] iArr = vxb.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = vxb.u0(i3, this.a);
                    pc8Var.g = false;
                    pc8Var.f = false;
                    pc8Var.a.setColor(u0);
                } else if (yi7Var != null) {
                    ArrayList arrayList = yi7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((xi7) arrayList.get(i5)).c;
                        this.f[i5].b((xi7) arrayList.get(i5));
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
                RectF rectF = bm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                pc8 pc8Var2 = this.f[i7];
                boolean z2 = pc8Var2.o == this.s ? z : false;
                pc8Var2.m = z2;
                boolean z3 = z;
                pc8Var2.n.f(z2, z3);
                pc8Var2.r.invalidate();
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

    public void setOnColorClick(qmc qmcVar) {
        this.w = qmcVar;
    }

    @Override // oxb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        ij7 s1 = ij7.s1(this.d);
        byte b = this.c;
        yi7 yi7Var = b == 1 ? s1.H3 : s1.I3;
        int i2 = 0;
        while (true) {
            pc8[] pc8VarArr = this.f;
            if (i2 >= pc8VarArr.length) {
                invalidate();
                return;
            }
            rxb rxbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                pc8 pc8Var = pc8VarArr[i2];
                int i3 = iArr[i2];
                pc8Var.o = i3;
                pc8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = vxb.W7;
                } else {
                    int[] iArr2 = vxb.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = vxb.u0(i, rxbVar);
                pc8Var.g = false;
                pc8Var.f = false;
                pc8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                pc8 pc8Var2 = pc8VarArr[i2];
                int i4 = iArr[i2];
                pc8Var2.o = i4;
                int u02 = vxb.u0(vxb.l8[i4], rxbVar);
                pc8Var2.g = false;
                pc8Var2.f = false;
                pc8Var2.a.setColor(u02);
            } else if (yi7Var != null) {
                ArrayList arrayList = yi7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((xi7) arrayList.get(i2)).c;
                    this.f[i2].b((xi7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
