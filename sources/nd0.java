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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nd0 extends e implements kr7 {
    public int E;
    public int F;
    public int G;
    public oqa a;
    public vec b;
    public g51 c;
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

    public final void a0(ArrayList arrayList, qec qecVar) {
        String M0 = ue6.M0(2131752811, null);
        String M02 = ue6.M0(2131752808, null);
        hdc hdcVar = new hdc(2);
        hdcVar.m = M0;
        hdcVar.p = M02;
        hdcVar.n = "RestrictedEmoji";
        hdcVar.o = "💤";
        arrayList.add(hdcVar);
        hdc i = hdc.i(1, ue6.M0(2131752794, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(hdc.D(null));
        if (this.r) {
            s59 d = t59.f(this.currentAccount).d("away");
            if (d != null) {
                hdc hdcVar2 = new hdc(17);
                hdcVar2.H = d;
                arrayList.add(hdcVar2);
            } else {
                hdc c = hdc.c(2, R.drawable.msg2_chats_add, ue6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(hdc.D(null));
            arrayList.add(hdc.v(ue6.M0(2131752803, null)));
            hdc y = hdc.y(3, ue6.M0(2131752802, null));
            y.M(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                hdc y2 = hdc.y(4, ue6.M0(2131752795, null));
                y2.M(this.x == 1);
                arrayList.add(y2);
            }
            hdc y3 = hdc.y(5, ue6.M0(2131752801, null));
            y3.M(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(hdc.D(null));
                arrayList.add(hdc.v(ue6.M0(2131752803, null)));
                arrayList.add(hdc.f(ue6.M0(2131752797, null), ue6.Q(this.F), 8));
                arrayList.add(hdc.f(ue6.M0(2131752800, null), ue6.Q(this.G), 9));
            }
            arrayList.add(hdc.D(null));
            hdc i2 = hdc.i(10, ue6.M0(2131752805, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(hdc.D(ue6.M0(2131752804, null)));
            arrayList.add(hdc.v(ue6.M0(2131752661, null)));
            hdc y4 = hdc.y(6, ue6.M0(2131752754, null));
            y4.M(this.s);
            arrayList.add(y4);
            hdc y5 = hdc.y(7, ue6.M0(2131752749, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(hdc.D(null));
            this.c.a(arrayList, qecVar, true);
            arrayList.add(hdc.D(null));
        }
    }

    public final boolean b0() {
        g51 g51Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((g51Var = this.c) == null || !g51Var.g())) {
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
        s59 d = t59.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                jx0.E.a();
                View H1 = this.b.H1(2);
                int i = -this.f;
                this.f = i;
                gl.B3(i, H1, null);
                vec vecVar = this.b;
                vecVar.C0(vecVar.G1(2));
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
        getConnectionsManager().sendRequest(updatebusinessawaymessage, new xe(this, b));
        getMessagesStorage().l2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ue6.M0(2131752811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.C(1, ue6.M0(2131745664, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        g51 g51Var = new g51(this, new rz(this, (byte) 8));
        this.c = g51Var;
        g51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        g51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        vec vecVar = new vec(this, new c(this, (byte) 14), new ld0(this, b), null);
        this.b = vecVar;
        vecVar.x1();
        this.b.setSectionsDrawBackground(true);
        vec vecVar2 = this.b;
        vecVar2.g3.r = false;
        frameLayout.addView(vecVar2, vxe.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        vec vecVar;
        qec qecVar;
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
        g51 g51Var = this.c;
        if (g51Var != null) {
            g51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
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
                vecVar = this.b;
                if (vecVar != null && (qecVar = vecVar.g3) != null) {
                    qecVar.O(true);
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
            vecVar = this.b;
            if (vecVar != null) {
                qecVar.O(true);
            }
            Z(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        vecVar = this.b;
        if (vecVar != null) {
        }
        Z(true);
        this.e = true;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if (i != or7.F1) {
            if (i == or7.E0) {
                d0();
            }
        } else {
            vec vecVar = this.b;
            if (vecVar != null && (qecVar = vecVar.g3) != null) {
                qecVar.O(true);
            }
            Z(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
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
            String M0 = ue6.M0(2131743480, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131752793, null);
            alertDialog$Builder.j(ue6.M0(2131754201, null), new ld0(this, (byte) 1));
            alertDialog$Builder.g(ue6.M0(2131747297, null), new ld0(this, (byte) 2));
            showDialog(hdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.F1);
        getNotificationCenter().b(this, or7.E0);
        t59.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.F1);
        getNotificationCenter().n(this, or7.E0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
