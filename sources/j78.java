// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j78 extends View implements qrb {
    public final trb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public i78[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public ngc w;
    public i78 x;

    /* JADX WARN: Multi-variable type inference failed */
    public j78(int i, int i2, trb trbVar, Context context) {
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
        this.a = trbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            i78[] i78VarArr = this.f;
            if (i2 >= i78VarArr.length) {
                return;
            }
            i78 i78Var = i78VarArr[i2];
            boolean z2 = i78Var.o == i;
            i78Var.m = z2;
            if (!z) {
                i78Var.n.f(z2, true);
            }
            i78Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                i78[] i78VarArr = this.f;
                if (i >= i78VarArr.length) {
                    break;
                }
                i78VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = xrb.v0(xrb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(hl.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - hl.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i78 i78Var;
        i78 i78Var2;
        ngc ngcVar;
        ngc ngcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                i78[] i78VarArr = this.f;
                if (i >= i78VarArr.length) {
                    break;
                }
                if (i78VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    i78Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = i78Var;
                if (i78Var != null) {
                    i78Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                i78 i78Var3 = this.x;
                if (i78Var3 != i78Var) {
                    if (i78Var3 != null) {
                        i78Var3.l.c(false);
                    }
                    if (i78Var != null) {
                        i78Var.l.c(true);
                    }
                    if (this.x != null && i78Var != null && (ngcVar2 = this.w) != null) {
                        ngcVar2.a(Integer.valueOf(i78Var.o));
                    }
                    this.x = i78Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (i78Var2 = this.x) != null && (ngcVar = this.w) != null) {
                    ngcVar.a(Integer.valueOf(i78Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        i78[] i78VarArr2 = this.f;
                        if (i2 >= i78VarArr2.length) {
                            break;
                        }
                        i78VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        i78Var = null;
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
        ef7 s1 = ef7.s1(this.d);
        byte b = this.c;
        ve7 ve7Var = b == 1 ? s1.F3 : s1.G3;
        int size2 = ve7Var == null ? 0 : ve7Var.c.size();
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
        float min = Math.min(hl.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, hl.M(8.0f));
        float min3 = Math.min(0.31578946f * min, hl.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        i78[] i78VarArr = this.f;
        if (i78VarArr == null || i78VarArr.length != size2) {
            this.f = new i78[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new i78(this);
                if (b == b2) {
                    i78 i78Var = this.f[i5];
                    int i6 = this.h[i5];
                    i78Var.o = i6;
                    i78Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = xrb.c8;
                    } else {
                        int[] iArr = xrb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int v0 = xrb.v0(i3, this.a);
                    i78Var.g = false;
                    i78Var.f = false;
                    i78Var.a.setColor(v0);
                } else if (ve7Var != null) {
                    ArrayList arrayList = ve7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((ue7) arrayList.get(i5)).c;
                        this.f[i5].b((ue7) arrayList.get(i5));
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
                RectF rectF = hl.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                i78 i78Var2 = this.f[i7];
                boolean z2 = i78Var2.o == this.s ? z : false;
                i78Var2.m = z2;
                boolean z3 = z;
                i78Var2.n.f(z2, z3);
                i78Var2.r.invalidate();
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

    public void setOnColorClick(ngc ngcVar) {
        this.w = ngcVar;
    }

    @Override // qrb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        ef7 s1 = ef7.s1(this.d);
        byte b = this.c;
        ve7 ve7Var = b == 1 ? s1.F3 : s1.G3;
        int i2 = 0;
        while (true) {
            i78[] i78VarArr = this.f;
            if (i2 >= i78VarArr.length) {
                invalidate();
                return;
            }
            trb trbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                i78 i78Var = i78VarArr[i2];
                int i3 = iArr[i2];
                i78Var.o = i3;
                i78Var.h = i3 < 0;
                if (i3 < 0) {
                    i = xrb.c8;
                } else {
                    int[] iArr2 = xrb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int v0 = xrb.v0(i, trbVar);
                i78Var.g = false;
                i78Var.f = false;
                i78Var.a.setColor(v0);
            } else if (i2 < 7 && b == 1) {
                i78 i78Var2 = i78VarArr[i2];
                int i4 = iArr[i2];
                i78Var2.o = i4;
                int v02 = xrb.v0(xrb.r8[i4], trbVar);
                i78Var2.g = false;
                i78Var2.f = false;
                i78Var2.a.setColor(v02);
            } else if (ve7Var != null) {
                ArrayList arrayList = ve7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((ue7) arrayList.get(i2)).c;
                    this.f[i2].b((ue7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
