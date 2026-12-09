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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class r39 extends FrameLayout implements zu7 {
    public final cs0 a;
    public final lrc b;
    public final geb c;
    public final q39 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final o39 x;

    public r39(Context context, geb gebVar, final joa joaVar, iwb iwbVar) {
        super(context);
        this.w = new Rect();
        this.c = gebVar;
        Objects.requireNonNull(gebVar);
        final byte b = 0;
        this.x = new o39(gebVar, b);
        final koa koaVar = (koa) this;
        cs0 cs0Var = new cs0(koaVar, context, iwbVar, joaVar, (byte) 2);
        this.a = cs0Var;
        final byte b2 = 1;
        cs0Var.setAllowDisallowInterceptTouch(true);
        q39 q39Var = new q39(koaVar);
        this.d = q39Var;
        q39Var.a = gebVar.a();
        cs0Var.setAdapter(q39Var);
        cs0Var.setTranslationY(bm.M(42.0f));
        lrc k = cs0Var.k(10, true);
        this.b = k;
        k.h(nwb.vi, nwb.G6, nwb.ti, nwb.wi, nwb.s8);
        k.r = 12;
        k.setPreTabClick(new alc() { // from class: p39
            @Override // alc
            public final Object g(Integer num, Object obj) {
                reb storiesController;
                byte b3 = b;
                final joa joaVar2 = joaVar;
                koa koaVar2 = koaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!koaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(joaVar2.a, joaVar2.b, joaVar2.c, new hoa(joaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !koaVar2.f) {
                            final int intValue = num.intValue();
                            kra kraVar = joaVar2.d;
                            e eVar = kraVar.y1;
                            storiesController = kraVar.getStoriesController();
                            if (storiesController.h(kraVar.m1)) {
                                wz5 K = wz5.K(eVar, view);
                                K.Z(new y19(joaVar2));
                                K.b(R.drawable.menu_add_stories, kh6.M0(2131744388, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b5) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                kraVar.h(new sm9(K, (byte) 9), eVar, kraVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, kh6.M0(2131744383, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b52) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, kh6.M0(2131744380, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b52) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, kh6.M0(2131744386, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b52) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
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
        k.setOnTabLongClick(new alc() { // from class: p39
            @Override // alc
            public final Object g(Integer num, Object obj) {
                reb storiesController;
                byte b3 = b2;
                final joa joaVar2 = joaVar;
                koa koaVar2 = koaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!koaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                dk.P(joaVar2.a, joaVar2.b, joaVar2.c, new hoa(joaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !koaVar2.f) {
                            final int intValue = num.intValue();
                            kra kraVar = joaVar2.d;
                            e eVar = kraVar.y1;
                            storiesController = kraVar.getStoriesController();
                            if (storiesController.h(kraVar.m1)) {
                                wz5 K = wz5.K(eVar, view);
                                K.Z(new y19(joaVar2));
                                K.b(R.drawable.menu_add_stories, kh6.M0(2131744388, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b52) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                kraVar.h(new sm9(K, (byte) 9), eVar, kraVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, kh6.M0(2131744383, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b52) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, kh6.M0(2131744380, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b52) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, kh6.M0(2131744386, null), new Runnable() { // from class: ioa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b52) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                break;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                break;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                break;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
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
        addView(k, k1f.e(-1, 42, 48));
        e(!gebVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((leb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        lrc lrcVar = this.b;
        int currentTabId = lrcVar != null ? lrcVar.getCurrentTabId() : 0;
        geb gebVar = this.c;
        boolean a = gebVar.a();
        q39 q39Var = this.d;
        q39Var.a = a;
        byte b = 1;
        this.a.l(true);
        e(!gebVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (q39Var.i(i) != -1) {
                bm.g3(new n39(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (lrcVar == null || currentTabId <= 0 || gebVar.b(currentTabId) != null) {
            return;
        }
        lrcVar.e(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            lrc lrcVar = this.b;
            lrcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            kra kraVar = ((koa) this).y;
            kraVar.setReorderSaveShown(z3);
            boolean z4 = true;
            kraVar.L1(true);
            kraVar.U0();
            if (z) {
                return;
            }
            bm.r(this.x);
            int currentPosition = lrcVar.getCurrentPosition();
            q39 q39Var = this.d;
            int f = q39Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            geb gebVar = this.c;
            if (z2) {
                if (z5) {
                    gebVar.f();
                    gebVar.g(false);
                }
            } else if (z5) {
                gebVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.l(z4);
            int i = q39Var.i(f);
            lrcVar.f(0.0f, i, i);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(t63.h);
            this.n.addUpdateListener(new f09(this, (byte) 2));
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
        geb gebVar = this.c;
        dv7.f(gebVar.a).b(this, dv7.m3);
        if (this.s == gebVar.h.isEmpty() || this.d.a != gebVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.c.a).n(this, dv7.m3);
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
            bm.g3(new n39(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
