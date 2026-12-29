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
public final class jw extends ViewGroup implements xje, mx {
    public final mp5 a;
    public final my b;
    public kx c;
    public mg9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public gy x;
    public CheckBoxBase y;

    public jw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
        setWillNotDraw(false);
    }

    public final int a() {
        gy gyVar = this.x;
        if ((gyVar != null ? gyVar.i : null) == null) {
            return 0;
        }
        mp5 mp5Var = this.a;
        my myVar = this.b;
        if (myVar == null || !myVar.K) {
            mp5Var.getClass();
            return y69.x(20.0f, this.x.c.e, (nm.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = nu8.i(mp5Var, 18.0f, getMeasuredWidth());
        hy hyVar = this.x.c;
        return (i - hyVar.b) - (nm.M(20.0f) * hyVar.e);
    }

    @Override // mx
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = nm.M(18.0f);
        gy gyVar = this.x;
        int min = (gyVar == null || gyVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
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
        gy gyVar = this.x;
        int max = (gyVar == null || gyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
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
                    int M = nm.M(18.0f);
                    gy gyVar = this.x;
                    canvas.translate(y69.x(20.0f, this.x.c.e, (M + gyVar.c.b) - ((int) Math.ceil(gyVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int i = nu8.i(mp5Var, 18.0f, measuredWidth);
                    hy hyVar = this.x.c;
                    canvas.translate((i - hyVar.b) - (nm.M(20.0f) * hyVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - nm.M(26.0f), this.f, nm.M(20.0f), nm.M(20.0f));
                this.y.a(canvas);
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
        gy gyVar;
        mp5 mp5Var;
        int i3;
        int M;
        int M2;
        int i4;
        kx kxVar;
        kw kwVar;
        kx kxVar2;
        kx kxVar3;
        mg9 mg9Var;
        yje yjeVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        gy gyVar2 = this.x;
        int i5 = 1;
        if (gyVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (gyVar2.j == 0 && gyVar2.c.e == 0) ? nm.M(10.0f) : 0;
            this.h = 0;
            hy hyVar = this.x.c;
            int i7 = hyVar.c;
            mp5 mp5Var2 = this.a;
            if (i7 != size2 || hyVar.d != apa.V0) {
                hyVar.c = size2;
                hyVar.d = apa.V0;
                hyVar.b = 0;
                int size3 = hyVar.a.size();
                int i8 = 0;
                while (true) {
                    gyVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    gy gyVar3 = (gy) gyVar.c.a.get(i8);
                    String str = gyVar3.f;
                    if (str != null) {
                        mp5 mp5Var3 = mp5Var2;
                        kx m = l.m(mp5Var3, this, str, null, nu8.i(mp5Var2, 54.0f, size2), this.f, this.x, this.b);
                        mp5Var2 = mp5Var3;
                        gyVar3.i = m;
                        hy hyVar2 = this.x.c;
                        hyVar2.b = Math.max(hyVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                hy hyVar3 = gyVar.c;
                hyVar3.b = Math.max(hyVar3.b, (int) Math.ceil(l.s1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    mp5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(yle.Ql, yle.t5, yle.e7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(nm.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            my myVar = this.b;
            if (myVar == null || !myVar.K) {
                mp5Var2.getClass();
                int M3 = nm.M((this.y == null ? 0 : 26) + 24);
                hy hyVar4 = this.x.c;
                this.e = y69.x(20.0f, hyVar4.e, M3 + hyVar4.b);
            } else {
                mp5Var2.getClass();
                this.e = nm.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int i9 = nu8.i(mp5Var2, 18.0f, size2) - this.e;
            if (myVar != null && myVar.K) {
                int M4 = nm.M(6.0f);
                hy hyVar5 = this.x.c;
                i9 -= (nm.M(20.0f) * hyVar5.e) + (M4 + hyVar5.b);
            }
            gy gyVar4 = this.x;
            mp5 mp5Var4 = mp5Var2;
            TL_iv.RichText richText = gyVar4.e;
            if (richText != null) {
                mp5Var = mp5Var4;
                kx n = l.n(this.a, this, null, richText, i9, 0, gyVar4, (myVar == null || !myVar.K) ? Layout.Alignment.ALIGN_NORMAL : mab.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    kx kxVar4 = this.x.i;
                    if (kxVar4 != null && kxVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = nm.M(8.0f) + this.c.d.getHeight();
                    if (h50.g(1, this.x.c.a) == this.x) {
                        M += nm.M(8.0f);
                    }
                    gy gyVar5 = this.x;
                    i5 = (gyVar5.j == 0 || gyVar5.c.e != 0) ? M : nm.M(10.0f) + M;
                    kxVar3 = this.c;
                    if (kxVar3 != null) {
                        kxVar3.s = this.e;
                        kxVar3.w = this.f;
                        kx kxVar5 = this.x.i;
                        if (kxVar5 != null) {
                            kxVar3.y = kxVar5.d.getText();
                        }
                    }
                    mg9Var = this.d;
                    if (mg9Var != null && (mg9Var.a instanceof xje) && (yjeVar = ((l) mp5Var).T0) != null) {
                        ArrayList arrayList = yjeVar.A0;
                        arrayList.clear();
                        ((xje) this.d.a).h(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            ike ikeVar = (ike) obj;
                            if (ikeVar instanceof kx) {
                                kx kxVar6 = (kx) ikeVar;
                                kxVar6.s += this.n;
                                kxVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (h50.g(1, this.x.c.a) == this.x) {
                }
                gy gyVar52 = this.x;
                if (gyVar52.j == 0) {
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
                    while (i6 < size) {
                    }
                }
            } else {
                mp5Var = mp5Var4;
                TL_iv.PageBlock pageBlock = gyVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    mg9 mg9Var2 = this.d;
                    if (mg9Var2 != null) {
                        View view = mg9Var2.a;
                        if (view instanceof kw) {
                            this.r = i11 - nm.M(8.0f);
                            if (myVar == null || !myVar.K) {
                                this.n -= nm.M(18.0f);
                            }
                            i9 += nm.M(18.0f);
                            i4 = 0 - nm.M(8.0f);
                        } else {
                            if ((view instanceof ew) || (view instanceof zw) || (view instanceof ex) || (view instanceof ax)) {
                                if (myVar == null || !myVar.K) {
                                    this.n = i10 - nm.M(18.0f);
                                }
                                M2 = nm.M(18.0f);
                            } else if (l.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - nm.M(8.0f);
                                i9 = size2;
                            } else {
                                if (this.d.a instanceof dx) {
                                    this.n -= nm.M(18.0f);
                                    M2 = nm.M(36.0f);
                                }
                                i4 = 0;
                            }
                            i9 += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof kw) && (kxVar = this.x.i) != null && kxVar.d.getLineCount() > 0 && (kxVar2 = (kwVar = (kw) this.d.a).c) != null && kxVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - kwVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= nm.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof jw) {
                                this.w = ((jw) view2).w;
                            } else if (view2 instanceof gw) {
                                this.w = ((gw) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + nm.M(8.0f);
                    if (h50.g(1, this.x.c.a) == this.x) {
                    }
                    gy gyVar522 = this.x;
                    if (gyVar522.j == 0) {
                    }
                    kxVar3 = this.c;
                    if (kxVar3 != null) {
                    }
                    mg9Var = this.d;
                    if (mg9Var != null) {
                    }
                }
                M = 0;
                if (h50.g(1, this.x.c.a) == this.x) {
                }
                gy gyVar5222 = this.x;
                if (gyVar5222.j == 0) {
                }
                kxVar3 = this.c;
                if (kxVar3 != null) {
                }
                mg9Var = this.d;
                if (mg9Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i5);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(gy gyVar) {
        gy gyVar2 = this.x;
        my myVar = this.b;
        if (gyVar2 != gyVar) {
            this.x = gyVar;
            mg9 mg9Var = this.d;
            if (mg9Var != null) {
                removeView(mg9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && myVar != null) {
                int I = my.I(pageBlock);
                this.s = I;
                ci9 x = myVar.x(this, I);
                this.d = (mg9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && myVar != null) {
            myVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
