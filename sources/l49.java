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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class l49 extends FrameLayout implements nv7 {
    public final ds0 a;
    public final ctc b;
    public final qfb c;
    public final k49 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final i49 x;

    public l49(Context context, qfb qfbVar, final opa opaVar, yxb yxbVar) {
        super(context);
        this.w = new Rect();
        this.c = qfbVar;
        Objects.requireNonNull(qfbVar);
        final byte b = 0;
        this.x = new i49(qfbVar, b);
        final ppa ppaVar = (ppa) this;
        ds0 ds0Var = new ds0(ppaVar, context, yxbVar, opaVar, (byte) 2);
        this.a = ds0Var;
        final byte b2 = 1;
        ds0Var.setAllowDisallowInterceptTouch(true);
        k49 k49Var = new k49(ppaVar);
        this.d = k49Var;
        k49Var.a = qfbVar.a();
        ds0Var.setAdapter(k49Var);
        ds0Var.setTranslationY(bm.M(42.0f));
        ctc l = ds0Var.l(10, true);
        this.b = l;
        l.i(cyb.pi, cyb.A6, cyb.ni, cyb.qi, cyb.m8);
        l.r = 12;
        l.setPreTabClick(new rmc() { // from class: j49
            @Override // rmc
            public final Object f(Integer num, Object obj) {
                bgb storiesController;
                byte b3 = b;
                final opa opaVar2 = opaVar;
                ppa ppaVar2 = ppaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!ppaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(opaVar2.a, opaVar2.b, opaVar2.c, new mpa(opaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ppaVar2.f) {
                            final int intValue = num.intValue();
                            qsa qsaVar = opaVar2.d;
                            e eVar = qsaVar.y1;
                            storiesController = qsaVar.getStoriesController();
                            if (storiesController.h(qsaVar.m1)) {
                                s06 K = s06.K(eVar, view);
                                K.Z(new t29(opaVar2));
                                K.b(R.drawable.menu_add_stories, hi6.M0(2131744358, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b5) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                qsaVar.h(new iv8(K, (byte) 15), eVar, qsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, hi6.M0(2131744353, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b52) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, hi6.M0(2131744350, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b52) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, hi6.M0(2131744356, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b52) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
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
        l.setOnTabLongClick(new rmc() { // from class: j49
            @Override // rmc
            public final Object f(Integer num, Object obj) {
                bgb storiesController;
                byte b3 = b2;
                final opa opaVar2 = opaVar;
                ppa ppaVar2 = ppaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!ppaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(opaVar2.a, opaVar2.b, opaVar2.c, new mpa(opaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ppaVar2.f) {
                            final int intValue = num.intValue();
                            qsa qsaVar = opaVar2.d;
                            e eVar = qsaVar.y1;
                            storiesController = qsaVar.getStoriesController();
                            if (storiesController.h(qsaVar.m1)) {
                                s06 K = s06.K(eVar, view);
                                K.Z(new t29(opaVar2));
                                K.b(R.drawable.menu_add_stories, hi6.M0(2131744358, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b52) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                qsaVar.h(new iv8(K, (byte) 15), eVar, qsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, hi6.M0(2131744353, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b52) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, hi6.M0(2131744350, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b52) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, hi6.M0(2131744356, null), new Runnable() { // from class: npa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b52) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                break;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                break;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                break;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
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
        addView(l, h3f.e(-1, 42, 48));
        e(!qfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((vfb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        ctc ctcVar = this.b;
        int currentTabId = ctcVar != null ? ctcVar.getCurrentTabId() : 0;
        qfb qfbVar = this.c;
        boolean a = qfbVar.a();
        k49 k49Var = this.d;
        k49Var.a = a;
        byte b = 1;
        this.a.m(true);
        e(!qfbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (k49Var.i(i) != -1) {
                bm.g3(new h49(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (ctcVar == null || currentTabId <= 0 || qfbVar.b(currentTabId) != null) {
            return;
        }
        ctcVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            ctc ctcVar = this.b;
            ctcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            qsa qsaVar = ((ppa) this).y;
            qsaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            qsaVar.L1(true);
            qsaVar.U0();
            if (z) {
                return;
            }
            bm.r(this.x);
            int currentPosition = ctcVar.getCurrentPosition();
            k49 k49Var = this.d;
            int f = k49Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            qfb qfbVar = this.c;
            if (z2) {
                if (z5) {
                    qfbVar.f();
                    qfbVar.g(false);
                }
            } else if (z5) {
                qfbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.m(z4);
            int i = k49Var.i(f);
            ctcVar.g(0.0f, i, i);
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(f73.h);
            this.n.addUpdateListener(new e29(this, (byte) 1));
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
        qfb qfbVar = this.c;
        rv7.f(qfbVar.a).b(this, rv7.m3);
        if (this.s == qfbVar.h.isEmpty() || this.d.a != qfbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.c.a).n(this, rv7.m3);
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
            bm.g3(new h49(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
