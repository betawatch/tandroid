// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t80 extends e implements ss7 {
    public s80 a;
    public s80 b;
    public s80 c;
    public s80 d;
    public s80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public l2a r;

    public t80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131753804, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(getParentActivity(), (byte) 12);
        l2a l2aVar = new l2a(getParentActivity(), t1Var, this.resourceProvider, true);
        this.r = l2aVar;
        l2aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        t1Var.setOrientation(1);
        this.r.addView(t1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        s5b s5bVar = new s5b(context, this.currentAccount);
        s5bVar.setStickerNum(10);
        frameLayout2.addView(s5bVar, g2i.e(ws7.N1, ws7.N1, 17));
        frameLayout2.setTag(-33024);
        t1Var.addView(frameLayout2, g2i.o(-1, ws7.z2));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        bwe.h(ave.X5, null, this.f);
        t1Var.addView(this.f, g2i.o(-1, -2));
        xi5 xi5Var = new xi5(getParentActivity());
        xi5Var.setText(rf6.M0(2131748193, null));
        this.f.addView(xi5Var);
        s80 s80Var = new s80(getParentActivity(), null);
        this.a = s80Var;
        s80Var.c(rf6.M0(2131744884, null), false, true);
        s80 s80Var2 = this.a;
        s80Var2.e = 0;
        this.f.addView(s80Var2);
        s80 s80Var3 = new s80(getParentActivity(), null);
        this.b = s80Var3;
        s80Var3.c(rf6.M0(2131753829, null), false, true);
        s80 s80Var4 = this.b;
        s80Var4.e = 1440;
        this.f.addView(s80Var4);
        s80 s80Var5 = new s80(getParentActivity(), null);
        this.c = s80Var5;
        s80Var5.c(rf6.M0(2131753827, null), false, true);
        s80 s80Var6 = this.c;
        s80Var6.e = 10080;
        this.f.addView(s80Var6);
        s80 s80Var7 = new s80(getParentActivity(), null);
        this.d = s80Var7;
        s80Var7.c(rf6.M0(2131753828, null), false, true);
        s80 s80Var8 = this.d;
        s80Var8.e = 44640;
        this.f.addView(s80Var8);
        s80 s80Var9 = new s80(getParentActivity(), null);
        this.e = s80Var9;
        s80Var9.c(rf6.M0(2131745057, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        s80 s80Var10 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(s80Var10);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        j0();
        hse hseVar = new hse(12, this.resourceProvider, context);
        hseVar.setText(pm.S2(rf6.M0(2131749195, null), -1, 0, new o1(this, (byte) 6), null));
        t1Var.addView(hseVar, g2i.o(-1, -2));
        f0(this.n, false);
        return this.fragmentView;
    }

    public final int e0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return this.n;
            }
            if (((s80) arrayList.get(i)).b.f) {
                return ((s80) arrayList.get(i)).e;
            }
            i++;
        }
    }

    public final void f0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) t43.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((s80) arrayList.get(i3)).d) {
                        this.f.removeView((View) arrayList.get(i3));
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (i < ((s80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    }
                    i4++;
                }
                s80 s80Var = new s80(getParentActivity(), null);
                s80Var.d = true;
                s80Var.e = i;
                s80Var.c(rf6.a0("AutoDeleteAfterShort", null, 2131753826, rf6.c0(i * 60)), false, true);
                arrayList.add(size, s80Var);
                this.f.addView(s80Var, size);
                j0();
                i0(s80Var, z);
                return;
            }
            if (((s80) arrayList.get(i2)).e == i) {
                i0((View) arrayList.get(i2), z);
                return;
            }
            i2++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l2a getScrollViewForSimpleGlass() {
        return this.r;
    }

    public final void i0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((s80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((s80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (!z || (i = ((s80) view).e) <= 0) {
            return;
        }
        c50.w(rf6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753811, rf6.c0(i * 60)), j41.b0(this), R.raw.fire_on, 36);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            View view = (View) arrayList.get(i);
            int i2 = ave.X5;
            int v0 = ave.v0(null, i2, false);
            int i3 = ave.c6;
            bwe.R(view, ave.e0(v0, ave.v0(null, i3, false)), bwe.M(i2), bwe.M(i3), null);
            ((s80) arrayList.get(i)).setOnClickListener(new j1(this, (byte) 15));
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = getUserConfig().t0;
        this.n = i;
        if (i < 0) {
            this.n = 0;
        }
        getUserConfig().s();
        getNotificationCenter().b(this, ws7.B5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.B5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            if (((s80) arrayList.get(i)).b.f) {
                if (((s80) arrayList.get(i)).e != this.n) {
                    this.n = ((s80) arrayList.get(i)).e;
                    hfe hfeVar = new hfe();
                    hfeVar.period = ((s80) arrayList.get(i)).e * 60;
                    getConnectionsManager().sendRequest(hfeVar, new r80(b));
                    getUserConfig().t0 = this.n;
                    ws7.f(this.currentAccount).k(ws7.B5, new Object[0]);
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
