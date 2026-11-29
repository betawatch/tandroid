// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class de0 extends e implements kp7 {
    public int E;
    public int F;
    public int G;
    public hoa a;
    public scc b;
    public u51 c;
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

    public final void a0(ArrayList arrayList, ncc nccVar) {
        String M0 = nd6.M0(2131752787, null);
        String M02 = nd6.M0(2131752784, null);
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.p = M02;
        ebcVar.n = "RestrictedEmoji";
        ebcVar.o = "💤";
        arrayList.add(ebcVar);
        ebc i = ebc.i(1, nd6.M0(2131752770, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(ebc.C(null));
        if (this.r) {
            p39 d = q39.f(this.currentAccount).d("away");
            if (d != null) {
                ebc ebcVar2 = new ebc(17);
                ebcVar2.H = d;
                arrayList.add(ebcVar2);
            } else {
                ebc c = ebc.c(2, R.drawable.msg2_chats_add, nd6.M0(2131752786, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ebc.C(null));
            arrayList.add(ebc.u(nd6.M0(2131752779, null)));
            ebc x = ebc.x(3, nd6.M0(2131752778, null));
            x.L(this.x == 0);
            arrayList.add(x);
            if (this.d) {
                ebc x2 = ebc.x(4, nd6.M0(2131752771, null));
                x2.L(this.x == 1);
                arrayList.add(x2);
            }
            ebc x3 = ebc.x(5, nd6.M0(2131752777, null));
            x3.L(this.x == 2);
            arrayList.add(x3);
            if (this.x == 2) {
                arrayList.add(ebc.C(null));
                arrayList.add(ebc.u(nd6.M0(2131752779, null)));
                arrayList.add(ebc.f(nd6.M0(2131752773, null), nd6.Q(this.F), 8));
                arrayList.add(ebc.f(nd6.M0(2131752776, null), nd6.Q(this.G), 9));
            }
            arrayList.add(ebc.C(null));
            ebc i2 = ebc.i(10, nd6.M0(2131752781, null));
            i2.L(this.w);
            arrayList.add(i2);
            arrayList.add(ebc.C(nd6.M0(2131752780, null)));
            arrayList.add(ebc.u(nd6.M0(2131752637, null)));
            ebc x4 = ebc.x(6, nd6.M0(2131752730, null));
            x4.L(this.s);
            arrayList.add(x4);
            ebc x5 = ebc.x(7, nd6.M0(2131752725, null));
            x5.L(!this.s);
            arrayList.add(x5);
            arrayList.add(ebc.C(null));
            this.c.a(arrayList, nccVar, true);
            arrayList.add(ebc.C(null));
        }
    }

    public final boolean b0() {
        u51 u51Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((u51Var = this.c) == null || !u51Var.g())) {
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
        p39 d = q39.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                xx0.E.a();
                View D1 = this.b.D1(2);
                int i = -this.f;
                this.f = i;
                hm.A3(i, D1, null);
                scc sccVar = this.b;
                sccVar.A0(sccVar.C1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        TL_account.updateBusinessAwayMessage updatebusinessawaymessage = new TL_account.updateBusinessAwayMessage();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            updatebusinessawaymessage.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                updatebusinessawaymessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
            } else if (b2 == 1) {
                updatebusinessawaymessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
            } else if (b2 == 2) {
                TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                tL_businessAwayMessageScheduleCustom.start_date = this.F;
                tL_businessAwayMessageScheduleCustom.end_date = this.G;
                updatebusinessawaymessage.message.schedule = tL_businessAwayMessageScheduleCustom;
            }
            updatebusinessawaymessage.flags |= 1;
            if (Z1 != null) {
                Z1.flags2 |= 8;
                TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                Z1.business_away_message = tL_businessAwayMessage;
                tL_businessAwayMessage.offline_only = this.w;
                tL_businessAwayMessage.shortcut_id = d.a;
                tL_businessAwayMessage.recipients = this.c.f();
                Z1.business_away_message.schedule = updatebusinessawaymessage.message.schedule;
            }
        } else if (Z1 != null) {
            Z1.flags2 &= -9;
            Z1.business_away_message = null;
        }
        getConnectionsManager().sendRequest(updatebusinessawaymessage, new zf(this, b));
        getMessagesStorage().l2(Z1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(nd6.M0(2131752787, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.u(nd6.M0(2131745642, null));
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u51 u51Var = new u51(this, new f00(this, (byte) 8));
        this.c = u51Var;
        u51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        u51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        scc sccVar = new scc(this, new c(this, (byte) 14), new be0(this, b), null);
        this.b = sccVar;
        sccVar.t1();
        this.b.setSectionsDrawBackground(true);
        scc sccVar2 = this.b;
        sccVar2.g3.r = false;
        frameLayout.addView(sccVar2, dve.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        scc sccVar;
        ncc nccVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        if (Z1 == null) {
            getMessagesController().p3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = Z1.business_away_message;
        this.h = tL_businessAwayMessage;
        this.d = Z1.business_work_hours != null;
        this.r = tL_businessAwayMessage != null;
        this.s = tL_businessAwayMessage != null ? tL_businessAwayMessage.recipients.exclude_selected : true;
        this.w = tL_businessAwayMessage != null ? tL_businessAwayMessage.offline_only : true;
        u51 u51Var = this.c;
        if (u51Var != null) {
            u51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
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
                sccVar = this.b;
                if (sccVar != null && (nccVar = sccVar.g3) != null) {
                    nccVar.O(true);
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
            sccVar = this.b;
            if (sccVar != null) {
                nccVar.O(true);
            }
            Z(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        sccVar = this.b;
        if (sccVar != null) {
        }
        Z(true);
        this.e = true;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if (i != op7.F1) {
            if (i == op7.E0) {
                d0();
            }
        } else {
            scc sccVar = this.b;
            if (sccVar != null && (nccVar = sccVar.g3) != null) {
                nccVar.O(true);
            }
            Z(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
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
            String M0 = nd6.M0(2131743458, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131752769, null);
            alertDialog$Builder.j(nd6.M0(2131754177, null), new be0(this, (byte) 1));
            alertDialog$Builder.g(nd6.M0(2131747275, null), new be0(this, (byte) 2));
            showDialog(ieVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.F1);
        getNotificationCenter().b(this, op7.E0);
        q39.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.F1);
        getNotificationCenter().n(this, op7.E0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
