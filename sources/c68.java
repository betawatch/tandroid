// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c68 extends View implements hqb {
    public final kqb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public b68[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public gfc w;
    public b68 x;

    /* JADX WARN: Multi-variable type inference failed */
    public c68(int i, int i2, kqb kqbVar, Context context) {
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
        this.a = kqbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            b68[] b68VarArr = this.f;
            if (i2 >= b68VarArr.length) {
                return;
            }
            b68 b68Var = b68VarArr[i2];
            boolean z2 = b68Var.o == i;
            b68Var.m = z2;
            if (!z) {
                b68Var.n.f(z2, true);
            }
            b68Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                b68[] b68VarArr = this.f;
                if (i >= b68VarArr.length) {
                    break;
                }
                b68VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = pqb.v0(pqb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(gl.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b68 b68Var;
        b68 b68Var2;
        gfc gfcVar;
        gfc gfcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                b68[] b68VarArr = this.f;
                if (i >= b68VarArr.length) {
                    break;
                }
                if (b68VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    b68Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = b68Var;
                if (b68Var != null) {
                    b68Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                b68 b68Var3 = this.x;
                if (b68Var3 != b68Var) {
                    if (b68Var3 != null) {
                        b68Var3.l.c(false);
                    }
                    if (b68Var != null) {
                        b68Var.l.c(true);
                    }
                    if (this.x != null && b68Var != null && (gfcVar2 = this.w) != null) {
                        gfcVar2.a(Integer.valueOf(b68Var.o));
                    }
                    this.x = b68Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (b68Var2 = this.x) != null && (gfcVar = this.w) != null) {
                    gfcVar.a(Integer.valueOf(b68Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        b68[] b68VarArr2 = this.f;
                        if (i2 >= b68VarArr2.length) {
                            break;
                        }
                        b68VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        b68Var = null;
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
        ce7 s1 = ce7.s1(this.d);
        byte b = this.c;
        td7 td7Var = b == 1 ? s1.F3 : s1.G3;
        int size2 = td7Var == null ? 0 : td7Var.c.size();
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
        float min = Math.min(gl.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, gl.M(8.0f));
        float min3 = Math.min(0.31578946f * min, gl.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        b68[] b68VarArr = this.f;
        if (b68VarArr == null || b68VarArr.length != size2) {
            this.f = new b68[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new b68(this);
                if (b == b2) {
                    b68 b68Var = this.f[i5];
                    int i6 = this.h[i5];
                    b68Var.o = i6;
                    b68Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = pqb.c8;
                    } else {
                        int[] iArr = pqb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int v0 = pqb.v0(i3, this.a);
                    b68Var.g = false;
                    b68Var.f = false;
                    b68Var.a.setColor(v0);
                } else if (td7Var != null) {
                    ArrayList arrayList = td7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((sd7) arrayList.get(i5)).c;
                        this.f[i5].b((sd7) arrayList.get(i5));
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
                RectF rectF = gl.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                b68 b68Var2 = this.f[i7];
                boolean z2 = b68Var2.o == this.s ? z : false;
                b68Var2.m = z2;
                boolean z3 = z;
                b68Var2.n.f(z2, z3);
                b68Var2.r.invalidate();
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

    public void setOnColorClick(gfc gfcVar) {
        this.w = gfcVar;
    }

    @Override // hqb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        ce7 s1 = ce7.s1(this.d);
        byte b = this.c;
        td7 td7Var = b == 1 ? s1.F3 : s1.G3;
        int i2 = 0;
        while (true) {
            b68[] b68VarArr = this.f;
            if (i2 >= b68VarArr.length) {
                invalidate();
                return;
            }
            kqb kqbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                b68 b68Var = b68VarArr[i2];
                int i3 = iArr[i2];
                b68Var.o = i3;
                b68Var.h = i3 < 0;
                if (i3 < 0) {
                    i = pqb.c8;
                } else {
                    int[] iArr2 = pqb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int v0 = pqb.v0(i, kqbVar);
                b68Var.g = false;
                b68Var.f = false;
                b68Var.a.setColor(v0);
            } else if (i2 < 7 && b == 1) {
                b68 b68Var2 = b68VarArr[i2];
                int i4 = iArr[i2];
                b68Var2.o = i4;
                int v02 = pqb.v0(pqb.r8[i4], kqbVar);
                b68Var2.g = false;
                b68Var2.f = false;
                b68Var2.a.setColor(v02);
            } else if (td7Var != null) {
                ArrayList arrayList = td7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((sd7) arrayList.get(i2)).c;
                    this.f[i2].b((sd7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
