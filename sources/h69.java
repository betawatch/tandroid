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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class h69 extends FrameLayout implements tw7 {
    public final bs0 a;
    public final nwc b;
    public final nhb c;
    public final g69 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final zm8 x;

    public h69(Context context, nhb nhbVar, final ora oraVar, k0c k0cVar) {
        super(context);
        this.w = new Rect();
        this.c = nhbVar;
        Objects.requireNonNull(nhbVar);
        this.x = new zm8(nhbVar, (byte) 29);
        final pra praVar = (pra) this;
        bs0 bs0Var = new bs0(praVar, context, k0cVar, oraVar, (byte) 2);
        this.a = bs0Var;
        final byte b = 1;
        bs0Var.setAllowDisallowInterceptTouch(true);
        g69 g69Var = new g69(praVar);
        this.d = g69Var;
        g69Var.a = nhbVar.a();
        bs0Var.setAdapter(g69Var);
        bs0Var.setTranslationY(bm.M(42.0f));
        nwc n = bs0Var.n(10, true);
        this.b = n;
        n.i(p0c.pi, p0c.A6, p0c.ni, p0c.qi, p0c.m8);
        n.r = 12;
        final byte b2 = 0;
        n.setPreTabClick(new wpc() { // from class: f69
            @Override // wpc
            public final Object i(Integer num, Object obj) {
                yhb storiesController;
                byte b3 = b2;
                final byte b4 = 3;
                final ora oraVar2 = oraVar;
                pra praVar2 = praVar;
                switch (b3) {
                    case 0:
                        if (!praVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(oraVar2.a, oraVar2.b, oraVar2.c, new eea(oraVar2, (byte) 3));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !praVar2.f) {
                            final int intValue = num.intValue();
                            kua kuaVar = oraVar2.d;
                            e eVar = kuaVar.h1;
                            storiesController = kuaVar.getStoriesController();
                            if (storiesController.h(kuaVar.Z0)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new l49(oraVar2));
                                final byte b5 = 0;
                                K.b(R.drawable.menu_add_stories, wi6.M0(2131744279, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b6) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                break;
                                        }
                                    }
                                }, false);
                                kuaVar.h(new hm8(K, (byte) 18), eVar, kuaVar.Z0, intValue);
                                final byte b6 = 1;
                                K.b(R.drawable.msg_edit, wi6.M0(2131744274, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b62) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 2;
                                K.b(R.drawable.tabs_reorder, wi6.M0(2131744271, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b62) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                break;
                                        }
                                    }
                                }, false);
                                K.b(R.drawable.msg_delete, wi6.M0(2131744277, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b4;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b62) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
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
        n.setOnTabLongClick(new wpc() { // from class: f69
            @Override // wpc
            public final Object i(Integer num, Object obj) {
                yhb storiesController;
                byte b3 = b;
                final byte b4 = 3;
                final ora oraVar2 = oraVar;
                pra praVar2 = praVar;
                switch (b3) {
                    case 0:
                        if (!praVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(oraVar2.a, oraVar2.b, oraVar2.c, new eea(oraVar2, (byte) 3));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !praVar2.f) {
                            final int intValue = num.intValue();
                            kua kuaVar = oraVar2.d;
                            e eVar = kuaVar.h1;
                            storiesController = kuaVar.getStoriesController();
                            if (storiesController.h(kuaVar.Z0)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new l49(oraVar2));
                                final byte b5 = 0;
                                K.b(R.drawable.menu_add_stories, wi6.M0(2131744279, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b5;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b62) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                break;
                                        }
                                    }
                                }, false);
                                kuaVar.h(new hm8(K, (byte) 18), eVar, kuaVar.Z0, intValue);
                                final byte b6 = 1;
                                K.b(R.drawable.msg_edit, wi6.M0(2131744274, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b62) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 2;
                                K.b(R.drawable.tabs_reorder, wi6.M0(2131744271, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b62) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                break;
                                        }
                                    }
                                }, false);
                                K.b(R.drawable.msg_delete, wi6.M0(2131744277, null), new Runnable() { // from class: nra
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b4;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b62) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                break;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                break;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                break;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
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
        addView(n, n6f.e(-1, 42, 48));
        e(!nhbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((shb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        nwc nwcVar = this.b;
        int currentTabId = nwcVar != null ? nwcVar.getCurrentTabId() : 0;
        nhb nhbVar = this.c;
        boolean a = nhbVar.a();
        g69 g69Var = this.d;
        g69Var.a = a;
        byte b = 1;
        this.a.o(true);
        e(!nhbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (g69Var.i(i) != -1) {
                bm.h3(new e69(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (nwcVar == null || currentTabId <= 0 || nhbVar.b(currentTabId) != null) {
            return;
        }
        nwcVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            nwc nwcVar = this.b;
            nwcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            kua kuaVar = ((pra) this).y;
            kuaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            kuaVar.L1(true);
            kuaVar.W0();
            if (z) {
                return;
            }
            bm.r(this.x);
            int currentPosition = nwcVar.getCurrentPosition();
            g69 g69Var = this.d;
            int f = g69Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            nhb nhbVar = this.c;
            if (z2) {
                if (z5) {
                    nhbVar.f();
                    nhbVar.g(false);
                }
            } else if (z5) {
                nhbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.o(z4);
            int i = g69Var.i(f);
            nwcVar.g(0.0f, i, i);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(a73.h);
            this.n.addUpdateListener(new s39(this, (byte) 1));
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
        nhb nhbVar = this.c;
        xw7.f(nhbVar.a).b(this, xw7.p3);
        if (this.s == nhbVar.h.isEmpty() || this.d.a != nhbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.c.a).n(this, xw7.p3);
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
            bm.h3(new e69(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
