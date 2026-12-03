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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mv extends ViewGroup implements xrb, pw {
    public final rm5 a;
    public final px b;
    public nw c;
    public vb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public jx x;
    public CheckBoxBase y;

    public mv(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.a = rm5Var;
        this.b = pxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        jx jxVar = this.x;
        if ((jxVar != null ? jxVar.i : null) == null) {
            return 0;
        }
        rm5 rm5Var = this.a;
        px pxVar = this.b;
        if (pxVar == null || !pxVar.H) {
            rm5Var.getClass();
            return cn9.y(20.0f, this.x.c.e, (ol.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = np8.h(rm5Var, 18.0f, getMeasuredWidth());
        kx kxVar = this.x.c;
        return (h - kxVar.b) - (ol.M(20.0f) * kxVar.e);
    }

    @Override // pw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = ol.M(18.0f);
        jx jxVar = this.x;
        int min = (jxVar == null || jxVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        nw nwVar = this.c;
        if (nwVar != null) {
            min = Math.min(min, (nwVar.m() + nwVar.s) - M);
        }
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            KeyEvent.Callback callback = vb9Var.a;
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
        jx jxVar = this.x;
        int max = (jxVar == null || jxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        nw nwVar = this.c;
        if (nwVar != null) {
            max = Math.max(max, nwVar.n() + nwVar.s + M);
        }
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            KeyEvent.Callback callback = vb9Var.a;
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
            return np8.C(this.a, 18.0f, nwVar.o() + nwVar.s);
        }
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            KeyEvent.Callback callback = vb9Var.a;
            if ((callback instanceof pw) && (lastLineBoundRight = ((pw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return np8.a(this);
    }

    @Override // android.view.View, fsb
    public final void invalidate() {
        super.invalidate();
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            vb9Var.a.invalidate();
        }
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            KeyEvent.Callback callback = vb9Var.a;
            if (callback instanceof xrb) {
                ((xrb) callback).k(arrayList);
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
            rm5 rm5Var = this.a;
            if (nwVar != null) {
                canvas.save();
                px pxVar = this.b;
                if (pxVar == null || !pxVar.H) {
                    rm5Var.getClass();
                    int M = ol.M(18.0f);
                    jx jxVar = this.x;
                    canvas.translate(cn9.y(20.0f, this.x.c.e, (M + jxVar.c.b) - ((int) Math.ceil(jxVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int h = np8.h(rm5Var, 18.0f, measuredWidth);
                    kx kxVar = this.x.c;
                    canvas.translate((h - kxVar.b) - (ol.M(20.0f) * kxVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - ol.M(26.0f), this.f, ol.M(20.0f), ol.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(rm5Var, canvas, this, 0);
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
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            View view = vb9Var.a;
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
        jx jxVar;
        rm5 rm5Var;
        int i3;
        int M;
        int M2;
        int i4;
        nw nwVar;
        nv nvVar;
        nw nwVar2;
        nw nwVar3;
        vb9 vb9Var;
        yrb yrbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        jx jxVar2 = this.x;
        int i5 = 1;
        if (jxVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (jxVar2.j == 0 && jxVar2.c.e == 0) ? ol.M(10.0f) : 0;
            this.h = 0;
            kx kxVar = this.x.c;
            int i7 = kxVar.c;
            rm5 rm5Var2 = this.a;
            if (i7 != size2 || kxVar.d != lka.U0) {
                kxVar.c = size2;
                kxVar.d = lka.U0;
                kxVar.b = 0;
                int size3 = kxVar.a.size();
                int i8 = 0;
                while (true) {
                    jxVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    jx jxVar3 = (jx) jxVar.c.a.get(i8);
                    String str = jxVar3.f;
                    if (str != null) {
                        rm5 rm5Var3 = rm5Var2;
                        nw m = o.m(rm5Var3, this, str, null, np8.h(rm5Var2, 54.0f, size2), this.f, this.x, this.b);
                        rm5Var2 = rm5Var3;
                        jxVar3.i = m;
                        kx kxVar2 = this.x.c;
                        kxVar2.b = Math.max(kxVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                kx kxVar3 = jxVar.c;
                kxVar3.b = Math.max(kxVar3.b, (int) Math.ceil(o.p1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    rm5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(wtb.Yl, wtb.z5, wtb.k7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(ol.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            px pxVar = this.b;
            if (pxVar == null || !pxVar.H) {
                rm5Var2.getClass();
                int M3 = ol.M((this.y == null ? 0 : 26) + 24);
                kx kxVar4 = this.x.c;
                this.e = cn9.y(20.0f, kxVar4.e, M3 + kxVar4.b);
            } else {
                rm5Var2.getClass();
                this.e = ol.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int h = np8.h(rm5Var2, 18.0f, size2) - this.e;
            if (pxVar != null && pxVar.H) {
                int M4 = ol.M(6.0f);
                kx kxVar5 = this.x.c;
                h -= (ol.M(20.0f) * kxVar5.e) + (M4 + kxVar5.b);
            }
            jx jxVar4 = this.x;
            rm5 rm5Var4 = rm5Var2;
            TL_iv.RichText richText = jxVar4.e;
            if (richText != null) {
                rm5Var = rm5Var4;
                nw n = o.n(this.a, this, null, richText, h, 0, jxVar4, (pxVar == null || !pxVar.H) ? Layout.Alignment.ALIGN_NORMAL : f6b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    nw nwVar4 = this.x.i;
                    if (nwVar4 != null && nwVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = ol.M(8.0f) + this.c.d.getHeight();
                    if (z00.g(1, this.x.c.a) == this.x) {
                        M += ol.M(8.0f);
                    }
                    jx jxVar5 = this.x;
                    i5 = (jxVar5.j == 0 || jxVar5.c.e != 0) ? M : ol.M(10.0f) + M;
                    nwVar3 = this.c;
                    if (nwVar3 != null) {
                        nwVar3.s = this.e;
                        nwVar3.w = this.f;
                        nw nwVar5 = this.x.i;
                        if (nwVar5 != null) {
                            nwVar3.y = nwVar5.d.getText();
                        }
                    }
                    vb9Var = this.d;
                    if (vb9Var != null && (vb9Var.a instanceof xrb) && (yrbVar = ((o) rm5Var).Q0) != null) {
                        ArrayList arrayList = yrbVar.A0;
                        arrayList.clear();
                        ((xrb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            isb isbVar = (isb) obj;
                            if (isbVar instanceof nw) {
                                nw nwVar6 = (nw) isbVar;
                                nwVar6.s += this.n;
                                nwVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (z00.g(1, this.x.c.a) == this.x) {
                }
                jx jxVar52 = this.x;
                if (jxVar52.j == 0) {
                }
                nwVar3 = this.c;
                if (nwVar3 != null) {
                }
                vb9Var = this.d;
                if (vb9Var != null) {
                    ArrayList arrayList2 = yrbVar.A0;
                    arrayList2.clear();
                    ((xrb) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                rm5Var = rm5Var4;
                TL_iv.PageBlock pageBlock = jxVar4.d;
                if (pageBlock != null) {
                    int i9 = this.e;
                    this.n = i9;
                    int i10 = this.f;
                    this.r = i10;
                    vb9 vb9Var2 = this.d;
                    if (vb9Var2 != null) {
                        View view = vb9Var2.a;
                        if (view instanceof nv) {
                            this.r = i10 - ol.M(8.0f);
                            if (pxVar == null || !pxVar.H) {
                                this.n -= ol.M(18.0f);
                            }
                            h += ol.M(18.0f);
                            i4 = 0 - ol.M(8.0f);
                        } else {
                            if ((view instanceof hv) || (view instanceof cw) || (view instanceof hw) || (view instanceof dw)) {
                                if (pxVar == null || !pxVar.H) {
                                    this.n = i9 - ol.M(18.0f);
                                }
                                M2 = ol.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - ol.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof gw) {
                                    this.n -= ol.M(18.0f);
                                    M2 = ol.M(36.0f);
                                }
                                i4 = 0;
                            }
                            h += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof nv) && (nwVar = this.x.i) != null && nwVar.d.getLineCount() > 0 && (nwVar2 = (nvVar = (nv) this.d.a).c) != null && nwVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - nvVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= ol.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof mv) {
                                this.w = ((mv) view2).w;
                            } else if (view2 instanceof jv) {
                                this.w = ((jv) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + ol.M(8.0f);
                    if (z00.g(1, this.x.c.a) == this.x) {
                    }
                    jx jxVar522 = this.x;
                    if (jxVar522.j == 0) {
                    }
                    nwVar3 = this.c;
                    if (nwVar3 != null) {
                    }
                    vb9Var = this.d;
                    if (vb9Var != null) {
                    }
                }
                M = 0;
                if (z00.g(1, this.x.c.a) == this.x) {
                }
                jx jxVar5222 = this.x;
                if (jxVar5222.j == 0) {
                }
                nwVar3 = this.c;
                if (nwVar3 != null) {
                }
                vb9Var = this.d;
                if (vb9Var != null) {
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

    public void setBlock(jx jxVar) {
        jx jxVar2 = this.x;
        px pxVar = this.b;
        if (jxVar2 != jxVar) {
            this.x = jxVar;
            vb9 vb9Var = this.d;
            if (vb9Var != null) {
                removeView(vb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && pxVar != null) {
                int I = px.I(pageBlock);
                this.s = I;
                od9 x = pxVar.x(this, I);
                this.d = (vb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && pxVar != null) {
            pxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
