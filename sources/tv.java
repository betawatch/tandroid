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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tv extends ViewGroup implements kub, zw {
    public CheckBoxBase E;
    public final jo5 a;
    public final zx b;
    public xw c;
    public ie9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public rx x;
    public boolean y;

    public tv(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        rx rxVar = this.x;
        if ((rxVar != null ? rxVar.i : null) == null) {
            return 0;
        }
        jo5 jo5Var = this.a;
        zx zxVar = this.b;
        if (zxVar == null || !zxVar.H) {
            jo5Var.getClass();
            return gp9.y(12.0f, this.x.c.f, (am.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = zr8.h(jo5Var, 15.0f, getMeasuredWidth());
        sx sxVar = this.x.c;
        return (h - sxVar.c) - (am.M(12.0f) * sxVar.f);
    }

    @Override // zw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = am.M(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - am.M(26.0f)) - M) : Integer.MAX_VALUE;
        rx rxVar = this.x;
        if (rxVar != null && rxVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        xw xwVar = this.c;
        if (xwVar != null) {
            min = Math.min(min, (xwVar.m() + xwVar.s) - M);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if ((callback instanceof zw) && (boundLeft = ((zw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // zw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = am.M(18.0f);
        rx rxVar = this.x;
        int max = (rxVar == null || rxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        xw xwVar = this.c;
        if (xwVar != null) {
            max = Math.max(max, xwVar.n() + xwVar.s + M);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if ((callback instanceof zw) && (boundRight = ((zw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // zw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        xw xwVar = this.c;
        if (xwVar != null) {
            return zr8.C(this.a, 18.0f, xwVar.o() + xwVar.s);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if ((callback instanceof zw) && (lastLineBoundRight = ((zw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zr8.a(this);
    }

    @Override // android.view.View, sub
    public final void invalidate() {
        super.invalidate();
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            ie9Var.a.invalidate();
        }
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if (callback instanceof kub) {
                ((kub) callback).j(arrayList);
            }
        }
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            xw xwVar = this.x.i;
            jo5 jo5Var = this.a;
            if (xwVar != null) {
                canvas.save();
                zx zxVar = this.b;
                if (zxVar == null || !zxVar.H) {
                    jo5Var.getClass();
                    int M = am.M(15.0f);
                    rx rxVar = this.x;
                    canvas.translate(gp9.y(12.0f, this.x.c.f, (M + rxVar.c.c) - ((int) Math.ceil(rxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? am.M(1.0f) : 0));
                } else {
                    int h = zr8.h(jo5Var, 15.0f, measuredWidth);
                    sx sxVar = this.x.c;
                    canvas.translate((h - sxVar.c) - (am.M(12.0f) * sxVar.f), (this.f + this.h) - (this.y ? am.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - am.M(26.0f), this.f, am.M(20.0f), am.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(jo5Var, canvas, this, 0);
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
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, xwVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            View view = ie9Var.a;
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
        jo5 jo5Var;
        int i4;
        int M;
        int M2;
        int i5;
        xw xwVar;
        xv xvVar;
        xw xwVar2;
        xw xwVar3;
        ie9 ie9Var;
        lub lubVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        rx rxVar = this.x;
        int i6 = 1;
        if (rxVar != null) {
            this.c = null;
            int i7 = rxVar.j;
            jo5 jo5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && rxVar.c.f == 0) {
                jo5Var2.getClass();
                i3 = am.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            sx sxVar = this.x.c;
            if (sxVar.d != size2 || sxVar.e != uma.U0) {
                sxVar.d = size2;
                sxVar.e = uma.U0;
                sxVar.c = 0;
                int size3 = sxVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    rx rxVar2 = (rx) this.x.c.b.get(i9);
                    String str = rxVar2.f;
                    if (str != null) {
                        if (rxVar2.a && "•".equalsIgnoreCase(str)) {
                            rxVar2.i = null;
                        } else {
                            jo5 jo5Var3 = jo5Var2;
                            xw m = o.m(jo5Var3, this, rxVar2.f, null, zr8.h(jo5Var2, 54.0f, size2), this.f, this.x, this.b);
                            jo5Var2 = jo5Var3;
                            rxVar2.i = m;
                            sx sxVar2 = this.x.c;
                            sxVar2.c = Math.max(sxVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    sx sxVar3 = this.x.c;
                    sxVar3.c = Math.max(sxVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            rx rxVar3 = this.x;
            this.y = !rxVar3.c.a.ordered;
            if (rxVar3.a) {
                if (this.E == null) {
                    jo5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(jwb.Wl, jwb.z5, jwb.k7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(am.M(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            zx zxVar = this.b;
            if (zxVar == null || !zxVar.H) {
                jo5Var2.getClass();
                int M3 = am.M((this.E == null ? 0 : 26) + 24);
                sx sxVar4 = this.x.c;
                this.e = gp9.y(12.0f, sxVar4.f, M3 + sxVar4.c);
            } else {
                jo5Var2.getClass();
                this.e = am.M(18 + (this.E == null ? 0 : 26));
            }
            int h = zr8.h(jo5Var2, 18.0f, size2) - this.e;
            if (zxVar != null && zxVar.H) {
                int M4 = am.M(6.0f);
                sx sxVar5 = this.x.c;
                h -= (am.M(12.0f) * sxVar5.f) + (M4 + sxVar5.c);
            }
            rx rxVar4 = this.x;
            jo5 jo5Var4 = jo5Var2;
            TL_iv.RichText richText = rxVar4.e;
            if (richText != null) {
                jo5Var = jo5Var4;
                xw n = o.n(this.a, this, null, richText, h, 0, rxVar4, (zxVar == null || !zxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    xw xwVar4 = this.x.i;
                    if (xwVar4 != null && xwVar4.d.getLineCount() > 0) {
                        this.h = (am.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = am.M(8.0f) + this.c.d.getHeight();
                    if (j10.g(1, this.x.c.b) == this.x) {
                        M += am.M(8.0f);
                    }
                    rx rxVar5 = this.x;
                    i6 = (rxVar5.j == 0 || rxVar5.c.f != 0) ? M : am.M(10.0f) + M;
                    xwVar3 = this.c;
                    if (xwVar3 != null) {
                        xwVar3.s = this.e;
                        xwVar3.w = this.f;
                    }
                    ie9Var = this.d;
                    if (ie9Var != null && (ie9Var.a instanceof kub) && (lubVar = ((o) jo5Var).Q0) != null) {
                        ArrayList arrayList = lubVar.A0;
                        arrayList.clear();
                        ((kub) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            vub vubVar = (vub) obj;
                            if (vubVar instanceof xw) {
                                xw xwVar5 = (xw) vubVar;
                                xwVar5.s += this.n;
                                xwVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (j10.g(1, this.x.c.b) == this.x) {
                }
                rx rxVar52 = this.x;
                if (rxVar52.j == 0) {
                }
                xwVar3 = this.c;
                if (xwVar3 != null) {
                }
                ie9Var = this.d;
                if (ie9Var != null) {
                    ArrayList arrayList2 = lubVar.A0;
                    arrayList2.clear();
                    ((kub) this.d.a).j(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                jo5Var = jo5Var4;
                TL_iv.PageBlock pageBlock = rxVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    ie9 ie9Var2 = this.d;
                    if (ie9Var2 != null) {
                        View view = ie9Var2.a;
                        if (view instanceof xv) {
                            this.r = i11 - am.M(8.0f);
                            if (zxVar == null || !zxVar.H) {
                                this.n -= am.M(18.0f);
                            }
                            h += am.M(18.0f);
                            i5 = 0 - am.M(8.0f);
                        } else {
                            if ((view instanceof rv) || (view instanceof mw) || (view instanceof rw) || (view instanceof nw)) {
                                if (zxVar == null || !zxVar.H) {
                                    this.n = i10 - am.M(18.0f);
                                }
                                M2 = am.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                rx rxVar6 = this.x;
                                i5 = ((rxVar6.j == 0 && rxVar6.c.f == 0) ? 0 - am.M(10.0f) : 0) - am.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof qw) {
                                    this.n -= am.M(18.0f);
                                    M2 = am.M(36.0f);
                                }
                                i5 = 0;
                            }
                            h += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof xv) && (xwVar = this.x.i) != null && xwVar.d.getLineCount() > 0 && (xwVar2 = (xvVar = (xv) this.d.a).c) != null && xwVar2.d.getLineCount() > 0) {
                            this.h = (am.M(2.5f) + this.x.i.d.getLineAscent(0)) - xvVar.c.d.getLineAscent(0);
                        }
                        rx rxVar7 = this.x;
                        if (rxVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (rxVar7.j == 0 && rxVar7.c.f == 0) {
                                i5 -= am.M(10.0f);
                            }
                            i5 -= am.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof wv) {
                                this.s = ((wv) view2).w;
                            } else if (view2 instanceof tv) {
                                this.s = ((tv) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - am.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + am.M(8.0f);
                    if (j10.g(1, this.x.c.b) == this.x) {
                    }
                    rx rxVar522 = this.x;
                    if (rxVar522.j == 0) {
                    }
                    xwVar3 = this.c;
                    if (xwVar3 != null) {
                    }
                    ie9Var = this.d;
                    if (ie9Var != null) {
                    }
                }
                M = 0;
                if (j10.g(1, this.x.c.b) == this.x) {
                }
                rx rxVar5222 = this.x;
                if (rxVar5222.j == 0) {
                }
                xwVar3 = this.c;
                if (xwVar3 != null) {
                }
                ie9Var = this.d;
                if (ie9Var != null) {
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

    public void setBlock(rx rxVar) {
        rx rxVar2 = this.x;
        zx zxVar = this.b;
        if (rxVar2 != rxVar) {
            this.x = rxVar;
            ie9 ie9Var = this.d;
            if (ie9Var != null) {
                removeView(ie9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && zxVar != null) {
                int I = zx.I(pageBlock);
                this.w = I;
                zf9 x = zxVar.x(this, I);
                this.d = (ie9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && zxVar != null) {
            zxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
