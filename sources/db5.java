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
public final class db5 extends e implements zu7 {
    public aua a;
    public gic b;
    public d61 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public db5() {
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
            this.e[i] = kh6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    public final void Z(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(b0(), z);
    }

    public final void a0(ArrayList arrayList, bic bicVar) {
        String M0 = kh6.M0(2131752749, null);
        String M02 = kh6.M0(2131752747, null);
        sgc sgcVar = new sgc(2);
        sgcVar.m = M0;
        sgcVar.p = M02;
        sgcVar.n = "RestrictedEmoji";
        sgcVar.o = "👋";
        arrayList.add(sgcVar);
        sgc i = sgc.i(1, kh6.M0(2131752743, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(sgc.D(null));
        if (this.r) {
            h99 d = i99.f(this.currentAccount).d("hello");
            if (d != null) {
                sgc sgcVar2 = new sgc(17);
                sgcVar2.H = d;
                arrayList.add(sgcVar2);
            } else {
                sgc c = sgc.c(2, R.drawable.msg2_chats_add, kh6.M0(2131752748, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(sgc.D(null));
            arrayList.add(sgc.v(kh6.M0(2131752662, null)));
            sgc y = sgc.y(3, kh6.M0(2131752755, null));
            y.M(this.s);
            arrayList.add(y);
            sgc y2 = sgc.y(4, kh6.M0(2131752750, null));
            y2.M(!this.s);
            arrayList.add(y2);
            arrayList.add(sgc.D(null));
            this.c.a(arrayList, bicVar, true);
            arrayList.add(sgc.D(kh6.M0(2131752744, null)));
            arrayList.add(sgc.v(kh6.M0(2131752746, null)));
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
            gm3 gm3Var = new gm3(this, (byte) 15);
            sgc sgcVar3 = new sgc(14);
            sgcVar3.q = this.e;
            sgcVar3.A = i2;
            sgcVar3.D = gm3Var;
            sgcVar3.C = -1L;
            arrayList.add(sgcVar3);
            arrayList.add(sgc.D(kh6.M0(2131752745, null)));
        }
    }

    public final boolean b0() {
        d61 d61Var;
        if (this.f) {
            boolean z = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (z != (tL_businessGreetingMessage != null) || (z && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((d61Var = this.c) != null && d61Var.g())))) {
                return true;
            }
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
        h99 d = i99.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                gy0.E.a();
                View I1 = this.b.I1(2);
                int i = -this.h;
                this.h = i;
                bm.D3(i, I1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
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
        getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new z65(this, (byte) 1));
        getMessagesStorage().m2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(kh6.M0(2131752749, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 22));
        this.a = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new k75(this, (byte) 3));
        this.c = d61Var;
        d61Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        d61Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        gic gicVar = new gic(this, new sx4((Object) this, (byte) 9), new cb5(this, (byte) 2), null);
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

    public final void d0() {
        bic bicVar;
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
        d61 d61Var = this.c;
        if (d61Var != null) {
            d61Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        }
        gic gicVar = this.b;
        if (gicVar != null && (bicVar = gicVar.h3) != null) {
            bicVar.O(true);
        }
        Z(true);
        this.f = true;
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
        byte b = 0;
        if (z) {
            if (!this.r) {
                c0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131743423, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131752742, null);
            alertDialog$Builder.j(kh6.M0(2131754201, null), new cb5(this, b));
            alertDialog$Builder.g(kh6.M0(2131747246, null), new cb5(this, (byte) 1));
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
