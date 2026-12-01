// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class n88 extends View implements xsb {
    public final atb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public m88[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public vhc w;
    public m88 x;

    /* JADX WARN: Multi-variable type inference failed */
    public n88(int i, int i2, atb atbVar, Context context) {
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
        this.a = atbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            m88[] m88VarArr = this.f;
            if (i2 >= m88VarArr.length) {
                return;
            }
            m88 m88Var = m88VarArr[i2];
            boolean z2 = m88Var.o == i;
            m88Var.m = z2;
            if (!z) {
                m88Var.n.f(z2, true);
            }
            m88Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                m88[] m88VarArr = this.f;
                if (i >= m88VarArr.length) {
                    break;
                }
                m88VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = etb.v0(etb.d7, this.a);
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
        m88 m88Var;
        m88 m88Var2;
        vhc vhcVar;
        vhc vhcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                m88[] m88VarArr = this.f;
                if (i >= m88VarArr.length) {
                    break;
                }
                if (m88VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    m88Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = m88Var;
                if (m88Var != null) {
                    m88Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                m88 m88Var3 = this.x;
                if (m88Var3 != m88Var) {
                    if (m88Var3 != null) {
                        m88Var3.l.c(false);
                    }
                    if (m88Var != null) {
                        m88Var.l.c(true);
                    }
                    if (this.x != null && m88Var != null && (vhcVar2 = this.w) != null) {
                        vhcVar2.a(Integer.valueOf(m88Var.o));
                    }
                    this.x = m88Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (m88Var2 = this.x) != null && (vhcVar = this.w) != null) {
                    vhcVar.a(Integer.valueOf(m88Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        m88[] m88VarArr2 = this.f;
                        if (i2 >= m88VarArr2.length) {
                            break;
                        }
                        m88VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        m88Var = null;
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
        fg7 s1 = fg7.s1(this.d);
        byte b = this.c;
        wf7 wf7Var = b == 1 ? s1.F3 : s1.G3;
        int size2 = wf7Var == null ? 0 : wf7Var.c.size();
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
        m88[] m88VarArr = this.f;
        if (m88VarArr == null || m88VarArr.length != size2) {
            this.f = new m88[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new m88(this);
                if (b == b2) {
                    m88 m88Var = this.f[i5];
                    int i6 = this.h[i5];
                    m88Var.o = i6;
                    m88Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = etb.c8;
                    } else {
                        int[] iArr = etb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int v0 = etb.v0(i3, this.a);
                    m88Var.g = false;
                    m88Var.f = false;
                    m88Var.a.setColor(v0);
                } else if (wf7Var != null) {
                    ArrayList arrayList = wf7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((vf7) arrayList.get(i5)).c;
                        this.f[i5].b((vf7) arrayList.get(i5));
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
                m88 m88Var2 = this.f[i7];
                boolean z2 = m88Var2.o == this.s ? z : false;
                m88Var2.m = z2;
                boolean z3 = z;
                m88Var2.n.f(z2, z3);
                m88Var2.r.invalidate();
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

    public void setOnColorClick(vhc vhcVar) {
        this.w = vhcVar;
    }

    @Override // xsb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        fg7 s1 = fg7.s1(this.d);
        byte b = this.c;
        wf7 wf7Var = b == 1 ? s1.F3 : s1.G3;
        int i2 = 0;
        while (true) {
            m88[] m88VarArr = this.f;
            if (i2 >= m88VarArr.length) {
                invalidate();
                return;
            }
            atb atbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                m88 m88Var = m88VarArr[i2];
                int i3 = iArr[i2];
                m88Var.o = i3;
                m88Var.h = i3 < 0;
                if (i3 < 0) {
                    i = etb.c8;
                } else {
                    int[] iArr2 = etb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int v0 = etb.v0(i, atbVar);
                m88Var.g = false;
                m88Var.f = false;
                m88Var.a.setColor(v0);
            } else if (i2 < 7 && b == 1) {
                m88 m88Var2 = m88VarArr[i2];
                int i4 = iArr[i2];
                m88Var2.o = i4;
                int v02 = etb.v0(etb.r8[i4], atbVar);
                m88Var2.g = false;
                m88Var2.f = false;
                m88Var2.a.setColor(v02);
            } else if (wf7Var != null) {
                ArrayList arrayList = wf7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((vf7) arrayList.get(i2)).c;
                    this.f[i2].b((vf7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
