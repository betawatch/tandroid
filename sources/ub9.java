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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ub9 extends FrameLayout implements m28 {
    public final ot0 a;
    public final pne b;
    public final cob c;
    public final tb9 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final e89 x;

    public ub9(Context context, cob cobVar, final xxa xxaVar, bqd bqdVar) {
        super(context);
        this.w = new Rect();
        this.c = cobVar;
        Objects.requireNonNull(cobVar);
        this.x = new e89(cobVar, (byte) 6);
        final yxa yxaVar = (yxa) this;
        ot0 ot0Var = new ot0(yxaVar, context, bqdVar, xxaVar, (byte) 2);
        this.a = ot0Var;
        final byte b = 1;
        ot0Var.setAllowDisallowInterceptTouch(true);
        tb9 tb9Var = new tb9(yxaVar);
        this.d = tb9Var;
        tb9Var.a = cobVar.a();
        ot0Var.setAdapter(tb9Var);
        ot0Var.setTranslationY(an.M(42.0f));
        pne k = ot0Var.k(10, true);
        this.b = k;
        k.i(fqd.pi, fqd.A6, fqd.ni, fqd.qi, fqd.m8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new yfe() { // from class: sb9
            @Override // yfe
            public final Object h(Integer num, Object obj) {
                nob storiesController;
                byte b3 = b2;
                final xxa xxaVar2 = xxaVar;
                yxa yxaVar2 = yxaVar;
                switch (b3) {
                    case 0:
                        if (!yxaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dl.P(xxaVar2.a, xxaVar2.b, xxaVar2.c, new vja(xxaVar2, (byte) 4));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !yxaVar2.f) {
                            final int intValue = num.intValue();
                            t0b t0bVar = xxaVar2.d;
                            e eVar = t0bVar.k1;
                            storiesController = t0bVar.getStoriesController();
                            if (storiesController.h(t0bVar.c1)) {
                                w66 K = w66.K(eVar, view);
                                K.Z(new z99(xxaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, oo6.M0(2131744251, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b5) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                t0bVar.h(new d79(K, (byte) 15), eVar, t0bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, oo6.M0(2131744246, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b52) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, oo6.M0(2131744243, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b52) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, oo6.M0(2131744249, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b52) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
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
        k.setOnTabLongClick(new yfe() { // from class: sb9
            @Override // yfe
            public final Object h(Integer num, Object obj) {
                nob storiesController;
                byte b3 = b;
                final xxa xxaVar2 = xxaVar;
                yxa yxaVar2 = yxaVar;
                switch (b3) {
                    case 0:
                        if (!yxaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dl.P(xxaVar2.a, xxaVar2.b, xxaVar2.c, new vja(xxaVar2, (byte) 4));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !yxaVar2.f) {
                            final int intValue = num.intValue();
                            t0b t0bVar = xxaVar2.d;
                            e eVar = t0bVar.k1;
                            storiesController = t0bVar.getStoriesController();
                            if (storiesController.h(t0bVar.c1)) {
                                w66 K = w66.K(eVar, view);
                                K.Z(new z99(xxaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, oo6.M0(2131744251, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b52) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                t0bVar.h(new d79(K, (byte) 15), eVar, t0bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, oo6.M0(2131744246, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b52) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, oo6.M0(2131744243, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b52) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, oo6.M0(2131744249, null), new Runnable() { // from class: wxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        xxa xxaVar3 = xxaVar2;
                                        switch (b52) {
                                            case 0:
                                                t0b t0bVar2 = xxaVar3.d;
                                                t0bVar2.a1(i, t0bVar2.c1, t0bVar2.k1);
                                                break;
                                            case 1:
                                                t0b t0bVar3 = xxaVar3.d;
                                                t0bVar3.c1(i, t0bVar3.c1, t0bVar3.k1);
                                                break;
                                            case 2:
                                                xxaVar3.d.u1(i);
                                                break;
                                            default:
                                                t0b t0bVar4 = xxaVar3.d;
                                                t0bVar4.b1(i, t0bVar4.c1, t0bVar4.k1);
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
        addView(k, hyg.e(-1, 42, 48));
        e(!cobVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((hob) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        pne pneVar = this.b;
        int currentTabId = pneVar != null ? pneVar.getCurrentTabId() : 0;
        cob cobVar = this.c;
        boolean a = cobVar.a();
        tb9 tb9Var = this.d;
        tb9Var.a = a;
        byte b = 1;
        this.a.m(true);
        e(!cobVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (tb9Var.i(i) != -1) {
                an.i3(new rb9(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (pneVar == null || currentTabId <= 0 || cobVar.b(currentTabId) != null) {
            return;
        }
        pneVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            pne pneVar = this.b;
            pneVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            t0b t0bVar = ((yxa) this).y;
            t0bVar.setReorderSaveShown(z3);
            boolean z4 = true;
            t0bVar.L1(true);
            t0bVar.W0();
            if (z) {
                return;
            }
            an.r(this.x);
            int currentPosition = pneVar.getCurrentPosition();
            tb9 tb9Var = this.d;
            int f = tb9Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            cob cobVar = this.c;
            if (z2) {
                if (z5) {
                    cobVar.f();
                    cobVar.g(false);
                }
            } else if (z5) {
                cobVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.m(z4);
            int i = tb9Var.i(f);
            pneVar.g(0.0f, i, i);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(c93.h);
            this.n.addUpdateListener(new e69(this, (byte) 4));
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
        cob cobVar = this.c;
        q28.f(cobVar.a).b(this, q28.p3);
        if (this.s == cobVar.h.isEmpty() || this.d.a != cobVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.c.a).n(this, q28.p3);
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
            an.i3(new rb9(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
