// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r98 extends View implements tue {
    public final wue a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public q98[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public yjf w;
    public q98 x;

    /* JADX WARN: Multi-variable type inference failed */
    public r98(int i, int i2, wue wueVar, Context context) {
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
        this.a = wueVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            q98[] q98VarArr = this.f;
            if (i2 >= q98VarArr.length) {
                return;
            }
            q98 q98Var = q98VarArr[i2];
            boolean z2 = q98Var.o == i;
            q98Var.m = z2;
            if (!z) {
                q98Var.n.g(z2, true);
            }
            q98Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                q98[] q98VarArr = this.f;
                if (i >= q98VarArr.length) {
                    break;
                }
                q98VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = ave.u0(ave.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(pm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        q98 q98Var;
        q98 q98Var2;
        yjf yjfVar;
        yjf yjfVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                q98[] q98VarArr = this.f;
                if (i >= q98VarArr.length) {
                    break;
                }
                if (q98VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    q98Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = q98Var;
                if (q98Var != null) {
                    q98Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                q98 q98Var3 = this.x;
                if (q98Var3 != q98Var) {
                    if (q98Var3 != null) {
                        q98Var3.l.c(false);
                    }
                    if (q98Var != null) {
                        q98Var.l.c(true);
                    }
                    if (this.x != null && q98Var != null && (yjfVar2 = this.w) != null) {
                        yjfVar2.a(Integer.valueOf(q98Var.o));
                    }
                    this.x = q98Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (q98Var2 = this.x) != null && (yjfVar = this.w) != null) {
                    yjfVar.a(Integer.valueOf(q98Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        q98[] q98VarArr2 = this.f;
                        if (i2 >= q98VarArr2.length) {
                            break;
                        }
                        q98VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        q98Var = null;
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
        gg7 w1 = gg7.w1(this.d);
        byte b = this.c;
        a01 a01Var = b == 1 ? w1.K3 : w1.L3;
        int size2 = a01Var == null ? 0 : ((ArrayList) a01Var.d).size();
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
        float min = Math.min(pm.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, pm.M(8.0f));
        float min3 = Math.min(0.31578946f * min, pm.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        q98[] q98VarArr = this.f;
        if (q98VarArr == null || q98VarArr.length != size2) {
            this.f = new q98[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new q98(this);
                if (b == b2) {
                    q98 q98Var = this.f[i5];
                    int i6 = this.h[i5];
                    q98Var.o = i6;
                    q98Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = ave.W7;
                    } else {
                        int[] iArr = ave.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = ave.u0(i3, this.a);
                    q98Var.g = false;
                    q98Var.f = false;
                    q98Var.a.setColor(u0);
                } else if (a01Var != null) {
                    ArrayList arrayList = (ArrayList) a01Var.d;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((wf7) arrayList.get(i5)).c;
                        this.f[i5].b((wf7) arrayList.get(i5));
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
                RectF rectF = pm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                q98 q98Var2 = this.f[i7];
                boolean z2 = q98Var2.o == this.s ? z : false;
                q98Var2.m = z2;
                boolean z3 = z;
                q98Var2.n.g(z2, z3);
                q98Var2.r.invalidate();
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

    public void setOnColorClick(yjf yjfVar) {
        this.w = yjfVar;
    }

    @Override // tue
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        gg7 w1 = gg7.w1(this.d);
        byte b = this.c;
        a01 a01Var = b == 1 ? w1.K3 : w1.L3;
        int i2 = 0;
        while (true) {
            q98[] q98VarArr = this.f;
            if (i2 >= q98VarArr.length) {
                invalidate();
                return;
            }
            wue wueVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                q98 q98Var = q98VarArr[i2];
                int i3 = iArr[i2];
                q98Var.o = i3;
                q98Var.h = i3 < 0;
                if (i3 < 0) {
                    i = ave.W7;
                } else {
                    int[] iArr2 = ave.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = ave.u0(i, wueVar);
                q98Var.g = false;
                q98Var.f = false;
                q98Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                q98 q98Var2 = q98VarArr[i2];
                int i4 = iArr[i2];
                q98Var2.o = i4;
                int u02 = ave.u0(ave.l8[i4], wueVar);
                q98Var2.g = false;
                q98Var2.f = false;
                q98Var2.a.setColor(u02);
            } else if (a01Var != null) {
                ArrayList arrayList = (ArrayList) a01Var.d;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((wf7) arrayList.get(i2)).c;
                    this.f[i2].b((wf7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
