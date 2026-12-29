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
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gw extends ViewGroup implements xje, mx {
    public CheckBoxBase H;
    public final mp5 a;
    public final my b;
    public kx c;
    public mg9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ey x;
    public boolean y;

    public gw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ey eyVar = this.x;
        if ((eyVar != null ? eyVar.i : null) == null) {
            return 0;
        }
        mp5 mp5Var = this.a;
        my myVar = this.b;
        if (myVar == null || !myVar.K) {
            mp5Var.getClass();
            return y69.x(12.0f, this.x.c.f, (nm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = nu8.i(mp5Var, 15.0f, getMeasuredWidth());
        fy fyVar = this.x.c;
        return (i - fyVar.c) - (nm.M(12.0f) * fyVar.f);
    }

    @Override // mx
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = nm.M(18.0f);
        int min = this.H != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - nm.M(26.0f)) - M) : Integer.MAX_VALUE;
        ey eyVar = this.x;
        if (eyVar != null && eyVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            min = Math.min(min, (kxVar.m() + kxVar.s) - M);
        }
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            KeyEvent.Callback callback = mg9Var.a;
            if ((callback instanceof mx) && (boundLeft = ((mx) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // mx
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = nm.M(18.0f);
        ey eyVar = this.x;
        int max = (eyVar == null || eyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        kx kxVar = this.c;
        if (kxVar != null) {
            max = Math.max(max, kxVar.n() + kxVar.s + M);
        }
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            KeyEvent.Callback callback = mg9Var.a;
            if ((callback instanceof mx) && (boundRight = ((mx) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // mx
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        kx kxVar = this.c;
        if (kxVar != null) {
            return nu8.D(this.a, 18.0f, kxVar.o() + kxVar.s);
        }
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            KeyEvent.Callback callback = mg9Var.a;
            if ((callback instanceof mx) && (lastLineBoundRight = ((mx) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return nu8.a(this);
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            KeyEvent.Callback callback = mg9Var.a;
            if (callback instanceof xje) {
                ((xje) callback).h(arrayList);
            }
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override // android.view.View, fke
    public final void invalidate() {
        super.invalidate();
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            mg9Var.a.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            kx kxVar = this.x.i;
            mp5 mp5Var = this.a;
            if (kxVar != null) {
                canvas.save();
                my myVar = this.b;
                if (myVar == null || !myVar.K) {
                    mp5Var.getClass();
                    int M = nm.M(15.0f);
                    ey eyVar = this.x;
                    canvas.translate(y69.x(12.0f, this.x.c.f, (M + eyVar.c.c) - ((int) Math.ceil(eyVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? nm.M(1.0f) : 0));
                } else {
                    int i = nu8.i(mp5Var, 15.0f, measuredWidth);
                    fy fyVar = this.x.c;
                    canvas.translate((i - fyVar.c) - (nm.M(12.0f) * fyVar.f), (this.f + this.h) - (this.y ? nm.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - nm.M(26.0f), this.f, nm.M(20.0f), nm.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                l.s(mp5Var, canvas, this, 0);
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
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, kxVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            View view = mg9Var.a;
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
        mp5 mp5Var;
        int i4;
        int M;
        int M2;
        int i5;
        kx kxVar;
        kw kwVar;
        kx kxVar2;
        kx kxVar3;
        mg9 mg9Var;
        yje yjeVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        ey eyVar = this.x;
        int i6 = 1;
        if (eyVar != null) {
            this.c = null;
            int i7 = eyVar.j;
            mp5 mp5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && eyVar.c.f == 0) {
                mp5Var2.getClass();
                i3 = nm.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            fy fyVar = this.x.c;
            if (fyVar.d != size2 || fyVar.e != apa.V0) {
                fyVar.d = size2;
                fyVar.e = apa.V0;
                fyVar.c = 0;
                int size3 = fyVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    ey eyVar2 = (ey) this.x.c.b.get(i9);
                    String str = eyVar2.f;
                    if (str != null) {
                        if (eyVar2.a && "•".equalsIgnoreCase(str)) {
                            eyVar2.i = null;
                        } else {
                            mp5 mp5Var3 = mp5Var2;
                            kx m = l.m(mp5Var3, this, eyVar2.f, null, nu8.i(mp5Var2, 54.0f, size2), this.f, this.x, this.b);
                            mp5Var2 = mp5Var3;
                            eyVar2.i = m;
                            fy fyVar2 = this.x.c;
                            fyVar2.c = Math.max(fyVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (l.s1 != null && !z) {
                    fy fyVar3 = this.x.c;
                    fyVar3.c = Math.max(fyVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            ey eyVar3 = this.x;
            this.y = !eyVar3.c.a.ordered;
            if (eyVar3.a) {
                if (this.H == null) {
                    mp5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.H = checkBoxBase;
                    checkBoxBase.h(yle.Ql, yle.t5, yle.e7);
                    this.H.d(10);
                    this.H.k(true);
                    this.H.i(nm.M(5.0f));
                }
                this.H.f(-1, this.x.b, false);
            } else {
                this.H = null;
            }
            my myVar = this.b;
            if (myVar == null || !myVar.K) {
                mp5Var2.getClass();
                int M3 = nm.M((this.H == null ? 0 : 26) + 24);
                fy fyVar4 = this.x.c;
                this.e = y69.x(12.0f, fyVar4.f, M3 + fyVar4.c);
            } else {
                mp5Var2.getClass();
                this.e = nm.M(18 + (this.H == null ? 0 : 26));
            }
            int i10 = nu8.i(mp5Var2, 18.0f, size2) - this.e;
            if (myVar != null && myVar.K) {
                int M4 = nm.M(6.0f);
                fy fyVar5 = this.x.c;
                i10 -= (nm.M(12.0f) * fyVar5.f) + (M4 + fyVar5.c);
            }
            ey eyVar4 = this.x;
            mp5 mp5Var4 = mp5Var2;
            TL_iv.RichText richText = eyVar4.e;
            if (richText != null) {
                mp5Var = mp5Var4;
                kx n = l.n(this.a, this, null, richText, i10, 0, eyVar4, (myVar == null || !myVar.K) ? Layout.Alignment.ALIGN_NORMAL : mab.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    kx kxVar4 = this.x.i;
                    if (kxVar4 != null && kxVar4.d.getLineCount() > 0) {
                        this.h = (nm.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = nm.M(8.0f) + this.c.d.getHeight();
                    if (h50.g(1, this.x.c.b) == this.x) {
                        M += nm.M(8.0f);
                    }
                    ey eyVar5 = this.x;
                    i6 = (eyVar5.j == 0 || eyVar5.c.f != 0) ? M : nm.M(10.0f) + M;
                    kxVar3 = this.c;
                    if (kxVar3 != null) {
                        kxVar3.s = this.e;
                        kxVar3.w = this.f;
                    }
                    mg9Var = this.d;
                    if (mg9Var != null && (mg9Var.a instanceof xje) && (yjeVar = ((l) mp5Var).T0) != null) {
                        ArrayList arrayList = yjeVar.A0;
                        arrayList.clear();
                        ((xje) this.d.a).h(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            ike ikeVar = (ike) obj;
                            if (ikeVar instanceof kx) {
                                kx kxVar5 = (kx) ikeVar;
                                kxVar5.s += this.n;
                                kxVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (h50.g(1, this.x.c.b) == this.x) {
                }
                ey eyVar52 = this.x;
                if (eyVar52.j == 0) {
                }
                kxVar3 = this.c;
                if (kxVar3 != null) {
                }
                mg9Var = this.d;
                if (mg9Var != null) {
                    ArrayList arrayList2 = yjeVar.A0;
                    arrayList2.clear();
                    ((xje) this.d.a).h(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                mp5Var = mp5Var4;
                TL_iv.PageBlock pageBlock = eyVar4.d;
                if (pageBlock != null) {
                    int i11 = this.e;
                    this.n = i11;
                    int i12 = this.f;
                    this.r = i12;
                    mg9 mg9Var2 = this.d;
                    if (mg9Var2 != null) {
                        View view = mg9Var2.a;
                        if (view instanceof kw) {
                            this.r = i12 - nm.M(8.0f);
                            if (myVar == null || !myVar.K) {
                                this.n -= nm.M(18.0f);
                            }
                            i10 += nm.M(18.0f);
                            i5 = 0 - nm.M(8.0f);
                        } else {
                            if ((view instanceof ew) || (view instanceof zw) || (view instanceof ex) || (view instanceof ax)) {
                                if (myVar == null || !myVar.K) {
                                    this.n = i11 - nm.M(18.0f);
                                }
                                M2 = nm.M(18.0f);
                            } else if (l.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                ey eyVar6 = this.x;
                                i5 = ((eyVar6.j == 0 && eyVar6.c.f == 0) ? 0 - nm.M(10.0f) : 0) - nm.M(8.0f);
                                i10 = size2;
                            } else {
                                if (this.d.a instanceof dx) {
                                    this.n -= nm.M(18.0f);
                                    M2 = nm.M(36.0f);
                                }
                                i5 = 0;
                            }
                            i10 += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof kw) && (kxVar = this.x.i) != null && kxVar.d.getLineCount() > 0 && (kxVar2 = (kwVar = (kw) this.d.a).c) != null && kxVar2.d.getLineCount() > 0) {
                            this.h = (nm.M(2.5f) + this.x.i.d.getLineAscent(0)) - kwVar.c.d.getLineAscent(0);
                        }
                        ey eyVar7 = this.x;
                        if (eyVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (eyVar7.j == 0 && eyVar7.c.f == 0) {
                                i5 -= nm.M(10.0f);
                            }
                            i5 -= nm.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof jw) {
                                this.s = ((jw) view2).w;
                            } else if (view2 instanceof gw) {
                                this.s = ((gw) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - nm.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + nm.M(8.0f);
                    if (h50.g(1, this.x.c.b) == this.x) {
                    }
                    ey eyVar522 = this.x;
                    if (eyVar522.j == 0) {
                    }
                    kxVar3 = this.c;
                    if (kxVar3 != null) {
                    }
                    mg9Var = this.d;
                    if (mg9Var != null) {
                    }
                }
                M = 0;
                if (h50.g(1, this.x.c.b) == this.x) {
                }
                ey eyVar5222 = this.x;
                if (eyVar5222.j == 0) {
                }
                kxVar3 = this.c;
                if (kxVar3 != null) {
                }
                mg9Var = this.d;
                if (mg9Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i6);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ey eyVar) {
        ey eyVar2 = this.x;
        my myVar = this.b;
        if (eyVar2 != eyVar) {
            this.x = eyVar;
            mg9 mg9Var = this.d;
            if (mg9Var != null) {
                removeView(mg9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && myVar != null) {
                int I = my.I(pageBlock);
                this.w = I;
                ci9 x = myVar.x(this, I);
                this.d = (mg9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && myVar != null) {
            myVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
