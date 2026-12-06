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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ge0 extends e implements ut7 {
    public int E;
    public int F;
    public int G;
    public dta a;
    public mhc b;
    public y51 c;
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

    public final void a0(ArrayList arrayList, hhc hhcVar) {
        String M0 = fg6.M0(2131752812, null);
        String M02 = fg6.M0(2131752809, null);
        yfc yfcVar = new yfc(2);
        yfcVar.m = M0;
        yfcVar.p = M02;
        yfcVar.n = "RestrictedEmoji";
        yfcVar.o = "💤";
        arrayList.add(yfcVar);
        yfc i = yfc.i(1, fg6.M0(2131752795, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(yfc.D(null));
        if (this.r) {
            c89 d = d89.f(this.currentAccount).d("away");
            if (d != null) {
                yfc yfcVar2 = new yfc(17);
                yfcVar2.H = d;
                arrayList.add(yfcVar2);
            } else {
                yfc c = yfc.c(2, R.drawable.msg2_chats_add, fg6.M0(2131752811, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yfc.D(null));
            arrayList.add(yfc.v(fg6.M0(2131752804, null)));
            yfc y = yfc.y(3, fg6.M0(2131752803, null));
            y.M(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                yfc y2 = yfc.y(4, fg6.M0(2131752796, null));
                y2.M(this.x == 1);
                arrayList.add(y2);
            }
            yfc y3 = yfc.y(5, fg6.M0(2131752802, null));
            y3.M(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(yfc.D(null));
                arrayList.add(yfc.v(fg6.M0(2131752804, null)));
                arrayList.add(yfc.f(fg6.M0(2131752798, null), fg6.Q(this.F), 8));
                arrayList.add(yfc.f(fg6.M0(2131752801, null), fg6.Q(this.G), 9));
            }
            arrayList.add(yfc.D(null));
            yfc i2 = yfc.i(10, fg6.M0(2131752806, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(yfc.D(fg6.M0(2131752805, null)));
            arrayList.add(yfc.v(fg6.M0(2131752662, null)));
            yfc y4 = yfc.y(6, fg6.M0(2131752755, null));
            y4.M(this.s);
            arrayList.add(y4);
            yfc y5 = yfc.y(7, fg6.M0(2131752750, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(yfc.D(null));
            this.c.a(arrayList, hhcVar, true);
            arrayList.add(yfc.D(null));
        }
    }

    public final boolean b0() {
        y51 y51Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((y51Var = this.c) == null || !y51Var.g())) {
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
        c89 d = d89.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                by0.E.a();
                View I1 = this.b.I1(2);
                int i = -this.f;
                this.f = i;
                ul.C3(i, I1, null);
                mhc mhcVar = this.b;
                mhcVar.C0(mhcVar.H1(2));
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
        getConnectionsManager().sendRequest(updatebusinessawaymessage, new nf(this, b));
        getMessagesStorage().m2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fg6.M0(2131752812, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 6));
        this.a = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        y51 y51Var = new y51(this, new k00(this, (byte) 8));
        this.c = y51Var;
        y51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        y51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        mhc mhcVar = new mhc(this, new c(this, (byte) 14), new ee0(this, b), null);
        this.b = mhcVar;
        mhcVar.y1();
        this.b.setSectionsDrawBackground(true);
        mhc mhcVar2 = this.b;
        mhcVar2.h3.r = false;
        frameLayout.addView(mhcVar2, n0f.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        mhc mhcVar;
        hhc hhcVar;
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
        y51 y51Var = this.c;
        if (y51Var != null) {
            y51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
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
                mhcVar = this.b;
                if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
                    hhcVar.O(true);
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
            mhcVar = this.b;
            if (mhcVar != null) {
                hhcVar.O(true);
            }
            Z(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        mhcVar = this.b;
        if (mhcVar != null) {
        }
        Z(true);
        this.e = true;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if (i != yt7.H1) {
            if (i == yt7.G0) {
                d0();
            }
        } else {
            mhc mhcVar = this.b;
            if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
                hhcVar.O(true);
            }
            Z(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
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
            String M0 = fg6.M0(2131743432, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131752794, null);
            alertDialog$Builder.j(fg6.M0(2131754201, null), new ee0(this, (byte) 1));
            alertDialog$Builder.g(fg6.M0(2131747255, null), new ee0(this, (byte) 2));
            showDialog(wdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.H1);
        getNotificationCenter().b(this, yt7.G0);
        d89.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.H1);
        getNotificationCenter().n(this, yt7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
