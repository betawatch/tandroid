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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class av extends ViewGroup implements pob, dw {
    public final wj5 a;
    public final dx b;
    public bw c;
    public v89 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public xw x;
    public CheckBoxBase y;

    public av(Activity activity, wj5 wj5Var, dx dxVar) {
        super(activity);
        this.a = wj5Var;
        this.b = dxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        xw xwVar = this.x;
        if ((xwVar != null ? xwVar.i : null) == null) {
            return 0;
        }
        wj5 wj5Var = this.a;
        dx dxVar = this.b;
        if (dxVar == null || !dxVar.H) {
            wj5Var.getClass();
            return ck9.y(20.0f, this.x.c.e, (gl.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = km8.h(wj5Var, 18.0f, getMeasuredWidth());
        yw ywVar = this.x.c;
        return (h - ywVar.b) - (gl.M(20.0f) * ywVar.e);
    }

    @Override // dw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = gl.M(18.0f);
        xw xwVar = this.x;
        int min = (xwVar == null || xwVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.k() + a()) - M);
        bw bwVar = this.c;
        if (bwVar != null) {
            min = Math.min(min, (bwVar.k() + bwVar.s) - M);
        }
        v89 v89Var = this.d;
        if (v89Var != null) {
            KeyEvent.Callback callback = v89Var.a;
            if ((callback instanceof dw) && (boundLeft = ((dw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // dw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = gl.M(18.0f);
        xw xwVar = this.x;
        int max = (xwVar == null || xwVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.l() + a() + M);
        bw bwVar = this.c;
        if (bwVar != null) {
            max = Math.max(max, bwVar.l() + bwVar.s + M);
        }
        v89 v89Var = this.d;
        if (v89Var != null) {
            KeyEvent.Callback callback = v89Var.a;
            if ((callback instanceof dw) && (boundRight = ((dw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // dw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        bw bwVar = this.c;
        if (bwVar != null) {
            return km8.C(this.a, 18.0f, bwVar.m() + bwVar.s);
        }
        v89 v89Var = this.d;
        if (v89Var != null) {
            KeyEvent.Callback callback = v89Var.a;
            if ((callback instanceof dw) && (lastLineBoundRight = ((dw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return km8.a(this);
    }

    @Override // android.view.View, xob
    public final void invalidate() {
        super.invalidate();
        v89 v89Var = this.d;
        if (v89Var != null) {
            v89Var.a.invalidate();
        }
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        v89 v89Var = this.d;
        if (v89Var != null) {
            KeyEvent.Callback callback = v89Var.a;
            if (callback instanceof pob) {
                ((pob) callback).k(arrayList);
            }
        }
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            bw bwVar = this.x.i;
            wj5 wj5Var = this.a;
            if (bwVar != null) {
                canvas.save();
                dx dxVar = this.b;
                if (dxVar == null || !dxVar.H) {
                    wj5Var.getClass();
                    int M = gl.M(18.0f);
                    xw xwVar = this.x;
                    canvas.translate(ck9.y(20.0f, this.x.c.e, (M + xwVar.c.b) - ((int) Math.ceil(xwVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int h = km8.h(wj5Var, 18.0f, measuredWidth);
                    yw ywVar = this.x.c;
                    canvas.translate((h - ywVar.b) - (gl.M(20.0f) * ywVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - gl.M(26.0f), this.f, gl.M(20.0f), gl.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(wj5Var, canvas, this, 0);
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
        bw bwVar = this.c;
        if (bwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, bwVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v89 v89Var = this.d;
        if (v89Var != null) {
            View view = v89Var.a;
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
        xw xwVar;
        wj5 wj5Var;
        int i3;
        int M;
        int M2;
        int i4;
        bw bwVar;
        bv bvVar;
        bw bwVar2;
        bw bwVar3;
        v89 v89Var;
        qob qobVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        xw xwVar2 = this.x;
        int i5 = 1;
        if (xwVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (xwVar2.j == 0 && xwVar2.c.e == 0) ? gl.M(10.0f) : 0;
            this.h = 0;
            yw ywVar = this.x.c;
            int i7 = ywVar.c;
            wj5 wj5Var2 = this.a;
            if (i7 != size2 || ywVar.d != kha.V0) {
                ywVar.c = size2;
                ywVar.d = kha.V0;
                ywVar.b = 0;
                int size3 = ywVar.a.size();
                int i8 = 0;
                while (true) {
                    xwVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    xw xwVar3 = (xw) xwVar.c.a.get(i8);
                    String str = xwVar3.f;
                    if (str != null) {
                        wj5 wj5Var3 = wj5Var2;
                        bw m = o.m(wj5Var3, this, str, null, km8.h(wj5Var2, 54.0f, size2), this.f, this.x, this.b);
                        wj5Var2 = wj5Var3;
                        xwVar3.i = m;
                        yw ywVar2 = this.x.c;
                        ywVar2.b = Math.max(ywVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                yw ywVar3 = xwVar.c;
                ywVar3.b = Math.max(ywVar3.b, (int) Math.ceil(o.p1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    wj5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(pqb.Yl, pqb.z5, pqb.k7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(gl.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            dx dxVar = this.b;
            if (dxVar == null || !dxVar.H) {
                wj5Var2.getClass();
                int M3 = gl.M((this.y == null ? 0 : 26) + 24);
                yw ywVar4 = this.x.c;
                this.e = ck9.y(20.0f, ywVar4.e, M3 + ywVar4.b);
            } else {
                wj5Var2.getClass();
                this.e = gl.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int h = km8.h(wj5Var2, 18.0f, size2) - this.e;
            if (dxVar != null && dxVar.H) {
                int M4 = gl.M(6.0f);
                yw ywVar5 = this.x.c;
                h -= (gl.M(20.0f) * ywVar5.e) + (M4 + ywVar5.b);
            }
            xw xwVar4 = this.x;
            wj5 wj5Var4 = wj5Var2;
            TL_iv.RichText richText = xwVar4.e;
            if (richText != null) {
                wj5Var = wj5Var4;
                bw n = o.n(this.a, this, null, richText, h, 0, xwVar4, (dxVar == null || !dxVar.H) ? Layout.Alignment.ALIGN_NORMAL : c3b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    bw bwVar4 = this.x.i;
                    if (bwVar4 != null && bwVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = gl.M(8.0f) + this.c.d.getHeight();
                    if (b00.g(1, this.x.c.a) == this.x) {
                        M += gl.M(8.0f);
                    }
                    xw xwVar5 = this.x;
                    i5 = (xwVar5.j == 0 || xwVar5.c.e != 0) ? M : gl.M(10.0f) + M;
                    bwVar3 = this.c;
                    if (bwVar3 != null) {
                        bwVar3.s = this.e;
                        bwVar3.w = this.f;
                        bw bwVar5 = this.x.i;
                        if (bwVar5 != null) {
                            bwVar3.y = bwVar5.d.getText();
                        }
                    }
                    v89Var = this.d;
                    if (v89Var != null && (v89Var.a instanceof pob) && (qobVar = ((o) wj5Var).Q0) != null) {
                        ArrayList arrayList = qobVar.A0;
                        arrayList.clear();
                        ((pob) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            apb apbVar = (apb) obj;
                            if (apbVar instanceof bw) {
                                bw bwVar6 = (bw) apbVar;
                                bwVar6.s += this.n;
                                bwVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (b00.g(1, this.x.c.a) == this.x) {
                }
                xw xwVar52 = this.x;
                if (xwVar52.j == 0) {
                }
                bwVar3 = this.c;
                if (bwVar3 != null) {
                }
                v89Var = this.d;
                if (v89Var != null) {
                    ArrayList arrayList2 = qobVar.A0;
                    arrayList2.clear();
                    ((pob) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                wj5Var = wj5Var4;
                TL_iv.PageBlock pageBlock = xwVar4.d;
                if (pageBlock != null) {
                    int i9 = this.e;
                    this.n = i9;
                    int i10 = this.f;
                    this.r = i10;
                    v89 v89Var2 = this.d;
                    if (v89Var2 != null) {
                        View view = v89Var2.a;
                        if (view instanceof bv) {
                            this.r = i10 - gl.M(8.0f);
                            if (dxVar == null || !dxVar.H) {
                                this.n -= gl.M(18.0f);
                            }
                            h += gl.M(18.0f);
                            i4 = 0 - gl.M(8.0f);
                        } else {
                            if ((view instanceof vu) || (view instanceof qv) || (view instanceof vv) || (view instanceof rv)) {
                                if (dxVar == null || !dxVar.H) {
                                    this.n = i9 - gl.M(18.0f);
                                }
                                M2 = gl.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - gl.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof uv) {
                                    this.n -= gl.M(18.0f);
                                    M2 = gl.M(36.0f);
                                }
                                i4 = 0;
                            }
                            h += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof bv) && (bwVar = this.x.i) != null && bwVar.d.getLineCount() > 0 && (bwVar2 = (bvVar = (bv) this.d.a).c) != null && bwVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - bvVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= gl.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof av) {
                                this.w = ((av) view2).w;
                            } else if (view2 instanceof xu) {
                                this.w = ((xu) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + gl.M(8.0f);
                    if (b00.g(1, this.x.c.a) == this.x) {
                    }
                    xw xwVar522 = this.x;
                    if (xwVar522.j == 0) {
                    }
                    bwVar3 = this.c;
                    if (bwVar3 != null) {
                    }
                    v89Var = this.d;
                    if (v89Var != null) {
                    }
                }
                M = 0;
                if (b00.g(1, this.x.c.a) == this.x) {
                }
                xw xwVar5222 = this.x;
                if (xwVar5222.j == 0) {
                }
                bwVar3 = this.c;
                if (bwVar3 != null) {
                }
                v89Var = this.d;
                if (v89Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i5);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(xw xwVar) {
        xw xwVar2 = this.x;
        dx dxVar = this.b;
        if (xwVar2 != xwVar) {
            this.x = xwVar;
            v89 v89Var = this.d;
            if (v89Var != null) {
                removeView(v89Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dxVar != null) {
                int I = dx.I(pageBlock);
                this.s = I;
                na9 x = dxVar.x(this, I);
                this.d = (v89) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dxVar != null) {
            dxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
