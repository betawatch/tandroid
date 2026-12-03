// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class p09 extends FrameLayout implements zr7 {
    public final rr0 a;
    public final uoc b;
    public final lbb c;
    public final o09 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final qj8 w;

    public p09(Context context, lbb lbbVar, final sla slaVar) {
        super(context);
        this.s = new Rect();
        this.c = lbbVar;
        Objects.requireNonNull(lbbVar);
        this.w = new qj8(lbbVar, (byte) 20);
        final tla tlaVar = (tla) this;
        rr0 rr0Var = new rr0(tlaVar, context, slaVar, (byte) 2);
        this.a = rr0Var;
        final byte b = 1;
        rr0Var.setAllowDisallowInterceptTouch(true);
        o09 o09Var = new o09(tlaVar);
        this.d = o09Var;
        o09Var.a = lbbVar.a();
        rr0Var.setAdapter(o09Var);
        rr0Var.setTranslationY(ol.M(42.0f));
        uoc k = rr0Var.k(10, true);
        this.b = k;
        k.h(wtb.xi, wtb.G6, wtb.vi, wtb.yi, wtb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new jic() { // from class: l09
            @Override // jic
            public final Object g(Integer num, Object obj) {
                wbb storiesController;
                byte b3 = b2;
                final sla slaVar2 = slaVar;
                tla tlaVar2 = tlaVar;
                switch (b3) {
                    case 0:
                        if (!tlaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qj.P(slaVar2.a, slaVar2.b, slaVar2.c, new ik9(slaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tlaVar2.f) {
                            final int intValue = num.intValue();
                            toa toaVar = slaVar2.d;
                            e eVar = toaVar.y1;
                            storiesController = toaVar.getStoriesController();
                            if (storiesController.h(toaVar.m1)) {
                                by5 K = by5.K(eVar, view);
                                K.Z(new wy8(slaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, of6.M0(2131744441, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b5) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                toaVar.g(new xt8(K, (byte) 16), eVar, toaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, of6.M0(2131744436, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b52) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, of6.M0(2131744433, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b52) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, of6.M0(2131744439, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b52) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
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
        k.setOnTabLongClick(new jic() { // from class: l09
            @Override // jic
            public final Object g(Integer num, Object obj) {
                wbb storiesController;
                byte b3 = b;
                final sla slaVar2 = slaVar;
                tla tlaVar2 = tlaVar;
                switch (b3) {
                    case 0:
                        if (!tlaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qj.P(slaVar2.a, slaVar2.b, slaVar2.c, new ik9(slaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tlaVar2.f) {
                            final int intValue = num.intValue();
                            toa toaVar = slaVar2.d;
                            e eVar = toaVar.y1;
                            storiesController = toaVar.getStoriesController();
                            if (storiesController.h(toaVar.m1)) {
                                by5 K = by5.K(eVar, view);
                                K.Z(new wy8(slaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, of6.M0(2131744441, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b52) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                toaVar.g(new xt8(K, (byte) 16), eVar, toaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, of6.M0(2131744436, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b52) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, of6.M0(2131744433, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b52) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, of6.M0(2131744439, null), new Runnable() { // from class: rla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b52) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                break;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                break;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                break;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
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
        c(!lbbVar.h.isEmpty(), false, true);
    }

    public final void a() {
        uoc uocVar = this.b;
        int currentTabId = uocVar != null ? uocVar.getCurrentTabId() : 0;
        lbb lbbVar = this.c;
        boolean a = lbbVar.a();
        o09 o09Var = this.d;
        o09Var.a = a;
        byte b = 1;
        this.a.l(true);
        c(!lbbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (o09Var.i(i) != -1) {
                ol.e3(new m09(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (uocVar == null || currentTabId <= 0 || lbbVar.b(currentTabId) != null) {
            return;
        }
        uocVar.e(0, 0);
    }

    public abstract void b();

    public final void c(boolean z, boolean z2, boolean z3) {
        if (this.r != z || z3) {
            this.r = z;
            setEnabled(z);
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.h = null;
            }
            if (!z2) {
                this.n = z ? 1.0f : 0.0f;
                b();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
            this.h = ofFloat;
            ofFloat.setDuration(480L);
            this.h.setInterpolator(j63.h);
            this.h.addUpdateListener(new lt7(this, (byte) 24));
            this.h.start();
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.r && super.dispatchTouchEvent(motionEvent);
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.n;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lbb lbbVar = this.c;
        ds7.f(lbbVar.a).b(this, ds7.k3);
        if (this.r == lbbVar.h.isEmpty() || this.d.a != lbbVar.a()) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.c.a).n(this, ds7.k3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            ol.e3(new m09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        if (this.f != z) {
            this.f = z;
            uoc uocVar = this.b;
            uocVar.setReordering(z);
            boolean z2 = this.f;
            tla tlaVar = (tla) this;
            toa toaVar = tlaVar.x;
            TextView textView = toaVar.t0;
            byte b = 0;
            textView.setVisibility(0);
            textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.4f).scaleY(z2 ? 1.0f : 0.4f).withEndAction(new q88((byte) 14, (Object) tlaVar, z2)).start();
            toaVar.G1(true);
            toaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    ol.d3(new n09(profileActivity, b));
                }
            }
            if (z) {
                return;
            }
            ol.r(this.w);
            lbb lbbVar = this.c;
            lbbVar.e();
            lbbVar.f(false);
            int currentPosition = uocVar.getCurrentPosition();
            o09 o09Var = this.d;
            int f = o09Var.f(currentPosition);
            this.a.l(true);
            int i = o09Var.i(f);
            uocVar.f(0.0f, i, i);
        }
    }
}
