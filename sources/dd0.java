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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dd0 extends e implements hq7 {
    public int E;
    public int F;
    public int G;
    public fpa a;
    public odc b;
    public v41 c;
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

    public final void Y(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(a0(), z);
    }

    public final void Z(ArrayList arrayList, jdc jdcVar) {
        String M0 = xd6.M0(2131752811, null);
        String M02 = xd6.M0(2131752808, null);
        acc accVar = new acc(2);
        accVar.m = M0;
        accVar.p = M02;
        accVar.n = "RestrictedEmoji";
        accVar.o = "💤";
        arrayList.add(accVar);
        acc i = acc.i(1, xd6.M0(2131752794, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(acc.C(null));
        if (this.r) {
            o49 d = p49.f(this.currentAccount).d("away");
            if (d != null) {
                acc accVar2 = new acc(17);
                accVar2.H = d;
                arrayList.add(accVar2);
            } else {
                acc c = acc.c(2, R.drawable.msg2_chats_add, xd6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(acc.C(null));
            arrayList.add(acc.u(xd6.M0(2131752803, null)));
            acc x = acc.x(3, xd6.M0(2131752802, null));
            x.L(this.x == 0);
            arrayList.add(x);
            if (this.d) {
                acc x2 = acc.x(4, xd6.M0(2131752795, null));
                x2.L(this.x == 1);
                arrayList.add(x2);
            }
            acc x3 = acc.x(5, xd6.M0(2131752801, null));
            x3.L(this.x == 2);
            arrayList.add(x3);
            if (this.x == 2) {
                arrayList.add(acc.C(null));
                arrayList.add(acc.u(xd6.M0(2131752803, null)));
                arrayList.add(acc.f(xd6.M0(2131752797, null), xd6.Q(this.F), 8));
                arrayList.add(acc.f(xd6.M0(2131752800, null), xd6.Q(this.G), 9));
            }
            arrayList.add(acc.C(null));
            acc i2 = acc.i(10, xd6.M0(2131752805, null));
            i2.L(this.w);
            arrayList.add(i2);
            arrayList.add(acc.C(xd6.M0(2131752804, null)));
            arrayList.add(acc.u(xd6.M0(2131752661, null)));
            acc x4 = acc.x(6, xd6.M0(2131752754, null));
            x4.L(this.s);
            arrayList.add(x4);
            acc x5 = acc.x(7, xd6.M0(2131752749, null));
            x5.L(!this.s);
            arrayList.add(x5);
            arrayList.add(acc.C(null));
            this.c.a(arrayList, jdcVar, true);
            arrayList.add(acc.C(null));
        }
    }

    public final boolean a0() {
        v41 v41Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((v41Var = this.c) == null || !v41Var.g())) {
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

    public final void b0() {
        if (this.a.y.f) {
            return;
        }
        if (!a0()) {
            finishFragment();
            return;
        }
        o49 d = p49.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                yw0.E.a();
                View E1 = this.b.E1(2);
                int i = -this.f;
                this.f = i;
                hl.B3(i, E1, null);
                odc odcVar = this.b;
                odcVar.B0(odcVar.D1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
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
            if (Y1 != null) {
                Y1.flags2 |= 8;
                TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                Y1.business_away_message = tL_businessAwayMessage;
                tL_businessAwayMessage.offline_only = this.w;
                tL_businessAwayMessage.shortcut_id = d.a;
                tL_businessAwayMessage.recipients = this.c.f();
                Y1.business_away_message.schedule = updatebusinessawaymessage.message.schedule;
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -9;
            Y1.business_away_message = null;
        }
        getConnectionsManager().sendRequest(updatebusinessawaymessage, new ye(this, b));
        getMessagesStorage().l2(Y1, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        odc odcVar;
        jdc jdcVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = Y1.business_away_message;
        this.h = tL_businessAwayMessage;
        this.d = Y1.business_work_hours != null;
        this.r = tL_businessAwayMessage != null;
        this.s = tL_businessAwayMessage != null ? tL_businessAwayMessage.recipients.exclude_selected : true;
        this.w = tL_businessAwayMessage != null ? tL_businessAwayMessage.offline_only : true;
        v41 v41Var = this.c;
        if (v41Var != null) {
            v41Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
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
                odcVar = this.b;
                if (odcVar != null && (jdcVar = odcVar.g3) != null) {
                    jdcVar.O(true);
                }
                Y(true);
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
            odcVar = this.b;
            if (odcVar != null) {
                jdcVar.O(true);
            }
            Y(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        odcVar = this.b;
        if (odcVar != null) {
        }
        Y(true);
        this.e = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xd6.M0(2131752811, null));
        byte b = 6;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, b));
        this.a = this.simpleActionBar.t(xd6.M0(2131745666, null));
        byte b2 = 0;
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        v41 v41Var = new v41(this, new oz(this, b));
        this.c = v41Var;
        v41Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        v41Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        odc odcVar = new odc(this, new c(this, (byte) 14), new bd0(this, b2), null);
        this.b = odcVar;
        odcVar.u1();
        this.b.setSectionsDrawBackground(true);
        odc odcVar2 = this.b;
        odcVar2.g3.r = false;
        frameLayout.addView(odcVar2, rwe.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if (i != lq7.F1) {
            if (i == lq7.E0) {
                c0();
            }
        } else {
            odc odcVar = this.b;
            if (odcVar != null && (jdcVar = odcVar.g3) != null) {
                jdcVar.O(true);
            }
            Y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!a0()) {
            return super.onBackPressed(z);
        }
        if (z) {
            if (!this.r) {
                b0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xd6.M0(2131743482, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131752793, null);
            alertDialog$Builder.j(xd6.M0(2131754201, null), new bd0(this, (byte) 1));
            alertDialog$Builder.g(xd6.M0(2131747299, null), new bd0(this, (byte) 2));
            showDialog(idVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.F1);
        getNotificationCenter().b(this, lq7.E0);
        p49.f(this.currentAccount).h();
        c0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.F1);
        getNotificationCenter().n(this, lq7.E0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
