// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessGreetingMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class th5 extends e implements r28 {
    public y3b a;
    public ptc b;
    public s71 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public th5() {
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
            this.e[i] = uo6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 23));
        this.a = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        byte b = 9;
        s71 s71Var = new s71(this, new w85(this, (byte) 9));
        this.c = s71Var;
        s71Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        s71Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        ptc ptcVar = new ptc(this, new m35(this, b), new sh5(this, (byte) 2), null);
        this.b = ptcVar;
        ptcVar.z1();
        this.b.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.b;
        ptcVar2.j3.r = false;
        frameLayout.addView(ptcVar2, eff.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i != v28.H1) {
            if (i == v28.G0) {
                k0();
            }
        } else {
            ptc ptcVar = this.b;
            if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                jtcVar.O(true);
            }
            g0(true);
        }
    }

    public final void g0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, jtc jtcVar) {
        String M0 = uo6.M0(2131752718, null);
        String M02 = uo6.M0(2131752716, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.p = M02;
        yrcVar.n = "RestrictedEmoji";
        yrcVar.o = "👋";
        arrayList.add(yrcVar);
        yrc i = yrc.i(1, uo6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(yrc.E(null));
        if (this.r) {
            uh9 d = vh9.f(this.currentAccount).d("hello");
            if (d != null) {
                yrc yrcVar2 = new yrc(17);
                yrcVar2.H = d;
                arrayList.add(yrcVar2);
            } else {
                yrc c = yrc.c(2, R.drawable.msg2_chats_add, uo6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yrc.E(null));
            arrayList.add(yrc.v(uo6.M0(2131752631, null)));
            yrc y = yrc.y(3, uo6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            yrc y2 = yrc.y(4, uo6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(yrc.E(null));
            this.c.a(arrayList, jtcVar, true);
            arrayList.add(yrc.E(uo6.M0(2131752713, null)));
            arrayList.add(yrc.v(uo6.M0(2131752715, null)));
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
            jq3 jq3Var = new jq3(this, (byte) 16);
            yrc yrcVar3 = new yrc(14);
            yrcVar3.q = this.e;
            yrcVar3.A = i2;
            yrcVar3.D = jq3Var;
            yrcVar3.C = -1L;
            arrayList.add(yrcVar3);
            arrayList.add(yrc.E(uo6.M0(2131752714, null)));
        }
    }

    public final boolean i0() {
        s71 s71Var;
        if (this.f) {
            boolean z = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (z != (tL_businessGreetingMessage != null) || (z && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((s71Var = this.c) != null && s71Var.g())))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.a.y.f) {
            return;
        }
        if (!i0()) {
            finishFragment();
            return;
        }
        uh9 d = vh9.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                sz0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.h;
                this.h = i;
                cn.E3(i, K1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        TLMethod_account_updateBusinessGreetingMessage tLMethod_account_updateBusinessGreetingMessage = new TLMethod_account_updateBusinessGreetingMessage();
        if (this.r) {
            TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
            tLMethod_account_updateBusinessGreetingMessage.message = tL_inputBusinessGreetingMessage;
            tL_inputBusinessGreetingMessage.shortcut_id = d.a;
            tL_inputBusinessGreetingMessage.recipients = this.c.e();
            tLMethod_account_updateBusinessGreetingMessage.message.no_activity_days = this.w;
            if (c2 != null) {
                c2.flags2 |= 4;
                TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                c2.business_greeting_message = tL_businessGreetingMessage;
                tL_businessGreetingMessage.shortcut_id = d.a;
                tL_businessGreetingMessage.recipients = this.c.f();
                c2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (c2 != null) {
            c2.flags2 &= -5;
            c2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessGreetingMessage, new ug(this, (byte) 29));
        getMessagesStorage().p2(c2, false);
    }

    public final void k0() {
        jtc jtcVar;
        if (this.f) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = c2.business_greeting_message;
        this.n = tL_businessGreetingMessage;
        this.r = tL_businessGreetingMessage != null;
        this.w = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.no_activity_days : 7;
        this.s = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.recipients.exclude_selected : true;
        s71 s71Var = this.c;
        if (s71Var != null) {
            s71Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        }
        ptc ptcVar = this.b;
        if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
        g0(true);
        this.f = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!i0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            if (!this.r) {
                j0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131743284, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131752711, null);
            alertDialog$Builder.j(uo6.M0(2131754169, null), new sh5(this, b));
            alertDialog$Builder.g(uo6.M0(2131747145, null), new sh5(this, (byte) 1));
            showDialog(efVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.H1);
        getNotificationCenter().b(this, v28.G0);
        vh9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.H1);
        getNotificationCenter().n(this, v28.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
