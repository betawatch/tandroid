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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class m49 extends FrameLayout implements ov7 {
    public final ds0 a;
    public final etc b;
    public final rfb c;
    public final l49 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final j49 x;

    public m49(Context context, rfb rfbVar, final ppa ppaVar, ayb aybVar) {
        super(context);
        this.w = new Rect();
        this.c = rfbVar;
        Objects.requireNonNull(rfbVar);
        final byte b = 0;
        this.x = new j49(rfbVar, b);
        final qpa qpaVar = (qpa) this;
        ds0 ds0Var = new ds0(qpaVar, context, aybVar, ppaVar, (byte) 2);
        this.a = ds0Var;
        final byte b2 = 1;
        ds0Var.setAllowDisallowInterceptTouch(true);
        l49 l49Var = new l49(qpaVar);
        this.d = l49Var;
        l49Var.a = rfbVar.a();
        ds0Var.setAdapter(l49Var);
        ds0Var.setTranslationY(bm.M(42.0f));
        etc l = ds0Var.l(10, true);
        this.b = l;
        l.i(eyb.pi, eyb.A6, eyb.ni, eyb.qi, eyb.m8);
        l.r = 12;
        l.setPreTabClick(new tmc() { // from class: k49
            @Override // tmc
            public final Object f(Integer num, Object obj) {
                cgb storiesController;
                byte b3 = b;
                final ppa ppaVar2 = ppaVar;
                qpa qpaVar2 = qpaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!qpaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(ppaVar2.a, ppaVar2.b, ppaVar2.c, new npa(ppaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !qpaVar2.f) {
                            final int intValue = num.intValue();
                            rsa rsaVar = ppaVar2.d;
                            e eVar = rsaVar.y1;
                            storiesController = rsaVar.getStoriesController();
                            if (storiesController.h(rsaVar.m1)) {
                                t06 K = t06.K(eVar, view);
                                K.Z(new u29(ppaVar2));
                                K.b(R.drawable.menu_add_stories, ii6.M0(2131744358, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b5) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                rsaVar.h(new jv8(K, (byte) 15), eVar, rsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ii6.M0(2131744353, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b52) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ii6.M0(2131744350, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b52) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ii6.M0(2131744356, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b52) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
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
        l.setOnTabLongClick(new tmc() { // from class: k49
            @Override // tmc
            public final Object f(Integer num, Object obj) {
                cgb storiesController;
                byte b3 = b2;
                final ppa ppaVar2 = ppaVar;
                qpa qpaVar2 = qpaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!qpaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(ppaVar2.a, ppaVar2.b, ppaVar2.c, new npa(ppaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !qpaVar2.f) {
                            final int intValue = num.intValue();
                            rsa rsaVar = ppaVar2.d;
                            e eVar = rsaVar.y1;
                            storiesController = rsaVar.getStoriesController();
                            if (storiesController.h(rsaVar.m1)) {
                                t06 K = t06.K(eVar, view);
                                K.Z(new u29(ppaVar2));
                                K.b(R.drawable.menu_add_stories, ii6.M0(2131744358, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b52) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                rsaVar.h(new jv8(K, (byte) 15), eVar, rsaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ii6.M0(2131744353, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b52) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ii6.M0(2131744350, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b52) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ii6.M0(2131744356, null), new Runnable() { // from class: opa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ppa ppaVar3 = ppaVar2;
                                        switch (b52) {
                                            case 0:
                                                rsa rsaVar2 = ppaVar3.d;
                                                rsaVar2.Y0(i, rsaVar2.m1, rsaVar2.y1);
                                                break;
                                            case 1:
                                                rsa rsaVar3 = ppaVar3.d;
                                                rsaVar3.a1(i, rsaVar3.m1, rsaVar3.y1);
                                                break;
                                            case 2:
                                                ppaVar3.d.s1(i);
                                                break;
                                            default:
                                                rsa rsaVar4 = ppaVar3.d;
                                                rsaVar4.Z0(i, rsaVar4.m1, rsaVar4.y1);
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
        addView(l, j3f.e(-1, 42, 48));
        e(!rfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((wfb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        etc etcVar = this.b;
        int currentTabId = etcVar != null ? etcVar.getCurrentTabId() : 0;
        rfb rfbVar = this.c;
        boolean a = rfbVar.a();
        l49 l49Var = this.d;
        l49Var.a = a;
        byte b = 1;
        this.a.m(true);
        e(!rfbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (l49Var.i(i) != -1) {
                bm.g3(new i49(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (etcVar == null || currentTabId <= 0 || rfbVar.b(currentTabId) != null) {
            return;
        }
        etcVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            etc etcVar = this.b;
            etcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            rsa rsaVar = ((qpa) this).y;
            rsaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            rsaVar.L1(true);
            rsaVar.U0();
            if (z) {
                return;
            }
            bm.r(this.x);
            int currentPosition = etcVar.getCurrentPosition();
            l49 l49Var = this.d;
            int f = l49Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            rfb rfbVar = this.c;
            if (z2) {
                if (z5) {
                    rfbVar.f();
                    rfbVar.g(false);
                }
            } else if (z5) {
                rfbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.m(z4);
            int i = l49Var.i(f);
            etcVar.g(0.0f, i, i);
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.addUpdateListener(new f29(this, (byte) 1));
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
        rfb rfbVar = this.c;
        sv7.f(rfbVar.a).b(this, sv7.m3);
        if (this.s == rfbVar.h.isEmpty() || this.d.a != rfbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.c.a).n(this, sv7.m3);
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
            bm.g3(new i49(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
