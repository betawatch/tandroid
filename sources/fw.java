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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fw extends ViewGroup implements ete, ix {
    public CheckBoxBase H;
    public final ik5 a;
    public final hy b;
    public gx c;
    public k79 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public zx x;
    public boolean y;

    public fw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = ik5Var;
        this.b = hyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        zx zxVar = this.x;
        if ((zxVar != null ? zxVar.i : null) == null) {
            return 0;
        }
        ik5 ik5Var = this.a;
        hy hyVar = this.b;
        if (hyVar == null || !hyVar.K) {
            ik5Var.getClass();
            return s98.w(12.0f, this.x.c.e, (pm.M(15.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = qm8.i(ik5Var, 15.0f, getMeasuredWidth());
        ay ayVar = this.x.c;
        return (i - ayVar.b) - (pm.M(12.0f) * ayVar.e);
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
        k79 k79Var = this.d;
        if (k79Var != null) {
            KeyEvent.Callback callback = k79Var.a;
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
        k79 k79Var = this.d;
        if (k79Var != null) {
            KeyEvent.Callback callback = k79Var.a;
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
            return qm8.D(this.a, 18.0f, gxVar.o() + gxVar.s);
        }
        k79 k79Var = this.d;
        if (k79Var != null) {
            KeyEvent.Callback callback = k79Var.a;
            if ((callback instanceof ix) && (lastLineBoundRight = ((ix) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qm8.a(this);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        k79 k79Var = this.d;
        if (k79Var != null) {
            KeyEvent.Callback callback = k79Var.a;
            if (callback instanceof ete) {
                ((ete) callback).i(arrayList);
            }
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // android.view.View, lte
    public final void invalidate() {
        super.invalidate();
        k79 k79Var = this.d;
        if (k79Var != null) {
            k79Var.a.invalidate();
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
            gxVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            gx gxVar = this.x.i;
            ik5 ik5Var = this.a;
            if (gxVar != null) {
                canvas.save();
                hy hyVar = this.b;
                if (hyVar == null || !hyVar.K) {
                    ik5Var.getClass();
                    int M = pm.M(15.0f);
                    zx zxVar = this.x;
                    canvas.translate(s98.w(12.0f, this.x.c.e, (M + zxVar.c.b) - ((int) Math.ceil(zxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? pm.M(1.0f) : 0));
                } else {
                    int i = qm8.i(ik5Var, 15.0f, measuredWidth);
                    ay ayVar = this.x.c;
                    canvas.translate((i - ayVar.b) - (pm.M(12.0f) * ayVar.e), (this.f + this.h) - (this.y ? pm.M(1.0f) : 0));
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
                l.s(ik5Var, canvas, this, 0);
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
        k79 k79Var = this.d;
        if (k79Var != null) {
            View view = k79Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x038b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        ik5 ik5Var;
        int i4;
        int M;
        int M2;
        int i5;
        gx gxVar;
        jw jwVar;
        gx gxVar2;
        gx gxVar3;
        k79 k79Var;
        fte fteVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        zx zxVar = this.x;
        int i6 = 1;
        if (zxVar != null) {
            this.c = null;
            int i7 = zxVar.j;
            ik5 ik5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && zxVar.c.e == 0) {
                ik5Var2.getClass();
                i3 = pm.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            ay ayVar = this.x.c;
            if (ayVar.c != size2 || ayVar.d != yda.V0) {
                ayVar.c = size2;
                ayVar.d = yda.V0;
                ayVar.b = 0;
                int size3 = ayVar.a.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    zx zxVar2 = (zx) this.x.c.a.get(i9);
                    String str = zxVar2.f;
                    if (str != null) {
                        if (zxVar2.a && "•".equalsIgnoreCase(str)) {
                            zxVar2.i = null;
                        } else {
                            ik5 ik5Var3 = ik5Var2;
                            gx m = l.m(ik5Var3, this, zxVar2.f, null, qm8.i(ik5Var2, 54.0f, size2), this.f, this.x, this.b);
                            ik5Var2 = ik5Var3;
                            zxVar2.i = m;
                            ay ayVar2 = this.x.c;
                            ayVar2.b = Math.max(ayVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (l.s1 != null && !z) {
                    ay ayVar3 = this.x.c;
                    ayVar3.b = Math.max(ayVar3.b, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            this.y = true;
            if (this.x.a) {
                if (this.H == null) {
                    ik5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.H = checkBoxBase;
                    checkBoxBase.h(eve.Ql, eve.t5, eve.e7);
                    this.H.d(10);
                    this.H.k(true);
                    this.H.i(pm.M(5.0f));
                }
                this.H.f(-1, this.x.b, false);
            } else {
                this.H = null;
            }
            hy hyVar = this.b;
            if (hyVar == null || !hyVar.K) {
                ik5Var2.getClass();
                int M3 = pm.M((this.H == null ? 0 : 26) + 24);
                ay ayVar4 = this.x.c;
                this.e = s98.w(12.0f, ayVar4.e, M3 + ayVar4.b);
            } else {
                ik5Var2.getClass();
                this.e = pm.M(18 + (this.H == null ? 0 : 26));
            }
            int i10 = qm8.i(ik5Var2, 18.0f, size2) - this.e;
            if (hyVar != null && hyVar.K) {
                int M4 = pm.M(6.0f);
                ay ayVar5 = this.x.c;
                i10 -= (pm.M(12.0f) * ayVar5.e) + (M4 + ayVar5.b);
            }
            zx zxVar3 = this.x;
            ik5 ik5Var4 = ik5Var2;
            qrc qrcVar = zxVar3.e;
            if (qrcVar != null) {
                ik5Var = ik5Var4;
                gx n = l.n(this.a, this, null, qrcVar, i10, 0, zxVar3, (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    gx gxVar4 = this.x.i;
                    if (gxVar4 != null && gxVar4.d.getLineCount() > 0) {
                        this.h = (pm.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = pm.M(8.0f) + this.c.d.getHeight();
                    if (b50.g(1, this.x.c.a) == this.x) {
                        M += pm.M(8.0f);
                    }
                    zx zxVar4 = this.x;
                    i6 = (zxVar4.j == 0 || zxVar4.c.e != 0) ? M : pm.M(10.0f) + M;
                    gxVar3 = this.c;
                    if (gxVar3 != null) {
                        gxVar3.s = this.e;
                        gxVar3.w = this.f;
                    }
                    k79Var = this.d;
                    if (k79Var != null && (k79Var.a instanceof ete) && (fteVar = ((l) ik5Var).T0) != null) {
                        ArrayList arrayList = fteVar.A0;
                        arrayList.clear();
                        ((ete) this.d.a).i(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            ote oteVar = (ote) obj;
                            if (oteVar instanceof gx) {
                                gx gxVar5 = (gx) oteVar;
                                gxVar5.s += this.n;
                                gxVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (b50.g(1, this.x.c.a) == this.x) {
                }
                zx zxVar42 = this.x;
                if (zxVar42.j == 0) {
                }
                gxVar3 = this.c;
                if (gxVar3 != null) {
                }
                k79Var = this.d;
                if (k79Var != null) {
                    ArrayList arrayList2 = fteVar.A0;
                    arrayList2.clear();
                    ((ete) this.d.a).i(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                ik5Var = ik5Var4;
                oic oicVar = zxVar3.d;
                if (oicVar != null) {
                    int i11 = this.e;
                    this.n = i11;
                    int i12 = this.f;
                    this.r = i12;
                    k79 k79Var2 = this.d;
                    if (k79Var2 != null) {
                        View view = k79Var2.a;
                        if (view instanceof jw) {
                            this.r = i12 - pm.M(8.0f);
                            if (hyVar == null || !hyVar.K) {
                                this.n -= pm.M(18.0f);
                            }
                            i10 += pm.M(18.0f);
                            i5 = 0 - pm.M(8.0f);
                        } else {
                            if ((view instanceof dw) || (view instanceof ww) || (view instanceof ax) || (view instanceof xw)) {
                                if (hyVar == null || !hyVar.K) {
                                    this.n = i11 - pm.M(18.0f);
                                }
                                M2 = pm.M(18.0f);
                            } else if (l.I(oicVar)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                zx zxVar5 = this.x;
                                i5 = ((zxVar5.j == 0 && zxVar5.c.e == 0) ? 0 - pm.M(10.0f) : 0) - pm.M(8.0f);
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
                        zx zxVar6 = this.x;
                        if (zxVar6.d instanceof ejc) {
                            this.s = true;
                            this.r = 0;
                            if (zxVar6.j == 0 && zxVar6.c.e == 0) {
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
                    if (b50.g(1, this.x.c.a) == this.x) {
                    }
                    zx zxVar422 = this.x;
                    if (zxVar422.j == 0) {
                    }
                    gxVar3 = this.c;
                    if (gxVar3 != null) {
                    }
                    k79Var = this.d;
                    if (k79Var != null) {
                    }
                }
                M = 0;
                if (b50.g(1, this.x.c.a) == this.x) {
                }
                zx zxVar4222 = this.x;
                if (zxVar4222.j == 0) {
                }
                gxVar3 = this.c;
                if (gxVar3 != null) {
                }
                k79Var = this.d;
                if (k79Var != null) {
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
        hy hyVar = this.b;
        if (zxVar2 != zxVar) {
            this.x = zxVar;
            k79 k79Var = this.d;
            if (k79Var != null) {
                removeView(k79Var.a);
                this.d = null;
            }
            oic oicVar = this.x.d;
            if (oicVar != null && hyVar != null) {
                int I = hy.I(oicVar);
                this.w = I;
                z89 x = hyVar.x(this, I);
                this.d = (k79) x;
                addView(x.a);
            }
        }
        oic oicVar2 = this.x.d;
        if (oicVar2 != null && hyVar != null) {
            hyVar.H(this.w, this.d, oicVar2, 0, 0, false);
        }
        requestLayout();
    }
}
