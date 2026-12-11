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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class le0 extends e implements nu7 {
    public int E;
    public int F;
    public int G;
    public tta a;
    public whc b;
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

    public final void a0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(c0(), z);
    }

    public final void b0(ArrayList arrayList, rhc rhcVar) {
        String M0 = jh6.M0(2131752813, null);
        String M02 = jh6.M0(2131752810, null);
        ggc ggcVar = new ggc(2);
        ggcVar.m = M0;
        ggcVar.p = M02;
        ggcVar.n = "RestrictedEmoji";
        ggcVar.o = "💤";
        arrayList.add(ggcVar);
        ggc i = ggc.i(1, jh6.M0(2131752796, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(ggc.D(null));
        if (this.r) {
            y89 d = z89.f(this.currentAccount).d("away");
            if (d != null) {
                ggc ggcVar2 = new ggc(17);
                ggcVar2.H = d;
                arrayList.add(ggcVar2);
            } else {
                ggc c = ggc.c(2, R.drawable.msg2_chats_add, jh6.M0(2131752812, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ggc.D(null));
            arrayList.add(ggc.v(jh6.M0(2131752805, null)));
            ggc y = ggc.y(3, jh6.M0(2131752804, null));
            y.M(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                ggc y2 = ggc.y(4, jh6.M0(2131752797, null));
                y2.M(this.x == 1);
                arrayList.add(y2);
            }
            ggc y3 = ggc.y(5, jh6.M0(2131752803, null));
            y3.M(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(ggc.D(null));
                arrayList.add(ggc.v(jh6.M0(2131752805, null)));
                arrayList.add(ggc.f(jh6.M0(2131752799, null), jh6.Q(this.F), 8));
                arrayList.add(ggc.f(jh6.M0(2131752802, null), jh6.Q(this.G), 9));
            }
            arrayList.add(ggc.D(null));
            ggc i2 = ggc.i(10, jh6.M0(2131752807, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(ggc.D(jh6.M0(2131752806, null)));
            arrayList.add(ggc.v(jh6.M0(2131752663, null)));
            ggc y4 = ggc.y(6, jh6.M0(2131752756, null));
            y4.M(this.s);
            arrayList.add(y4);
            ggc y5 = ggc.y(7, jh6.M0(2131752751, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(ggc.D(null));
            this.c.a(arrayList, rhcVar, true);
            arrayList.add(ggc.D(null));
        }
    }

    public final boolean c0() {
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

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131752813, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 7));
        this.a = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        byte b = 0;
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new tz(this, (byte) 9));
        this.c = d61Var;
        d61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        d61Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        whc whcVar = new whc(this, new c(this, (byte) 14), new je0(this, b), null);
        this.b = whcVar;
        whcVar.y1();
        this.b.setSectionsDrawBackground(true);
        whc whcVar2 = this.b;
        whcVar2.h3.r = false;
        frameLayout.addView(whcVar2, b1f.c(-1.0f, -1));
        e0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        if (this.a.y.f) {
            return;
        }
        if (!c0()) {
            finishFragment();
            return;
        }
        y89 d = z89.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                gy0.E.a();
                View I1 = this.b.I1(2);
                int i = -this.f;
                this.f = i;
                am.D3(i, I1, null);
                whc whcVar = this.b;
                whcVar.C0(whcVar.H1(2));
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
        getConnectionsManager().sendRequest(updatebusinessawaymessage, new sf(this, b));
        getMessagesStorage().m2(Y1, false);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if (i != ru7.H1) {
            if (i == ru7.G0) {
                e0();
            }
        } else {
            whc whcVar = this.b;
            if (whcVar != null && (rhcVar = whcVar.h3) != null) {
                rhcVar.O(true);
            }
            a0(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0() {
        whc whcVar;
        rhc rhcVar;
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
                whcVar = this.b;
                if (whcVar != null && (rhcVar = whcVar.h3) != null) {
                    rhcVar.O(true);
                }
                a0(true);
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
            whcVar = this.b;
            if (whcVar != null) {
                rhcVar.O(true);
            }
            a0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        whcVar = this.b;
        if (whcVar != null) {
        }
        a0(true);
        this.e = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!c0()) {
            return super.onBackPressed(z);
        }
        if (z) {
            if (!this.r) {
                d0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131743409, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131752795, null);
            alertDialog$Builder.j(jh6.M0(2131754201, null), new je0(this, (byte) 1));
            alertDialog$Builder.g(jh6.M0(2131747238, null), new je0(this, (byte) 2));
            showDialog(ceVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.H1);
        getNotificationCenter().b(this, ru7.G0);
        z89.f(this.currentAccount).h();
        e0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.H1);
        getNotificationCenter().n(this, ru7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
