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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class tc9 extends FrameLayout implements a38 {
    public final ot0 a;
    public final epe b;
    public final bpb c;
    public final sc9 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final d99 x;

    public tc9(Context context, bpb bpbVar, final wya wyaVar, krd krdVar) {
        super(context);
        this.w = new Rect();
        this.c = bpbVar;
        Objects.requireNonNull(bpbVar);
        this.x = new d99(bpbVar, (byte) 6);
        final xya xyaVar = (xya) this;
        ot0 ot0Var = new ot0(xyaVar, context, krdVar, wyaVar, (byte) 2);
        this.a = ot0Var;
        final byte b = 1;
        ot0Var.setAllowDisallowInterceptTouch(true);
        sc9 sc9Var = new sc9(xyaVar);
        this.d = sc9Var;
        sc9Var.a = bpbVar.a();
        ot0Var.setAdapter(sc9Var);
        ot0Var.setTranslationY(an.M(42.0f));
        epe k = ot0Var.k(10, true);
        this.b = k;
        k.i(ord.pi, ord.A6, ord.ni, ord.qi, ord.m8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new khe() { // from class: rc9
            @Override // khe
            public final Object h(Integer num, Object obj) {
                npb storiesController;
                byte b3 = b2;
                final wya wyaVar2 = wyaVar;
                xya xyaVar2 = xyaVar;
                switch (b3) {
                    case 0:
                        if (!xyaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dl.P(wyaVar2.a, wyaVar2.b, wyaVar2.c, new qha(wyaVar2, (byte) 6));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !xyaVar2.f) {
                            final int intValue = num.intValue();
                            s1b s1bVar = wyaVar2.d;
                            e eVar = s1bVar.k1;
                            storiesController = s1bVar.getStoriesController();
                            if (storiesController.h(s1bVar.c1)) {
                                y66 K = y66.K(eVar, view);
                                K.Z(new ya9(wyaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, qo6.M0(2131744251, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b5) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                s1bVar.h(new c89(K, (byte) 15), eVar, s1bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, qo6.M0(2131744246, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b52) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, qo6.M0(2131744243, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b52) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, qo6.M0(2131744249, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b52) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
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
        k.setOnTabLongClick(new khe() { // from class: rc9
            @Override // khe
            public final Object h(Integer num, Object obj) {
                npb storiesController;
                byte b3 = b;
                final wya wyaVar2 = wyaVar;
                xya xyaVar2 = xyaVar;
                switch (b3) {
                    case 0:
                        if (!xyaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dl.P(wyaVar2.a, wyaVar2.b, wyaVar2.c, new qha(wyaVar2, (byte) 6));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !xyaVar2.f) {
                            final int intValue = num.intValue();
                            s1b s1bVar = wyaVar2.d;
                            e eVar = s1bVar.k1;
                            storiesController = s1bVar.getStoriesController();
                            if (storiesController.h(s1bVar.c1)) {
                                y66 K = y66.K(eVar, view);
                                K.Z(new ya9(wyaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, qo6.M0(2131744251, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b52) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                s1bVar.h(new c89(K, (byte) 15), eVar, s1bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, qo6.M0(2131744246, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b52) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, qo6.M0(2131744243, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b52) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, qo6.M0(2131744249, null), new Runnable() { // from class: vya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b52) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                break;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                break;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                break;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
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
        addView(k, tzg.e(-1, 42, 48));
        e(!bpbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((gpb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        epe epeVar = this.b;
        int currentTabId = epeVar != null ? epeVar.getCurrentTabId() : 0;
        bpb bpbVar = this.c;
        boolean a = bpbVar.a();
        sc9 sc9Var = this.d;
        sc9Var.a = a;
        byte b = 1;
        this.a.m(true);
        e(!bpbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (sc9Var.i(i) != -1) {
                an.i3(new qc9(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (epeVar == null || currentTabId <= 0 || bpbVar.b(currentTabId) != null) {
            return;
        }
        epeVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            epe epeVar = this.b;
            epeVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            s1b s1bVar = ((xya) this).y;
            s1bVar.setReorderSaveShown(z3);
            boolean z4 = true;
            s1bVar.L1(true);
            s1bVar.W0();
            if (z) {
                return;
            }
            an.r(this.x);
            int currentPosition = epeVar.getCurrentPosition();
            sc9 sc9Var = this.d;
            int f = sc9Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            bpb bpbVar = this.c;
            if (z2) {
                if (z5) {
                    bpbVar.f();
                    bpbVar.g(false);
                }
            } else if (z5) {
                bpbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.m(z4);
            int i = sc9Var.i(f);
            epeVar.g(0.0f, i, i);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(d93.h);
            this.n.addUpdateListener(new d79(this, (byte) 4));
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
        bpb bpbVar = this.c;
        e38.f(bpbVar.a).b(this, e38.p3);
        if (this.s == bpbVar.h.isEmpty() || this.d.a != bpbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.c.a).n(this, e38.p3);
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
            an.i3(new qc9(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
