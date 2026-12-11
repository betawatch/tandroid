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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class g39 extends FrameLayout implements nu7 {
    public final ds0 a;
    public final brc b;
    public final beb c;
    public final f39 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final ok8 x;

    public g39(Context context, beb bebVar, final coa coaVar, ewb ewbVar) {
        super(context);
        this.w = new Rect();
        this.c = bebVar;
        Objects.requireNonNull(bebVar);
        this.x = new ok8(bebVar, (byte) 28);
        final doa doaVar = (doa) this;
        ds0 ds0Var = new ds0(doaVar, context, ewbVar, coaVar, (byte) 2);
        this.a = ds0Var;
        final byte b = 1;
        ds0Var.setAllowDisallowInterceptTouch(true);
        f39 f39Var = new f39(doaVar);
        this.d = f39Var;
        f39Var.a = bebVar.a();
        ds0Var.setAdapter(f39Var);
        ds0Var.setTranslationY(am.M(42.0f));
        brc k = ds0Var.k(10, true);
        this.b = k;
        k.i(jwb.vi, jwb.G6, jwb.ti, jwb.wi, jwb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new rkc() { // from class: d39
            @Override // rkc
            public final Object g(Integer num, Object obj) {
                meb storiesController;
                byte b3 = b2;
                final coa coaVar2 = coaVar;
                doa doaVar2 = doaVar;
                final byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!doaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ck.P(coaVar2.a, coaVar2.b, coaVar2.c, new una(coaVar2, (byte) 1));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !doaVar2.f) {
                            final int intValue = num.intValue();
                            era eraVar = coaVar2.d;
                            e eVar = eraVar.y1;
                            storiesController = eraVar.getStoriesController();
                            if (storiesController.h(eraVar.m1)) {
                                uz5 K = uz5.K(eVar, view);
                                K.Z(new n19(coaVar2));
                                final byte b5 = 0;
                                K.b(R.drawable.menu_add_stories, jh6.M0(2131744374, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b6) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                eraVar.h(new q79(K, (byte) 13), eVar, eraVar.m1, intValue);
                                K.b(R.drawable.msg_edit, jh6.M0(2131744369, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b6) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, jh6.M0(2131744366, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b62) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, jh6.M0(2131744372, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b62) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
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
        k.setOnTabLongClick(new rkc() { // from class: d39
            @Override // rkc
            public final Object g(Integer num, Object obj) {
                meb storiesController;
                byte b3 = b;
                final coa coaVar2 = coaVar;
                doa doaVar2 = doaVar;
                final byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!doaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ck.P(coaVar2.a, coaVar2.b, coaVar2.c, new una(coaVar2, (byte) 1));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !doaVar2.f) {
                            final int intValue = num.intValue();
                            era eraVar = coaVar2.d;
                            e eVar = eraVar.y1;
                            storiesController = eraVar.getStoriesController();
                            if (storiesController.h(eraVar.m1)) {
                                uz5 K = uz5.K(eVar, view);
                                K.Z(new n19(coaVar2));
                                final byte b5 = 0;
                                K.b(R.drawable.menu_add_stories, jh6.M0(2131744374, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b5;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b62) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                eraVar.h(new q79(K, (byte) 13), eVar, eraVar.m1, intValue);
                                K.b(R.drawable.msg_edit, jh6.M0(2131744369, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b4;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b62) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, jh6.M0(2131744366, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b62) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, jh6.M0(2131744372, null), new Runnable() { // from class: boa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b62) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                break;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                break;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                break;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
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
        addView(k, b1f.e(-1, 42, 48));
        e(!bebVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((geb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        brc brcVar = this.b;
        int currentTabId = brcVar != null ? brcVar.getCurrentTabId() : 0;
        beb bebVar = this.c;
        boolean a = bebVar.a();
        f39 f39Var = this.d;
        f39Var.a = a;
        byte b = 1;
        this.a.l(true);
        e(!bebVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (f39Var.i(i) != -1) {
                am.g3(new c39(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (brcVar == null || currentTabId <= 0 || bebVar.b(currentTabId) != null) {
            return;
        }
        brcVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            brc brcVar = this.b;
            brcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            era eraVar = ((doa) this).y;
            eraVar.setReorderSaveShown(z3);
            boolean z4 = true;
            eraVar.L1(true);
            eraVar.U0();
            if (z) {
                return;
            }
            am.r(this.x);
            int currentPosition = brcVar.getCurrentPosition();
            f39 f39Var = this.d;
            int f = f39Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            beb bebVar = this.c;
            if (z2) {
                if (z5) {
                    bebVar.f();
                    bebVar.g(false);
                }
            } else if (z5) {
                bebVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.l(z4);
            int i = f39Var.i(f);
            brcVar.g(0.0f, i, i);
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(r63.h);
            this.n.addUpdateListener(new e39(this, (byte) 0));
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
        beb bebVar = this.c;
        ru7.f(bebVar.a).b(this, ru7.m3);
        if (this.s == bebVar.h.isEmpty() || this.d.a != bebVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.c.a).n(this, ru7.m3);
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
            am.g3(new c39(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
