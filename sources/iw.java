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
public final class iw extends ViewGroup implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public bb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public cy x;
    public CheckBoxBase y;

    public iw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        cy cyVar = this.x;
        if ((cyVar != null ? cyVar.i : null) == null) {
            return 0;
        }
        gm5 gm5Var = this.a;
        iy iyVar = this.b;
        if (iyVar == null || !iyVar.K) {
            gm5Var.getClass();
            return dd8.x(20.0f, this.x.c.e, (pm.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = qp8.i(gm5Var, 18.0f, getMeasuredWidth());
        dy dyVar = this.x.c;
        return (i - dyVar.b) - (pm.M(20.0f) * dyVar.e);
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
        cy cyVar = this.x;
        int min = (cyVar == null || cyVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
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
        cy cyVar = this.x;
        int max = (cyVar == null || cyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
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
                    int M = pm.M(18.0f);
                    cy cyVar = this.x;
                    canvas.translate(dd8.x(20.0f, this.x.c.e, (M + cyVar.c.b) - ((int) Math.ceil(cyVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int i = qp8.i(gm5Var, 18.0f, measuredWidth);
                    dy dyVar = this.x.c;
                    canvas.translate((i - dyVar.b) - (pm.M(20.0f) * dyVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - pm.M(26.0f), this.f, pm.M(20.0f), pm.M(20.0f));
                this.y.a(canvas);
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

    /* JADX WARN: Removed duplicated region for block: B:50:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0343  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        cy cyVar;
        gm5 gm5Var;
        int i3;
        int M;
        int M2;
        int i4;
        gx gxVar;
        jw jwVar;
        gx gxVar2;
        gx gxVar3;
        bb9 bb9Var;
        ate ateVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        cy cyVar2 = this.x;
        int i5 = 1;
        if (cyVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (cyVar2.j == 0 && cyVar2.c.e == 0) ? pm.M(10.0f) : 0;
            this.h = 0;
            dy dyVar = this.x.c;
            int i7 = dyVar.c;
            gm5 gm5Var2 = this.a;
            if (i7 != size2 || dyVar.d != oia.V0) {
                dyVar.c = size2;
                dyVar.d = oia.V0;
                dyVar.b = 0;
                int size3 = dyVar.a.size();
                int i8 = 0;
                while (true) {
                    cyVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    cy cyVar3 = (cy) cyVar.c.a.get(i8);
                    String str = cyVar3.f;
                    if (str != null) {
                        gm5 gm5Var3 = gm5Var2;
                        gx m = l.m(gm5Var3, this, str, null, qp8.i(gm5Var2, 54.0f, size2), this.f, this.x, this.b);
                        gm5Var2 = gm5Var3;
                        cyVar3.i = m;
                        dy dyVar2 = this.x.c;
                        dyVar2.b = Math.max(dyVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                dy dyVar3 = cyVar.c;
                dyVar3.b = Math.max(dyVar3.b, (int) Math.ceil(l.s1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    gm5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(ave.Ql, ave.t5, ave.e7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(pm.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            iy iyVar = this.b;
            if (iyVar == null || !iyVar.K) {
                gm5Var2.getClass();
                int M3 = pm.M((this.y == null ? 0 : 26) + 24);
                dy dyVar4 = this.x.c;
                this.e = dd8.x(20.0f, dyVar4.e, M3 + dyVar4.b);
            } else {
                gm5Var2.getClass();
                this.e = pm.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int i9 = qp8.i(gm5Var2, 18.0f, size2) - this.e;
            if (iyVar != null && iyVar.K) {
                int M4 = pm.M(6.0f);
                dy dyVar5 = this.x.c;
                i9 -= (pm.M(20.0f) * dyVar5.e) + (M4 + dyVar5.b);
            }
            cy cyVar4 = this.x;
            gm5 gm5Var4 = gm5Var2;
            urc urcVar = cyVar4.e;
            if (urcVar != null) {
                gm5Var = gm5Var4;
                gx n = l.n(this.a, this, null, urcVar, i9, 0, cyVar4, (iyVar == null || !iyVar.K) ? Layout.Alignment.ALIGN_NORMAL : o3b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    gx gxVar4 = this.x.i;
                    if (gxVar4 != null && gxVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = pm.M(8.0f) + this.c.d.getHeight();
                    if (c50.g(1, this.x.c.a) == this.x) {
                        M += pm.M(8.0f);
                    }
                    cy cyVar5 = this.x;
                    i5 = (cyVar5.j == 0 || cyVar5.c.e != 0) ? M : pm.M(10.0f) + M;
                    gxVar3 = this.c;
                    if (gxVar3 != null) {
                        gxVar3.s = this.e;
                        gxVar3.w = this.f;
                        gx gxVar5 = this.x.i;
                        if (gxVar5 != null) {
                            gxVar3.y = gxVar5.d.getText();
                        }
                    }
                    bb9Var = this.d;
                    if (bb9Var != null && (bb9Var.a instanceof zse) && (ateVar = ((l) gm5Var).T0) != null) {
                        ArrayList arrayList = ateVar.A0;
                        arrayList.clear();
                        ((zse) this.d.a).f(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            kte kteVar = (kte) obj;
                            if (kteVar instanceof gx) {
                                gx gxVar6 = (gx) kteVar;
                                gxVar6.s += this.n;
                                gxVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (c50.g(1, this.x.c.a) == this.x) {
                }
                cy cyVar52 = this.x;
                if (cyVar52.j == 0) {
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
                    while (i6 < size) {
                    }
                }
            } else {
                gm5Var = gm5Var4;
                wjc wjcVar = cyVar4.d;
                if (wjcVar != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    bb9 bb9Var2 = this.d;
                    if (bb9Var2 != null) {
                        View view = bb9Var2.a;
                        if (view instanceof jw) {
                            this.r = i11 - pm.M(8.0f);
                            if (iyVar == null || !iyVar.K) {
                                this.n -= pm.M(18.0f);
                            }
                            i9 += pm.M(18.0f);
                            i4 = 0 - pm.M(8.0f);
                        } else {
                            if ((view instanceof dw) || (view instanceof ww) || (view instanceof ax) || (view instanceof xw)) {
                                if (iyVar == null || !iyVar.K) {
                                    this.n = i10 - pm.M(18.0f);
                                }
                                M2 = pm.M(18.0f);
                            } else if (l.I(wjcVar)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - pm.M(8.0f);
                                i9 = size2;
                            } else {
                                if (this.d.a instanceof zw) {
                                    this.n -= pm.M(18.0f);
                                    M2 = pm.M(36.0f);
                                }
                                i4 = 0;
                            }
                            i9 += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof jw) && (gxVar = this.x.i) != null && gxVar.d.getLineCount() > 0 && (gxVar2 = (jwVar = (jw) this.d.a).c) != null && gxVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - jwVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof mkc) {
                            this.w = true;
                            this.r = 0;
                            i4 -= pm.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof iw) {
                                this.w = ((iw) view2).w;
                            } else if (view2 instanceof fw) {
                                this.w = ((fw) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + pm.M(8.0f);
                    if (c50.g(1, this.x.c.a) == this.x) {
                    }
                    cy cyVar522 = this.x;
                    if (cyVar522.j == 0) {
                    }
                    gxVar3 = this.c;
                    if (gxVar3 != null) {
                    }
                    bb9Var = this.d;
                    if (bb9Var != null) {
                    }
                }
                M = 0;
                if (c50.g(1, this.x.c.a) == this.x) {
                }
                cy cyVar5222 = this.x;
                if (cyVar5222.j == 0) {
                }
                gxVar3 = this.c;
                if (gxVar3 != null) {
                }
                bb9Var = this.d;
                if (bb9Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i5);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(cy cyVar) {
        cy cyVar2 = this.x;
        iy iyVar = this.b;
        if (cyVar2 != cyVar) {
            this.x = cyVar;
            bb9 bb9Var = this.d;
            if (bb9Var != null) {
                removeView(bb9Var.a);
                this.d = null;
            }
            wjc wjcVar = this.x.d;
            if (wjcVar != null && iyVar != null) {
                int I = iy.I(wjcVar);
                this.s = I;
                rc9 x = iyVar.x(this, I);
                this.d = (bb9) x;
                addView(x.a);
            }
        }
        wjc wjcVar2 = this.x.d;
        if (wjcVar2 != null && iyVar != null) {
            iyVar.H(this.s, this.d, wjcVar2, 0, 0, false);
        }
        requestLayout();
    }
}
