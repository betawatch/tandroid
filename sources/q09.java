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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class q09 extends FrameLayout implements as7 {
    public final sr0 a;
    public final voc b;
    public final mbb c;
    public final p09 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final rj8 x;

    public q09(Context context, mbb mbbVar, final ula ulaVar) {
        super(context);
        this.w = new Rect();
        this.c = mbbVar;
        Objects.requireNonNull(mbbVar);
        this.x = new rj8(mbbVar, (byte) 21);
        final vla vlaVar = (vla) this;
        sr0 sr0Var = new sr0(vlaVar, context, ulaVar, (byte) 2);
        this.a = sr0Var;
        final byte b = 1;
        sr0Var.setAllowDisallowInterceptTouch(true);
        p09 p09Var = new p09(vlaVar);
        this.d = p09Var;
        p09Var.a = mbbVar.a();
        sr0Var.setAdapter(p09Var);
        sr0Var.setTranslationY(pl.M(42.0f));
        voc k = sr0Var.k(10, true);
        this.b = k;
        k.h(wtb.xi, wtb.G6, wtb.vi, wtb.yi, wtb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new kic() { // from class: n09
            @Override // kic
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b3 = b2;
                final ula ulaVar2 = ulaVar;
                vla vlaVar2 = vlaVar;
                switch (b3) {
                    case 0:
                        if (!vlaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                rj.P(ulaVar2.a, ulaVar2.b, ulaVar2.c, new jk9(ulaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !vlaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = ulaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                dy5 K = dy5.K(eVar, view);
                                K.Z(new yy8(ulaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, qf6.M0(2131744439, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b5) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                uoaVar.h(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, qf6.M0(2131744434, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, qf6.M0(2131744431, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, qf6.M0(2131744437, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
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
        k.setOnTabLongClick(new kic() { // from class: n09
            @Override // kic
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b3 = b;
                final ula ulaVar2 = ulaVar;
                vla vlaVar2 = vlaVar;
                switch (b3) {
                    case 0:
                        if (!vlaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                rj.P(ulaVar2.a, ulaVar2.b, ulaVar2.c, new jk9(ulaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !vlaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = ulaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                dy5 K = dy5.K(eVar, view);
                                K.Z(new yy8(ulaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, qf6.M0(2131744439, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                uoaVar.h(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, qf6.M0(2131744434, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, qf6.M0(2131744431, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, qf6.M0(2131744437, null), new Runnable() { // from class: tla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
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
        addView(k, sye.e(-1, 42, 48));
        e(!mbbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((rbb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        voc vocVar = this.b;
        int currentTabId = vocVar != null ? vocVar.getCurrentTabId() : 0;
        mbb mbbVar = this.c;
        boolean a = mbbVar.a();
        p09 p09Var = this.d;
        p09Var.a = a;
        byte b = 1;
        this.a.l(true);
        e(!mbbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (p09Var.i(i) != -1) {
                pl.f3(new o09(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (vocVar == null || currentTabId <= 0 || mbbVar.b(currentTabId) != null) {
            return;
        }
        vocVar.e(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            voc vocVar = this.b;
            vocVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            uoa uoaVar = ((vla) this).y;
            uoaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            uoaVar.L1(true);
            uoaVar.U0();
            if (z) {
                return;
            }
            pl.r(this.x);
            int currentPosition = vocVar.getCurrentPosition();
            p09 p09Var = this.d;
            int f = p09Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            mbb mbbVar = this.c;
            if (z2) {
                if (z5) {
                    mbbVar.f();
                    mbbVar.g(false);
                }
            } else if (z5) {
                mbbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.l(z4);
            int i = p09Var.i(f);
            vocVar.f(0.0f, i, i);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(k63.h);
            this.n.addUpdateListener(new mt7(this, (byte) 24));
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
        mbb mbbVar = this.c;
        es7.f(mbbVar.a).b(this, es7.k3);
        if (this.s == mbbVar.h.isEmpty() || this.d.a != mbbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.c.a).n(this, es7.k3);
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
            pl.f3(new o09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
