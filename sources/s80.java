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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s80 extends e implements fq7 {
    public r80 a;
    public r80 b;
    public r80 c;
    public r80 d;
    public r80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public by9 r;

    public s80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131753804, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(getParentActivity(), (byte) 13);
        by9 by9Var = new by9(getParentActivity(), t1Var, this.resourceProvider, true);
        this.r = by9Var;
        by9Var.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        t1Var.setOrientation(1);
        this.r.addView(t1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        s0b s0bVar = new s0b(context, this.currentAccount);
        s0bVar.setStickerNum(10);
        frameLayout2.addView(s0bVar, f2i.e(jq7.N1, jq7.N1, 17));
        frameLayout2.setTag(-33024);
        t1Var.addView(frameLayout2, f2i.o(-1, jq7.z2));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        fwe.h(eve.X5, null, this.f);
        t1Var.addView(this.f, f2i.o(-1, -2));
        bh5 bh5Var = new bh5(getParentActivity());
        bh5Var.setText(md6.M0(2131748193, null));
        this.f.addView(bh5Var);
        r80 r80Var = new r80(getParentActivity(), null);
        this.a = r80Var;
        r80Var.c(md6.M0(2131744884, null), false, true);
        r80 r80Var2 = this.a;
        r80Var2.e = 0;
        this.f.addView(r80Var2);
        r80 r80Var3 = new r80(getParentActivity(), null);
        this.b = r80Var3;
        r80Var3.c(md6.M0(2131753829, null), false, true);
        r80 r80Var4 = this.b;
        r80Var4.e = 1440;
        this.f.addView(r80Var4);
        r80 r80Var5 = new r80(getParentActivity(), null);
        this.c = r80Var5;
        r80Var5.c(md6.M0(2131753827, null), false, true);
        r80 r80Var6 = this.c;
        r80Var6.e = 10080;
        this.f.addView(r80Var6);
        r80 r80Var7 = new r80(getParentActivity(), null);
        this.d = r80Var7;
        r80Var7.c(md6.M0(2131753828, null), false, true);
        r80 r80Var8 = this.d;
        r80Var8.e = 44640;
        this.f.addView(r80Var8);
        r80 r80Var9 = new r80(getParentActivity(), null);
        this.e = r80Var9;
        r80Var9.c(md6.M0(2131745057, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        r80 r80Var10 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(r80Var10);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        i0();
        mse mseVar = new mse(12, this.resourceProvider, context);
        mseVar.setText(pm.S2(md6.M0(2131749195, null), -1, 0, new o1(this, (byte) 6), null));
        t1Var.addView(mseVar, f2i.o(-1, -2));
        g0(this.n, false);
        return this.fragmentView;
    }

    public final int e0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return this.n;
            }
            if (((r80) arrayList.get(i)).b.f) {
                return ((r80) arrayList.get(i)).e;
            }
            i++;
        }
    }

    public final void g0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) q33.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((r80) arrayList.get(i3)).d) {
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
                    if (i < ((r80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    }
                    i4++;
                }
                r80 r80Var = new r80(getParentActivity(), null);
                r80Var.d = true;
                r80Var.e = i;
                r80Var.c(md6.a0("AutoDeleteAfterShort", null, 2131753826, md6.c0(i * 60)), false, true);
                arrayList.add(size, r80Var);
                this.f.addView(r80Var, size);
                i0();
                h0(r80Var, z);
                return;
            }
            if (((r80) arrayList.get(i2)).e == i) {
                h0((View) arrayList.get(i2), z);
                return;
            }
            i2++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.r;
    }

    public final void h0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((r80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((r80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (!z || (i = ((r80) view).e) <= 0) {
            return;
        }
        b50.w(md6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753811, md6.c0(i * 60)), d41.b0(this), R.raw.fire_on, 36);
    }

    public final void i0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            View view = (View) arrayList.get(i);
            int i2 = eve.X5;
            int v0 = eve.v0(null, i2, false);
            int i3 = eve.c6;
            fwe.R(view, eve.e0(v0, eve.v0(null, i3, false)), fwe.M(i2), fwe.M(i3), null);
            ((r80) arrayList.get(i)).setOnClickListener(new j1(this, (byte) 15));
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = getUserConfig().t0;
        this.n = i;
        if (i < 0) {
            this.n = 0;
        }
        getUserConfig().s();
        getNotificationCenter().b(this, jq7.B5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.B5);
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
            if (((r80) arrayList.get(i)).b.f) {
                if (((r80) arrayList.get(i)).e != this.n) {
                    this.n = ((r80) arrayList.get(i)).e;
                    pfe pfeVar = new pfe();
                    pfeVar.period = ((r80) arrayList.get(i)).e * 60;
                    getConnectionsManager().sendRequest(pfeVar, new q80(b));
                    getUserConfig().t0 = this.n;
                    jq7.f(this.currentAccount).k(jq7.B5, new Object[0]);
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
