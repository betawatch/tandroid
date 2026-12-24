// default package

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_premium_getBoostsList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kr0 extends hd5 implements f38 {
    public final long V;
    public final int W;
    public TL_stories.TL_premium_boostsStatus X;
    public ak1 Y;
    public ScrollSlidingTextTabStrip Z;
    public final ArrayList a0;
    public final ArrayList b0;
    public boolean c0;
    public int d0;
    public boolean e0;
    public int f0;
    public final ArrayList g0;
    public int h0;
    public LimitPreviewView i0;
    public final dr0 j0;
    public boolean k0;
    public LinearLayout l0;
    public final TLRPC.Chat m0;
    public String n0;
    public String o0;
    public byte p0;
    public byte q0;
    public int r0;
    public int s0;

    public kr0(long j) {
        int i = hwc.w0;
        this.W = i;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = 0;
        this.j0 = new dr0(this);
        this.n0 = "";
        this.o0 = "";
        this.p0 = (byte) 5;
        this.q0 = (byte) 5;
        this.V = j;
        this.m0 = pq7.v1(i).N0(Long.valueOf(-j));
    }

    public final void M0(Context context, View view, int i) {
        if (view instanceof d95) {
            d95 d95Var = (d95) view;
            TL_stories.Boost boost = d95Var.getBoost();
            boolean z = boost.giveaway;
            if (!z || boost.stars <= 0) {
                boolean z2 = boost.gift;
                if (((z2 || z) && boost.user_id >= 0) || boost.unclaimed) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                    tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                    tL_payments_checkedGiftCode.to_id = boost.user_id;
                    tL_payments_checkedGiftCode.from_id = pq7.v1(hwc.w0).B1(-this.m0.id);
                    int i2 = boost.date;
                    tL_payments_checkedGiftCode.date = i2;
                    tL_payments_checkedGiftCode.via_giveaway = boost.giveaway;
                    int i3 = boost.expires - i2;
                    tL_payments_checkedGiftCode.days = i3 / 86400;
                    tL_payments_checkedGiftCode.months = (i3 / 30) / 86400;
                    if (boost.unclaimed) {
                        tL_payments_checkedGiftCode.to_id = -1L;
                        tL_payments_checkedGiftCode.flags = -1;
                    } else {
                        tL_payments_checkedGiftCode.boost = boost;
                    }
                    new v55(this, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                } else if (z && boost.user_id == -1) {
                    d51 d51Var = new d51(getParentActivity(), getResourceProvider());
                    d51Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                    d51Var.b.setText(xo6.M0(2131753258, null));
                    d51Var.b.setSingleLine(false);
                    d51Var.b.setMaxLines(2);
                    w51.g(this, d51Var, 2750).j();
                } else if (!z2 && !z) {
                    presentFragment(ProfileActivity.m3(d95Var.getDialogId()));
                }
            } else {
                djb.q1(context, this.W, this.V, boost, getResourceProvider());
            }
        }
        boolean z3 = view instanceof c5c;
        long j = this.V;
        if (z3) {
            cq0.z0(this, this.resourceProvider, j, null);
        }
        if (view instanceof h95) {
            cq0.z0(this, this.resourceProvider, j, ((h95) view).getPrepaidGiveaway());
        }
        if (((jr0) this.g0.get(i)).a == 9) {
            P0(Boolean.valueOf(this.h0 == 1));
        }
    }

    public final void N0(CountDownLatch countDownLatch, ar0 ar0Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.q0;
        tLMethod_premium_getBoostsList.offset = this.n0;
        int i = this.W;
        tLMethod_premium_getBoostsList.peer = pq7.v1(i).m1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new eq0((Object) this, (Object) countDownLatch, (Object) ar0Var, (byte) 4), 2);
    }

    public final void O0(CountDownLatch countDownLatch, ar0 ar0Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.p0;
        tLMethod_premium_getBoostsList.gifts = true;
        tLMethod_premium_getBoostsList.offset = this.o0;
        int i = this.W;
        tLMethod_premium_getBoostsList.peer = pq7.v1(i).m1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new eq0((Object) this, (Object) countDownLatch, (Object) ar0Var, (byte) 5), 2);
    }

    public final void P0(Boolean bool) {
        if (this.k0) {
            return;
        }
        byte b = 1;
        this.k0 = true;
        if (bool == null) {
            Utilities.e.b(new ar0(this, b));
        } else if (bool.booleanValue()) {
            O0(null, new ar0(this, (byte) 2));
        } else {
            N0(null, new ar0(this, (byte) 3));
        }
    }

    public final void Q0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        if (this.i0 == null) {
            LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_limit_boost, 0, 0, this.resourceProvider);
            this.i0 = limitPreviewView;
            limitPreviewView.g0 = true;
            limitPreviewView.setDarkGradientProvider(new wg0(this, (byte) 10));
        }
        if (this.i0.getParent() != null) {
            ((ViewGroup) this.i0.getParent()).removeView(this.i0);
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        if (tL_premium_boostsStatus != null) {
            this.i0.h(tL_premium_boostsStatus, false);
            if (z) {
                this.i0.setAlpha(0.0f);
                this.i0.animate().alpha(1.0f).start();
            }
        }
        TLRPC.Chat chat = this.m0;
        String M0 = xo6.M0(hh2.V(chat) ? 2131753544 : 2131753542, null);
        SpannableStringBuilder W2 = cn.W2(xo6.M0(hh2.V(chat) ? 2131753543 : 2131753541, null));
        fr0 fr0Var = new fr0(getParentActivity());
        fr0Var.addView(this.X != null ? this.i0 : new View(fr0Var.getContext()), mgf.d(-1, this.X != null ? -2.0f : 110.0f, 0, 8.0f, 46.0f, 8.0f, 33.0f));
        q0(M0, W2, fr0Var, new hr0(this, getParentActivity()));
    }

    public final void R0(boolean z) {
        ArrayList arrayList = new ArrayList(this.g0);
        this.g0.clear();
        this.g0.add(new jr0(14, false));
        if (this.X != null) {
            this.g0.add(new jr0(16, xo6.M0(2131744345, null)));
            this.g0.add(new jr0(0, false));
            this.g0.add(new jr0(2, false));
            if (this.X.prepaid_giveaways.size() > 0) {
                this.g0.add(new jr0(12, xo6.M0(2131753279, null)));
                int i = 0;
                while (i < this.X.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.X.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.g0;
                    boolean z2 = i == this.X.prepaid_giveaways.size() - 1;
                    jr0 jr0Var = new jr0(11, true);
                    jr0Var.e = prepaidGiveaway;
                    jr0Var.f = z2;
                    arrayList2.add(jr0Var);
                    i++;
                }
                this.g0.add(new jr0(6, xo6.M0(2131753241, null)));
            }
            this.g0.add(new jr0(13, xo6.M0(2131753561, null)));
            if (this.h0 == 0) {
                if (this.a0.isEmpty()) {
                    this.g0.add(new jr0(8, false));
                    this.g0.add(new jr0(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.a0.size()) {
                        this.g0.add(new jr0((TL_stories.Boost) this.a0.get(i2), i2 == this.a0.size() - 1 && !this.c0, this.h0));
                        i2++;
                    }
                    boolean z3 = this.c0;
                    ArrayList arrayList3 = this.g0;
                    if (z3) {
                        arrayList3.add(new jr0(9, true));
                    } else {
                        arrayList3.add(new jr0(7, false));
                    }
                    this.g0.add(new jr0(6, xo6.M0(hh2.V(this.m0) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.b0.isEmpty()) {
                this.g0.add(new jr0(8, false));
                this.g0.add(new jr0(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.b0.size()) {
                    this.g0.add(new jr0((TL_stories.Boost) this.b0.get(i3), i3 == this.b0.size() - 1 && !this.e0, this.h0));
                    i3++;
                }
                boolean z4 = this.e0;
                ArrayList arrayList4 = this.g0;
                if (z4) {
                    arrayList4.add(new jr0(9, true));
                } else {
                    arrayList4.add(new jr0(7, false));
                }
                this.g0.add(new jr0(6, xo6.M0(hh2.V(this.m0) ? 2131753560 : 2131753559, null)));
            }
            this.g0.add(new jr0(1, xo6.M0(2131748550, null)));
            this.g0.add(new jr0(3, this.X.boost_url));
            if (pq7.v1(this.W).r4.d2.f && hh2.N(this.m0)) {
                this.g0.add(new jr0(6, xo6.M0(hh2.V(this.m0) ? 2131753224 : 2131753223, null)));
                this.g0.add(new jr0(10, true));
                this.g0.add(new jr0(6, xo6.M0(hh2.V(this.m0) ? 2131753458 : 2131753457, null)));
            } else {
                this.g0.add(new jr0(6, ""));
            }
            this.g0.add(new jr0(15, false));
        }
        dr0 dr0Var = this.j0;
        if (z) {
            dr0Var.E(arrayList, this.g0);
        } else {
            dr0Var.f();
        }
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        Q0(false);
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        this.c.setItemAnimator(th3Var);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 2));
        Activity parentActivity = getParentActivity();
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.l0 = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        this.l0.addView(new er0(parentActivity), mgf.t(100, 100, 17, 0, j38.E1, 0, 0));
        ((ViewGroup) this.fragmentView).addView(this.l0, mgf.e(-1, -2, 17));
        this.l0.setAlpha(0.0f);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        LinearLayout linearLayout2 = this.l0;
        if (tL_premium_boostsStatus == null) {
            linearLayout2.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
            getMessagesController().H0().a(this.V, new br0(this, b));
        } else {
            linearLayout2.setVisibility(8);
            P0(null);
        }
        R0(false);
        return createView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.Y2) {
            if (i == j38.v3) {
                if (this.V == ((Long) objArr[2]).longValue()) {
                    this.X = (TL_stories.TL_premium_boostsStatus) objArr[0];
                    this.Y = (ak1) objArr[1];
                    return;
                }
                return;
            }
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        List fragmentStack = getParentLayout().getFragmentStack();
        e eVar = fragmentStack.size() >= 2 ? (e) ds1.n(2, fragmentStack) : null;
        if (eVar instanceof jd2) {
            ((ActionBarLayout) getParentLayout()).c0(eVar, false);
        }
        List fragmentStack2 = getParentLayout().getFragmentStack();
        e eVar2 = fragmentStack2.size() >= 2 ? (e) ds1.n(2, fragmentStack2) : null;
        if (!booleanValue) {
            finishFragment();
            if ((eVar2 instanceof ProfileActivity) || (eVar2 instanceof yx1)) {
                xp0.f(eVar2, chat, false);
                return;
            }
            return;
        }
        e eVar3 = fragmentStack2.size() >= 3 ? (e) ds1.n(3, fragmentStack2) : null;
        if (eVar2 instanceof ProfileActivity) {
            ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
        }
        finishFragment();
        if (eVar3 instanceof yx1) {
            xp0.f(eVar3, chat, true);
        }
        if (eVar2 instanceof yx1) {
            xp0.f(eVar2, chat, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.Y2);
        getNotificationCenter().b(this, j38.v3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.Y2);
        getNotificationCenter().n(this, j38.v3);
        super.onFragmentDestroy();
    }

    @Override // hd5
    public final zo9 r0() {
        return this.j0;
    }
}
