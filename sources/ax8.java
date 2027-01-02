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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ax8 extends FrameLayout implements fq7 {
    public final es0 a;
    public final rrf b;
    public final c3b c;
    public final zw8 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final xs8 x;

    public ax8(Context context, c3b c3bVar, final f8a f8aVar, ave aveVar) {
        super(context);
        this.w = new Rect();
        this.c = c3bVar;
        Objects.requireNonNull(c3bVar);
        this.x = new xs8(c3bVar, (byte) 7);
        final efa efaVar = (efa) this;
        es0 es0Var = new es0(efaVar, context, aveVar, f8aVar, (byte) 2);
        this.a = es0Var;
        final byte b = 1;
        es0Var.setAllowDisallowInterceptTouch(true);
        zw8 zw8Var = new zw8(efaVar);
        this.d = zw8Var;
        zw8Var.a = c3bVar.a();
        es0Var.setAdapter(zw8Var);
        es0Var.setTranslationY(pm.M(42.0f));
        rrf m = es0Var.m(10, true);
        this.b = m;
        m.i(eve.pi, eve.A6, eve.ni, eve.qi, eve.m8);
        m.r = 12;
        final byte b2 = 0;
        m.setPreTabClick(new rjf() { // from class: yw8
            @Override // rjf
            public final Object h(Integer num, Object obj) {
                o3b storiesController;
                byte b3 = b2;
                final f8a f8aVar2 = f8aVar;
                efa efaVar2 = efaVar;
                switch (b3) {
                    case 0:
                        if (!efaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                sk.P((Context) f8aVar2.a, (e) f8aVar2.b, (ave) f8aVar2.c, new mr9(f8aVar2, (byte) 10));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !efaVar2.f) {
                            yga ygaVar = (yga) f8aVar2.d;
                            e eVar = ygaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = ygaVar.getStoriesController();
                            if (storiesController.h(ygaVar.c1)) {
                                uv5 K = uv5.K(eVar, view);
                                K.Z(new jv8(f8aVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, md6.M0(2131744181, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b5) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                ygaVar.h(new vm7(K, (byte) 25), eVar, ygaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, md6.M0(2131744176, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b52) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, md6.M0(2131744173, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b52) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, md6.M0(2131744179, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b52) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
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
        m.setOnTabLongClick(new rjf() { // from class: yw8
            @Override // rjf
            public final Object h(Integer num, Object obj) {
                o3b storiesController;
                byte b3 = b;
                final f8a f8aVar2 = f8aVar;
                efa efaVar2 = efaVar;
                switch (b3) {
                    case 0:
                        if (!efaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                sk.P((Context) f8aVar2.a, (e) f8aVar2.b, (ave) f8aVar2.c, new mr9(f8aVar2, (byte) 10));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !efaVar2.f) {
                            yga ygaVar = (yga) f8aVar2.d;
                            e eVar = ygaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = ygaVar.getStoriesController();
                            if (storiesController.h(ygaVar.c1)) {
                                uv5 K = uv5.K(eVar, view);
                                K.Z(new jv8(f8aVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, md6.M0(2131744181, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b52) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                ygaVar.h(new vm7(K, (byte) 25), eVar, ygaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, md6.M0(2131744176, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b52) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, md6.M0(2131744173, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b52) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, md6.M0(2131744179, null), new Runnable() { // from class: dfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        f8a f8aVar3 = f8aVar2;
                                        switch (b52) {
                                            case 0:
                                                yga ygaVar2 = (yga) f8aVar3.d;
                                                ygaVar2.b1(i, ygaVar2.c1, ygaVar2.k1);
                                                break;
                                            case 1:
                                                yga ygaVar3 = (yga) f8aVar3.d;
                                                ygaVar3.d1(i, ygaVar3.c1, ygaVar3.k1);
                                                break;
                                            case 2:
                                                ((yga) f8aVar3.d).v1(i);
                                                break;
                                            default:
                                                yga ygaVar4 = (yga) f8aVar3.d;
                                                ygaVar4.c1(i, ygaVar4.c1, ygaVar4.k1);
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
        addView(m, f2i.e(-1, 42, 48));
        e(!c3bVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((h3b) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        rrf rrfVar = this.b;
        int currentTabId = rrfVar != null ? rrfVar.getCurrentTabId() : 0;
        c3b c3bVar = this.c;
        boolean a = c3bVar.a();
        zw8 zw8Var = this.d;
        zw8Var.a = a;
        byte b = 1;
        this.a.n(true);
        e(!c3bVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (zw8Var.i(i) != -1) {
                pm.i3(new xw8(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (rrfVar == null || currentTabId <= 0 || c3bVar.b(currentTabId) != null) {
            return;
        }
        rrfVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            rrf rrfVar = this.b;
            rrfVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            yga ygaVar = ((efa) this).y;
            ygaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            ygaVar.M1(true);
            ygaVar.X0();
            if (z) {
                return;
            }
            pm.r(this.x);
            int currentPosition = rrfVar.getCurrentPosition();
            zw8 zw8Var = this.d;
            int f = zw8Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            c3b c3bVar = this.c;
            if (z2) {
                if (z5) {
                    c3bVar.f();
                    c3bVar.g(false);
                }
            } else if (z5) {
                c3bVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.n(z4);
            int i = zw8Var.i(f);
            rrfVar.g(0.0f, i, i);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(q33.h);
            this.n.addUpdateListener(new ds8(this, (byte) 4));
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
        c3b c3bVar = this.c;
        jq7.f(c3bVar.a).b(this, jq7.p3);
        if (this.s == c3bVar.h.isEmpty() || this.d.a != c3bVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.c.a).n(this, jq7.p3);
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
            pm.i3(new xw8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
