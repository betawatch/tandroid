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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ip0 extends w45 implements as7 {
    public final long S;
    public final int T;
    public TL_stories.TL_premium_boostsStatus U;
    public xh1 V;
    public ScrollSlidingTextTabStrip W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public int a0;
    public boolean b0;
    public int c0;
    public final ArrayList d0;
    public int e0;
    public LimitPreviewView f0;
    public final bp0 g0;
    public boolean h0;
    public LinearLayout i0;
    public final TLRPC.Chat j0;
    public String k0;
    public String l0;
    public byte m0;
    public byte n0;
    public int o0;
    public int p0;

    public ip0(long j) {
        int i = ygc.t0;
        this.T = i;
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = 0;
        this.g0 = new bp0(this);
        this.k0 = "";
        this.l0 = "";
        this.m0 = (byte) 5;
        this.n0 = (byte) 5;
        this.S = j;
        this.j0 = zg7.s1(i).M0(Long.valueOf(-j));
    }

    public final void E0(Context context, View view, int i) {
        if (view instanceof i15) {
            i15 i15Var = (i15) view;
            TL_stories.Boost boost = i15Var.getBoost();
            boolean z = boost.giveaway;
            if (!z || boost.stars <= 0) {
                boolean z2 = boost.gift;
                if (((z2 || z) && boost.user_id >= 0) || boost.unclaimed) {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                    tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                    tL_payments_checkedGiftCode.to_id = boost.user_id;
                    tL_payments_checkedGiftCode.from_id = zg7.s1(ygc.t0).y1(-this.j0.id);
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
                    new cz4(this, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                } else if (z && boost.user_id == -1) {
                    a31 a31Var = new a31(getParentActivity(), getResourceProvider());
                    a31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                    a31Var.b.setText(pf6.M0(2131753288, null));
                    a31Var.b.setSingleLine(false);
                    a31Var.b.setMaxLines(2);
                    t31.g(this, a31Var, 2750).j();
                } else if (!z2 && !z) {
                    presentFragment(ProfileActivity.Q2(i15Var.getDialogId()));
                }
            } else {
                f5b.i1(context, this.T, this.S, boost, getResourceProvider());
            }
        }
        boolean z3 = view instanceof qqb;
        long j = this.S;
        if (z3) {
            ao0.y0(this, this.resourceProvider, j, null);
        }
        if (view instanceof l15) {
            ao0.y0(this, this.resourceProvider, j, ((l15) view).getPrepaidGiveaway());
        }
        if (((hp0) this.d0.get(i)).a == 9) {
            H0(Boolean.valueOf(this.e0 == 1));
        }
    }

    public final void F0(CountDownLatch countDownLatch, yo0 yo0Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.n0;
        tL_premium_getBoostsList.offset = this.k0;
        int i = this.T;
        tL_premium_getBoostsList.peer = zg7.s1(i).j1(this.S);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new co0((Object) this, (Object) countDownLatch, (Object) yo0Var, (byte) 4), 2);
    }

    public final void G0(CountDownLatch countDownLatch, yo0 yo0Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.m0;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.l0;
        int i = this.T;
        tL_premium_getBoostsList.peer = zg7.s1(i).j1(this.S);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new co0((Object) this, (Object) countDownLatch, (Object) yo0Var, (byte) 5), 2);
    }

    public final void H0(Boolean bool) {
        if (this.h0) {
            return;
        }
        byte b = 1;
        this.h0 = true;
        if (bool == null) {
            Utilities.e.c(new yo0(this, b));
        } else if (bool.booleanValue()) {
            G0(null, new yo0(this, (byte) 2));
        } else {
            F0(null, new yo0(this, (byte) 3));
        }
    }

    public final void I0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        if (this.f0 == null) {
            LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_limit_boost, 0, 0, this.resourceProvider);
            this.f0 = limitPreviewView;
            limitPreviewView.d0 = true;
            limitPreviewView.setDarkGradientProvider(new ah0(this, (byte) 8));
        }
        if (this.f0.getParent() != null) {
            ((ViewGroup) this.f0.getParent()).removeView(this.f0);
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.U;
        if (tL_premium_boostsStatus != null) {
            this.f0.h(tL_premium_boostsStatus, false);
            if (z) {
                this.f0.setAlpha(0.0f);
                this.f0.animate().alpha(1.0f).start();
            }
        }
        TLRPC.Chat chat = this.j0;
        String M0 = pf6.M0(ne2.V(chat) ? 2131753574 : 2131753572, null);
        SpannableStringBuilder T2 = ol.T2(pf6.M0(ne2.V(chat) ? 2131753573 : 2131753571, null));
        dp0 dp0Var = new dp0(getParentActivity());
        dp0Var.addView(this.U != null ? this.f0 : new View(dp0Var.getContext()), tye.d(-1, this.U != null ? -2.0f : 110.0f, 0, 8.0f, 46.0f, 8.0f, 33.0f));
        j0(M0, T2, dp0Var, new fp0(this, getParentActivity()));
    }

    public final void J0(boolean z) {
        ArrayList arrayList = new ArrayList(this.d0);
        this.d0.clear();
        this.d0.add(new hp0(14, false));
        if (this.U != null) {
            this.d0.add(new hp0(16, pf6.M0(2131744538, null)));
            this.d0.add(new hp0(0, false));
            this.d0.add(new hp0(2, false));
            if (this.U.prepaid_giveaways.size() > 0) {
                this.d0.add(new hp0(12, pf6.M0(2131753309, null)));
                int i = 0;
                while (i < this.U.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.U.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.d0;
                    boolean z2 = i == this.U.prepaid_giveaways.size() - 1;
                    hp0 hp0Var = new hp0(11, true);
                    hp0Var.e = prepaidGiveaway;
                    hp0Var.f = z2;
                    arrayList2.add(hp0Var);
                    i++;
                }
                this.d0.add(new hp0(6, pf6.M0(2131753271, null)));
            }
            this.d0.add(new hp0(13, pf6.M0(2131753591, null)));
            if (this.e0 == 0) {
                if (this.X.isEmpty()) {
                    this.d0.add(new hp0(8, false));
                    this.d0.add(new hp0(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.X.size()) {
                        this.d0.add(new hp0((TL_stories.Boost) this.X.get(i2), i2 == this.X.size() - 1 && !this.Z, this.e0));
                        i2++;
                    }
                    boolean z3 = this.Z;
                    ArrayList arrayList3 = this.d0;
                    if (z3) {
                        arrayList3.add(new hp0(9, true));
                    } else {
                        arrayList3.add(new hp0(7, false));
                    }
                    this.d0.add(new hp0(6, pf6.M0(ne2.V(this.j0) ? 2131753590 : 2131753589, null)));
                }
            } else if (this.Y.isEmpty()) {
                this.d0.add(new hp0(8, false));
                this.d0.add(new hp0(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.Y.size()) {
                    this.d0.add(new hp0((TL_stories.Boost) this.Y.get(i3), i3 == this.Y.size() - 1 && !this.b0, this.e0));
                    i3++;
                }
                boolean z4 = this.b0;
                ArrayList arrayList4 = this.d0;
                if (z4) {
                    arrayList4.add(new hp0(9, true));
                } else {
                    arrayList4.add(new hp0(7, false));
                }
                this.d0.add(new hp0(6, pf6.M0(ne2.V(this.j0) ? 2131753590 : 2131753589, null)));
            }
            this.d0.add(new hp0(1, pf6.M0(2131748657, null)));
            this.d0.add(new hp0(3, this.U.boost_url));
            if (zg7.s1(this.T).l4.X1.f && ne2.N(this.j0)) {
                this.d0.add(new hp0(6, pf6.M0(ne2.V(this.j0) ? 2131753254 : 2131753253, null)));
                this.d0.add(new hp0(10, true));
                this.d0.add(new hp0(6, pf6.M0(ne2.V(this.j0) ? 2131753488 : 2131753487, null)));
            } else {
                this.d0.add(new hp0(6, ""));
            }
            this.d0.add(new hp0(15, false));
        }
        bp0 bp0Var = this.g0;
        if (z) {
            bp0Var.E(arrayList, this.d0);
        } else {
            bp0Var.f();
        }
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        I0(false);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 2));
        Activity parentActivity = getParentActivity();
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.i0 = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        this.i0.addView(new cp0(parentActivity), tye.t(100, 100, 17, 0, es7.E1, 0, 0));
        ((ViewGroup) this.fragmentView).addView(this.i0, tye.e(-1, -2, 17));
        this.i0.setAlpha(0.0f);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.U;
        LinearLayout linearLayout2 = this.i0;
        if (tL_premium_boostsStatus == null) {
            linearLayout2.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
            getMessagesController().G0().a(this.S, new zo0(this, b));
        } else {
            linearLayout2.setVisibility(8);
            H0(null);
        }
        J0(false);
        return createView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.W2) {
            if (i == es7.q3) {
                if (this.S == ((Long) objArr[2]).longValue()) {
                    this.U = (TL_stories.TL_premium_boostsStatus) objArr[0];
                    this.V = (xh1) objArr[1];
                    return;
                }
                return;
            }
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        List fragmentStack = getParentLayout().getFragmentStack();
        e eVar = fragmentStack.size() >= 2 ? (e) cq1.m(2, fragmentStack) : null;
        if (eVar instanceof ua2) {
            ((ActionBarLayout) getParentLayout()).c0(eVar, false);
        }
        List fragmentStack2 = getParentLayout().getFragmentStack();
        e eVar2 = fragmentStack2.size() >= 2 ? (e) cq1.m(2, fragmentStack2) : null;
        if (!booleanValue) {
            finishFragment();
            if ((eVar2 instanceof ProfileActivity) || (eVar2 instanceof bw1)) {
                vn0.f(eVar2, chat, false);
                return;
            }
            return;
        }
        e eVar3 = fragmentStack2.size() >= 3 ? (e) cq1.m(3, fragmentStack2) : null;
        if (eVar2 instanceof ProfileActivity) {
            ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
        }
        finishFragment();
        if (eVar3 instanceof bw1) {
            vn0.f(eVar3, chat, true);
        }
        if (eVar2 instanceof bw1) {
            vn0.f(eVar2, chat, true);
        }
    }

    @Override // w45
    public final sc9 k0() {
        return this.g0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.W2);
        getNotificationCenter().b(this, es7.q3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.W2);
        getNotificationCenter().n(this, es7.q3);
        super.onFragmentDestroy();
    }
}
