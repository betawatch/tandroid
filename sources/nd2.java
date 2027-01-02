// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nd2 extends FrameLayout {
    public final int[] H;
    public final ku1 a;
    public md2 b;
    public List c;
    public boolean d;
    public n57 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public nd2(ku1 ku1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = ku1Var;
        setClipToPadding(false);
        setClipChildren(false);
        ku1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new ld2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ds1(this, (byte) 13));
        duration.addListener(new cz0(this, (byte) 27));
        duration.start();
    }

    public final n57 b() {
        i57 d7;
        sfc sfcVar;
        ArrayList<aqc> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        n57 n57Var = (n57) this.c.get(0);
        if (n57Var.h1() != 0 && (d7 = this.a.d7(n57Var.h1())) != null) {
            ArrayList arrayList2 = d7.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                n57 n57Var2 = (n57) obj;
                a9c a9cVar = n57Var2.k;
                if (a9cVar != null && (sfcVar = a9cVar.reactions) != null && (arrayList = sfcVar.results) != null && !arrayList.isEmpty()) {
                    return n57Var2;
                }
            }
        }
        return n57Var;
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
            pm.h3(new ld2(this, b));
        }
        ku1 ku1Var = this.a;
        cr1 cr1Var = ku1Var.E0;
        int[] iArr = this.H;
        cr1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - ku1Var.wa;
        for (int i = 0; i < cr1Var.getChildCount(); i++) {
            View childAt = cr1Var.getChildAt(i);
            if (childAt instanceof nb2) {
                nb2 nb2Var = (nb2) childAt;
                n57 messageObject = nb2Var.getMessageObject();
                if (messageObject.j1() == this.e.j1()) {
                    boolean c4 = messageObject.c4();
                    md2 md2Var = this.b;
                    if (md2Var != null) {
                        md2Var.setMirrorX(c4);
                        md2 md2Var2 = this.b;
                        int M = pm.M(4.0f);
                        boolean z4 = md6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || c4) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = pm.M(f6);
                        int M3 = pm.M(4.0f);
                        if (!md6.a0 && !c4) {
                            b3 = 0;
                        }
                        md2Var2.setPadding(i2, M2, M3 + b3, pm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : cr1Var.getHeight();
                    if (nb2Var.getCurrentMessagesGroup() != null) {
                        h57 h57Var = nb2Var.getCurrentMessagesGroup().m;
                        height = h57Var.d - h57Var.b;
                    } else {
                        height = nb2Var.getHeight();
                    }
                    float y = (nb2Var.getY() + f5) - pm.M(74.0f);
                    float M4 = pm.M(14.0f);
                    float M5 = height2 - pm.M(218.0f);
                    kr1 kr1Var = ku1Var.q2;
                    if (kr1Var != null && kr1Var.getVisibility() == 0) {
                        M4 += kr1Var.getHeight();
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
                    float interpolation = (q33.f.getInterpolation(this.n) * this.s) + y;
                    md2 md2Var3 = this.b;
                    if (md2Var3 != null) {
                        if (z2 != md2Var3.R) {
                            md2Var3.setFlippedVertically(z2);
                            pm.h3(new ld2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, ku1Var.y8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(s3i.a(interpolation, M4, M5));
                        this.b.setTranslationX(nb2Var.a2(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = b50.d(32.0f, nb2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = b50.d(32.0f, nb2Var.getWidth() - nb2Var.getBackgroundDrawableRight(), (int) nb2Var.a2(true));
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
        md2 md2Var4 = this.b;
        if (md2Var4 == null || !md2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<n57> list) {
        nlb nlbVar;
        a9c a9cVar;
        this.c = list;
        ku1 ku1Var = this.a;
        int i = ku1Var.k4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !ku1Var.m8() && !ku1Var.B() && (((nlbVar = ku1Var.y8) == null || !(nlbVar.available_reactions instanceof hob)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (n57 n57Var : list) {
                if ((n57Var != null && (a9cVar = n57Var.k) != null && a9cVar.rich_message != null) || (n57Var != null && !n57Var.C5() && ((n57.f4(n57Var.k) && n57.s1(n57Var.k).webpage == null) || (n57Var.I0() != null && (n57.Y4(n57Var.I0()) || n57.F3(n57Var.I0(), false)))))) {
                    if (!z2) {
                        j = n57Var.h1();
                        z2 = true;
                    } else if (j == n57Var.h1() && j != 0) {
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
