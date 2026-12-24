// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ke8 extends View implements h0c {
    public final k0c a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public je8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public cqc w;
    public je8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public ke8(int i, int i2, k0c k0cVar, Context context) {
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
        this.a = k0cVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            je8[] je8VarArr = this.f;
            if (i2 >= je8VarArr.length) {
                return;
            }
            je8 je8Var = je8VarArr[i2];
            boolean z2 = je8Var.o == i;
            je8Var.m = z2;
            if (!z) {
                je8Var.n.g(z2, true);
            }
            je8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                je8[] je8VarArr = this.f;
                if (i >= je8VarArr.length) {
                    break;
                }
                je8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = p0c.u0(p0c.X6, this.a);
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
        je8 je8Var;
        je8 je8Var2;
        cqc cqcVar;
        cqc cqcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                je8[] je8VarArr = this.f;
                if (i >= je8VarArr.length) {
                    break;
                }
                if (je8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    je8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = je8Var;
                if (je8Var != null) {
                    je8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                je8 je8Var3 = this.x;
                if (je8Var3 != je8Var) {
                    if (je8Var3 != null) {
                        je8Var3.l.c(false);
                    }
                    if (je8Var != null) {
                        je8Var.l.c(true);
                    }
                    if (this.x != null && je8Var != null && (cqcVar2 = this.w) != null) {
                        cqcVar2.a(Integer.valueOf(je8Var.o));
                    }
                    this.x = je8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (je8Var2 = this.x) != null && (cqcVar = this.w) != null) {
                    cqcVar.a(Integer.valueOf(je8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        je8[] je8VarArr2 = this.f;
                        if (i2 >= je8VarArr2.length) {
                            break;
                        }
                        je8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        je8Var = null;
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
        pk7 u1 = pk7.u1(this.d);
        byte b = this.c;
        gk7 gk7Var = b == 1 ? u1.H3 : u1.I3;
        int size2 = gk7Var == null ? 0 : gk7Var.c.size();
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
        je8[] je8VarArr = this.f;
        if (je8VarArr == null || je8VarArr.length != size2) {
            this.f = new je8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new je8(this);
                if (b == b2) {
                    je8 je8Var = this.f[i5];
                    int i6 = this.h[i5];
                    je8Var.o = i6;
                    je8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = p0c.W7;
                    } else {
                        int[] iArr = p0c.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = p0c.u0(i3, this.a);
                    je8Var.g = false;
                    je8Var.f = false;
                    je8Var.a.setColor(u0);
                } else if (gk7Var != null) {
                    ArrayList arrayList = gk7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((fk7) arrayList.get(i5)).c;
                        this.f[i5].b((fk7) arrayList.get(i5));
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
                je8 je8Var2 = this.f[i7];
                boolean z2 = je8Var2.o == this.s ? z : false;
                je8Var2.m = z2;
                boolean z3 = z;
                je8Var2.n.g(z2, z3);
                je8Var2.r.invalidate();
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

    public void setOnColorClick(cqc cqcVar) {
        this.w = cqcVar;
    }

    @Override // h0c
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        pk7 u1 = pk7.u1(this.d);
        byte b = this.c;
        gk7 gk7Var = b == 1 ? u1.H3 : u1.I3;
        int i2 = 0;
        while (true) {
            je8[] je8VarArr = this.f;
            if (i2 >= je8VarArr.length) {
                invalidate();
                return;
            }
            k0c k0cVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                je8 je8Var = je8VarArr[i2];
                int i3 = iArr[i2];
                je8Var.o = i3;
                je8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = p0c.W7;
                } else {
                    int[] iArr2 = p0c.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = p0c.u0(i, k0cVar);
                je8Var.g = false;
                je8Var.f = false;
                je8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                je8 je8Var2 = je8VarArr[i2];
                int i4 = iArr[i2];
                je8Var2.o = i4;
                int u02 = p0c.u0(p0c.l8[i4], k0cVar);
                je8Var2.g = false;
                je8Var2.f = false;
                je8Var2.a.setColor(u02);
            } else if (gk7Var != null) {
                ArrayList arrayList = gk7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((fk7) arrayList.get(i2)).c;
                    this.f[i2].b((fk7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
