// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sa8 extends View implements kvb {
    public final nvb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public ra8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public mkc w;
    public ra8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public sa8(int i, int i2, nvb nvbVar, Context context) {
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
        this.a = nvbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            ra8[] ra8VarArr = this.f;
            if (i2 >= ra8VarArr.length) {
                return;
            }
            ra8 ra8Var = ra8VarArr[i2];
            boolean z2 = ra8Var.o == i;
            ra8Var.m = z2;
            if (!z) {
                ra8Var.n.f(z2, true);
            }
            ra8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                ra8[] ra8VarArr = this.f;
                if (i >= ra8VarArr.length) {
                    break;
                }
                ra8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int w0 = svb.w0(svb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(w0);
            canvas.drawRect(ul.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - ul.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ra8 ra8Var;
        ra8 ra8Var2;
        mkc mkcVar;
        mkc mkcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                ra8[] ra8VarArr = this.f;
                if (i >= ra8VarArr.length) {
                    break;
                }
                if (ra8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    ra8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = ra8Var;
                if (ra8Var != null) {
                    ra8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                ra8 ra8Var3 = this.x;
                if (ra8Var3 != ra8Var) {
                    if (ra8Var3 != null) {
                        ra8Var3.l.c(false);
                    }
                    if (ra8Var != null) {
                        ra8Var.l.c(true);
                    }
                    if (this.x != null && ra8Var != null && (mkcVar2 = this.w) != null) {
                        mkcVar2.a(Integer.valueOf(ra8Var.o));
                    }
                    this.x = ra8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (ra8Var2 = this.x) != null && (mkcVar = this.w) != null) {
                    mkcVar.a(Integer.valueOf(ra8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        ra8[] ra8VarArr2 = this.f;
                        if (i2 >= ra8VarArr2.length) {
                            break;
                        }
                        ra8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        ra8Var = null;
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
        qh7 s1 = qh7.s1(this.d);
        byte b = this.c;
        hh7 hh7Var = b == 1 ? s1.H3 : s1.I3;
        int size2 = hh7Var == null ? 0 : hh7Var.c.size();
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
        float min = Math.min(ul.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, ul.M(8.0f));
        float min3 = Math.min(0.31578946f * min, ul.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        ra8[] ra8VarArr = this.f;
        if (ra8VarArr == null || ra8VarArr.length != size2) {
            this.f = new ra8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new ra8(this);
                if (b == b2) {
                    ra8 ra8Var = this.f[i5];
                    int i6 = this.h[i5];
                    ra8Var.o = i6;
                    ra8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = svb.c8;
                    } else {
                        int[] iArr = svb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int w0 = svb.w0(i3, this.a);
                    ra8Var.g = false;
                    ra8Var.f = false;
                    ra8Var.a.setColor(w0);
                } else if (hh7Var != null) {
                    ArrayList arrayList = hh7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((gh7) arrayList.get(i5)).c;
                        this.f[i5].b((gh7) arrayList.get(i5));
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
                RectF rectF = ul.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                ra8 ra8Var2 = this.f[i7];
                boolean z2 = ra8Var2.o == this.s ? z : false;
                ra8Var2.m = z2;
                boolean z3 = z;
                ra8Var2.n.f(z2, z3);
                ra8Var2.r.invalidate();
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

    public void setOnColorClick(mkc mkcVar) {
        this.w = mkcVar;
    }

    @Override // kvb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        qh7 s1 = qh7.s1(this.d);
        byte b = this.c;
        hh7 hh7Var = b == 1 ? s1.H3 : s1.I3;
        int i2 = 0;
        while (true) {
            ra8[] ra8VarArr = this.f;
            if (i2 >= ra8VarArr.length) {
                invalidate();
                return;
            }
            nvb nvbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                ra8 ra8Var = ra8VarArr[i2];
                int i3 = iArr[i2];
                ra8Var.o = i3;
                ra8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = svb.c8;
                } else {
                    int[] iArr2 = svb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int w0 = svb.w0(i, nvbVar);
                ra8Var.g = false;
                ra8Var.f = false;
                ra8Var.a.setColor(w0);
            } else if (i2 < 7 && b == 1) {
                ra8 ra8Var2 = ra8VarArr[i2];
                int i4 = iArr[i2];
                ra8Var2.o = i4;
                int w02 = svb.w0(svb.r8[i4], nvbVar);
                ra8Var2.g = false;
                ra8Var2.f = false;
                ra8Var2.a.setColor(w02);
            } else if (hh7Var != null) {
                ArrayList arrayList = hh7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((gh7) arrayList.get(i2)).c;
                    this.f[i2].b((gh7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
