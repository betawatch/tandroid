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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uw extends ViewGroup implements god, ay {
    public CheckBoxBase H;
    public final xu5 a;
    public final bz b;
    public yx c;
    public zm9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ty x;
    public boolean y;

    public uw(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.a = xu5Var;
        this.b = bzVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ty tyVar = this.x;
        if ((tyVar != null ? tyVar.i : null) == null) {
            return 0;
        }
        xu5 xu5Var = this.a;
        bz bzVar = this.b;
        if (bzVar == null || !bzVar.K) {
            xu5Var.getClass();
            return dd9.x(12.0f, this.x.c.f, (an.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = g09.i(xu5Var, 15.0f, getMeasuredWidth());
        uy uyVar = this.x.c;
        return (i - uyVar.c) - (an.M(12.0f) * uyVar.f);
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        zm9 zm9Var = this.d;
        if (zm9Var != null) {
            KeyEvent.Callback callback = zm9Var.a;
            if (callback instanceof god) {
                ((god) callback).g(arrayList);
            }
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override // ay
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = an.M(18.0f);
        int min = this.H != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - an.M(26.0f)) - M) : Integer.MAX_VALUE;
        ty tyVar = this.x;
        if (tyVar != null && tyVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            min = Math.min(min, (yxVar.m() + yxVar.s) - M);
        }
        zm9 zm9Var = this.d;
        if (zm9Var != null) {
            KeyEvent.Callback callback = zm9Var.a;
            if ((callback instanceof ay) && (boundLeft = ((ay) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // ay
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = an.M(18.0f);
        ty tyVar = this.x;
        int max = (tyVar == null || tyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        yx yxVar = this.c;
        if (yxVar != null) {
            max = Math.max(max, yxVar.n() + yxVar.s + M);
        }
        zm9 zm9Var = this.d;
        if (zm9Var != null) {
            KeyEvent.Callback callback = zm9Var.a;
            if ((callback instanceof ay) && (boundRight = ((ay) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // ay
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        yx yxVar = this.c;
        if (yxVar != null) {
            return g09.D(this.a, 18.0f, yxVar.o() + yxVar.s);
        }
        zm9 zm9Var = this.d;
        if (zm9Var != null) {
            KeyEvent.Callback callback = zm9Var.a;
            if ((callback instanceof ay) && (lastLineBoundRight = ((ay) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return g09.a(this);
    }

    @Override // android.view.View, ood
    public final void invalidate() {
        super.invalidate();
        zm9 zm9Var = this.d;
        if (zm9Var != null) {
            zm9Var.a.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yx yxVar = this.x.i;
            xu5 xu5Var = this.a;
            if (yxVar != null) {
                canvas.save();
                bz bzVar = this.b;
                if (bzVar == null || !bzVar.K) {
                    xu5Var.getClass();
                    int M = an.M(15.0f);
                    ty tyVar = this.x;
                    canvas.translate(dd9.x(12.0f, this.x.c.f, (M + tyVar.c.c) - ((int) Math.ceil(tyVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? an.M(1.0f) : 0));
                } else {
                    int i = g09.i(xu5Var, 15.0f, measuredWidth);
                    uy uyVar = this.x.c;
                    canvas.translate((i - uyVar.c) - (an.M(12.0f) * uyVar.f), (this.f + this.h) - (this.y ? an.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - an.M(26.0f), this.f, an.M(20.0f), an.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(xu5Var, canvas, this, 0);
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
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, yxVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zm9 zm9Var = this.d;
        if (zm9Var != null) {
            View view = zm9Var.a;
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
        xu5 xu5Var;
        int i4;
        int M;
        int M2;
        int i5;
        yx yxVar;
        yw ywVar;
        yx yxVar2;
        yx yxVar3;
        zm9 zm9Var;
        hod hodVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        ty tyVar = this.x;
        int i6 = 1;
        if (tyVar != null) {
            this.c = null;
            int i7 = tyVar.j;
            xu5 xu5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && tyVar.c.f == 0) {
                xu5Var2.getClass();
                i3 = an.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            uy uyVar = this.x.c;
            if (uyVar.d != size2 || uyVar.e != pwa.V0) {
                uyVar.d = size2;
                uyVar.e = pwa.V0;
                uyVar.c = 0;
                int size3 = uyVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    ty tyVar2 = (ty) this.x.c.b.get(i9);
                    String str = tyVar2.f;
                    if (str != null) {
                        if (tyVar2.a && "•".equalsIgnoreCase(str)) {
                            tyVar2.i = null;
                        } else {
                            xu5 xu5Var3 = xu5Var2;
                            yx m = o.m(xu5Var3, this, tyVar2.f, null, g09.i(xu5Var2, 54.0f, size2), this.f, this.x, this.b);
                            xu5Var2 = xu5Var3;
                            tyVar2.i = m;
                            uy uyVar2 = this.x.c;
                            uyVar2.c = Math.max(uyVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.s1 != null && !z) {
                    uy uyVar3 = this.x.c;
                    uyVar3.c = Math.max(uyVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            ty tyVar3 = this.x;
            this.y = !tyVar3.c.a.ordered;
            if (tyVar3.a) {
                if (this.H == null) {
                    xu5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.H = checkBoxBase;
                    checkBoxBase.h(fqd.Ql, fqd.t5, fqd.e7);
                    this.H.d(10);
                    this.H.k(true);
                    this.H.i(an.M(5.0f));
                }
                this.H.f(-1, this.x.b, false);
            } else {
                this.H = null;
            }
            bz bzVar = this.b;
            if (bzVar == null || !bzVar.K) {
                xu5Var2.getClass();
                int M3 = an.M((this.H == null ? 0 : 26) + 24);
                uy uyVar4 = this.x.c;
                this.e = dd9.x(12.0f, uyVar4.f, M3 + uyVar4.c);
            } else {
                xu5Var2.getClass();
                this.e = an.M(18 + (this.H == null ? 0 : 26));
            }
            int i10 = g09.i(xu5Var2, 18.0f, size2) - this.e;
            if (bzVar != null && bzVar.K) {
                int M4 = an.M(6.0f);
                uy uyVar5 = this.x.c;
                i10 -= (an.M(12.0f) * uyVar5.f) + (M4 + uyVar5.c);
            }
            ty tyVar4 = this.x;
            xu5 xu5Var4 = xu5Var2;
            TL_iv.RichText richText = tyVar4.e;
            if (richText != null) {
                xu5Var = xu5Var4;
                yx n = o.n(this.a, this, null, richText, i10, 0, tyVar4, (bzVar == null || !bzVar.K) ? Layout.Alignment.ALIGN_NORMAL : yib.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    yx yxVar4 = this.x.i;
                    if (yxVar4 != null && yxVar4.d.getLineCount() > 0) {
                        this.h = (an.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = an.M(8.0f) + this.c.d.getHeight();
                    if (w50.g(1, this.x.c.b) == this.x) {
                        M += an.M(8.0f);
                    }
                    ty tyVar5 = this.x;
                    i6 = (tyVar5.j == 0 || tyVar5.c.f != 0) ? M : an.M(10.0f) + M;
                    yxVar3 = this.c;
                    if (yxVar3 != null) {
                        yxVar3.s = this.e;
                        yxVar3.w = this.f;
                    }
                    zm9Var = this.d;
                    if (zm9Var != null && (zm9Var.a instanceof god) && (hodVar = ((o) xu5Var).T0) != null) {
                        ArrayList arrayList = hodVar.A0;
                        arrayList.clear();
                        ((god) this.d.a).g(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            rod rodVar = (rod) obj;
                            if (rodVar instanceof yx) {
                                yx yxVar5 = (yx) rodVar;
                                yxVar5.s += this.n;
                                yxVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (w50.g(1, this.x.c.b) == this.x) {
                }
                ty tyVar52 = this.x;
                if (tyVar52.j == 0) {
                }
                yxVar3 = this.c;
                if (yxVar3 != null) {
                }
                zm9Var = this.d;
                if (zm9Var != null) {
                    ArrayList arrayList2 = hodVar.A0;
                    arrayList2.clear();
                    ((god) this.d.a).g(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                xu5Var = xu5Var4;
                TL_iv.PageBlock pageBlock = tyVar4.d;
                if (pageBlock != null) {
                    int i11 = this.e;
                    this.n = i11;
                    int i12 = this.f;
                    this.r = i12;
                    zm9 zm9Var2 = this.d;
                    if (zm9Var2 != null) {
                        View view = zm9Var2.a;
                        if (view instanceof yw) {
                            this.r = i12 - an.M(8.0f);
                            if (bzVar == null || !bzVar.K) {
                                this.n -= an.M(18.0f);
                            }
                            i10 += an.M(18.0f);
                            i5 = 0 - an.M(8.0f);
                        } else {
                            if ((view instanceof sw) || (view instanceof nx) || (view instanceof sx) || (view instanceof ox)) {
                                if (bzVar == null || !bzVar.K) {
                                    this.n = i11 - an.M(18.0f);
                                }
                                M2 = an.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                ty tyVar6 = this.x;
                                i5 = ((tyVar6.j == 0 && tyVar6.c.f == 0) ? 0 - an.M(10.0f) : 0) - an.M(8.0f);
                                i10 = size2;
                            } else {
                                if (this.d.a instanceof rx) {
                                    this.n -= an.M(18.0f);
                                    M2 = an.M(36.0f);
                                }
                                i5 = 0;
                            }
                            i10 += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof yw) && (yxVar = this.x.i) != null && yxVar.d.getLineCount() > 0 && (yxVar2 = (ywVar = (yw) this.d.a).c) != null && yxVar2.d.getLineCount() > 0) {
                            this.h = (an.M(2.5f) + this.x.i.d.getLineAscent(0)) - ywVar.c.d.getLineAscent(0);
                        }
                        ty tyVar7 = this.x;
                        if (tyVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (tyVar7.j == 0 && tyVar7.c.f == 0) {
                                i5 -= an.M(10.0f);
                            }
                            i5 -= an.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof xw) {
                                this.s = ((xw) view2).w;
                            } else if (view2 instanceof uw) {
                                this.s = ((uw) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - an.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + an.M(8.0f);
                    if (w50.g(1, this.x.c.b) == this.x) {
                    }
                    ty tyVar522 = this.x;
                    if (tyVar522.j == 0) {
                    }
                    yxVar3 = this.c;
                    if (yxVar3 != null) {
                    }
                    zm9Var = this.d;
                    if (zm9Var != null) {
                    }
                }
                M = 0;
                if (w50.g(1, this.x.c.b) == this.x) {
                }
                ty tyVar5222 = this.x;
                if (tyVar5222.j == 0) {
                }
                yxVar3 = this.c;
                if (yxVar3 != null) {
                }
                zm9Var = this.d;
                if (zm9Var != null) {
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

    public void setBlock(ty tyVar) {
        ty tyVar2 = this.x;
        bz bzVar = this.b;
        if (tyVar2 != tyVar) {
            this.x = tyVar;
            zm9 zm9Var = this.d;
            if (zm9Var != null) {
                removeView(zm9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && bzVar != null) {
                int I = bz.I(pageBlock);
                this.w = I;
                qo9 x = bzVar.x(this, I);
                this.d = (zm9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && bzVar != null) {
            bzVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
