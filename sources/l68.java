// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l68 extends View implements tqb {
    public final wqb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public k68[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public rfc w;
    public k68 x;

    /* JADX WARN: Multi-variable type inference failed */
    public l68(int i, int i2, wqb wqbVar, Context context) {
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
        this.a = wqbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            k68[] k68VarArr = this.f;
            if (i2 >= k68VarArr.length) {
                return;
            }
            k68 k68Var = k68VarArr[i2];
            boolean z2 = k68Var.o == i;
            k68Var.m = z2;
            if (!z) {
                k68Var.n.f(z2, true);
            }
            k68Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                k68[] k68VarArr = this.f;
                if (i >= k68VarArr.length) {
                    break;
                }
                k68VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = brb.v0(brb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(hm.L(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - hm.L(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k68 k68Var;
        k68 k68Var2;
        rfc rfcVar;
        rfc rfcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                k68[] k68VarArr = this.f;
                if (i >= k68VarArr.length) {
                    break;
                }
                if (k68VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    k68Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = k68Var;
                if (k68Var != null) {
                    k68Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                k68 k68Var3 = this.x;
                if (k68Var3 != k68Var) {
                    if (k68Var3 != null) {
                        k68Var3.l.c(false);
                    }
                    if (k68Var != null) {
                        k68Var.l.c(true);
                    }
                    if (this.x != null && k68Var != null && (rfcVar2 = this.w) != null) {
                        rfcVar2.a(Integer.valueOf(k68Var.o));
                    }
                    this.x = k68Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (k68Var2 = this.x) != null && (rfcVar = this.w) != null) {
                    rfcVar.a(Integer.valueOf(k68Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        k68[] k68VarArr2 = this.f;
                        if (i2 >= k68VarArr2.length) {
                            break;
                        }
                        k68VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        k68Var = null;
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
        ye7 t1 = ye7.t1(this.d);
        byte b = this.c;
        pe7 pe7Var = b == 1 ? t1.F3 : t1.G3;
        int size2 = pe7Var == null ? 0 : pe7Var.c.size();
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
        float min = Math.min(hm.L(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, hm.L(8.0f));
        float min3 = Math.min(0.31578946f * min, hm.L(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        k68[] k68VarArr = this.f;
        if (k68VarArr == null || k68VarArr.length != size2) {
            this.f = new k68[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new k68(this);
                if (b == b2) {
                    k68 k68Var = this.f[i5];
                    int i6 = this.h[i5];
                    k68Var.o = i6;
                    k68Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = brb.c8;
                    } else {
                        int[] iArr = brb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int v0 = brb.v0(i3, this.a);
                    k68Var.g = false;
                    k68Var.f = false;
                    k68Var.a.setColor(v0);
                } else if (pe7Var != null) {
                    ArrayList arrayList = pe7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((oe7) arrayList.get(i5)).c;
                        this.f[i5].b((oe7) arrayList.get(i5));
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
                RectF rectF = hm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                k68 k68Var2 = this.f[i7];
                boolean z2 = k68Var2.o == this.s ? z : false;
                k68Var2.m = z2;
                boolean z3 = z;
                k68Var2.n.f(z2, z3);
                k68Var2.r.invalidate();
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

    public void setOnColorClick(rfc rfcVar) {
        this.w = rfcVar;
    }

    @Override // tqb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        ye7 t1 = ye7.t1(this.d);
        byte b = this.c;
        pe7 pe7Var = b == 1 ? t1.F3 : t1.G3;
        int i2 = 0;
        while (true) {
            k68[] k68VarArr = this.f;
            if (i2 >= k68VarArr.length) {
                invalidate();
                return;
            }
            wqb wqbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                k68 k68Var = k68VarArr[i2];
                int i3 = iArr[i2];
                k68Var.o = i3;
                k68Var.h = i3 < 0;
                if (i3 < 0) {
                    i = brb.c8;
                } else {
                    int[] iArr2 = brb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int v0 = brb.v0(i, wqbVar);
                k68Var.g = false;
                k68Var.f = false;
                k68Var.a.setColor(v0);
            } else if (i2 < 7 && b == 1) {
                k68 k68Var2 = k68VarArr[i2];
                int i4 = iArr[i2];
                k68Var2.o = i4;
                int v02 = brb.v0(brb.r8[i4], wqbVar);
                k68Var2.g = false;
                k68Var2.f = false;
                k68Var2.a.setColor(v02);
            } else if (pe7Var != null) {
                ArrayList arrayList = pe7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((oe7) arrayList.get(i2)).c;
                    this.f[i2].b((oe7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
