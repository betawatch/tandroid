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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o65 extends e implements ap7 {
    public yna a;
    public hcc b;
    public v41 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public o65() {
        super(null);
        int[] iArr = {7, 14, 21, 28};
        this.d = iArr;
        this.h = -4;
        this.w = 7;
        this.e = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = this.d;
            if (i >= iArr2.length) {
                return;
            }
            this.e[i] = sc6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    public final void X(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(Z(), z);
    }

    public final void Y(ArrayList arrayList, ccc cccVar) {
        String M0 = sc6.M0(2131752748, null);
        String M02 = sc6.M0(2131752746, null);
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.p = M02;
        tacVar.n = "RestrictedEmoji";
        tacVar.o = "👋";
        arrayList.add(tacVar);
        tac i = tac.i(1, sc6.M0(2131752742, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(tac.C(null));
        if (this.r) {
            i39 d = j39.f(this.currentAccount).d("hello");
            if (d != null) {
                tac tacVar2 = new tac(17);
                tacVar2.H = d;
                arrayList.add(tacVar2);
            } else {
                tac c = tac.c(2, R.drawable.msg2_chats_add, sc6.M0(2131752747, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(tac.C(null));
            arrayList.add(tac.u(sc6.M0(2131752661, null)));
            tac x = tac.x(3, sc6.M0(2131752754, null));
            x.L(this.s);
            arrayList.add(x);
            tac x2 = tac.x(4, sc6.M0(2131752749, null));
            x2.L(!this.s);
            arrayList.add(x2);
            arrayList.add(tac.C(null));
            this.c.a(arrayList, cccVar, true);
            arrayList.add(tac.C(sc6.M0(2131752743, null)));
            arrayList.add(tac.u(sc6.M0(2131752745, null)));
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                if (i2 >= iArr.length) {
                    i2 = -1;
                    break;
                } else if (iArr[i2] == this.w) {
                    break;
                } else {
                    i2++;
                }
            }
            ik3 ik3Var = new ik3(this, (byte) 15);
            tac tacVar3 = new tac(14);
            tacVar3.q = this.e;
            tacVar3.A = i2;
            tacVar3.D = ik3Var;
            tacVar3.C = -1L;
            arrayList.add(tacVar3);
            arrayList.add(tac.C(sc6.M0(2131752744, null)));
        }
    }

    public final boolean Z() {
        v41 v41Var;
        if (this.f) {
            boolean z = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (z != (tL_businessGreetingMessage != null) || (z && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((v41Var = this.c) != null && v41Var.g())))) {
                return true;
            }
        }
        return false;
    }

    public final void a0() {
        if (this.a.y.f) {
            return;
        }
        if (!Z()) {
            finishFragment();
            return;
        }
        i39 d = j39.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                yw0.E.a();
                View E1 = this.b.E1(2);
                int i = -this.h;
                this.h = i;
                gl.B3(i, E1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        byte b = 1;
        this.a.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessGreetingMessage updatebusinessgreetingmessage = new TL_account.updateBusinessGreetingMessage();
        if (this.r) {
            TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
            updatebusinessgreetingmessage.message = tL_inputBusinessGreetingMessage;
            tL_inputBusinessGreetingMessage.shortcut_id = d.a;
            tL_inputBusinessGreetingMessage.recipients = this.c.e();
            updatebusinessgreetingmessage.message.no_activity_days = this.w;
            updatebusinessgreetingmessage.flags |= 1;
            if (Y1 != null) {
                Y1.flags2 |= 4;
                TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                Y1.business_greeting_message = tL_businessGreetingMessage;
                tL_businessGreetingMessage.shortcut_id = d.a;
                tL_businessGreetingMessage.recipients = this.c.f();
                Y1.business_greeting_message.no_activity_days = this.w;
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -5;
            Y1.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new t25(this, b));
        getMessagesStorage().l2(Y1, false);
    }

    public final void b0() {
        ccc cccVar;
        if (this.f) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = Y1.business_greeting_message;
        this.n = tL_businessGreetingMessage;
        this.r = tL_businessGreetingMessage != null;
        this.w = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.no_activity_days : 7;
        this.s = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.recipients.exclude_selected : true;
        v41 v41Var = this.c;
        if (v41Var != null) {
            v41Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        }
        hcc hccVar = this.b;
        if (hccVar != null && (cccVar = hccVar.g3) != null) {
            cccVar.O(true);
        }
        X(true);
        this.f = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(sc6.M0(2131752748, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 23));
        this.a = this.simpleActionBar.u(sc6.M0(2131745666, null));
        X(false);
        FrameLayout frameLayout = new FrameLayout(context);
        v41 v41Var = new v41(this, new lm4(this, (byte) 24));
        this.c = v41Var;
        v41Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        v41Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        hcc hccVar = new hcc(this, new vu4((Object) this, (byte) 8), new n65(this, (byte) 2), null);
        this.b = hccVar;
        hccVar.u1();
        this.b.setSectionsDrawBackground(true);
        hcc hccVar2 = this.b;
        hccVar2.g3.r = false;
        frameLayout.addView(hccVar2, que.c(-1.0f, -1));
        b0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if (i != ep7.F1) {
            if (i == ep7.E0) {
                b0();
            }
        } else {
            hcc hccVar = this.b;
            if (hccVar != null && (cccVar = hccVar.g3) != null) {
                cccVar.O(true);
            }
            X(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!Z()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            if (!this.r) {
                a0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131743482, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131752741, null);
            alertDialog$Builder.j(sc6.M0(2131754201, null), new n65(this, b));
            alertDialog$Builder.g(sc6.M0(2131747299, null), new n65(this, (byte) 1));
            showDialog(hdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.F1);
        getNotificationCenter().b(this, ep7.E0);
        j39.f(this.currentAccount).h();
        b0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.F1);
        getNotificationCenter().n(this, ep7.E0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
