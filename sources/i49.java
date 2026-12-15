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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class i49 extends FrameLayout implements kv7 {
    public final ds0 a;
    public final usc b;
    public final nfb c;
    public final h49 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final f49 x;

    public i49(Context context, nfb nfbVar, final lpa lpaVar, rxb rxbVar) {
        super(context);
        this.w = new Rect();
        this.c = nfbVar;
        Objects.requireNonNull(nfbVar);
        final byte b = 0;
        this.x = new f49(nfbVar, b);
        final mpa mpaVar = (mpa) this;
        ds0 ds0Var = new ds0(mpaVar, context, rxbVar, lpaVar, (byte) 2);
        this.a = ds0Var;
        final byte b2 = 1;
        ds0Var.setAllowDisallowInterceptTouch(true);
        h49 h49Var = new h49(mpaVar);
        this.d = h49Var;
        h49Var.a = nfbVar.a();
        ds0Var.setAdapter(h49Var);
        ds0Var.setTranslationY(bm.M(42.0f));
        usc l = ds0Var.l(10, true);
        this.b = l;
        l.i(vxb.pi, vxb.A6, vxb.ni, vxb.qi, vxb.m8);
        l.r = 12;
        l.setPreTabClick(new kmc() { // from class: g49
            @Override // kmc
            public final Object f(Integer num, Object obj) {
                yfb storiesController;
                byte b3 = b;
                final lpa lpaVar2 = lpaVar;
                mpa mpaVar2 = mpaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!mpaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(lpaVar2.a, lpaVar2.b, lpaVar2.c, new jpa(lpaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !mpaVar2.f) {
                            final int intValue = num.intValue();
                            nsa nsaVar = lpaVar2.d;
                            e eVar = nsaVar.y1;
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.m1)) {
                                q06 K = q06.K(eVar, view);
                                K.Z(new q29(lpaVar2));
                                K.b(R.drawable.menu_add_stories, fi6.M0(2131744358, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b5) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new fv8(K, (byte) 15), eVar, nsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, fi6.M0(2131744353, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, fi6.M0(2131744350, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, fi6.M0(2131744356, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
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
        l.setOnTabLongClick(new kmc() { // from class: g49
            @Override // kmc
            public final Object f(Integer num, Object obj) {
                yfb storiesController;
                byte b3 = b2;
                final lpa lpaVar2 = lpaVar;
                mpa mpaVar2 = mpaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!mpaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(lpaVar2.a, lpaVar2.b, lpaVar2.c, new jpa(lpaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !mpaVar2.f) {
                            final int intValue = num.intValue();
                            nsa nsaVar = lpaVar2.d;
                            e eVar = nsaVar.y1;
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.m1)) {
                                q06 K = q06.K(eVar, view);
                                K.Z(new q29(lpaVar2));
                                K.b(R.drawable.menu_add_stories, fi6.M0(2131744358, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new fv8(K, (byte) 15), eVar, nsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, fi6.M0(2131744353, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, fi6.M0(2131744350, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, fi6.M0(2131744356, null), new Runnable() { // from class: kpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b52) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                break;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                break;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                break;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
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
        addView(l, x2f.e(-1, 42, 48));
        e(!nfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((sfb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        usc uscVar = this.b;
        int currentTabId = uscVar != null ? uscVar.getCurrentTabId() : 0;
        nfb nfbVar = this.c;
        boolean a = nfbVar.a();
        h49 h49Var = this.d;
        h49Var.a = a;
        byte b = 1;
        this.a.m(true);
        e(!nfbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (h49Var.i(i) != -1) {
                bm.g3(new e49(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (uscVar == null || currentTabId <= 0 || nfbVar.b(currentTabId) != null) {
            return;
        }
        uscVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            usc uscVar = this.b;
            uscVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            nsa nsaVar = ((mpa) this).y;
            nsaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            nsaVar.L1(true);
            nsaVar.U0();
            if (z) {
                return;
            }
            bm.r(this.x);
            int currentPosition = uscVar.getCurrentPosition();
            h49 h49Var = this.d;
            int f = h49Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            nfb nfbVar = this.c;
            if (z2) {
                if (z5) {
                    nfbVar.f();
                    nfbVar.g(false);
                }
            } else if (z5) {
                nfbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.m(z4);
            int i = h49Var.i(f);
            uscVar.g(0.0f, i, i);
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.addUpdateListener(new b29(this, (byte) 1));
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
        nfb nfbVar = this.c;
        ov7.f(nfbVar.a).b(this, ov7.m3);
        if (this.s == nfbVar.h.isEmpty() || this.d.a != nfbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.c.a).n(this, ov7.m3);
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
            bm.g3(new e49(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
