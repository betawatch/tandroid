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
public final class iw extends ViewGroup implements ete, ix {
    public final ik5 a;
    public final hy b;
    public gx c;
    public k79 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public cy x;
    public CheckBoxBase y;

    public iw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = ik5Var;
        this.b = hyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        cy cyVar = this.x;
        if ((cyVar != null ? cyVar.i : null) == null) {
            return 0;
        }
        ik5 ik5Var = this.a;
        hy hyVar = this.b;
        if (hyVar == null || !hyVar.K) {
            ik5Var.getClass();
            return s98.w(20.0f, this.x.c.e, (pm.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = qm8.i(ik5Var, 18.0f, getMeasuredWidth());
        ay ayVar = this.x.c;
        return (i - ayVar.b) - (pm.M(20.0f) * ayVar.e);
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
        cy cyVar = this.x;
        int max = (cyVar == null || cyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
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
                    int M = pm.M(18.0f);
                    cy cyVar = this.x;
                    canvas.translate(s98.w(20.0f, this.x.c.e, (M + cyVar.c.b) - ((int) Math.ceil(cyVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int i = qm8.i(ik5Var, 18.0f, measuredWidth);
                    ay ayVar = this.x.c;
                    canvas.translate((i - ayVar.b) - (pm.M(20.0f) * ayVar.e), this.f + this.h);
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
        ik5 ik5Var;
        int i3;
        int M;
        int M2;
        int i4;
        gx gxVar;
        jw jwVar;
        gx gxVar2;
        gx gxVar3;
        k79 k79Var;
        fte fteVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        cy cyVar2 = this.x;
        int i5 = 1;
        if (cyVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (cyVar2.j == 0 && cyVar2.c.e == 0) ? pm.M(10.0f) : 0;
            this.h = 0;
            ay ayVar = this.x.c;
            int i7 = ayVar.c;
            ik5 ik5Var2 = this.a;
            if (i7 != size2 || ayVar.d != yda.V0) {
                ayVar.c = size2;
                ayVar.d = yda.V0;
                ayVar.b = 0;
                int size3 = ayVar.a.size();
                int i8 = 0;
                while (true) {
                    cyVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    cy cyVar3 = (cy) cyVar.c.a.get(i8);
                    String str = cyVar3.f;
                    if (str != null) {
                        ik5 ik5Var3 = ik5Var2;
                        gx m = l.m(ik5Var3, this, str, null, qm8.i(ik5Var2, 54.0f, size2), this.f, this.x, this.b);
                        ik5Var2 = ik5Var3;
                        cyVar3.i = m;
                        ay ayVar2 = this.x.c;
                        ayVar2.b = Math.max(ayVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                ay ayVar3 = cyVar.c;
                ayVar3.b = Math.max(ayVar3.b, (int) Math.ceil(l.s1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    ik5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(eve.Ql, eve.t5, eve.e7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(pm.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            hy hyVar = this.b;
            if (hyVar == null || !hyVar.K) {
                ik5Var2.getClass();
                int M3 = pm.M((this.y == null ? 0 : 26) + 24);
                ay ayVar4 = this.x.c;
                this.e = s98.w(20.0f, ayVar4.e, M3 + ayVar4.b);
            } else {
                ik5Var2.getClass();
                this.e = pm.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int i9 = qm8.i(ik5Var2, 18.0f, size2) - this.e;
            if (hyVar != null && hyVar.K) {
                int M4 = pm.M(6.0f);
                ay ayVar5 = this.x.c;
                i9 -= (pm.M(20.0f) * ayVar5.e) + (M4 + ayVar5.b);
            }
            cy cyVar4 = this.x;
            ik5 ik5Var4 = ik5Var2;
            qrc qrcVar = cyVar4.e;
            if (qrcVar != null) {
                ik5Var = ik5Var4;
                gx n = l.n(this.a, this, null, qrcVar, i9, 0, cyVar4, (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    gx gxVar4 = this.x.i;
                    if (gxVar4 != null && gxVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = pm.M(8.0f) + this.c.d.getHeight();
                    if (b50.g(1, this.x.c.a) == this.x) {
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
                    k79Var = this.d;
                    if (k79Var != null && (k79Var.a instanceof ete) && (fteVar = ((l) ik5Var).T0) != null) {
                        ArrayList arrayList = fteVar.A0;
                        arrayList.clear();
                        ((ete) this.d.a).i(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            ote oteVar = (ote) obj;
                            if (oteVar instanceof gx) {
                                gx gxVar6 = (gx) oteVar;
                                gxVar6.s += this.n;
                                gxVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (b50.g(1, this.x.c.a) == this.x) {
                }
                cy cyVar52 = this.x;
                if (cyVar52.j == 0) {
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
                    while (i6 < size) {
                    }
                }
            } else {
                ik5Var = ik5Var4;
                oic oicVar = cyVar4.d;
                if (oicVar != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    k79 k79Var2 = this.d;
                    if (k79Var2 != null) {
                        View view = k79Var2.a;
                        if (view instanceof jw) {
                            this.r = i11 - pm.M(8.0f);
                            if (hyVar == null || !hyVar.K) {
                                this.n -= pm.M(18.0f);
                            }
                            i9 += pm.M(18.0f);
                            i4 = 0 - pm.M(8.0f);
                        } else {
                            if ((view instanceof dw) || (view instanceof ww) || (view instanceof ax) || (view instanceof xw)) {
                                if (hyVar == null || !hyVar.K) {
                                    this.n = i10 - pm.M(18.0f);
                                }
                                M2 = pm.M(18.0f);
                            } else if (l.I(oicVar)) {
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
                        if (this.x.d instanceof ejc) {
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
                    if (b50.g(1, this.x.c.a) == this.x) {
                    }
                    cy cyVar522 = this.x;
                    if (cyVar522.j == 0) {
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
                cy cyVar5222 = this.x;
                if (cyVar5222.j == 0) {
                }
                gxVar3 = this.c;
                if (gxVar3 != null) {
                }
                k79Var = this.d;
                if (k79Var != null) {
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
        hy hyVar = this.b;
        if (cyVar2 != cyVar) {
            this.x = cyVar;
            k79 k79Var = this.d;
            if (k79Var != null) {
                removeView(k79Var.a);
                this.d = null;
            }
            oic oicVar = this.x.d;
            if (oicVar != null && hyVar != null) {
                int I = hy.I(oicVar);
                this.s = I;
                z89 x = hyVar.x(this, I);
                this.d = (k79) x;
                addView(x.a);
            }
        }
        oic oicVar2 = this.x.d;
        if (oicVar2 != null && hyVar != null) {
            hyVar.H(this.s, this.d, oicVar2, 0, 0, false);
        }
        requestLayout();
    }
}
