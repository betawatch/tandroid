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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class j09 extends FrameLayout implements ss7 {
    public final hs0 a;
    public final trf b;
    public final h8b c;
    public final i09 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final nv8 x;

    public j09(Context context, h8b h8bVar, final sca scaVar, wue wueVar) {
        super(context);
        this.w = new Rect();
        this.c = h8bVar;
        Objects.requireNonNull(h8bVar);
        this.x = new nv8(h8bVar, (byte) 8);
        final uja ujaVar = (uja) this;
        hs0 hs0Var = new hs0(ujaVar, context, wueVar, scaVar, (byte) 2);
        this.a = hs0Var;
        final byte b = 1;
        hs0Var.setAllowDisallowInterceptTouch(true);
        i09 i09Var = new i09(ujaVar);
        this.d = i09Var;
        i09Var.a = h8bVar.a();
        hs0Var.setAdapter(i09Var);
        hs0Var.setTranslationY(pm.M(42.0f));
        trf k = hs0Var.k(10, true);
        this.b = k;
        k.i(ave.pi, ave.A6, ave.ni, ave.qi, ave.m8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new sjf() { // from class: h09
            @Override // sjf
            public final Object h(Integer num, Object obj) {
                t8b storiesController;
                byte b3 = b2;
                final sca scaVar2 = scaVar;
                uja ujaVar2 = ujaVar;
                switch (b3) {
                    case 0:
                        if (!ujaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                sk.P((Context) scaVar2.b, (e) scaVar2.c, (wue) scaVar2.d, new uv9(scaVar2, (byte) 10));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ujaVar2.f) {
                            tla tlaVar = (tla) scaVar2.e;
                            e eVar = tlaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = tlaVar.getStoriesController();
                            if (storiesController.h(tlaVar.c1)) {
                                wx5 K = wx5.K(eVar, view);
                                K.Z(new ry8(scaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, rf6.M0(2131744216, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b5) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                tlaVar.h(new g88(K, (byte) 26), eVar, tlaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, rf6.M0(2131744211, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b52) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, rf6.M0(2131744208, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b52) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, rf6.M0(2131744214, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b52) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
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
        k.setOnTabLongClick(new sjf() { // from class: h09
            @Override // sjf
            public final Object h(Integer num, Object obj) {
                t8b storiesController;
                byte b3 = b;
                final sca scaVar2 = scaVar;
                uja ujaVar2 = ujaVar;
                switch (b3) {
                    case 0:
                        if (!ujaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                sk.P((Context) scaVar2.b, (e) scaVar2.c, (wue) scaVar2.d, new uv9(scaVar2, (byte) 10));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ujaVar2.f) {
                            tla tlaVar = (tla) scaVar2.e;
                            e eVar = tlaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = tlaVar.getStoriesController();
                            if (storiesController.h(tlaVar.c1)) {
                                wx5 K = wx5.K(eVar, view);
                                K.Z(new ry8(scaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, rf6.M0(2131744216, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b52) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                tlaVar.h(new g88(K, (byte) 26), eVar, tlaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, rf6.M0(2131744211, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b52) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, rf6.M0(2131744208, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b52) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, rf6.M0(2131744214, null), new Runnable() { // from class: tja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b52) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                break;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                break;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                break;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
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
        addView(k, g2i.e(-1, 42, 48));
        e(!h8bVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((m8b) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        trf trfVar = this.b;
        int currentTabId = trfVar != null ? trfVar.getCurrentTabId() : 0;
        h8b h8bVar = this.c;
        boolean a = h8bVar.a();
        i09 i09Var = this.d;
        i09Var.a = a;
        byte b = 1;
        this.a.l(true);
        e(!h8bVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (i09Var.i(i) != -1) {
                pm.i3(new g09(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (trfVar == null || currentTabId <= 0 || h8bVar.b(currentTabId) != null) {
            return;
        }
        trfVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            trf trfVar = this.b;
            trfVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            tla tlaVar = ((uja) this).y;
            tlaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            tlaVar.M1(true);
            tlaVar.X0();
            if (z) {
                return;
            }
            pm.r(this.x);
            int currentPosition = trfVar.getCurrentPosition();
            i09 i09Var = this.d;
            int f = i09Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            h8b h8bVar = this.c;
            if (z2) {
                if (z5) {
                    h8bVar.f();
                    h8bVar.g(false);
                }
            } else if (z5) {
                h8bVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.l(z4);
            int i = i09Var.i(f);
            trfVar.g(0.0f, i, i);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(t43.h);
            this.n.addUpdateListener(new gv8(this, (byte) 4));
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
        h8b h8bVar = this.c;
        ws7.f(h8bVar.a).b(this, ws7.p3);
        if (this.s == h8bVar.h.isEmpty() || this.d.a != h8bVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.c.a).n(this, ws7.p3);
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
            pm.i3(new g09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
