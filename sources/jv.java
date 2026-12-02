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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jv extends ViewGroup implements yrb, pw {
    public CheckBoxBase E;
    public final sm5 a;
    public final px b;
    public nw c;
    public wb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public hx x;
    public boolean y;

    public jv(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        hx hxVar = this.x;
        if ((hxVar != null ? hxVar.i : null) == null) {
            return 0;
        }
        sm5 sm5Var = this.a;
        px pxVar = this.b;
        if (pxVar == null || !pxVar.H) {
            sm5Var.getClass();
            return dn9.y(12.0f, this.x.c.f, (ol.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = op8.h(sm5Var, 15.0f, getMeasuredWidth());
        ix ixVar = this.x.c;
        return (h - ixVar.c) - (ol.M(12.0f) * ixVar.f);
    }

    @Override // pw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = ol.M(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - ol.M(26.0f)) - M) : Integer.MAX_VALUE;
        hx hxVar = this.x;
        if (hxVar != null && hxVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        nw nwVar = this.c;
        if (nwVar != null) {
            min = Math.min(min, (nwVar.m() + nwVar.s) - M);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            KeyEvent.Callback callback = wb9Var.a;
            if ((callback instanceof pw) && (boundLeft = ((pw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // pw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = ol.M(18.0f);
        hx hxVar = this.x;
        int max = (hxVar == null || hxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        nw nwVar = this.c;
        if (nwVar != null) {
            max = Math.max(max, nwVar.n() + nwVar.s + M);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            KeyEvent.Callback callback = wb9Var.a;
            if ((callback instanceof pw) && (boundRight = ((pw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // pw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        nw nwVar = this.c;
        if (nwVar != null) {
            return op8.C(this.a, 18.0f, nwVar.o() + nwVar.s);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            KeyEvent.Callback callback = wb9Var.a;
            if ((callback instanceof pw) && (lastLineBoundRight = ((pw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return op8.a(this);
    }

    @Override // android.view.View, gsb
    public final void invalidate() {
        super.invalidate();
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            wb9Var.a.invalidate();
        }
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            KeyEvent.Callback callback = wb9Var.a;
            if (callback instanceof yrb) {
                ((yrb) callback).k(arrayList);
            }
        }
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            nw nwVar = this.x.i;
            sm5 sm5Var = this.a;
            if (nwVar != null) {
                canvas.save();
                px pxVar = this.b;
                if (pxVar == null || !pxVar.H) {
                    sm5Var.getClass();
                    int M = ol.M(15.0f);
                    hx hxVar = this.x;
                    canvas.translate(dn9.y(12.0f, this.x.c.f, (M + hxVar.c.c) - ((int) Math.ceil(hxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? ol.M(1.0f) : 0));
                } else {
                    int h = op8.h(sm5Var, 15.0f, measuredWidth);
                    ix ixVar = this.x.c;
                    canvas.translate((h - ixVar.c) - (ol.M(12.0f) * ixVar.f), (this.f + this.h) - (this.y ? ol.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - ol.M(26.0f), this.f, ol.M(20.0f), ol.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(sm5Var, canvas, this, 0);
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
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, nwVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            View view = wb9Var.a;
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
        sm5 sm5Var;
        int i4;
        int M;
        int M2;
        int i5;
        nw nwVar;
        nv nvVar;
        nw nwVar2;
        nw nwVar3;
        wb9 wb9Var;
        zrb zrbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        hx hxVar = this.x;
        int i6 = 1;
        if (hxVar != null) {
            this.c = null;
            int i7 = hxVar.j;
            sm5 sm5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && hxVar.c.f == 0) {
                sm5Var2.getClass();
                i3 = ol.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            ix ixVar = this.x.c;
            if (ixVar.d != size2 || ixVar.e != mka.U0) {
                ixVar.d = size2;
                ixVar.e = mka.U0;
                ixVar.c = 0;
                int size3 = ixVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    hx hxVar2 = (hx) this.x.c.b.get(i9);
                    String str = hxVar2.f;
                    if (str != null) {
                        if (hxVar2.a && "•".equalsIgnoreCase(str)) {
                            hxVar2.i = null;
                        } else {
                            sm5 sm5Var3 = sm5Var2;
                            nw m = o.m(sm5Var3, this, hxVar2.f, null, op8.h(sm5Var2, 54.0f, size2), this.f, this.x, this.b);
                            sm5Var2 = sm5Var3;
                            hxVar2.i = m;
                            ix ixVar2 = this.x.c;
                            ixVar2.c = Math.max(ixVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    ix ixVar3 = this.x.c;
                    ixVar3.c = Math.max(ixVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            hx hxVar3 = this.x;
            this.y = !hxVar3.c.a.ordered;
            if (hxVar3.a) {
                if (this.E == null) {
                    sm5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(xtb.Yl, xtb.z5, xtb.k7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(ol.M(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            px pxVar = this.b;
            if (pxVar == null || !pxVar.H) {
                sm5Var2.getClass();
                int M3 = ol.M((this.E == null ? 0 : 26) + 24);
                ix ixVar4 = this.x.c;
                this.e = dn9.y(12.0f, ixVar4.f, M3 + ixVar4.c);
            } else {
                sm5Var2.getClass();
                this.e = ol.M(18 + (this.E == null ? 0 : 26));
            }
            int h = op8.h(sm5Var2, 18.0f, size2) - this.e;
            if (pxVar != null && pxVar.H) {
                int M4 = ol.M(6.0f);
                ix ixVar5 = this.x.c;
                h -= (ol.M(12.0f) * ixVar5.f) + (M4 + ixVar5.c);
            }
            hx hxVar4 = this.x;
            sm5 sm5Var4 = sm5Var2;
            TL_iv.RichText richText = hxVar4.e;
            if (richText != null) {
                sm5Var = sm5Var4;
                nw n = o.n(this.a, this, null, richText, h, 0, hxVar4, (pxVar == null || !pxVar.H) ? Layout.Alignment.ALIGN_NORMAL : g6b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    nw nwVar4 = this.x.i;
                    if (nwVar4 != null && nwVar4.d.getLineCount() > 0) {
                        this.h = (ol.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = ol.M(8.0f) + this.c.d.getHeight();
                    if (z00.g(1, this.x.c.b) == this.x) {
                        M += ol.M(8.0f);
                    }
                    hx hxVar5 = this.x;
                    i6 = (hxVar5.j == 0 || hxVar5.c.f != 0) ? M : ol.M(10.0f) + M;
                    nwVar3 = this.c;
                    if (nwVar3 != null) {
                        nwVar3.s = this.e;
                        nwVar3.w = this.f;
                    }
                    wb9Var = this.d;
                    if (wb9Var != null && (wb9Var.a instanceof yrb) && (zrbVar = ((o) sm5Var).Q0) != null) {
                        ArrayList arrayList = zrbVar.A0;
                        arrayList.clear();
                        ((yrb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            jsb jsbVar = (jsb) obj;
                            if (jsbVar instanceof nw) {
                                nw nwVar5 = (nw) jsbVar;
                                nwVar5.s += this.n;
                                nwVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (z00.g(1, this.x.c.b) == this.x) {
                }
                hx hxVar52 = this.x;
                if (hxVar52.j == 0) {
                }
                nwVar3 = this.c;
                if (nwVar3 != null) {
                }
                wb9Var = this.d;
                if (wb9Var != null) {
                    ArrayList arrayList2 = zrbVar.A0;
                    arrayList2.clear();
                    ((yrb) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                sm5Var = sm5Var4;
                TL_iv.PageBlock pageBlock = hxVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    wb9 wb9Var2 = this.d;
                    if (wb9Var2 != null) {
                        View view = wb9Var2.a;
                        if (view instanceof nv) {
                            this.r = i11 - ol.M(8.0f);
                            if (pxVar == null || !pxVar.H) {
                                this.n -= ol.M(18.0f);
                            }
                            h += ol.M(18.0f);
                            i5 = 0 - ol.M(8.0f);
                        } else {
                            if ((view instanceof hv) || (view instanceof cw) || (view instanceof hw) || (view instanceof dw)) {
                                if (pxVar == null || !pxVar.H) {
                                    this.n = i10 - ol.M(18.0f);
                                }
                                M2 = ol.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                hx hxVar6 = this.x;
                                i5 = ((hxVar6.j == 0 && hxVar6.c.f == 0) ? 0 - ol.M(10.0f) : 0) - ol.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof gw) {
                                    this.n -= ol.M(18.0f);
                                    M2 = ol.M(36.0f);
                                }
                                i5 = 0;
                            }
                            h += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof nv) && (nwVar = this.x.i) != null && nwVar.d.getLineCount() > 0 && (nwVar2 = (nvVar = (nv) this.d.a).c) != null && nwVar2.d.getLineCount() > 0) {
                            this.h = (ol.M(2.5f) + this.x.i.d.getLineAscent(0)) - nvVar.c.d.getLineAscent(0);
                        }
                        hx hxVar7 = this.x;
                        if (hxVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (hxVar7.j == 0 && hxVar7.c.f == 0) {
                                i5 -= ol.M(10.0f);
                            }
                            i5 -= ol.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof mv) {
                                this.s = ((mv) view2).w;
                            } else if (view2 instanceof jv) {
                                this.s = ((jv) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - ol.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + ol.M(8.0f);
                    if (z00.g(1, this.x.c.b) == this.x) {
                    }
                    hx hxVar522 = this.x;
                    if (hxVar522.j == 0) {
                    }
                    nwVar3 = this.c;
                    if (nwVar3 != null) {
                    }
                    wb9Var = this.d;
                    if (wb9Var != null) {
                    }
                }
                M = 0;
                if (z00.g(1, this.x.c.b) == this.x) {
                }
                hx hxVar5222 = this.x;
                if (hxVar5222.j == 0) {
                }
                nwVar3 = this.c;
                if (nwVar3 != null) {
                }
                wb9Var = this.d;
                if (wb9Var != null) {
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

    public void setBlock(hx hxVar) {
        hx hxVar2 = this.x;
        px pxVar = this.b;
        if (hxVar2 != hxVar) {
            this.x = hxVar;
            wb9 wb9Var = this.d;
            if (wb9Var != null) {
                removeView(wb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && pxVar != null) {
                int I = px.I(pageBlock);
                this.w = I;
                pd9 x = pxVar.x(this, I);
                this.d = (wb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && pxVar != null) {
            pxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
