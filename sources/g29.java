// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class g29 extends FrameLayout implements ut7 {
    public final xr0 a;
    public final sqc b;
    public final kdb c;
    public final f29 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final dk8 x;

    public g29(Context context, kdb kdbVar, final ona onaVar, nvb nvbVar) {
        super(context);
        this.w = new Rect();
        this.c = kdbVar;
        Objects.requireNonNull(kdbVar);
        this.x = new dk8(kdbVar, (byte) 25);
        final pna pnaVar = (pna) this;
        xr0 xr0Var = new xr0(pnaVar, context, nvbVar, onaVar, (byte) 2);
        this.a = xr0Var;
        final byte b = 1;
        xr0Var.setAllowDisallowInterceptTouch(true);
        f29 f29Var = new f29(pnaVar);
        this.d = f29Var;
        f29Var.a = kdbVar.a();
        xr0Var.setAdapter(f29Var);
        xr0Var.setTranslationY(ul.M(42.0f));
        sqc k = xr0Var.k(10, true);
        this.b = k;
        k.h(svb.vi, svb.G6, svb.ti, svb.wi, svb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new gkc() { // from class: e29
            @Override // gkc
            public final Object f(Integer num, Object obj) {
                vdb storiesController;
                byte b3 = b2;
                final ona onaVar2 = onaVar;
                pna pnaVar2 = pnaVar;
                switch (b3) {
                    case 0:
                        if (!pnaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                xj.P(onaVar2.a, onaVar2.b, onaVar2.c, new am9(onaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !pnaVar2.f) {
                            final int intValue = num.intValue();
                            oqa oqaVar = onaVar2.d;
                            e eVar = oqaVar.y1;
                            storiesController = oqaVar.getStoriesController();
                            if (storiesController.h(oqaVar.m1)) {
                                sy5 K = sy5.K(eVar, view);
                                K.Z(new p09(onaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, fg6.M0(2131744397, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b5) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                oqaVar.h(new cp8(K, (byte) 16), eVar, oqaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, fg6.M0(2131744392, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b52) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, fg6.M0(2131744389, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b52) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, fg6.M0(2131744395, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b52) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            break;
                        } else {
                            break;
                        }
                        break;
                }
                return Boolean.FALSE;
            }
        });
        k.setOnTabLongClick(new gkc() { // from class: e29
            @Override // gkc
            public final Object f(Integer num, Object obj) {
                vdb storiesController;
                byte b3 = b;
                final ona onaVar2 = onaVar;
                pna pnaVar2 = pnaVar;
                switch (b3) {
                    case 0:
                        if (!pnaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                xj.P(onaVar2.a, onaVar2.b, onaVar2.c, new am9(onaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !pnaVar2.f) {
                            final int intValue = num.intValue();
                            oqa oqaVar = onaVar2.d;
                            e eVar = oqaVar.y1;
                            storiesController = oqaVar.getStoriesController();
                            if (storiesController.h(oqaVar.m1)) {
                                sy5 K = sy5.K(eVar, view);
                                K.Z(new p09(onaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, fg6.M0(2131744397, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b52) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                oqaVar.h(new cp8(K, (byte) 16), eVar, oqaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, fg6.M0(2131744392, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b52) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, fg6.M0(2131744389, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b52) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, fg6.M0(2131744395, null), new Runnable() { // from class: nna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b52) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                break;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                break;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                break;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            break;
                        } else {
                            break;
                        }
                        break;
                }
                return Boolean.FALSE;
            }
        });
        addView(k, n0f.e(-1, 42, 48));
        e(!kdbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((pdb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        sqc sqcVar = this.b;
        int currentTabId = sqcVar != null ? sqcVar.getCurrentTabId() : 0;
        kdb kdbVar = this.c;
        boolean a = kdbVar.a();
        f29 f29Var = this.d;
        f29Var.a = a;
        byte b = 1;
        this.a.l(true);
        e(!kdbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (f29Var.i(i) != -1) {
                ul.f3(new d29(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (sqcVar == null || currentTabId <= 0 || kdbVar.b(currentTabId) != null) {
            return;
        }
        sqcVar.e(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            sqc sqcVar = this.b;
            sqcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            oqa oqaVar = ((pna) this).y;
            oqaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            oqaVar.L1(true);
            oqaVar.U0();
            if (z) {
                return;
            }
            ul.r(this.x);
            int currentPosition = sqcVar.getCurrentPosition();
            f29 f29Var = this.d;
            int f = f29Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            kdb kdbVar = this.c;
            if (z2) {
                if (z5) {
                    kdbVar.f();
                    kdbVar.g(false);
                }
            } else if (z5) {
                kdbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.l(z4);
            int i = f29Var.i(f);
            sqcVar.f(0.0f, i, i);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.s && super.dispatchTouchEvent(motionEvent);
    }

    public final void e(boolean z, boolean z2, boolean z3) {
        if (this.s != z || z3) {
            this.s = z;
            setEnabled(z);
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            if (!z2) {
                this.r = z ? 1.0f : 0.0f;
                c();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, z ? 1.0f : 0.0f);
            this.n = ofFloat;
            ofFloat.setDuration(480L);
            this.n.setInterpolator(n63.h);
            this.n.addUpdateListener(new ud6(this, (byte) 28));
            this.n.start();
        }
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.r;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kdb kdbVar = this.c;
        yt7.f(kdbVar.a).b(this, yt7.m3);
        if (this.s == kdbVar.h.isEmpty() || this.d.a != kdbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.c.a).n(this, yt7.m3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            ul.f3(new d29(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
