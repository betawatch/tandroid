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
public final class pv extends ViewGroup implements stb, vw {
    public CheckBoxBase E;
    public final gn5 a;
    public final vx b;
    public tw c;
    public md9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public nx x;
    public boolean y;

    public pv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        nx nxVar = this.x;
        if ((nxVar != null ? nxVar.i : null) == null) {
            return 0;
        }
        gn5 gn5Var = this.a;
        vx vxVar = this.b;
        if (vxVar == null || !vxVar.H) {
            gn5Var.getClass();
            return to9.y(12.0f, this.x.c.f, (ul.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = er8.h(gn5Var, 15.0f, getMeasuredWidth());
        ox oxVar = this.x.c;
        return (h - oxVar.c) - (ul.M(12.0f) * oxVar.f);
    }

    @Override // vw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = ul.M(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - ul.M(26.0f)) - M) : Integer.MAX_VALUE;
        nx nxVar = this.x;
        if (nxVar != null && nxVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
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
        nx nxVar = this.x;
        int max = (nxVar == null || nxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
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
                    int M = ul.M(15.0f);
                    nx nxVar = this.x;
                    canvas.translate(to9.y(12.0f, this.x.c.f, (M + nxVar.c.c) - ((int) Math.ceil(nxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? ul.M(1.0f) : 0));
                } else {
                    int h = er8.h(gn5Var, 15.0f, measuredWidth);
                    ox oxVar = this.x.c;
                    canvas.translate((h - oxVar.c) - (ul.M(12.0f) * oxVar.f), (this.f + this.h) - (this.y ? ul.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - ul.M(26.0f), this.f, ul.M(20.0f), ul.M(20.0f));
                this.E.a(canvas);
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
        gn5 gn5Var;
        int i4;
        int M;
        int M2;
        int i5;
        tw twVar;
        tv tvVar;
        tw twVar2;
        tw twVar3;
        md9 md9Var;
        ttb ttbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        nx nxVar = this.x;
        int i6 = 1;
        if (nxVar != null) {
            this.c = null;
            int i7 = nxVar.j;
            gn5 gn5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && nxVar.c.f == 0) {
                gn5Var2.getClass();
                i3 = ul.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            ox oxVar = this.x.c;
            if (oxVar.d != size2 || oxVar.e != fma.U0) {
                oxVar.d = size2;
                oxVar.e = fma.U0;
                oxVar.c = 0;
                int size3 = oxVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    nx nxVar2 = (nx) this.x.c.b.get(i9);
                    String str = nxVar2.f;
                    if (str != null) {
                        if (nxVar2.a && "•".equalsIgnoreCase(str)) {
                            nxVar2.i = null;
                        } else {
                            gn5 gn5Var3 = gn5Var2;
                            tw m = o.m(gn5Var3, this, nxVar2.f, null, er8.h(gn5Var2, 54.0f, size2), this.f, this.x, this.b);
                            gn5Var2 = gn5Var3;
                            nxVar2.i = m;
                            ox oxVar2 = this.x.c;
                            oxVar2.c = Math.max(oxVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    ox oxVar3 = this.x.c;
                    oxVar3.c = Math.max(oxVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            nx nxVar3 = this.x;
            this.y = !nxVar3.c.a.ordered;
            if (nxVar3.a) {
                if (this.E == null) {
                    gn5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(svb.Wl, svb.z5, svb.k7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(ul.M(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            vx vxVar = this.b;
            if (vxVar == null || !vxVar.H) {
                gn5Var2.getClass();
                int M3 = ul.M((this.E == null ? 0 : 26) + 24);
                ox oxVar4 = this.x.c;
                this.e = to9.y(12.0f, oxVar4.f, M3 + oxVar4.c);
            } else {
                gn5Var2.getClass();
                this.e = ul.M(18 + (this.E == null ? 0 : 26));
            }
            int h = er8.h(gn5Var2, 18.0f, size2) - this.e;
            if (vxVar != null && vxVar.H) {
                int M4 = ul.M(6.0f);
                ox oxVar5 = this.x.c;
                h -= (ul.M(12.0f) * oxVar5.f) + (M4 + oxVar5.c);
            }
            nx nxVar4 = this.x;
            gn5 gn5Var4 = gn5Var2;
            TL_iv.RichText richText = nxVar4.e;
            if (richText != null) {
                gn5Var = gn5Var4;
                tw n = o.n(this.a, this, null, richText, h, 0, nxVar4, (vxVar == null || !vxVar.H) ? Layout.Alignment.ALIGN_NORMAL : d8b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    tw twVar4 = this.x.i;
                    if (twVar4 != null && twVar4.d.getLineCount() > 0) {
                        this.h = (ul.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = ul.M(8.0f) + this.c.d.getHeight();
                    if (f10.g(1, this.x.c.b) == this.x) {
                        M += ul.M(8.0f);
                    }
                    nx nxVar5 = this.x;
                    i6 = (nxVar5.j == 0 || nxVar5.c.f != 0) ? M : ul.M(10.0f) + M;
                    twVar3 = this.c;
                    if (twVar3 != null) {
                        twVar3.s = this.e;
                        twVar3.w = this.f;
                    }
                    md9Var = this.d;
                    if (md9Var != null && (md9Var.a instanceof stb) && (ttbVar = ((o) gn5Var).Q0) != null) {
                        ArrayList arrayList = ttbVar.A0;
                        arrayList.clear();
                        ((stb) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            dub dubVar = (dub) obj;
                            if (dubVar instanceof tw) {
                                tw twVar5 = (tw) dubVar;
                                twVar5.s += this.n;
                                twVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (f10.g(1, this.x.c.b) == this.x) {
                }
                nx nxVar52 = this.x;
                if (nxVar52.j == 0) {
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
                    while (i8 < size) {
                    }
                }
            } else {
                gn5Var = gn5Var4;
                TL_iv.PageBlock pageBlock = nxVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    md9 md9Var2 = this.d;
                    if (md9Var2 != null) {
                        View view = md9Var2.a;
                        if (view instanceof tv) {
                            this.r = i11 - ul.M(8.0f);
                            if (vxVar == null || !vxVar.H) {
                                this.n -= ul.M(18.0f);
                            }
                            h += ul.M(18.0f);
                            i5 = 0 - ul.M(8.0f);
                        } else {
                            if ((view instanceof nv) || (view instanceof iw) || (view instanceof nw) || (view instanceof jw)) {
                                if (vxVar == null || !vxVar.H) {
                                    this.n = i10 - ul.M(18.0f);
                                }
                                M2 = ul.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                nx nxVar6 = this.x;
                                i5 = ((nxVar6.j == 0 && nxVar6.c.f == 0) ? 0 - ul.M(10.0f) : 0) - ul.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof mw) {
                                    this.n -= ul.M(18.0f);
                                    M2 = ul.M(36.0f);
                                }
                                i5 = 0;
                            }
                            h += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof tv) && (twVar = this.x.i) != null && twVar.d.getLineCount() > 0 && (twVar2 = (tvVar = (tv) this.d.a).c) != null && twVar2.d.getLineCount() > 0) {
                            this.h = (ul.M(2.5f) + this.x.i.d.getLineAscent(0)) - tvVar.c.d.getLineAscent(0);
                        }
                        nx nxVar7 = this.x;
                        if (nxVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (nxVar7.j == 0 && nxVar7.c.f == 0) {
                                i5 -= ul.M(10.0f);
                            }
                            i5 -= ul.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof sv) {
                                this.s = ((sv) view2).w;
                            } else if (view2 instanceof pv) {
                                this.s = ((pv) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - ul.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + ul.M(8.0f);
                    if (f10.g(1, this.x.c.b) == this.x) {
                    }
                    nx nxVar522 = this.x;
                    if (nxVar522.j == 0) {
                    }
                    twVar3 = this.c;
                    if (twVar3 != null) {
                    }
                    md9Var = this.d;
                    if (md9Var != null) {
                    }
                }
                M = 0;
                if (f10.g(1, this.x.c.b) == this.x) {
                }
                nx nxVar5222 = this.x;
                if (nxVar5222.j == 0) {
                }
                twVar3 = this.c;
                if (twVar3 != null) {
                }
                md9Var = this.d;
                if (md9Var != null) {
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

    public void setBlock(nx nxVar) {
        nx nxVar2 = this.x;
        vx vxVar = this.b;
        if (nxVar2 != nxVar) {
            this.x = nxVar;
            md9 md9Var = this.d;
            if (md9Var != null) {
                removeView(md9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && vxVar != null) {
                int I = vx.I(pageBlock);
                this.w = I;
                ef9 x = vxVar.x(this, I);
                this.d = (md9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && vxVar != null) {
            vxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
