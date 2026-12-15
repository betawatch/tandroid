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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class o49 extends FrameLayout implements qv7 {
    public final ds0 a;
    public final gtc b;
    public final tfb c;
    public final n49 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final j49 x;

    public o49(Context context, tfb tfbVar, final rpa rpaVar, cyb cybVar) {
        super(context);
        this.w = new Rect();
        this.c = tfbVar;
        Objects.requireNonNull(tfbVar);
        final byte b = 1;
        this.x = new j49(tfbVar, b);
        final spa spaVar = (spa) this;
        ds0 ds0Var = new ds0(spaVar, context, cybVar, rpaVar, (byte) 2);
        this.a = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        n49 n49Var = new n49(spaVar);
        this.d = n49Var;
        n49Var.a = tfbVar.a();
        ds0Var.setAdapter(n49Var);
        ds0Var.setTranslationY(bm.M(42.0f));
        gtc l = ds0Var.l(10, true);
        this.b = l;
        l.i(gyb.pi, gyb.A6, gyb.ni, gyb.qi, gyb.m8);
        l.r = 12;
        final byte b2 = 0;
        l.setPreTabClick(new wmc() { // from class: m49
            @Override // wmc
            public final Object f(Integer num, Object obj) {
                egb storiesController;
                byte b3 = b2;
                final rpa rpaVar2 = rpaVar;
                spa spaVar2 = spaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!spaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(rpaVar2.a, rpaVar2.b, rpaVar2.c, new ppa(rpaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !spaVar2.f) {
                            final int intValue = num.intValue();
                            tsa tsaVar = rpaVar2.d;
                            e eVar = tsaVar.y1;
                            storiesController = tsaVar.getStoriesController();
                            if (storiesController.h(tsaVar.m1)) {
                                v06 K = v06.K(eVar, view);
                                K.Z(new w29(rpaVar2));
                                K.b(R.drawable.menu_add_stories, ki6.M0(2131744358, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b5) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                tsaVar.h(new lv8(K, (byte) 15), eVar, tsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ki6.M0(2131744353, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b52) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ki6.M0(2131744350, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b52) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ki6.M0(2131744356, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b52) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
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
        l.setOnTabLongClick(new wmc() { // from class: m49
            @Override // wmc
            public final Object f(Integer num, Object obj) {
                egb storiesController;
                byte b3 = b;
                final rpa rpaVar2 = rpaVar;
                spa spaVar2 = spaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!spaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(rpaVar2.a, rpaVar2.b, rpaVar2.c, new ppa(rpaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !spaVar2.f) {
                            final int intValue = num.intValue();
                            tsa tsaVar = rpaVar2.d;
                            e eVar = tsaVar.y1;
                            storiesController = tsaVar.getStoriesController();
                            if (storiesController.h(tsaVar.m1)) {
                                v06 K = v06.K(eVar, view);
                                K.Z(new w29(rpaVar2));
                                K.b(R.drawable.menu_add_stories, ki6.M0(2131744358, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b52) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                tsaVar.h(new lv8(K, (byte) 15), eVar, tsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ki6.M0(2131744353, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b52) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ki6.M0(2131744350, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b52) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ki6.M0(2131744356, null), new Runnable() { // from class: qpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b52) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                break;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                break;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                break;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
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
        addView(l, l3f.e(-1, 42, 48));
        e(!tfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((yfb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        gtc gtcVar = this.b;
        int currentTabId = gtcVar != null ? gtcVar.getCurrentTabId() : 0;
        tfb tfbVar = this.c;
        boolean a = tfbVar.a();
        n49 n49Var = this.d;
        n49Var.a = a;
        byte b = 1;
        this.a.m(true);
        e(!tfbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (n49Var.i(i) != -1) {
                bm.g3(new l49(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (gtcVar == null || currentTabId <= 0 || tfbVar.b(currentTabId) != null) {
            return;
        }
        gtcVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            gtc gtcVar = this.b;
            gtcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            tsa tsaVar = ((spa) this).y;
            tsaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            tsaVar.L1(true);
            tsaVar.U0();
            if (z) {
                return;
            }
            bm.r(this.x);
            int currentPosition = gtcVar.getCurrentPosition();
            n49 n49Var = this.d;
            int f = n49Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            tfb tfbVar = this.c;
            if (z2) {
                if (z5) {
                    tfbVar.f();
                    tfbVar.g(false);
                }
            } else if (z5) {
                tfbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.m(z4);
            int i = n49Var.i(f);
            gtcVar.g(0.0f, i, i);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.addUpdateListener(new h29(this, (byte) 1));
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
        tfb tfbVar = this.c;
        uv7.f(tfbVar.a).b(this, uv7.m3);
        if (this.s == tfbVar.h.isEmpty() || this.d.a != tfbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.c.a).n(this, uv7.m3);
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
            bm.g3(new l49(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
