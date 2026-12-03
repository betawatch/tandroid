// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d98 extends View implements ptb {
    public final stb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public c98[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public qic w;
    public c98 x;

    /* JADX WARN: Multi-variable type inference failed */
    public d98(int i, int i2, stb stbVar, Context context) {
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
        this.a = stbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            c98[] c98VarArr = this.f;
            if (i2 >= c98VarArr.length) {
                return;
            }
            c98 c98Var = c98VarArr[i2];
            boolean z2 = c98Var.o == i;
            c98Var.m = z2;
            if (!z) {
                c98Var.n.f(z2, true);
            }
            c98Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                c98[] c98VarArr = this.f;
                if (i >= c98VarArr.length) {
                    break;
                }
                c98VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = wtb.v0(wtb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(pl.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - pl.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c98 c98Var;
        c98 c98Var2;
        qic qicVar;
        qic qicVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                c98[] c98VarArr = this.f;
                if (i >= c98VarArr.length) {
                    break;
                }
                if (c98VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    c98Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = c98Var;
                if (c98Var != null) {
                    c98Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                c98 c98Var3 = this.x;
                if (c98Var3 != c98Var) {
                    if (c98Var3 != null) {
                        c98Var3.l.c(false);
                    }
                    if (c98Var != null) {
                        c98Var.l.c(true);
                    }
                    if (this.x != null && c98Var != null && (qicVar2 = this.w) != null) {
                        qicVar2.a(Integer.valueOf(c98Var.o));
                    }
                    this.x = c98Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (c98Var2 = this.x) != null && (qicVar = this.w) != null) {
                    qicVar.a(Integer.valueOf(c98Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        c98[] c98VarArr2 = this.f;
                        if (i2 >= c98VarArr2.length) {
                            break;
                        }
                        c98VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        c98Var = null;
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
        ah7 s1 = ah7.s1(this.d);
        byte b = this.c;
        rg7 rg7Var = b == 1 ? s1.H3 : s1.I3;
        int size2 = rg7Var == null ? 0 : rg7Var.c.size();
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
        float min = Math.min(pl.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, pl.M(8.0f));
        float min3 = Math.min(0.31578946f * min, pl.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        c98[] c98VarArr = this.f;
        if (c98VarArr == null || c98VarArr.length != size2) {
            this.f = new c98[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new c98(this);
                if (b == b2) {
                    c98 c98Var = this.f[i5];
                    int i6 = this.h[i5];
                    c98Var.o = i6;
                    c98Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = wtb.c8;
                    } else {
                        int[] iArr = wtb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int v0 = wtb.v0(i3, this.a);
                    c98Var.g = false;
                    c98Var.f = false;
                    c98Var.a.setColor(v0);
                } else if (rg7Var != null) {
                    ArrayList arrayList = rg7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((qg7) arrayList.get(i5)).c;
                        this.f[i5].b((qg7) arrayList.get(i5));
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
                RectF rectF = pl.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                c98 c98Var2 = this.f[i7];
                boolean z2 = c98Var2.o == this.s ? z : false;
                c98Var2.m = z2;
                boolean z3 = z;
                c98Var2.n.f(z2, z3);
                c98Var2.r.invalidate();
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

    public void setOnColorClick(qic qicVar) {
        this.w = qicVar;
    }

    @Override // ptb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        ah7 s1 = ah7.s1(this.d);
        byte b = this.c;
        rg7 rg7Var = b == 1 ? s1.H3 : s1.I3;
        int i2 = 0;
        while (true) {
            c98[] c98VarArr = this.f;
            if (i2 >= c98VarArr.length) {
                invalidate();
                return;
            }
            stb stbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                c98 c98Var = c98VarArr[i2];
                int i3 = iArr[i2];
                c98Var.o = i3;
                c98Var.h = i3 < 0;
                if (i3 < 0) {
                    i = wtb.c8;
                } else {
                    int[] iArr2 = wtb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int v0 = wtb.v0(i, stbVar);
                c98Var.g = false;
                c98Var.f = false;
                c98Var.a.setColor(v0);
            } else if (i2 < 7 && b == 1) {
                c98 c98Var2 = c98VarArr[i2];
                int i4 = iArr[i2];
                c98Var2.o = i4;
                int v02 = wtb.v0(wtb.r8[i4], stbVar);
                c98Var2.g = false;
                c98Var2.f = false;
                c98Var2.a.setColor(v02);
            } else if (rg7Var != null) {
                ArrayList arrayList = rg7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((qg7) arrayList.get(i2)).c;
                    this.f[i2].b((qg7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
