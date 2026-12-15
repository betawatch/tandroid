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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f80 extends e implements qv7 {
    public e80 a;
    public e80 b;
    public e80 c;
    public e80 d;
    public e80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public m7a r;

    public f80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int a0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return this.n;
            }
            if (((e80) arrayList.get(i)).b.f) {
                return ((e80) arrayList.get(i)).e;
            }
            i++;
        }
    }

    public final void b0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) f73.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((e80) arrayList.get(i3)).d) {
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
                    if (i < ((e80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    }
                    i4++;
                }
                e80 e80Var = new e80(getParentActivity(), null);
                e80Var.d = true;
                e80Var.e = i;
                e80Var.c(ki6.a0("AutoDeleteAfterShort", null, 2131753858, ki6.c0(i * 60)), false, true);
                arrayList.add(size, e80Var);
                this.f.addView(e80Var, size);
                d0();
                c0(e80Var, z);
                return;
            }
            if (((e80) arrayList.get(i2)).e == i) {
                c0((View) arrayList.get(i2), z);
                return;
            }
            i2++;
        }
    }

    public final void c0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((e80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((e80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (!z || (i = ((e80) view).e) <= 0) {
            return;
        }
        o40.w(ki6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753843, ki6.c0(i * 60)), m41.b0(this), R.raw.fire_on, 36);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131753836, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        m7a m7aVar = new m7a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = m7aVar;
        m7aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        adb adbVar = new adb(context, this.currentAccount);
        adbVar.setStickerNum(10);
        frameLayout2.addView(adbVar, l3f.e(uv7.N1, uv7.N1, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, l3f.o(-1, uv7.z2));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        izb.h(gyb.X5, null, this.f);
        u1Var.addView(this.f, l3f.o(-1, -2));
        yl5 yl5Var = new yl5(getParentActivity());
        yl5Var.setText(ki6.M0(2131748305, null));
        this.f.addView(yl5Var);
        e80 e80Var = new e80(getParentActivity(), null);
        this.a = e80Var;
        e80Var.c(ki6.M0(2131744995, null), false, true);
        e80 e80Var2 = this.a;
        e80Var2.e = 0;
        this.f.addView(e80Var2);
        e80 e80Var3 = new e80(getParentActivity(), null);
        this.b = e80Var3;
        e80Var3.c(ki6.M0(2131753861, null), false, true);
        e80 e80Var4 = this.b;
        e80Var4.e = 1440;
        this.f.addView(e80Var4);
        e80 e80Var5 = new e80(getParentActivity(), null);
        this.c = e80Var5;
        e80Var5.c(ki6.M0(2131753859, null), false, true);
        e80 e80Var6 = this.c;
        e80Var6.e = 10080;
        this.f.addView(e80Var6);
        e80 e80Var7 = new e80(getParentActivity(), null);
        this.d = e80Var7;
        e80Var7.c(ki6.M0(2131753860, null), false, true);
        e80 e80Var8 = this.d;
        e80Var8.e = 44640;
        this.f.addView(e80Var8);
        e80 e80Var9 = new e80(getParentActivity(), null);
        this.e = e80Var9;
        e80Var9.c(ki6.M0(2131745168, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        e80 e80Var10 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(e80Var10);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        d0();
        qvb qvbVar = new qvb(12, this.resourceProvider, context);
        qvbVar.setText(bm.Q2(ki6.M0(2131749274, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(qvbVar, l3f.o(-1, -2));
        b0(this.n, false);
        return this.fragmentView;
    }

    public final void d0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            View view = (View) arrayList.get(i);
            int i2 = gyb.X5;
            int v0 = gyb.v0(null, i2, false);
            int i3 = gyb.c6;
            izb.R(view, gyb.d0(v0, gyb.v0(null, i3, false)), izb.M(i2), izb.M(i3), null);
            ((e80) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 14));
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m7a getScrollViewForSimpleGlass() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = getUserConfig().q0;
        this.n = i;
        if (i < 0) {
            this.n = 0;
        }
        getUserConfig().s();
        getNotificationCenter().b(this, uv7.x5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.x5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            if (((e80) arrayList.get(i)).b.f) {
                if (((e80) arrayList.get(i)).e != this.n) {
                    this.n = ((e80) arrayList.get(i)).e;
                    TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                    tL_messages_setDefaultHistoryTTL.period = ((e80) arrayList.get(i)).e * 60;
                    getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new d80());
                    getUserConfig().q0 = this.n;
                    uv7.f(this.currentAccount).k(uv7.x5, new Object[0]);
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

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
