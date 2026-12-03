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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class q09 extends FrameLayout implements as7 {
    public final rr0 a;
    public final voc b;
    public final mbb c;
    public final p09 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final rj8 w;

    public q09(Context context, mbb mbbVar, final tla tlaVar) {
        super(context);
        this.s = new Rect();
        this.c = mbbVar;
        Objects.requireNonNull(mbbVar);
        this.w = new rj8(mbbVar, (byte) 20);
        final ula ulaVar = (ula) this;
        rr0 rr0Var = new rr0(ulaVar, context, tlaVar, (byte) 2);
        this.a = rr0Var;
        final byte b = 1;
        rr0Var.setAllowDisallowInterceptTouch(true);
        p09 p09Var = new p09(ulaVar);
        this.d = p09Var;
        p09Var.a = mbbVar.a();
        rr0Var.setAdapter(p09Var);
        rr0Var.setTranslationY(ol.M(42.0f));
        voc k = rr0Var.k(10, true);
        this.b = k;
        k.h(xtb.xi, xtb.G6, xtb.vi, xtb.yi, xtb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new kic() { // from class: m09
            @Override // kic
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b3 = b2;
                final tla tlaVar2 = tlaVar;
                ula ulaVar2 = ulaVar;
                switch (b3) {
                    case 0:
                        if (!ulaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qj.P(tlaVar2.a, tlaVar2.b, tlaVar2.c, new jk9(tlaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ulaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = tlaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                cy5 K = cy5.K(eVar, view);
                                K.Z(new xy8(tlaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, pf6.M0(2131744441, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b5) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                uoaVar.g(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, pf6.M0(2131744436, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, pf6.M0(2131744433, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, pf6.M0(2131744439, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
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
        k.setOnTabLongClick(new kic() { // from class: m09
            @Override // kic
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b3 = b;
                final tla tlaVar2 = tlaVar;
                ula ulaVar2 = ulaVar;
                switch (b3) {
                    case 0:
                        if (!ulaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qj.P(tlaVar2.a, tlaVar2.b, tlaVar2.c, new jk9(tlaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ulaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = tlaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                cy5 K = cy5.K(eVar, view);
                                K.Z(new xy8(tlaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, pf6.M0(2131744441, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                uoaVar.g(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, pf6.M0(2131744436, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, pf6.M0(2131744433, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, pf6.M0(2131744439, null), new Runnable() { // from class: sla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b52) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                break;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                break;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                break;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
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
        addView(k, tye.e(-1, 42, 48));
        c(!mbbVar.h.isEmpty(), false, true);
    }

    public final void a() {
        voc vocVar = this.b;
        int currentTabId = vocVar != null ? vocVar.getCurrentTabId() : 0;
        mbb mbbVar = this.c;
        boolean a = mbbVar.a();
        p09 p09Var = this.d;
        p09Var.a = a;
        byte b = 1;
        this.a.l(true);
        c(!mbbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (p09Var.i(i) != -1) {
                ol.e3(new n09(this, this.e, b), 500L);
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
            this.h.addUpdateListener(new mt7(this, (byte) 24));
            this.h.start();
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        mbb mbbVar = this.c;
        es7.f(mbbVar.a).b(this, es7.k3);
        if (this.r == mbbVar.h.isEmpty() || this.d.a != mbbVar.a()) {
            a();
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
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            ol.e3(new n09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        if (this.f != z) {
            this.f = z;
            voc vocVar = this.b;
            vocVar.setReordering(z);
            boolean z2 = this.f;
            ula ulaVar = (ula) this;
            uoa uoaVar = ulaVar.x;
            TextView textView = uoaVar.t0;
            byte b = 0;
            textView.setVisibility(0);
            textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.4f).scaleY(z2 ? 1.0f : 0.4f).withEndAction(new r88((byte) 14, (Object) ulaVar, z2)).start();
            uoaVar.G1(true);
            uoaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    ol.d3(new o09(profileActivity, b));
                }
            }
            if (z) {
                return;
            }
            ol.r(this.w);
            mbb mbbVar = this.c;
            mbbVar.e();
            mbbVar.f(false);
            int currentPosition = vocVar.getCurrentPosition();
            p09 p09Var = this.d;
            int f = p09Var.f(currentPosition);
            this.a.l(true);
            int i = p09Var.i(f);
            vocVar.f(0.0f, i, i);
        }
    }
}
