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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class p59 extends FrameLayout implements ax7 {
    public final qs0 a;
    public final pjf b;
    public final lfb c;
    public final o59 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final gz8 x;

    public p59(Context context, lfb lfbVar, final zzf zzfVar, ule uleVar) {
        super(context);
        this.w = new Rect();
        this.c = lfbVar;
        Objects.requireNonNull(lfbVar);
        this.x = new gz8(lfbVar, (byte) 11);
        final gqa gqaVar = (gqa) this;
        qs0 qs0Var = new qs0(gqaVar, context, uleVar, zzfVar, (byte) 2);
        this.a = qs0Var;
        final byte b = 1;
        qs0Var.setAllowDisallowInterceptTouch(true);
        o59 o59Var = new o59(gqaVar);
        this.d = o59Var;
        o59Var.a = lfbVar.a();
        qs0Var.setAdapter(o59Var);
        qs0Var.setTranslationY(nm.M(42.0f));
        pjf l = qs0Var.l(10, true);
        this.b = l;
        l.i(yle.pi, yle.A6, yle.ni, yle.qi, yle.m8);
        l.r = 12;
        final byte b2 = 0;
        l.setPreTabClick(new obf() { // from class: n59
            @Override // obf
            public final Object h(Integer num, Object obj) {
                xfb storiesController;
                byte b3 = b2;
                final zzf zzfVar2 = zzfVar;
                gqa gqaVar2 = gqaVar;
                switch (b3) {
                    case 0:
                        if (!gqaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qk.P((Context) zzfVar2.b, (e) zzfVar2.c, (ule) zzfVar2.d, new w6a(zzfVar2, (byte) 8));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gqaVar2.f) {
                            nsa nsaVar = (nsa) zzfVar2.e;
                            e eVar = nsaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.c1)) {
                                h16 K = h16.K(eVar, view);
                                K.Z(new w39(zzfVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, fj6.M0(2131744218, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b5) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new hj8(K, (byte) 18), eVar, nsaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, fj6.M0(2131744213, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, fj6.M0(2131744210, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, fj6.M0(2131744216, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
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
        l.setOnTabLongClick(new obf() { // from class: n59
            @Override // obf
            public final Object h(Integer num, Object obj) {
                xfb storiesController;
                byte b3 = b;
                final zzf zzfVar2 = zzfVar;
                gqa gqaVar2 = gqaVar;
                switch (b3) {
                    case 0:
                        if (!gqaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qk.P((Context) zzfVar2.b, (e) zzfVar2.c, (ule) zzfVar2.d, new w6a(zzfVar2, (byte) 8));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gqaVar2.f) {
                            nsa nsaVar = (nsa) zzfVar2.e;
                            e eVar = nsaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.c1)) {
                                h16 K = h16.K(eVar, view);
                                K.Z(new w39(zzfVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, fj6.M0(2131744218, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new hj8(K, (byte) 18), eVar, nsaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, fj6.M0(2131744213, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, fj6.M0(2131744210, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, fj6.M0(2131744216, null), new Runnable() { // from class: fqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                break;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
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
        addView(l, euh.e(-1, 42, 48));
        e(!lfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((qfb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        pjf pjfVar = this.b;
        int currentTabId = pjfVar != null ? pjfVar.getCurrentTabId() : 0;
        lfb lfbVar = this.c;
        boolean a = lfbVar.a();
        o59 o59Var = this.d;
        o59Var.a = a;
        byte b = 1;
        this.a.n(true);
        e(!lfbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (o59Var.i(i) != -1) {
                nm.i3(new m59(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (pjfVar == null || currentTabId <= 0 || lfbVar.b(currentTabId) != null) {
            return;
        }
        pjfVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            pjf pjfVar = this.b;
            pjfVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            nsa nsaVar = ((gqa) this).y;
            nsaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            nsaVar.M1(true);
            nsaVar.X0();
            if (z) {
                return;
            }
            nm.r(this.x);
            int currentPosition = pjfVar.getCurrentPosition();
            o59 o59Var = this.d;
            int f = o59Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            lfb lfbVar = this.c;
            if (z2) {
                if (z5) {
                    lfbVar.f();
                    lfbVar.g(false);
                }
            } else if (z5) {
                lfbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.n(z4);
            int i = o59Var.i(f);
            pjfVar.g(0.0f, i, i);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(i63.h);
            this.n.addUpdateListener(new h09(this, (byte) 4));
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
        lfb lfbVar = this.c;
        ex7.f(lfbVar.a).b(this, ex7.p3);
        if (this.s == lfbVar.h.isEmpty() || this.d.a != lfbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.c.a).n(this, ex7.p3);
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
            nm.i3(new m59(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
