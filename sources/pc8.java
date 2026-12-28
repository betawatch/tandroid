// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pc8 extends View implements tie {
    public final wie a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public oc8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public d8f w;
    public oc8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public pc8(int i, int i2, wie wieVar, Context context) {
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
        this.a = wieVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            oc8[] oc8VarArr = this.f;
            if (i2 >= oc8VarArr.length) {
                return;
            }
            oc8 oc8Var = oc8VarArr[i2];
            boolean z2 = oc8Var.o == i;
            oc8Var.m = z2;
            if (!z) {
                oc8Var.n.g(z2, true);
            }
            oc8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                oc8[] oc8VarArr = this.f;
                if (i >= oc8VarArr.length) {
                    break;
                }
                oc8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = aje.u0(aje.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(nm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - nm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        oc8 oc8Var;
        oc8 oc8Var2;
        d8f d8fVar;
        d8f d8fVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                oc8[] oc8VarArr = this.f;
                if (i >= oc8VarArr.length) {
                    break;
                }
                if (oc8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    oc8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = oc8Var;
                if (oc8Var != null) {
                    oc8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                oc8 oc8Var3 = this.x;
                if (oc8Var3 != oc8Var) {
                    if (oc8Var3 != null) {
                        oc8Var3.l.c(false);
                    }
                    if (oc8Var != null) {
                        oc8Var.l.c(true);
                    }
                    if (this.x != null && oc8Var != null && (d8fVar2 = this.w) != null) {
                        d8fVar2.a(Integer.valueOf(oc8Var.o));
                    }
                    this.x = oc8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (oc8Var2 = this.x) != null && (d8fVar = this.w) != null) {
                    d8fVar.a(Integer.valueOf(oc8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        oc8[] oc8VarArr2 = this.f;
                        if (i2 >= oc8VarArr2.length) {
                            break;
                        }
                        oc8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        oc8Var = null;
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
        gj7 w1 = gj7.w1(this.d);
        byte b = this.c;
        l01 l01Var = b == 1 ? w1.K3 : w1.L3;
        int size2 = l01Var == null ? 0 : ((ArrayList) l01Var.d).size();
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
        float min = Math.min(nm.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, nm.M(8.0f));
        float min3 = Math.min(0.31578946f * min, nm.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        oc8[] oc8VarArr = this.f;
        if (oc8VarArr == null || oc8VarArr.length != size2) {
            this.f = new oc8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new oc8(this);
                if (b == b2) {
                    oc8 oc8Var = this.f[i5];
                    int i6 = this.h[i5];
                    oc8Var.o = i6;
                    oc8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = aje.W7;
                    } else {
                        int[] iArr = aje.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = aje.u0(i3, this.a);
                    oc8Var.g = false;
                    oc8Var.f = false;
                    oc8Var.a.setColor(u0);
                } else if (l01Var != null) {
                    ArrayList arrayList = (ArrayList) l01Var.d;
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
                RectF rectF = nm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                oc8 oc8Var2 = this.f[i7];
                boolean z2 = oc8Var2.o == this.s ? z : false;
                oc8Var2.m = z2;
                boolean z3 = z;
                oc8Var2.n.g(z2, z3);
                oc8Var2.r.invalidate();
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

    public void setOnColorClick(d8f d8fVar) {
        this.w = d8fVar;
    }

    @Override // tie
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        gj7 w1 = gj7.w1(this.d);
        byte b = this.c;
        l01 l01Var = b == 1 ? w1.K3 : w1.L3;
        int i2 = 0;
        while (true) {
            oc8[] oc8VarArr = this.f;
            if (i2 >= oc8VarArr.length) {
                invalidate();
                return;
            }
            wie wieVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                oc8 oc8Var = oc8VarArr[i2];
                int i3 = iArr[i2];
                oc8Var.o = i3;
                oc8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = aje.W7;
                } else {
                    int[] iArr2 = aje.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = aje.u0(i, wieVar);
                oc8Var.g = false;
                oc8Var.f = false;
                oc8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                oc8 oc8Var2 = oc8VarArr[i2];
                int i4 = iArr[i2];
                oc8Var2.o = i4;
                int u02 = aje.u0(aje.l8[i4], wieVar);
                oc8Var2.g = false;
                oc8Var2.f = false;
                oc8Var2.a.setColor(u02);
            } else if (l01Var != null) {
                ArrayList arrayList = (ArrayList) l01Var.d;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((xi7) arrayList.get(i2)).c;
                    this.f[i2].b((xi7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
