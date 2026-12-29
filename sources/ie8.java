// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ie8 extends View implements rle {
    public final ule a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public he8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public ubf w;
    public he8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public ie8(int i, int i2, ule uleVar, Context context) {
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
        this.a = uleVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            he8[] he8VarArr = this.f;
            if (i2 >= he8VarArr.length) {
                return;
            }
            he8 he8Var = he8VarArr[i2];
            boolean z2 = he8Var.o == i;
            he8Var.m = z2;
            if (!z) {
                he8Var.n.g(z2, true);
            }
            he8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                he8[] he8VarArr = this.f;
                if (i >= he8VarArr.length) {
                    break;
                }
                he8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = yle.u0(yle.X6, this.a);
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
        he8 he8Var;
        he8 he8Var2;
        ubf ubfVar;
        ubf ubfVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                he8[] he8VarArr = this.f;
                if (i >= he8VarArr.length) {
                    break;
                }
                if (he8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    he8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = he8Var;
                if (he8Var != null) {
                    he8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                he8 he8Var3 = this.x;
                if (he8Var3 != he8Var) {
                    if (he8Var3 != null) {
                        he8Var3.l.c(false);
                    }
                    if (he8Var != null) {
                        he8Var.l.c(true);
                    }
                    if (this.x != null && he8Var != null && (ubfVar2 = this.w) != null) {
                        ubfVar2.a(Integer.valueOf(he8Var.o));
                    }
                    this.x = he8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (he8Var2 = this.x) != null && (ubfVar = this.w) != null) {
                    ubfVar.a(Integer.valueOf(he8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        he8[] he8VarArr2 = this.f;
                        if (i2 >= he8VarArr2.length) {
                            break;
                        }
                        he8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        he8Var = null;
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
        mk7 w1 = mk7.w1(this.d);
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
        he8[] he8VarArr = this.f;
        if (he8VarArr == null || he8VarArr.length != size2) {
            this.f = new he8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new he8(this);
                if (b == b2) {
                    he8 he8Var = this.f[i5];
                    int i6 = this.h[i5];
                    he8Var.o = i6;
                    he8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = yle.W7;
                    } else {
                        int[] iArr = yle.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = yle.u0(i3, this.a);
                    he8Var.g = false;
                    he8Var.f = false;
                    he8Var.a.setColor(u0);
                } else if (l01Var != null) {
                    ArrayList arrayList = (ArrayList) l01Var.d;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((ck7) arrayList.get(i5)).c;
                        this.f[i5].b((ck7) arrayList.get(i5));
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
                he8 he8Var2 = this.f[i7];
                boolean z2 = he8Var2.o == this.s ? z : false;
                he8Var2.m = z2;
                boolean z3 = z;
                he8Var2.n.g(z2, z3);
                he8Var2.r.invalidate();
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

    public void setOnColorClick(ubf ubfVar) {
        this.w = ubfVar;
    }

    @Override // rle
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        mk7 w1 = mk7.w1(this.d);
        byte b = this.c;
        l01 l01Var = b == 1 ? w1.K3 : w1.L3;
        int i2 = 0;
        while (true) {
            he8[] he8VarArr = this.f;
            if (i2 >= he8VarArr.length) {
                invalidate();
                return;
            }
            ule uleVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                he8 he8Var = he8VarArr[i2];
                int i3 = iArr[i2];
                he8Var.o = i3;
                he8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = yle.W7;
                } else {
                    int[] iArr2 = yle.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = yle.u0(i, uleVar);
                he8Var.g = false;
                he8Var.f = false;
                he8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                he8 he8Var2 = he8VarArr[i2];
                int i4 = iArr[i2];
                he8Var2.o = i4;
                int u02 = yle.u0(yle.l8[i4], uleVar);
                he8Var2.g = false;
                he8Var2.f = false;
                he8Var2.a.setColor(u02);
            } else if (l01Var != null) {
                ArrayList arrayList = (ArrayList) l01Var.d;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((ck7) arrayList.get(i2)).c;
                    this.f[i2].b((ck7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
