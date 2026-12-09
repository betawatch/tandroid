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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class le0 extends e implements zu7 {
    public int E;
    public int F;
    public int G;
    public aua a;
    public gic b;
    public d61 c;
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

    public final void a0(ArrayList arrayList, bic bicVar) {
        String M0 = kh6.M0(2131752812, null);
        String M02 = kh6.M0(2131752809, null);
        sgc sgcVar = new sgc(2);
        sgcVar.m = M0;
        sgcVar.p = M02;
        sgcVar.n = "RestrictedEmoji";
        sgcVar.o = "💤";
        arrayList.add(sgcVar);
        sgc i = sgc.i(1, kh6.M0(2131752795, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(sgc.D(null));
        if (this.r) {
            h99 d = i99.f(this.currentAccount).d("away");
            if (d != null) {
                sgc sgcVar2 = new sgc(17);
                sgcVar2.H = d;
                arrayList.add(sgcVar2);
            } else {
                sgc c = sgc.c(2, R.drawable.msg2_chats_add, kh6.M0(2131752811, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(sgc.D(null));
            arrayList.add(sgc.v(kh6.M0(2131752804, null)));
            sgc y = sgc.y(3, kh6.M0(2131752803, null));
            y.M(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                sgc y2 = sgc.y(4, kh6.M0(2131752796, null));
                y2.M(this.x == 1);
                arrayList.add(y2);
            }
            sgc y3 = sgc.y(5, kh6.M0(2131752802, null));
            y3.M(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(sgc.D(null));
                arrayList.add(sgc.v(kh6.M0(2131752804, null)));
                arrayList.add(sgc.f(kh6.M0(2131752798, null), kh6.Q(this.F), 8));
                arrayList.add(sgc.f(kh6.M0(2131752801, null), kh6.Q(this.G), 9));
            }
            arrayList.add(sgc.D(null));
            sgc i2 = sgc.i(10, kh6.M0(2131752806, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(sgc.D(kh6.M0(2131752805, null)));
            arrayList.add(sgc.v(kh6.M0(2131752662, null)));
            sgc y4 = sgc.y(6, kh6.M0(2131752755, null));
            y4.M(this.s);
            arrayList.add(y4);
            sgc y5 = sgc.y(7, kh6.M0(2131752750, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(sgc.D(null));
            this.c.a(arrayList, bicVar, true);
            arrayList.add(sgc.D(null));
        }
    }

    public final boolean b0() {
        d61 d61Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((d61Var = this.c) == null || !d61Var.g())) {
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
        h99 d = i99.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                gy0.E.a();
                View I1 = this.b.I1(2);
                int i = -this.f;
                this.f = i;
                bm.D3(i, I1, null);
                gic gicVar = this.b;
                gicVar.C0(gicVar.H1(2));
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
        getConnectionsManager().sendRequest(updatebusinessawaymessage, new tf(this, b));
        getMessagesStorage().m2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(kh6.M0(2131752812, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 6));
        this.a = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new bz(this, (byte) 10));
        this.c = d61Var;
        d61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        d61Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        gic gicVar = new gic(this, new c(this, (byte) 14), new je0(this, b), null);
        this.b = gicVar;
        gicVar.y1();
        this.b.setSectionsDrawBackground(true);
        gic gicVar2 = this.b;
        gicVar2.h3.r = false;
        frameLayout.addView(gicVar2, k1f.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        gic gicVar;
        bic bicVar;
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
        d61 d61Var = this.c;
        if (d61Var != null) {
            d61Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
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
                gicVar = this.b;
                if (gicVar != null && (bicVar = gicVar.h3) != null) {
                    bicVar.O(true);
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
            gicVar = this.b;
            if (gicVar != null) {
                bicVar.O(true);
            }
            Z(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        gicVar = this.b;
        if (gicVar != null) {
        }
        Z(true);
        this.e = true;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if (i != dv7.H1) {
            if (i == dv7.G0) {
                d0();
            }
        } else {
            gic gicVar = this.b;
            if (gicVar != null && (bicVar = gicVar.h3) != null) {
                bicVar.O(true);
            }
            Z(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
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
            String M0 = kh6.M0(2131743423, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131752794, null);
            alertDialog$Builder.j(kh6.M0(2131754201, null), new je0(this, (byte) 1));
            alertDialog$Builder.g(kh6.M0(2131747246, null), new je0(this, (byte) 2));
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.H1);
        getNotificationCenter().b(this, dv7.G0);
        i99.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.H1);
        getNotificationCenter().n(this, dv7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
