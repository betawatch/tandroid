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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sv extends ViewGroup implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public md9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public px x;
    public CheckBoxBase y;

    public sv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        px pxVar = this.x;
        if ((pxVar != null ? pxVar.i : null) == null) {
            return 0;
        }
        gn5 gn5Var = this.a;
        vx vxVar = this.b;
        if (vxVar == null || !vxVar.H) {
            gn5Var.getClass();
            return to9.y(20.0f, this.x.c.e, (ul.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = er8.h(gn5Var, 18.0f, getMeasuredWidth());
        qx qxVar = this.x.c;
        return (h - qxVar.b) - (ul.M(20.0f) * qxVar.e);
    }

    @Override // vw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = ul.M(18.0f);
        px pxVar = this.x;
        int min = (pxVar == null || pxVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        tw twVar = this.c;
        if (twVar != null) {
            min = Math.min(min, (twVar.m() + twVar.s) - M);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            KeyEvent.Callback callback = md9Var.a;
            if ((callback instanceof vw) && (boundLeft = ((vw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // vw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = ul.M(18.0f);
        px pxVar = this.x;
        int max = (pxVar == null || pxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        tw twVar = this.c;
        if (twVar != null) {
            max = Math.max(max, twVar.n() + twVar.s + M);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            KeyEvent.Callback callback = md9Var.a;
            if ((callback instanceof vw) && (boundRight = ((vw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // vw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        tw twVar = this.c;
        if (twVar != null) {
            return er8.C(this.a, 18.0f, twVar.o() + twVar.s);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            KeyEvent.Callback callback = md9Var.a;
            if ((callback instanceof vw) && (lastLineBoundRight = ((vw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return er8.a(this);
    }

    @Override // android.view.View, aub
    public final void invalidate() {
        super.invalidate();
        md9 md9Var = this.d;
        if (md9Var != null) {
            md9Var.a.invalidate();
        }
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        md9 md9Var = this.d;
        if (md9Var != null) {
            KeyEvent.Callback callback = md9Var.a;
            if (callback instanceof stb) {
                ((stb) callback).j(arrayList);
            }
        }
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            tw twVar = this.x.i;
            gn5 gn5Var = this.a;
            if (twVar != null) {
                canvas.save();
                vx vxVar = this.b;
                if (vxVar == null || !vxVar.H) {
                    gn5Var.getClass();
                    int M = ul.M(18.0f);
                    px pxVar = this.x;
                    canvas.translate(to9.y(20.0f, this.x.c.e, (M + pxVar.c.b) - ((int) Math.ceil(pxVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int h = er8.h(gn5Var, 18.0f, measuredWidth);
                    qx qxVar = this.x.c;
                    canvas.translate((h - qxVar.b) - (ul.M(20.0f) * qxVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - ul.M(26.0f), this.f, ul.M(20.0f), ul.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(gn5Var, canvas, this, 0);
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
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, twVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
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
        px pxVar;
        gn5 gn5Var;
        int i3;
        int M;
        int M2;
        int i4;
        tw twVar;
        tv tvVar;
        tw twVar2;
        tw twVar3;
        md9 md9Var;
        ttb ttbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        px pxVar2 = this.x;
        int i5 = 1;
        if (pxVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (pxVar2.j == 0 && pxVar2.c.e == 0) ? ul.M(10.0f) : 0;
            this.h = 0;
            qx qxVar = this.x.c;
            int i7 = qxVar.c;
            gn5 gn5Var2 = this.a;
            if (i7 != size2 || qxVar.d != fma.U0) {
                qxVar.c = size2;
                qxVar.d = fma.U0;
                qxVar.b = 0;
                int size3 = qxVar.a.size();
                int i8 = 0;
                while (true) {
                    pxVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    px pxVar3 = (px) pxVar.c.a.get(i8);
                    String str = pxVar3.f;
                    if (str != null) {
                        gn5 gn5Var3 = gn5Var2;
                        tw m = o.m(gn5Var3, this, str, null, er8.h(gn5Var2, 54.0f, size2), this.f, this.x, this.b);
                        gn5Var2 = gn5Var3;
                        pxVar3.i = m;
                        qx qxVar2 = this.x.c;
                        qxVar2.b = Math.max(qxVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                qx qxVar3 = pxVar.c;
                qxVar3.b = Math.max(qxVar3.b, (int) Math.ceil(o.p1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    gn5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(svb.Wl, svb.z5, svb.k7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(ul.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            vx vxVar = this.b;
            if (vxVar == null || !vxVar.H) {
                gn5Var2.getClass();
                int M3 = ul.M((this.y == null ? 0 : 26) + 24);
                qx qxVar4 = this.x.c;
                this.e = to9.y(20.0f, qxVar4.e, M3 + qxVar4.b);
            } else {
                gn5Var2.getClass();
                this.e = ul.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int h = er8.h(gn5Var2, 18.0f, size2) - this.e;
            if (vxVar != null && vxVar.H) {
                int M4 = ul.M(6.0f);
                qx qxVar5 = this.x.c;
                h -= (ul.M(20.0f) * qxVar5.e) + (M4 + qxVar5.b);
            }
            px pxVar4 = this.x;
            gn5 gn5Var4 = gn5Var2;
            TL_iv.RichText richText = pxVar4.e;
            if (richText != null) {
                gn5Var = gn5Var4;
                tw n = o.n(this.a, this, null, richText, h, 0, pxVar4, (vxVar == null || !vxVar.H) ? Layout.Alignment.ALIGN_NORMAL : d8b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    tw twVar4 = this.x.i;
                    if (twVar4 != null && twVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = ul.M(8.0f) + this.c.d.getHeight();
                    if (f10.g(1, this.x.c.a) == this.x) {
                        M += ul.M(8.0f);
                    }
                    px pxVar5 = this.x;
                    i5 = (pxVar5.j == 0 || pxVar5.c.e != 0) ? M : ul.M(10.0f) + M;
                    twVar3 = this.c;
                    if (twVar3 != null) {
                        twVar3.s = this.e;
                        twVar3.w = this.f;
                        tw twVar5 = this.x.i;
                        if (twVar5 != null) {
                            twVar3.y = twVar5.d.getText();
                        }
                    }
                    md9Var = this.d;
                    if (md9Var != null && (md9Var.a instanceof stb) && (ttbVar = ((o) gn5Var).Q0) != null) {
                        ArrayList arrayList = ttbVar.A0;
                        arrayList.clear();
                        ((stb) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            dub dubVar = (dub) obj;
                            if (dubVar instanceof tw) {
                                tw twVar6 = (tw) dubVar;
                                twVar6.s += this.n;
                                twVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (f10.g(1, this.x.c.a) == this.x) {
                }
                px pxVar52 = this.x;
                if (pxVar52.j == 0) {
                }
                twVar3 = this.c;
                if (twVar3 != null) {
                }
                md9Var = this.d;
                if (md9Var != null) {
                    ArrayList arrayList2 = ttbVar.A0;
                    arrayList2.clear();
                    ((stb) this.d.a).j(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                gn5Var = gn5Var4;
                TL_iv.PageBlock pageBlock = pxVar4.d;
                if (pageBlock != null) {
                    int i9 = this.e;
                    this.n = i9;
                    int i10 = this.f;
                    this.r = i10;
                    md9 md9Var2 = this.d;
                    if (md9Var2 != null) {
                        View view = md9Var2.a;
                        if (view instanceof tv) {
                            this.r = i10 - ul.M(8.0f);
                            if (vxVar == null || !vxVar.H) {
                                this.n -= ul.M(18.0f);
                            }
                            h += ul.M(18.0f);
                            i4 = 0 - ul.M(8.0f);
                        } else {
                            if ((view instanceof nv) || (view instanceof iw) || (view instanceof nw) || (view instanceof jw)) {
                                if (vxVar == null || !vxVar.H) {
                                    this.n = i9 - ul.M(18.0f);
                                }
                                M2 = ul.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - ul.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof mw) {
                                    this.n -= ul.M(18.0f);
                                    M2 = ul.M(36.0f);
                                }
                                i4 = 0;
                            }
                            h += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof tv) && (twVar = this.x.i) != null && twVar.d.getLineCount() > 0 && (twVar2 = (tvVar = (tv) this.d.a).c) != null && twVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - tvVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= ul.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof sv) {
                                this.w = ((sv) view2).w;
                            } else if (view2 instanceof pv) {
                                this.w = ((pv) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + ul.M(8.0f);
                    if (f10.g(1, this.x.c.a) == this.x) {
                    }
                    px pxVar522 = this.x;
                    if (pxVar522.j == 0) {
                    }
                    twVar3 = this.c;
                    if (twVar3 != null) {
                    }
                    md9Var = this.d;
                    if (md9Var != null) {
                    }
                }
                M = 0;
                if (f10.g(1, this.x.c.a) == this.x) {
                }
                px pxVar5222 = this.x;
                if (pxVar5222.j == 0) {
                }
                twVar3 = this.c;
                if (twVar3 != null) {
                }
                md9Var = this.d;
                if (md9Var != null) {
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

    public void setBlock(px pxVar) {
        px pxVar2 = this.x;
        vx vxVar = this.b;
        if (pxVar2 != pxVar) {
            this.x = pxVar;
            md9 md9Var = this.d;
            if (md9Var != null) {
                removeView(md9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && vxVar != null) {
                int I = vx.I(pageBlock);
                this.s = I;
                ef9 x = vxVar.x(this, I);
                this.d = (md9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && vxVar != null) {
            vxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
