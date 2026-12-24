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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uv extends ViewGroup implements pyb, ax {
    public CheckBoxBase E;
    public final up5 a;
    public final ay b;
    public yw c;
    public lh9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public sx x;
    public boolean y;

    public uv(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.a = up5Var;
        this.b = ayVar;
        setWillNotDraw(false);
    }

    public final int a() {
        sx sxVar = this.x;
        if ((sxVar != null ? sxVar.i : null) == null) {
            return 0;
        }
        up5 up5Var = this.a;
        ay ayVar = this.b;
        if (ayVar == null || !ayVar.H) {
            up5Var.getClass();
            return nu9.y(12.0f, this.x.c.f, (bm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = vu8.i(up5Var, 15.0f, getMeasuredWidth());
        tx txVar = this.x.c;
        return (i - txVar.c) - (bm.M(12.0f) * txVar.f);
    }

    @Override // ax
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = bm.M(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - bm.M(26.0f)) - M) : Integer.MAX_VALUE;
        sx sxVar = this.x;
        if (sxVar != null && sxVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            min = Math.min(min, (ywVar.m() + ywVar.s) - M);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if ((callback instanceof ax) && (boundLeft = ((ax) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // ax
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = bm.M(18.0f);
        sx sxVar = this.x;
        int max = (sxVar == null || sxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        yw ywVar = this.c;
        if (ywVar != null) {
            max = Math.max(max, ywVar.n() + ywVar.s + M);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if ((callback instanceof ax) && (boundRight = ((ax) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // ax
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        yw ywVar = this.c;
        if (ywVar != null) {
            return vu8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if ((callback instanceof ax) && (lastLineBoundRight = ((ax) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vu8.a(this);
    }

    @Override // android.view.View, xyb
    public final void invalidate() {
        super.invalidate();
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            lh9Var.a.invalidate();
        }
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if (callback instanceof pyb) {
                ((pyb) callback).j(arrayList);
            }
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yw ywVar = this.x.i;
            up5 up5Var = this.a;
            if (ywVar != null) {
                canvas.save();
                ay ayVar = this.b;
                if (ayVar == null || !ayVar.H) {
                    up5Var.getClass();
                    int M = bm.M(15.0f);
                    sx sxVar = this.x;
                    canvas.translate(nu9.y(12.0f, this.x.c.f, (M + sxVar.c.c) - ((int) Math.ceil(sxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? bm.M(1.0f) : 0));
                } else {
                    int i = vu8.i(up5Var, 15.0f, measuredWidth);
                    tx txVar = this.x.c;
                    canvas.translate((i - txVar.c) - (bm.M(12.0f) * txVar.f), (this.f + this.h) - (this.y ? bm.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - bm.M(26.0f), this.f, bm.M(20.0f), bm.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(up5Var, canvas, this, 0);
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
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, ywVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            View view = lh9Var.a;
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
        up5 up5Var;
        int i4;
        int M;
        int M2;
        int i5;
        yw ywVar;
        yv yvVar;
        yw ywVar2;
        yw ywVar3;
        lh9 lh9Var;
        qyb qybVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        sx sxVar = this.x;
        int i6 = 1;
        if (sxVar != null) {
            this.c = null;
            int i7 = sxVar.j;
            up5 up5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && sxVar.c.f == 0) {
                up5Var2.getClass();
                i3 = bm.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            tx txVar = this.x.c;
            if (txVar.d != size2 || txVar.e != hqa.W0) {
                txVar.d = size2;
                txVar.e = hqa.W0;
                txVar.c = 0;
                int size3 = txVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    sx sxVar2 = (sx) this.x.c.b.get(i9);
                    String str = sxVar2.f;
                    if (str != null) {
                        if (sxVar2.a && "•".equalsIgnoreCase(str)) {
                            sxVar2.i = null;
                        } else {
                            up5 up5Var3 = up5Var2;
                            yw m = o.m(up5Var3, this, sxVar2.f, null, vu8.i(up5Var2, 54.0f, size2), this.f, this.x, this.b);
                            up5Var2 = up5Var3;
                            sxVar2.i = m;
                            tx txVar2 = this.x.c;
                            txVar2.c = Math.max(txVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    tx txVar3 = this.x.c;
                    txVar3.c = Math.max(txVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            sx sxVar3 = this.x;
            this.y = !sxVar3.c.a.ordered;
            if (sxVar3.a) {
                if (this.E == null) {
                    up5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(p0c.Ql, p0c.t5, p0c.e7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(bm.M(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            ay ayVar = this.b;
            if (ayVar == null || !ayVar.H) {
                up5Var2.getClass();
                int M3 = bm.M((this.E == null ? 0 : 26) + 24);
                tx txVar4 = this.x.c;
                this.e = nu9.y(12.0f, txVar4.f, M3 + txVar4.c);
            } else {
                up5Var2.getClass();
                this.e = bm.M(18 + (this.E == null ? 0 : 26));
            }
            int i10 = vu8.i(up5Var2, 18.0f, size2) - this.e;
            if (ayVar != null && ayVar.H) {
                int M4 = bm.M(6.0f);
                tx txVar5 = this.x.c;
                i10 -= (bm.M(12.0f) * txVar5.f) + (M4 + txVar5.c);
            }
            sx sxVar4 = this.x;
            up5 up5Var4 = up5Var2;
            TL_iv.RichText richText = sxVar4.e;
            if (richText != null) {
                up5Var = up5Var4;
                yw n = o.n(this.a, this, null, richText, i10, 0, sxVar4, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : gcb.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    yw ywVar4 = this.x.i;
                    if (ywVar4 != null && ywVar4.d.getLineCount() > 0) {
                        this.h = (bm.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = bm.M(8.0f) + this.c.d.getHeight();
                    if (o40.h(1, this.x.c.b) == this.x) {
                        M += bm.M(8.0f);
                    }
                    sx sxVar5 = this.x;
                    i6 = (sxVar5.j == 0 || sxVar5.c.f != 0) ? M : bm.M(10.0f) + M;
                    ywVar3 = this.c;
                    if (ywVar3 != null) {
                        ywVar3.s = this.e;
                        ywVar3.w = this.f;
                    }
                    lh9Var = this.d;
                    if (lh9Var != null && (lh9Var.a instanceof pyb) && (qybVar = ((o) up5Var).Q0) != null) {
                        ArrayList arrayList = qybVar.A0;
                        arrayList.clear();
                        ((pyb) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            azb azbVar = (azb) obj;
                            if (azbVar instanceof yw) {
                                yw ywVar5 = (yw) azbVar;
                                ywVar5.s += this.n;
                                ywVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (o40.h(1, this.x.c.b) == this.x) {
                }
                sx sxVar52 = this.x;
                if (sxVar52.j == 0) {
                }
                ywVar3 = this.c;
                if (ywVar3 != null) {
                }
                lh9Var = this.d;
                if (lh9Var != null) {
                    ArrayList arrayList2 = qybVar.A0;
                    arrayList2.clear();
                    ((pyb) this.d.a).j(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                up5Var = up5Var4;
                TL_iv.PageBlock pageBlock = sxVar4.d;
                if (pageBlock != null) {
                    int i11 = this.e;
                    this.n = i11;
                    int i12 = this.f;
                    this.r = i12;
                    lh9 lh9Var2 = this.d;
                    if (lh9Var2 != null) {
                        View view = lh9Var2.a;
                        if (view instanceof yv) {
                            this.r = i12 - bm.M(8.0f);
                            if (ayVar == null || !ayVar.H) {
                                this.n -= bm.M(18.0f);
                            }
                            i10 += bm.M(18.0f);
                            i5 = 0 - bm.M(8.0f);
                        } else {
                            if ((view instanceof sv) || (view instanceof nw) || (view instanceof sw) || (view instanceof ow)) {
                                if (ayVar == null || !ayVar.H) {
                                    this.n = i11 - bm.M(18.0f);
                                }
                                M2 = bm.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                sx sxVar6 = this.x;
                                i5 = ((sxVar6.j == 0 && sxVar6.c.f == 0) ? 0 - bm.M(10.0f) : 0) - bm.M(8.0f);
                                i10 = size2;
                            } else {
                                if (this.d.a instanceof rw) {
                                    this.n -= bm.M(18.0f);
                                    M2 = bm.M(36.0f);
                                }
                                i5 = 0;
                            }
                            i10 += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof yv) && (ywVar = this.x.i) != null && ywVar.d.getLineCount() > 0 && (ywVar2 = (yvVar = (yv) this.d.a).c) != null && ywVar2.d.getLineCount() > 0) {
                            this.h = (bm.M(2.5f) + this.x.i.d.getLineAscent(0)) - yvVar.c.d.getLineAscent(0);
                        }
                        sx sxVar7 = this.x;
                        if (sxVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (sxVar7.j == 0 && sxVar7.c.f == 0) {
                                i5 -= bm.M(10.0f);
                            }
                            i5 -= bm.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof xv) {
                                this.s = ((xv) view2).w;
                            } else if (view2 instanceof uv) {
                                this.s = ((uv) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - bm.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + bm.M(8.0f);
                    if (o40.h(1, this.x.c.b) == this.x) {
                    }
                    sx sxVar522 = this.x;
                    if (sxVar522.j == 0) {
                    }
                    ywVar3 = this.c;
                    if (ywVar3 != null) {
                    }
                    lh9Var = this.d;
                    if (lh9Var != null) {
                    }
                }
                M = 0;
                if (o40.h(1, this.x.c.b) == this.x) {
                }
                sx sxVar5222 = this.x;
                if (sxVar5222.j == 0) {
                }
                ywVar3 = this.c;
                if (ywVar3 != null) {
                }
                lh9Var = this.d;
                if (lh9Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i6);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(sx sxVar) {
        sx sxVar2 = this.x;
        ay ayVar = this.b;
        if (sxVar2 != sxVar) {
            this.x = sxVar;
            lh9 lh9Var = this.d;
            if (lh9Var != null) {
                removeView(lh9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && ayVar != null) {
                int I = ay.I(pageBlock);
                this.w = I;
                cj9 x = ayVar.x(this, I);
                this.d = (lh9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && ayVar != null) {
            ayVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
