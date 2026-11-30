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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class mx8 extends FrameLayout implements ap7 {
    public final uq0 a;
    public final llc b;
    public final h8b c;
    public final lx8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final om8 w;

    public mx8(Context context, h8b h8bVar, final sia siaVar) {
        super(context);
        this.s = new Rect();
        this.c = h8bVar;
        Objects.requireNonNull(h8bVar);
        this.w = new om8(h8bVar, (byte) 17);
        final tia tiaVar = (tia) this;
        uq0 uq0Var = new uq0(tiaVar, context, siaVar, (byte) 2);
        this.a = uq0Var;
        final byte b = 1;
        uq0Var.setAllowDisallowInterceptTouch(true);
        lx8 lx8Var = new lx8(tiaVar);
        this.d = lx8Var;
        lx8Var.a = h8bVar.a();
        uq0Var.setAdapter(lx8Var);
        uq0Var.setTranslationY(gl.M(42.0f));
        llc l = uq0Var.l(10, true);
        this.b = l;
        l.h(pqb.xi, pqb.G6, pqb.vi, pqb.yi, pqb.s8);
        l.r = 12;
        final byte b2 = 0;
        l.setPreTabClick(new afc() { // from class: ix8
            @Override // afc
            public final Object h(Integer num, Object obj) {
                s8b storiesController;
                byte b3 = b2;
                final sia siaVar2 = siaVar;
                tia tiaVar2 = tiaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!tiaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ij.P(siaVar2.a, siaVar2.b, siaVar2.c, new qia(siaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tiaVar2.f) {
                            final int intValue = num.intValue();
                            sla slaVar = siaVar2.d;
                            e eVar = slaVar.y1;
                            storiesController = slaVar.getStoriesController();
                            if (storiesController.h(slaVar.m1)) {
                                gv5 K = gv5.K(eVar, view);
                                K.Z(new tv8(siaVar2));
                                K.b(R.drawable.menu_add_stories, sc6.M0(2131744447, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b5) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                slaVar.g(new gh9(K, (byte) 9), eVar, slaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, sc6.M0(2131744442, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b52) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, sc6.M0(2131744439, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b52) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, sc6.M0(2131744445, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b52) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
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
        l.setOnTabLongClick(new afc() { // from class: ix8
            @Override // afc
            public final Object h(Integer num, Object obj) {
                s8b storiesController;
                byte b3 = b;
                final sia siaVar2 = siaVar;
                tia tiaVar2 = tiaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!tiaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ij.P(siaVar2.a, siaVar2.b, siaVar2.c, new qia(siaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tiaVar2.f) {
                            final int intValue = num.intValue();
                            sla slaVar = siaVar2.d;
                            e eVar = slaVar.y1;
                            storiesController = slaVar.getStoriesController();
                            if (storiesController.h(slaVar.m1)) {
                                gv5 K = gv5.K(eVar, view);
                                K.Z(new tv8(siaVar2));
                                K.b(R.drawable.menu_add_stories, sc6.M0(2131744447, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b52) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                slaVar.g(new gh9(K, (byte) 9), eVar, slaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, sc6.M0(2131744442, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b52) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, sc6.M0(2131744439, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b52) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, sc6.M0(2131744445, null), new Runnable() { // from class: ria
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b52) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                break;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                break;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                break;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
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
        addView(l, que.e(-1, 42, 48));
        c(!h8bVar.h.isEmpty(), false, true);
    }

    public final void a() {
        llc llcVar = this.b;
        int currentTabId = llcVar != null ? llcVar.getCurrentTabId() : 0;
        h8b h8bVar = this.c;
        boolean a = h8bVar.a();
        lx8 lx8Var = this.d;
        lx8Var.a = a;
        byte b = 1;
        this.a.m(true);
        c(!h8bVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (lx8Var.i(i) != -1) {
                gl.e3(new jx8(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (llcVar == null || currentTabId <= 0 || h8bVar.b(currentTabId) != null) {
            return;
        }
        llcVar.e(0, 0);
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
            this.h.setInterpolator(t43.h);
            this.h.addUpdateListener(new i08(this, (byte) 20));
            this.h.start();
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        h8b h8bVar = this.c;
        ep7.f(h8bVar.a).b(this, ep7.l3);
        if (this.r == h8bVar.h.isEmpty() || this.d.a != h8bVar.a()) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.c.a).n(this, ep7.l3);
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
            gl.e3(new jx8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        if (this.f != z) {
            this.f = z;
            llc llcVar = this.b;
            llcVar.setReordering(z);
            boolean z2 = this.f;
            tia tiaVar = (tia) this;
            sla slaVar = tiaVar.x;
            TextView textView = slaVar.t0;
            byte b = 0;
            textView.setVisibility(0);
            textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.4f).scaleY(z2 ? 1.0f : 0.4f).withEndAction(new q58((byte) 14, (Object) tiaVar, z2)).start();
            slaVar.G1(true);
            slaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new kx8(profileActivity, b));
                }
            }
            if (z) {
                return;
            }
            gl.r(this.w);
            h8b h8bVar = this.c;
            h8bVar.e();
            h8bVar.f(false);
            int currentPosition = llcVar.getCurrentPosition();
            lx8 lx8Var = this.d;
            int f = lx8Var.f(currentPosition);
            this.a.m(true);
            int i = lx8Var.i(f);
            llcVar.f(0.0f, i, i);
        }
    }
}
