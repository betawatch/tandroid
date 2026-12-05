// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class la8 extends View implements evb {
    public final hvb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public ka8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public fkc w;
    public ka8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public la8(int i, int i2, hvb hvbVar, Context context) {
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
        this.a = hvbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            ka8[] ka8VarArr = this.f;
            if (i2 >= ka8VarArr.length) {
                return;
            }
            ka8 ka8Var = ka8VarArr[i2];
            boolean z2 = ka8Var.o == i;
            ka8Var.m = z2;
            if (!z) {
                ka8Var.n.f(z2, true);
            }
            ka8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                ka8[] ka8VarArr = this.f;
                if (i >= ka8VarArr.length) {
                    break;
                }
                ka8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = lvb.v0(lvb.d7, this.a);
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
        ka8 ka8Var;
        ka8 ka8Var2;
        fkc fkcVar;
        fkc fkcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                ka8[] ka8VarArr = this.f;
                if (i >= ka8VarArr.length) {
                    break;
                }
                if (ka8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    ka8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = ka8Var;
                if (ka8Var != null) {
                    ka8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                ka8 ka8Var3 = this.x;
                if (ka8Var3 != ka8Var) {
                    if (ka8Var3 != null) {
                        ka8Var3.l.c(false);
                    }
                    if (ka8Var != null) {
                        ka8Var.l.c(true);
                    }
                    if (this.x != null && ka8Var != null && (fkcVar2 = this.w) != null) {
                        fkcVar2.a(Integer.valueOf(ka8Var.o));
                    }
                    this.x = ka8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (ka8Var2 = this.x) != null && (fkcVar = this.w) != null) {
                    fkcVar.a(Integer.valueOf(ka8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        ka8[] ka8VarArr2 = this.f;
                        if (i2 >= ka8VarArr2.length) {
                            break;
                        }
                        ka8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        ka8Var = null;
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
        kh7 s1 = kh7.s1(this.d);
        byte b = this.c;
        bh7 bh7Var = b == 1 ? s1.H3 : s1.I3;
        int size2 = bh7Var == null ? 0 : bh7Var.c.size();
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
        ka8[] ka8VarArr = this.f;
        if (ka8VarArr == null || ka8VarArr.length != size2) {
            this.f = new ka8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new ka8(this);
                if (b == b2) {
                    ka8 ka8Var = this.f[i5];
                    int i6 = this.h[i5];
                    ka8Var.o = i6;
                    ka8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = lvb.c8;
                    } else {
                        int[] iArr = lvb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int v0 = lvb.v0(i3, this.a);
                    ka8Var.g = false;
                    ka8Var.f = false;
                    ka8Var.a.setColor(v0);
                } else if (bh7Var != null) {
                    ArrayList arrayList = bh7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((ah7) arrayList.get(i5)).c;
                        this.f[i5].b((ah7) arrayList.get(i5));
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
                ka8 ka8Var2 = this.f[i7];
                boolean z2 = ka8Var2.o == this.s ? z : false;
                ka8Var2.m = z2;
                boolean z3 = z;
                ka8Var2.n.f(z2, z3);
                ka8Var2.r.invalidate();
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

    public void setOnColorClick(fkc fkcVar) {
        this.w = fkcVar;
    }

    @Override // evb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        kh7 s1 = kh7.s1(this.d);
        byte b = this.c;
        bh7 bh7Var = b == 1 ? s1.H3 : s1.I3;
        int i2 = 0;
        while (true) {
            ka8[] ka8VarArr = this.f;
            if (i2 >= ka8VarArr.length) {
                invalidate();
                return;
            }
            hvb hvbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                ka8 ka8Var = ka8VarArr[i2];
                int i3 = iArr[i2];
                ka8Var.o = i3;
                ka8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = lvb.c8;
                } else {
                    int[] iArr2 = lvb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int v0 = lvb.v0(i, hvbVar);
                ka8Var.g = false;
                ka8Var.f = false;
                ka8Var.a.setColor(v0);
            } else if (i2 < 7 && b == 1) {
                ka8 ka8Var2 = ka8VarArr[i2];
                int i4 = iArr[i2];
                ka8Var2.o = i4;
                int v02 = lvb.v0(lvb.r8[i4], hvbVar);
                ka8Var2.g = false;
                ka8Var2.f = false;
                ka8Var2.a.setColor(v02);
            } else if (bh7Var != null) {
                ArrayList arrayList = bh7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((ah7) arrayList.get(i2)).c;
                    this.f[i2].b((ah7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
