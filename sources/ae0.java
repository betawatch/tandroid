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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ae0 extends e implements zr7 {
    public int E;
    public int F;
    public int G;
    public dra a;
    public pfc b;
    public s51 c;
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

    public final void a0(ArrayList arrayList, kfc kfcVar) {
        String M0 = of6.M0(2131752811, null);
        String M02 = of6.M0(2131752808, null);
        bec becVar = new bec(2);
        becVar.m = M0;
        becVar.p = M02;
        becVar.n = "RestrictedEmoji";
        becVar.o = "💤";
        arrayList.add(becVar);
        bec i = bec.i(1, of6.M0(2131752794, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(bec.D(null));
        if (this.r) {
            j69 d = k69.f(this.currentAccount).d("away");
            if (d != null) {
                bec becVar2 = new bec(17);
                becVar2.H = d;
                arrayList.add(becVar2);
            } else {
                bec c = bec.c(2, R.drawable.msg2_chats_add, of6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(bec.D(null));
            arrayList.add(bec.v(of6.M0(2131752803, null)));
            bec y = bec.y(3, of6.M0(2131752802, null));
            y.M(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                bec y2 = bec.y(4, of6.M0(2131752795, null));
                y2.M(this.x == 1);
                arrayList.add(y2);
            }
            bec y3 = bec.y(5, of6.M0(2131752801, null));
            y3.M(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(bec.D(null));
                arrayList.add(bec.v(of6.M0(2131752803, null)));
                arrayList.add(bec.f(of6.M0(2131752797, null), of6.Q(this.F), 8));
                arrayList.add(bec.f(of6.M0(2131752800, null), of6.Q(this.G), 9));
            }
            arrayList.add(bec.D(null));
            bec i2 = bec.i(10, of6.M0(2131752805, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(bec.D(of6.M0(2131752804, null)));
            arrayList.add(bec.v(of6.M0(2131752661, null)));
            bec y4 = bec.y(6, of6.M0(2131752754, null));
            y4.M(this.s);
            arrayList.add(y4);
            bec y5 = bec.y(7, of6.M0(2131752749, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(bec.D(null));
            this.c.a(arrayList, kfcVar, true);
            arrayList.add(bec.D(null));
        }
    }

    public final boolean b0() {
        s51 s51Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((s51Var = this.c) == null || !s51Var.g())) {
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
        j69 d = k69.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                vx0.E.a();
                View I1 = this.b.I1(2);
                int i = -this.f;
                this.f = i;
                ol.B3(i, I1, null);
                pfc pfcVar = this.b;
                pfcVar.C0(pfcVar.H1(2));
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
        getConnectionsManager().sendRequest(updatebusinessawaymessage, new ff(this, b));
        getMessagesStorage().l2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(of6.M0(2131752811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s51 s51Var = new s51(this, new e00(this, (byte) 8));
        this.c = s51Var;
        s51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        s51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        pfc pfcVar = new pfc(this, new c(this, (byte) 14), new yd0(this, b), null);
        this.b = pfcVar;
        pfcVar.y1();
        this.b.setSectionsDrawBackground(true);
        pfc pfcVar2 = this.b;
        pfcVar2.g3.r = false;
        frameLayout.addView(pfcVar2, sye.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        pfc pfcVar;
        kfc kfcVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().n3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = Y1.business_away_message;
        this.h = tL_businessAwayMessage;
        this.d = Y1.business_work_hours != null;
        this.r = tL_businessAwayMessage != null;
        this.s = tL_businessAwayMessage != null ? tL_businessAwayMessage.recipients.exclude_selected : true;
        this.w = tL_businessAwayMessage != null ? tL_businessAwayMessage.offline_only : true;
        s51 s51Var = this.c;
        if (s51Var != null) {
            s51Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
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
                pfcVar = this.b;
                if (pfcVar != null && (kfcVar = pfcVar.g3) != null) {
                    kfcVar.O(true);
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
            pfcVar = this.b;
            if (pfcVar != null) {
                kfcVar.O(true);
            }
            Z(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        pfcVar = this.b;
        if (pfcVar != null) {
        }
        Z(true);
        this.e = true;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if (i != ds7.F1) {
            if (i == ds7.E0) {
                d0();
            }
        } else {
            pfc pfcVar = this.b;
            if (pfcVar != null && (kfcVar = pfcVar.g3) != null) {
                kfcVar.O(true);
            }
            Z(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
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
            String M0 = of6.M0(2131743476, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131752793, null);
            alertDialog$Builder.j(of6.M0(2131754201, null), new yd0(this, (byte) 1));
            alertDialog$Builder.g(of6.M0(2131747294, null), new yd0(this, (byte) 2));
            showDialog(pdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.F1);
        getNotificationCenter().b(this, ds7.E0);
        k69.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.F1);
        getNotificationCenter().n(this, ds7.E0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
