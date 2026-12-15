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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class me0 extends e implements ov7 {
    public int E;
    public int F;
    public int G;
    public fva a;
    public yjc b;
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

    public final void b0(ArrayList arrayList, tjc tjcVar) {
        String M0 = ii6.M0(2131752813, null);
        String M02 = ii6.M0(2131752810, null);
        iic iicVar = new iic(2);
        iicVar.m = M0;
        iicVar.p = M02;
        iicVar.n = "RestrictedEmoji";
        iicVar.o = "💤";
        arrayList.add(iicVar);
        iic i = iic.i(1, ii6.M0(2131752796, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(iic.E(null));
        if (this.r) {
            da9 d = ea9.f(this.currentAccount).d("away");
            if (d != null) {
                iic iicVar2 = new iic(17);
                iicVar2.H = d;
                arrayList.add(iicVar2);
            } else {
                iic c = iic.c(2, R.drawable.msg2_chats_add, ii6.M0(2131752812, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(iic.E(null));
            arrayList.add(iic.v(ii6.M0(2131752805, null)));
            iic y = iic.y(3, ii6.M0(2131752804, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                iic y2 = iic.y(4, ii6.M0(2131752797, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            iic y3 = iic.y(5, ii6.M0(2131752803, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(iic.E(null));
                arrayList.add(iic.v(ii6.M0(2131752805, null)));
                arrayList.add(iic.f(ii6.M0(2131752799, null), ii6.Q(this.F), 8));
                arrayList.add(iic.f(ii6.M0(2131752802, null), ii6.Q(this.G), 9));
            }
            arrayList.add(iic.E(null));
            iic i2 = iic.i(10, ii6.M0(2131752807, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(iic.E(ii6.M0(2131752806, null)));
            arrayList.add(iic.v(ii6.M0(2131752663, null)));
            iic y4 = iic.y(6, ii6.M0(2131752756, null));
            y4.N(this.s);
            arrayList.add(y4);
            iic y5 = iic.y(7, ii6.M0(2131752751, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(iic.E(null));
            this.c.a(arrayList, tjcVar, true);
            arrayList.add(iic.E(null));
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
        this.simpleActionBar.setTitle(ii6.M0(2131752813, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null);
        byte b = 0;
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new uz(this, (byte) 9));
        this.c = d61Var;
        d61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        d61Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        yjc yjcVar = new yjc(this, new c(this, (byte) 14), new ke0(this, b), null);
        this.b = yjcVar;
        yjcVar.y1();
        this.b.setSectionsDrawBackground(true);
        yjc yjcVar2 = this.b;
        yjcVar2.h3.r = false;
        frameLayout.addView(yjcVar2, j3f.c(-1.0f, -1));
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
        da9 d = ea9.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                gy0.E.a();
                View I1 = this.b.I1(2);
                int i = -this.f;
                this.f = i;
                bm.D3(i, I1, null);
                yjc yjcVar = this.b;
                yjcVar.D0(yjcVar.H1(2));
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
        getMessagesStorage().p2(Y1, false);
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if (i != sv7.H1) {
            if (i == sv7.G0) {
                e0();
            }
        } else {
            yjc yjcVar = this.b;
            if (yjcVar != null && (tjcVar = yjcVar.h3) != null) {
                tjcVar.O(true);
            }
            a0(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0() {
        yjc yjcVar;
        tjc tjcVar;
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
                yjcVar = this.b;
                if (yjcVar != null && (tjcVar = yjcVar.h3) != null) {
                    tjcVar.O(true);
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
            yjcVar = this.b;
            if (yjcVar != null) {
                tjcVar.O(true);
            }
            a0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        yjcVar = this.b;
        if (yjcVar != null) {
        }
        a0(true);
        this.e = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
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
            String M0 = ii6.M0(2131743393, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131752795, null);
            alertDialog$Builder.j(ii6.M0(2131754201, null), new ke0(this, (byte) 1));
            alertDialog$Builder.g(ii6.M0(2131747222, null), new ke0(this, (byte) 2));
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, sv7.H1);
        getNotificationCenter().b(this, sv7.G0);
        ea9.f(this.currentAccount).h();
        e0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.H1);
        getNotificationCenter().n(this, sv7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
