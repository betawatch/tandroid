// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fw extends ViewGroup implements zse, ix {
    public CheckBoxBase H;
    public final gm5 a;
    public final iy b;
    public gx c;
    public bb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public zx x;
    public boolean y;

    public fw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        zx zxVar = this.x;
        if ((zxVar != null ? zxVar.i : null) == null) {
            return 0;
        }
        gm5 gm5Var = this.a;
        iy iyVar = this.b;
        if (iyVar == null || !iyVar.K) {
            gm5Var.getClass();
            return dd8.x(12.0f, this.x.c.f, (pm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = qp8.i(gm5Var, 15.0f, getMeasuredWidth());
        ay ayVar = this.x.c;
        return (i - ayVar.c) - (pm.M(12.0f) * ayVar.f);
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            KeyEvent.Callback callback = bb9Var.a;
            if (callback instanceof zse) {
                ((zse) callback).f(arrayList);
            }
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // ix
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = pm.M(18.0f);
        int min = this.H != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - pm.M(26.0f)) - M) : Integer.MAX_VALUE;
        zx zxVar = this.x;
        if (zxVar != null && zxVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            min = Math.min(min, (gxVar.m() + gxVar.s) - M);
        }
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            KeyEvent.Callback callback = bb9Var.a;
            if ((callback instanceof ix) && (boundLeft = ((ix) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // ix
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = pm.M(18.0f);
        zx zxVar = this.x;
        int max = (zxVar == null || zxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        gx gxVar = this.c;
        if (gxVar != null) {
            max = Math.max(max, gxVar.n() + gxVar.s + M);
        }
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            KeyEvent.Callback callback = bb9Var.a;
            if ((callback instanceof ix) && (boundRight = ((ix) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // ix
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        gx gxVar = this.c;
        if (gxVar != null) {
            return qp8.D(this.a, 18.0f, gxVar.o() + gxVar.s);
        }
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            KeyEvent.Callback callback = bb9Var.a;
            if ((callback instanceof ix) && (lastLineBoundRight = ((ix) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qp8.a(this);
    }

    @Override // android.view.View, hte
    public final void invalidate() {
        super.invalidate();
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            bb9Var.a.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            gx gxVar = this.x.i;
            gm5 gm5Var = this.a;
            if (gxVar != null) {
                canvas.save();
                iy iyVar = this.b;
                if (iyVar == null || !iyVar.K) {
                    gm5Var.getClass();
                    int M = pm.M(15.0f);
                    zx zxVar = this.x;
                    canvas.translate(dd8.x(12.0f, this.x.c.f, (M + zxVar.c.c) - ((int) Math.ceil(zxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? pm.M(1.0f) : 0));
                } else {
                    int i = qp8.i(gm5Var, 15.0f, measuredWidth);
                    ay ayVar = this.x.c;
                    canvas.translate((i - ayVar.c) - (pm.M(12.0f) * ayVar.f), (this.f + this.h) - (this.y ? pm.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - pm.M(26.0f), this.f, pm.M(20.0f), pm.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                l.s(gm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, gxVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            View view = bb9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0392  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        gm5 gm5Var;
        int i4;
        int M;
        int M2;
        int i5;
        gx gxVar;
        jw jwVar;
        gx gxVar2;
        gx gxVar3;
        bb9 bb9Var;
        ate ateVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        zx zxVar = this.x;
        int i6 = 1;
        if (zxVar != null) {
            this.c = null;
            int i7 = zxVar.j;
            gm5 gm5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && zxVar.c.f == 0) {
                gm5Var2.getClass();
                i3 = pm.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            ay ayVar = this.x.c;
            if (ayVar.d != size2 || ayVar.e != oia.V0) {
                ayVar.d = size2;
                ayVar.e = oia.V0;
                ayVar.c = 0;
                int size3 = ayVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    zx zxVar2 = (zx) this.x.c.b.get(i9);
                    String str = zxVar2.f;
                    if (str != null) {
                        if (zxVar2.a && "•".equalsIgnoreCase(str)) {
                            zxVar2.i = null;
                        } else {
                            gm5 gm5Var3 = gm5Var2;
                            gx m = l.m(gm5Var3, this, zxVar2.f, null, qp8.i(gm5Var2, 54.0f, size2), this.f, this.x, this.b);
                            gm5Var2 = gm5Var3;
                            zxVar2.i = m;
                            ay ayVar2 = this.x.c;
                            ayVar2.c = Math.max(ayVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (l.s1 != null && !z) {
                    ay ayVar3 = this.x.c;
                    ayVar3.c = Math.max(ayVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            zx zxVar3 = this.x;
            this.y = !zxVar3.c.a.ordered;
            if (zxVar3.a) {
                if (this.H == null) {
                    gm5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.H = checkBoxBase;
                    checkBoxBase.h(ave.Ql, ave.t5, ave.e7);
                    this.H.d(10);
                    this.H.k(true);
                    this.H.i(pm.M(5.0f));
                }
                this.H.f(-1, this.x.b, false);
            } else {
                this.H = null;
            }
            iy iyVar = this.b;
            if (iyVar == null || !iyVar.K) {
                gm5Var2.getClass();
                int M3 = pm.M((this.H == null ? 0 : 26) + 24);
                ay ayVar4 = this.x.c;
                this.e = dd8.x(12.0f, ayVar4.f, M3 + ayVar4.c);
            } else {
                gm5Var2.getClass();
                this.e = pm.M(18 + (this.H == null ? 0 : 26));
            }
            int i10 = qp8.i(gm5Var2, 18.0f, size2) - this.e;
            if (iyVar != null && iyVar.K) {
                int M4 = pm.M(6.0f);
                ay ayVar5 = this.x.c;
                i10 -= (pm.M(12.0f) * ayVar5.f) + (M4 + ayVar5.c);
            }
            zx zxVar4 = this.x;
            gm5 gm5Var4 = gm5Var2;
            urc urcVar = zxVar4.e;
            if (urcVar != null) {
                gm5Var = gm5Var4;
                gx n = l.n(this.a, this, null, urcVar, i10, 0, zxVar4, (iyVar == null || !iyVar.K) ? Layout.Alignment.ALIGN_NORMAL : o3b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    gx gxVar4 = this.x.i;
                    if (gxVar4 != null && gxVar4.d.getLineCount() > 0) {
                        this.h = (pm.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = pm.M(8.0f) + this.c.d.getHeight();
                    if (c50.g(1, this.x.c.b) == this.x) {
                        M += pm.M(8.0f);
                    }
                    zx zxVar5 = this.x;
                    i6 = (zxVar5.j == 0 || zxVar5.c.f != 0) ? M : pm.M(10.0f) + M;
                    gxVar3 = this.c;
                    if (gxVar3 != null) {
                        gxVar3.s = this.e;
                        gxVar3.w = this.f;
                    }
                    bb9Var = this.d;
                    if (bb9Var != null && (bb9Var.a instanceof zse) && (ateVar = ((l) gm5Var).T0) != null) {
                        ArrayList arrayList = ateVar.A0;
                        arrayList.clear();
                        ((zse) this.d.a).f(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            kte kteVar = (kte) obj;
                            if (kteVar instanceof gx) {
                                gx gxVar5 = (gx) kteVar;
                                gxVar5.s += this.n;
                                gxVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (c50.g(1, this.x.c.b) == this.x) {
                }
                zx zxVar52 = this.x;
                if (zxVar52.j == 0) {
                }
                gxVar3 = this.c;
                if (gxVar3 != null) {
                }
                bb9Var = this.d;
                if (bb9Var != null) {
                    ArrayList arrayList2 = ateVar.A0;
                    arrayList2.clear();
                    ((zse) this.d.a).f(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                gm5Var = gm5Var4;
                wjc wjcVar = zxVar4.d;
                if (wjcVar != null) {
                    int i11 = this.e;
                    this.n = i11;
                    int i12 = this.f;
                    this.r = i12;
                    bb9 bb9Var2 = this.d;
                    if (bb9Var2 != null) {
                        View view = bb9Var2.a;
                        if (view instanceof jw) {
                            this.r = i12 - pm.M(8.0f);
                            if (iyVar == null || !iyVar.K) {
                                this.n -= pm.M(18.0f);
                            }
                            i10 += pm.M(18.0f);
                            i5 = 0 - pm.M(8.0f);
                        } else {
                            if ((view instanceof dw) || (view instanceof ww) || (view instanceof ax) || (view instanceof xw)) {
                                if (iyVar == null || !iyVar.K) {
                                    this.n = i11 - pm.M(18.0f);
                                }
                                M2 = pm.M(18.0f);
                            } else if (l.I(wjcVar)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                zx zxVar6 = this.x;
                                i5 = ((zxVar6.j == 0 && zxVar6.c.f == 0) ? 0 - pm.M(10.0f) : 0) - pm.M(8.0f);
                                i10 = size2;
                            } else {
                                if (this.d.a instanceof zw) {
                                    this.n -= pm.M(18.0f);
                                    M2 = pm.M(36.0f);
                                }
                                i5 = 0;
                            }
                            i10 += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof jw) && (gxVar = this.x.i) != null && gxVar.d.getLineCount() > 0 && (gxVar2 = (jwVar = (jw) this.d.a).c) != null && gxVar2.d.getLineCount() > 0) {
                            this.h = (pm.M(2.5f) + this.x.i.d.getLineAscent(0)) - jwVar.c.d.getLineAscent(0);
                        }
                        zx zxVar7 = this.x;
                        if (zxVar7.d instanceof mkc) {
                            this.s = true;
                            this.r = 0;
                            if (zxVar7.j == 0 && zxVar7.c.f == 0) {
                                i5 -= pm.M(10.0f);
                            }
                            i5 -= pm.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof iw) {
                                this.s = ((iw) view2).w;
                            } else if (view2 instanceof fw) {
                                this.s = ((fw) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - pm.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + pm.M(8.0f);
                    if (c50.g(1, this.x.c.b) == this.x) {
                    }
                    zx zxVar522 = this.x;
                    if (zxVar522.j == 0) {
                    }
                    gxVar3 = this.c;
                    if (gxVar3 != null) {
                    }
                    bb9Var = this.d;
                    if (bb9Var != null) {
                    }
                }
                M = 0;
                if (c50.g(1, this.x.c.b) == this.x) {
                }
                zx zxVar5222 = this.x;
                if (zxVar5222.j == 0) {
                }
                gxVar3 = this.c;
                if (gxVar3 != null) {
                }
                bb9Var = this.d;
                if (bb9Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i6);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(zx zxVar) {
        zx zxVar2 = this.x;
        iy iyVar = this.b;
        if (zxVar2 != zxVar) {
            this.x = zxVar;
            bb9 bb9Var = this.d;
            if (bb9Var != null) {
                removeView(bb9Var.a);
                this.d = null;
            }
            wjc wjcVar = this.x.d;
            if (wjcVar != null && iyVar != null) {
                int I = iy.I(wjcVar);
                this.w = I;
                rc9 x = iyVar.x(this, I);
                this.d = (bb9) x;
                addView(x.a);
            }
        }
        wjc wjcVar2 = this.x.d;
        if (wjcVar2 != null && iyVar != null) {
            iyVar.H(this.w, this.d, wjcVar2, 0, 0, false);
        }
        requestLayout();
    }
}
