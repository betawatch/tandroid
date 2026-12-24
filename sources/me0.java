// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessAwayMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class me0 extends e implements tw7 {
    public int E;
    public int F;
    public int G;
    public gxa a;
    public pmc b;
    public a61 c;
    public boolean d;
    public boolean e;
    public int f;
    public TL_account.TL_businessAwayMessage h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    public final void Z(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(b0(), z);
    }

    public final void a0(ArrayList arrayList, jmc jmcVar) {
        String M0 = wi6.M0(2131752813, null);
        String M02 = wi6.M0(2131752810, null);
        ykc ykcVar = new ykc(2);
        ykcVar.m = M0;
        ykcVar.p = M02;
        ykcVar.n = "RestrictedEmoji";
        ykcVar.o = "💤";
        arrayList.add(ykcVar);
        ykc i = ykc.i(1, wi6.M0(2131752796, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(ykc.E(null));
        if (this.r) {
            ac9 d = bc9.f(this.currentAccount).d("away");
            if (d != null) {
                ykc ykcVar2 = new ykc(17);
                ykcVar2.H = d;
                arrayList.add(ykcVar2);
            } else {
                ykc c = ykc.c(2, R.drawable.msg2_chats_add, wi6.M0(2131752812, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ykc.E(null));
            arrayList.add(ykc.v(wi6.M0(2131752805, null)));
            ykc y = ykc.y(3, wi6.M0(2131752804, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                ykc y2 = ykc.y(4, wi6.M0(2131752797, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            ykc y3 = ykc.y(5, wi6.M0(2131752803, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(ykc.E(null));
                arrayList.add(ykc.v(wi6.M0(2131752805, null)));
                arrayList.add(ykc.f(wi6.M0(2131752799, null), wi6.Q(this.F), 8));
                arrayList.add(ykc.f(wi6.M0(2131752802, null), wi6.Q(this.G), 9));
            }
            arrayList.add(ykc.E(null));
            ykc i2 = ykc.i(10, wi6.M0(2131752807, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(ykc.E(wi6.M0(2131752806, null)));
            arrayList.add(ykc.v(wi6.M0(2131752663, null)));
            ykc y4 = ykc.y(6, wi6.M0(2131752756, null));
            y4.N(this.s);
            arrayList.add(y4);
            ykc y5 = ykc.y(7, wi6.M0(2131752751, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(ykc.E(null));
            this.c.a(arrayList, jmcVar, true);
            arrayList.add(ykc.E(null));
        }
    }

    public final boolean b0() {
        a61 a61Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((a61Var = this.c) == null || !a61Var.g())) {
                        byte b = this.n;
                        byte b2 = this.x;
                        if (b != b2 || this.h.offline_only != this.w || (b2 == 2 && (this.y != this.F || this.E != this.G))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void c0() {
        if (this.a.y.f) {
            return;
        }
        if (!b0()) {
            finishFragment();
            return;
        }
        ac9 d = bc9.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                cy0.E.a();
                View J1 = this.b.J1(2);
                int i = -this.f;
                this.f = i;
                bm.E3(i, J1, null);
                pmc pmcVar = this.b;
                pmcVar.E0(pmcVar.I1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        TLMethod_account_updateBusinessAwayMessage tLMethod_account_updateBusinessAwayMessage = new TLMethod_account_updateBusinessAwayMessage();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            tLMethod_account_updateBusinessAwayMessage.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
            } else if (b2 == 1) {
                tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
            } else if (b2 == 2) {
                TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                tL_businessAwayMessageScheduleCustom.start_date = this.F;
                tL_businessAwayMessageScheduleCustom.end_date = this.G;
                tLMethod_account_updateBusinessAwayMessage.message.schedule = tL_businessAwayMessageScheduleCustom;
            }
            if (a2 != null) {
                a2.flags2 |= 8;
                TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                a2.business_away_message = tL_businessAwayMessage;
                tL_businessAwayMessage.offline_only = this.w;
                tL_businessAwayMessage.shortcut_id = d.a;
                tL_businessAwayMessage.recipients = this.c.f();
                a2.business_away_message.schedule = tLMethod_account_updateBusinessAwayMessage.message.schedule;
            }
        } else if (a2 != null) {
            a2.flags2 &= -9;
            a2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessAwayMessage, new tf(this, b));
        getMessagesStorage().p2(a2, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131752813, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        a61 a61Var = new a61(this, new vz(this, (byte) 9));
        this.c = a61Var;
        a61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        a61Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        pmc pmcVar = new pmc(this, new c(this, (byte) 14), new ke0(this, b), null);
        this.b = pmcVar;
        pmcVar.z1();
        this.b.setSectionsDrawBackground(true);
        pmc pmcVar2 = this.b;
        pmcVar2.g3.r = false;
        frameLayout.addView(pmcVar2, o6f.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        pmc pmcVar;
        jmc jmcVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        if (a2 == null) {
            getMessagesController().q3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = a2.business_away_message;
        this.h = tL_businessAwayMessage;
        this.d = a2.business_work_hours != null;
        this.r = tL_businessAwayMessage != null;
        this.s = tL_businessAwayMessage != null ? tL_businessAwayMessage.recipients.exclude_selected : true;
        this.w = tL_businessAwayMessage != null ? tL_businessAwayMessage.offline_only : true;
        a61 a61Var = this.c;
        if (a61Var != null) {
            a61Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage2 = this.h;
        if (tL_businessAwayMessage2 != null) {
            TL_account.BusinessAwayMessageSchedule businessAwayMessageSchedule = tL_businessAwayMessage2.schedule;
            if (businessAwayMessageSchedule instanceof TL_account.TL_businessAwayMessageScheduleCustom) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = (TL_account.TL_businessAwayMessageScheduleCustom) businessAwayMessageSchedule;
                int i = tL_businessAwayMessageScheduleCustom.start_date;
                this.y = i;
                this.F = i;
                int i2 = tL_businessAwayMessageScheduleCustom.end_date;
                this.E = i2;
                this.G = i2;
                pmcVar = this.b;
                if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
                    jmcVar.O(true);
                }
                Z(true);
                this.e = true;
            }
        }
        this.F = getConnectionsManager().getCurrentTime();
        this.G = getConnectionsManager().getCurrentTime() + 86400;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage3 = this.h;
        if (tL_businessAwayMessage3 != null) {
            TL_account.BusinessAwayMessageSchedule businessAwayMessageSchedule2 = tL_businessAwayMessage3.schedule;
            if (businessAwayMessageSchedule2 instanceof TL_account.TL_businessAwayMessageScheduleAlways) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (businessAwayMessageSchedule2 instanceof TL_account.TL_businessAwayMessageScheduleOutsideWorkHours) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            pmcVar = this.b;
            if (pmcVar != null) {
                jmcVar.O(true);
            }
            Z(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        pmcVar = this.b;
        if (pmcVar != null) {
        }
        Z(true);
        this.e = true;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if (i != xw7.H1) {
            if (i == xw7.G0) {
                d0();
            }
        } else {
            pmc pmcVar = this.b;
            if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
                jmcVar.O(true);
            }
            Z(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!b0()) {
            return super.onBackPressed(z);
        }
        if (z) {
            if (!this.r) {
                c0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131743312, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131752795, null);
            alertDialog$Builder.j(wi6.M0(2131754201, null), new ke0(this, (byte) 1));
            alertDialog$Builder.g(wi6.M0(2131747173, null), new ke0(this, (byte) 2));
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.H1);
        getNotificationCenter().b(this, xw7.G0);
        bc9.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.H1);
        getNotificationCenter().n(this, xw7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
