// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ie2 extends FrameLayout {
    public final int[] H;
    public final wu1 a;
    public he2 b;
    public List c;
    public boolean d;
    public z77 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public ie2(wu1 wu1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = wu1Var;
        setClipToPadding(false);
        setClipChildren(false);
        wu1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new ge2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ls1(this, (byte) 13));
        duration.addListener(new hz0(this, (byte) 27));
        duration.start();
    }

    public final z77 b() {
        u77 d7;
        ygc ygcVar;
        ArrayList<rqc> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        z77 z77Var = (z77) this.c.get(0);
        if (z77Var.h1() != 0 && (d7 = this.a.d7(z77Var.h1())) != null) {
            ArrayList arrayList2 = d7.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                z77 z77Var2 = (z77) obj;
                fac facVar = z77Var2.k;
                if (facVar != null && (ygcVar = facVar.reactions) != null && (arrayList = ygcVar.results) != null && !arrayList.isEmpty()) {
                    return z77Var2;
                }
            }
        }
        return z77Var;
    }

    public final void c(boolean z) {
        int height;
        boolean z2;
        boolean z3;
        if (!this.d || this.e == null || this.b == null) {
            return;
        }
        long min = Math.min(16L, System.currentTimeMillis() - this.w);
        this.w = System.currentTimeMillis();
        float f = this.n;
        float f2 = this.r;
        byte b = 0;
        if (f != f2) {
            float f3 = min / 220.0f;
            if (f2 > f) {
                this.n = Math.min(f + f3, f2);
            } else if (f2 < f) {
                this.n = Math.max(f - f3, f2);
            }
            pm.h3(new ge2(this, b));
        }
        wu1 wu1Var = this.a;
        jr1 jr1Var = wu1Var.E0;
        int[] iArr = this.H;
        jr1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - wu1Var.wa;
        for (int i = 0; i < jr1Var.getChildCount(); i++) {
            View childAt = jr1Var.getChildAt(i);
            if (childAt instanceof hc2) {
                hc2 hc2Var = (hc2) childAt;
                z77 messageObject = hc2Var.getMessageObject();
                if (messageObject.j1() == this.e.j1()) {
                    boolean c4 = messageObject.c4();
                    he2 he2Var = this.b;
                    if (he2Var != null) {
                        he2Var.setMirrorX(c4);
                        he2 he2Var2 = this.b;
                        int M = pm.M(4.0f);
                        boolean z4 = rf6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || c4) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = pm.M(f6);
                        int M3 = pm.M(4.0f);
                        if (!rf6.a0 && !c4) {
                            b3 = 0;
                        }
                        he2Var2.setPadding(i2, M2, M3 + b3, pm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : jr1Var.getHeight();
                    if (hc2Var.getCurrentMessagesGroup() != null) {
                        t77 t77Var = hc2Var.getCurrentMessagesGroup().m;
                        height = t77Var.d - t77Var.b;
                    } else {
                        height = hc2Var.getHeight();
                    }
                    float y = (hc2Var.getY() + f5) - pm.M(74.0f);
                    float M4 = pm.M(14.0f);
                    float M5 = height2 - pm.M(218.0f);
                    sr1 sr1Var = wu1Var.q2;
                    if (sr1Var != null && sr1Var.getVisibility() == 0) {
                        M4 += sr1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - pm.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = pm.M(56.0f) + height;
                            this.r = 1.0f;
                            z2 = true;
                        }
                        z3 = z2;
                    } else {
                        this.r = 0.0f;
                        z3 = true;
                        z2 = false;
                    }
                    if (!z) {
                        this.n = this.r;
                    }
                    float interpolation = (t43.f.getInterpolation(this.n) * this.s) + y;
                    he2 he2Var3 = this.b;
                    if (he2Var3 != null) {
                        if (z2 != he2Var3.R) {
                            he2Var3.setFlippedVertically(z2);
                            pm.h3(new ge2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, wu1Var.y8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(o3i.a(interpolation, M4, M5));
                        this.b.setTranslationX(hc2Var.a2(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = c50.d(32.0f, hc2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = c50.d(32.0f, hc2Var.getWidth() - hc2Var.getBackgroundDrawableRight(), (int) hc2Var.a2(true));
                        int M6 = pm.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (c4) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = c4 ? 5 : 3;
                        if (i3 != layoutParams.gravity) {
                            layoutParams.gravity = i3;
                            b = 1;
                        }
                        if (d != layoutParams.leftMargin) {
                            layoutParams.leftMargin = d;
                            b = 1;
                        }
                        if (d2 != layoutParams.rightMargin) {
                            layoutParams.rightMargin = d2;
                        } else {
                            b2 = b;
                        }
                        if (b2 != 0) {
                            this.b.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        he2 he2Var4 = this.b;
        if (he2Var4 == null || !he2Var4.isEnabled()) {
            return;
        }
        this.b.setEnabled(false);
    }

    public final boolean d() {
        return this.d && !this.x;
    }

    public void setHiddenByScroll(boolean z) {
        this.x = z;
        if (z) {
            a(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSelectedMessages(List<z77> list) {
        lqb lqbVar;
        fac facVar;
        this.c = list;
        wu1 wu1Var = this.a;
        int i = wu1Var.k4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !wu1Var.m8() && !wu1Var.B() && (((lqbVar = wu1Var.y8) == null || !(lqbVar.available_reactions instanceof btb)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (z77 z77Var : list) {
                if ((z77Var != null && (facVar = z77Var.k) != null && facVar.rich_message != null) || (z77Var != null && !z77Var.C5() && ((z77.f4(z77Var.k) && z77.s1(z77Var.k).webpage == null) || (z77Var.I0() != null && (z77.Y4(z77Var.I0()) || z77.G3(z77Var.I0(), false)))))) {
                    if (!z2) {
                        j = z77Var.h1();
                        z2 = true;
                    } else if (j == z77Var.h1() && j != 0) {
                    }
                }
            }
            if (z == this.d) {
                this.d = z;
                this.x = false;
                a(z);
                return;
            } else {
                if (z) {
                    this.e = b();
                    return;
                }
                return;
            }
        }
        z = false;
        if (z == this.d) {
        }
    }
}
