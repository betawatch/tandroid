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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nv extends ViewGroup implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public wb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public kx x;
    public CheckBoxBase y;

    public nv(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.a = tm5Var;
        this.b = qxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        kx kxVar = this.x;
        if ((kxVar != null ? kxVar.i : null) == null) {
            return 0;
        }
        tm5 tm5Var = this.a;
        qx qxVar = this.b;
        if (qxVar == null || !qxVar.H) {
            tm5Var.getClass();
            return ep9.x(20.0f, this.x.c.e, (pl.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = op8.h(tm5Var, 18.0f, getMeasuredWidth());
        lx lxVar = this.x.c;
        return (h - lxVar.b) - (pl.M(20.0f) * lxVar.e);
    }

    @Override // qw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = pl.M(18.0f);
        kx kxVar = this.x;
        int min = (kxVar == null || kxVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        ow owVar = this.c;
        if (owVar != null) {
            min = Math.min(min, (owVar.m() + owVar.s) - M);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            KeyEvent.Callback callback = wb9Var.a;
            if ((callback instanceof qw) && (boundLeft = ((qw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // qw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = pl.M(18.0f);
        kx kxVar = this.x;
        int max = (kxVar == null || kxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        ow owVar = this.c;
        if (owVar != null) {
            max = Math.max(max, owVar.n() + owVar.s + M);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            KeyEvent.Callback callback = wb9Var.a;
            if ((callback instanceof qw) && (boundRight = ((qw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // qw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        ow owVar = this.c;
        if (owVar != null) {
            return op8.C(this.a, 18.0f, owVar.o() + owVar.s);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            KeyEvent.Callback callback = wb9Var.a;
            if ((callback instanceof qw) && (lastLineBoundRight = ((qw) callback).getLastLineBoundRight()) != -1) {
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
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            ow owVar = this.x.i;
            tm5 tm5Var = this.a;
            if (owVar != null) {
                canvas.save();
                qx qxVar = this.b;
                if (qxVar == null || !qxVar.H) {
                    tm5Var.getClass();
                    int M = pl.M(18.0f);
                    kx kxVar = this.x;
                    canvas.translate(ep9.x(20.0f, this.x.c.e, (M + kxVar.c.b) - ((int) Math.ceil(kxVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int h = op8.h(tm5Var, 18.0f, measuredWidth);
                    lx lxVar = this.x.c;
                    canvas.translate((h - lxVar.b) - (pl.M(20.0f) * lxVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - pl.M(26.0f), this.f, pl.M(20.0f), pl.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(tm5Var, canvas, this, 0);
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
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, owVar));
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
        kx kxVar;
        tm5 tm5Var;
        int i3;
        int M;
        int M2;
        int i4;
        ow owVar;
        ov ovVar;
        ow owVar2;
        ow owVar3;
        wb9 wb9Var;
        zrb zrbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        kx kxVar2 = this.x;
        int i5 = 1;
        if (kxVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (kxVar2.j == 0 && kxVar2.c.e == 0) ? pl.M(10.0f) : 0;
            this.h = 0;
            lx lxVar = this.x.c;
            int i7 = lxVar.c;
            tm5 tm5Var2 = this.a;
            if (i7 != size2 || lxVar.d != mka.U0) {
                lxVar.c = size2;
                lxVar.d = mka.U0;
                lxVar.b = 0;
                int size3 = lxVar.a.size();
                int i8 = 0;
                while (true) {
                    kxVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    kx kxVar3 = (kx) kxVar.c.a.get(i8);
                    String str = kxVar3.f;
                    if (str != null) {
                        tm5 tm5Var3 = tm5Var2;
                        ow m = o.m(tm5Var3, this, str, null, op8.h(tm5Var2, 54.0f, size2), this.f, this.x, this.b);
                        tm5Var2 = tm5Var3;
                        kxVar3.i = m;
                        lx lxVar2 = this.x.c;
                        lxVar2.b = Math.max(lxVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                lx lxVar3 = kxVar.c;
                lxVar3.b = Math.max(lxVar3.b, (int) Math.ceil(o.p1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    tm5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(wtb.Yl, wtb.z5, wtb.k7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(pl.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            qx qxVar = this.b;
            if (qxVar == null || !qxVar.H) {
                tm5Var2.getClass();
                int M3 = pl.M((this.y == null ? 0 : 26) + 24);
                lx lxVar4 = this.x.c;
                this.e = ep9.x(20.0f, lxVar4.e, M3 + lxVar4.b);
            } else {
                tm5Var2.getClass();
                this.e = pl.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int h = op8.h(tm5Var2, 18.0f, size2) - this.e;
            if (qxVar != null && qxVar.H) {
                int M4 = pl.M(6.0f);
                lx lxVar5 = this.x.c;
                h -= (pl.M(20.0f) * lxVar5.e) + (M4 + lxVar5.b);
            }
            kx kxVar4 = this.x;
            tm5 tm5Var4 = tm5Var2;
            TL_iv.RichText richText = kxVar4.e;
            if (richText != null) {
                tm5Var = tm5Var4;
                ow n = o.n(this.a, this, null, richText, h, 0, kxVar4, (qxVar == null || !qxVar.H) ? Layout.Alignment.ALIGN_NORMAL : g6b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    ow owVar4 = this.x.i;
                    if (owVar4 != null && owVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = pl.M(8.0f) + this.c.d.getHeight();
                    if (a10.g(1, this.x.c.a) == this.x) {
                        M += pl.M(8.0f);
                    }
                    kx kxVar5 = this.x;
                    i5 = (kxVar5.j == 0 || kxVar5.c.e != 0) ? M : pl.M(10.0f) + M;
                    owVar3 = this.c;
                    if (owVar3 != null) {
                        owVar3.s = this.e;
                        owVar3.w = this.f;
                        ow owVar5 = this.x.i;
                        if (owVar5 != null) {
                            owVar3.y = owVar5.d.getText();
                        }
                    }
                    wb9Var = this.d;
                    if (wb9Var != null && (wb9Var.a instanceof yrb) && (zrbVar = ((o) tm5Var).Q0) != null) {
                        ArrayList arrayList = zrbVar.A0;
                        arrayList.clear();
                        ((yrb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            jsb jsbVar = (jsb) obj;
                            if (jsbVar instanceof ow) {
                                ow owVar6 = (ow) jsbVar;
                                owVar6.s += this.n;
                                owVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (a10.g(1, this.x.c.a) == this.x) {
                }
                kx kxVar52 = this.x;
                if (kxVar52.j == 0) {
                }
                owVar3 = this.c;
                if (owVar3 != null) {
                }
                wb9Var = this.d;
                if (wb9Var != null) {
                    ArrayList arrayList2 = zrbVar.A0;
                    arrayList2.clear();
                    ((yrb) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                tm5Var = tm5Var4;
                TL_iv.PageBlock pageBlock = kxVar4.d;
                if (pageBlock != null) {
                    int i9 = this.e;
                    this.n = i9;
                    int i10 = this.f;
                    this.r = i10;
                    wb9 wb9Var2 = this.d;
                    if (wb9Var2 != null) {
                        View view = wb9Var2.a;
                        if (view instanceof ov) {
                            this.r = i10 - pl.M(8.0f);
                            if (qxVar == null || !qxVar.H) {
                                this.n -= pl.M(18.0f);
                            }
                            h += pl.M(18.0f);
                            i4 = 0 - pl.M(8.0f);
                        } else {
                            if ((view instanceof iv) || (view instanceof dw) || (view instanceof iw) || (view instanceof ew)) {
                                if (qxVar == null || !qxVar.H) {
                                    this.n = i9 - pl.M(18.0f);
                                }
                                M2 = pl.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - pl.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof hw) {
                                    this.n -= pl.M(18.0f);
                                    M2 = pl.M(36.0f);
                                }
                                i4 = 0;
                            }
                            h += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof ov) && (owVar = this.x.i) != null && owVar.d.getLineCount() > 0 && (owVar2 = (ovVar = (ov) this.d.a).c) != null && owVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - ovVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= pl.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof nv) {
                                this.w = ((nv) view2).w;
                            } else if (view2 instanceof kv) {
                                this.w = ((kv) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + pl.M(8.0f);
                    if (a10.g(1, this.x.c.a) == this.x) {
                    }
                    kx kxVar522 = this.x;
                    if (kxVar522.j == 0) {
                    }
                    owVar3 = this.c;
                    if (owVar3 != null) {
                    }
                    wb9Var = this.d;
                    if (wb9Var != null) {
                    }
                }
                M = 0;
                if (a10.g(1, this.x.c.a) == this.x) {
                }
                kx kxVar5222 = this.x;
                if (kxVar5222.j == 0) {
                }
                owVar3 = this.c;
                if (owVar3 != null) {
                }
                wb9Var = this.d;
                if (wb9Var != null) {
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

    public void setBlock(kx kxVar) {
        kx kxVar2 = this.x;
        qx qxVar = this.b;
        if (kxVar2 != kxVar) {
            this.x = kxVar;
            wb9 wb9Var = this.d;
            if (wb9Var != null) {
                removeView(wb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && qxVar != null) {
                int I = qx.I(pageBlock);
                this.s = I;
                pd9 x = qxVar.x(this, I);
                this.d = (wb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && qxVar != null) {
            qxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
