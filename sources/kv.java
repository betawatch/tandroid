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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kv extends ViewGroup implements yrb, qw {
    public CheckBoxBase E;
    public final tm5 a;
    public final qx b;
    public ow c;
    public wb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ix x;
    public boolean y;

    public kv(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.a = tm5Var;
        this.b = qxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ix ixVar = this.x;
        if ((ixVar != null ? ixVar.i : null) == null) {
            return 0;
        }
        tm5 tm5Var = this.a;
        qx qxVar = this.b;
        if (qxVar == null || !qxVar.H) {
            tm5Var.getClass();
            return ep9.x(12.0f, this.x.c.f, (pl.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = op8.h(tm5Var, 15.0f, getMeasuredWidth());
        jx jxVar = this.x.c;
        return (h - jxVar.c) - (pl.M(12.0f) * jxVar.f);
    }

    @Override // qw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = pl.M(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - pl.M(26.0f)) - M) : Integer.MAX_VALUE;
        ix ixVar = this.x;
        if (ixVar != null && ixVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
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
        ix ixVar = this.x;
        int max = (ixVar == null || ixVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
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
                    int M = pl.M(15.0f);
                    ix ixVar = this.x;
                    canvas.translate(ep9.x(12.0f, this.x.c.f, (M + ixVar.c.c) - ((int) Math.ceil(ixVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? pl.M(1.0f) : 0));
                } else {
                    int h = op8.h(tm5Var, 15.0f, measuredWidth);
                    jx jxVar = this.x.c;
                    canvas.translate((h - jxVar.c) - (pl.M(12.0f) * jxVar.f), (this.f + this.h) - (this.y ? pl.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - pl.M(26.0f), this.f, pl.M(20.0f), pl.M(20.0f));
                this.E.a(canvas);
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
        tm5 tm5Var;
        int i4;
        int M;
        int M2;
        int i5;
        ow owVar;
        ov ovVar;
        ow owVar2;
        ow owVar3;
        wb9 wb9Var;
        zrb zrbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        ix ixVar = this.x;
        int i6 = 1;
        if (ixVar != null) {
            this.c = null;
            int i7 = ixVar.j;
            tm5 tm5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && ixVar.c.f == 0) {
                tm5Var2.getClass();
                i3 = pl.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            jx jxVar = this.x.c;
            if (jxVar.d != size2 || jxVar.e != mka.U0) {
                jxVar.d = size2;
                jxVar.e = mka.U0;
                jxVar.c = 0;
                int size3 = jxVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    ix ixVar2 = (ix) this.x.c.b.get(i9);
                    String str = ixVar2.f;
                    if (str != null) {
                        if (ixVar2.a && "•".equalsIgnoreCase(str)) {
                            ixVar2.i = null;
                        } else {
                            tm5 tm5Var3 = tm5Var2;
                            ow m = o.m(tm5Var3, this, ixVar2.f, null, op8.h(tm5Var2, 54.0f, size2), this.f, this.x, this.b);
                            tm5Var2 = tm5Var3;
                            ixVar2.i = m;
                            jx jxVar2 = this.x.c;
                            jxVar2.c = Math.max(jxVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    jx jxVar3 = this.x.c;
                    jxVar3.c = Math.max(jxVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            ix ixVar3 = this.x;
            this.y = !ixVar3.c.a.ordered;
            if (ixVar3.a) {
                if (this.E == null) {
                    tm5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(wtb.Yl, wtb.z5, wtb.k7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(pl.M(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            qx qxVar = this.b;
            if (qxVar == null || !qxVar.H) {
                tm5Var2.getClass();
                int M3 = pl.M((this.E == null ? 0 : 26) + 24);
                jx jxVar4 = this.x.c;
                this.e = ep9.x(12.0f, jxVar4.f, M3 + jxVar4.c);
            } else {
                tm5Var2.getClass();
                this.e = pl.M(18 + (this.E == null ? 0 : 26));
            }
            int h = op8.h(tm5Var2, 18.0f, size2) - this.e;
            if (qxVar != null && qxVar.H) {
                int M4 = pl.M(6.0f);
                jx jxVar5 = this.x.c;
                h -= (pl.M(12.0f) * jxVar5.f) + (M4 + jxVar5.c);
            }
            ix ixVar4 = this.x;
            tm5 tm5Var4 = tm5Var2;
            TL_iv.RichText richText = ixVar4.e;
            if (richText != null) {
                tm5Var = tm5Var4;
                ow n = o.n(this.a, this, null, richText, h, 0, ixVar4, (qxVar == null || !qxVar.H) ? Layout.Alignment.ALIGN_NORMAL : g6b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    ow owVar4 = this.x.i;
                    if (owVar4 != null && owVar4.d.getLineCount() > 0) {
                        this.h = (pl.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = pl.M(8.0f) + this.c.d.getHeight();
                    if (a10.g(1, this.x.c.b) == this.x) {
                        M += pl.M(8.0f);
                    }
                    ix ixVar5 = this.x;
                    i6 = (ixVar5.j == 0 || ixVar5.c.f != 0) ? M : pl.M(10.0f) + M;
                    owVar3 = this.c;
                    if (owVar3 != null) {
                        owVar3.s = this.e;
                        owVar3.w = this.f;
                    }
                    wb9Var = this.d;
                    if (wb9Var != null && (wb9Var.a instanceof yrb) && (zrbVar = ((o) tm5Var).Q0) != null) {
                        ArrayList arrayList = zrbVar.A0;
                        arrayList.clear();
                        ((yrb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            jsb jsbVar = (jsb) obj;
                            if (jsbVar instanceof ow) {
                                ow owVar5 = (ow) jsbVar;
                                owVar5.s += this.n;
                                owVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (a10.g(1, this.x.c.b) == this.x) {
                }
                ix ixVar52 = this.x;
                if (ixVar52.j == 0) {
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
                    while (i8 < size) {
                    }
                }
            } else {
                tm5Var = tm5Var4;
                TL_iv.PageBlock pageBlock = ixVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    wb9 wb9Var2 = this.d;
                    if (wb9Var2 != null) {
                        View view = wb9Var2.a;
                        if (view instanceof ov) {
                            this.r = i11 - pl.M(8.0f);
                            if (qxVar == null || !qxVar.H) {
                                this.n -= pl.M(18.0f);
                            }
                            h += pl.M(18.0f);
                            i5 = 0 - pl.M(8.0f);
                        } else {
                            if ((view instanceof iv) || (view instanceof dw) || (view instanceof iw) || (view instanceof ew)) {
                                if (qxVar == null || !qxVar.H) {
                                    this.n = i10 - pl.M(18.0f);
                                }
                                M2 = pl.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                ix ixVar6 = this.x;
                                i5 = ((ixVar6.j == 0 && ixVar6.c.f == 0) ? 0 - pl.M(10.0f) : 0) - pl.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof hw) {
                                    this.n -= pl.M(18.0f);
                                    M2 = pl.M(36.0f);
                                }
                                i5 = 0;
                            }
                            h += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof ov) && (owVar = this.x.i) != null && owVar.d.getLineCount() > 0 && (owVar2 = (ovVar = (ov) this.d.a).c) != null && owVar2.d.getLineCount() > 0) {
                            this.h = (pl.M(2.5f) + this.x.i.d.getLineAscent(0)) - ovVar.c.d.getLineAscent(0);
                        }
                        ix ixVar7 = this.x;
                        if (ixVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (ixVar7.j == 0 && ixVar7.c.f == 0) {
                                i5 -= pl.M(10.0f);
                            }
                            i5 -= pl.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof nv) {
                                this.s = ((nv) view2).w;
                            } else if (view2 instanceof kv) {
                                this.s = ((kv) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - pl.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + pl.M(8.0f);
                    if (a10.g(1, this.x.c.b) == this.x) {
                    }
                    ix ixVar522 = this.x;
                    if (ixVar522.j == 0) {
                    }
                    owVar3 = this.c;
                    if (owVar3 != null) {
                    }
                    wb9Var = this.d;
                    if (wb9Var != null) {
                    }
                }
                M = 0;
                if (a10.g(1, this.x.c.b) == this.x) {
                }
                ix ixVar5222 = this.x;
                if (ixVar5222.j == 0) {
                }
                owVar3 = this.c;
                if (owVar3 != null) {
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

    public void setBlock(ix ixVar) {
        ix ixVar2 = this.x;
        qx qxVar = this.b;
        if (ixVar2 != ixVar) {
            this.x = ixVar;
            wb9 wb9Var = this.d;
            if (wb9Var != null) {
                removeView(wb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && qxVar != null) {
                int I = qx.I(pageBlock);
                this.w = I;
                pd9 x = qxVar.x(this, I);
                this.d = (wb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && qxVar != null) {
            qxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
