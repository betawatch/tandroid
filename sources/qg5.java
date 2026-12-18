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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qg5 extends e implements r18 {
    public c3b a;
    public qsc b;
    public u61 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public qg5() {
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
            this.e[i] = on6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131752750, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 23));
        this.a = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u61 u61Var = new u61(this, new ff5(this, (byte) 1));
        this.c = u61Var;
        u61Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        u61Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        qsc qscVar = new qsc(this, new k25((Object) this, (byte) 9), new pg5(this, (byte) 2), null);
        this.b = qscVar;
        qscVar.y1();
        this.b.setSectionsDrawBackground(true);
        qsc qscVar2 = this.b;
        qscVar2.k3.r = false;
        frameLayout.addView(qscVar2, zdf.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if (i != v18.H1) {
            if (i == v18.G0) {
                k0();
            }
        } else {
            qsc qscVar = this.b;
            if (qscVar != null && (kscVar = qscVar.k3) != null) {
                kscVar.O(true);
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
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, ksc kscVar) {
        String M0 = on6.M0(2131752750, null);
        String M02 = on6.M0(2131752748, null);
        zqc zqcVar = new zqc(2);
        zqcVar.m = M0;
        zqcVar.p = M02;
        zqcVar.n = "RestrictedEmoji";
        zqcVar.o = "👋";
        arrayList.add(zqcVar);
        zqc i = zqc.i(1, on6.M0(2131752744, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zqc.E(null));
        if (this.r) {
            ah9 d = bh9.f(this.currentAccount).d("hello");
            if (d != null) {
                zqc zqcVar2 = new zqc(17);
                zqcVar2.H = d;
                arrayList.add(zqcVar2);
            } else {
                zqc c = zqc.c(2, R.drawable.msg2_chats_add, on6.M0(2131752749, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zqc.E(null));
            arrayList.add(zqc.v(on6.M0(2131752663, null)));
            zqc y = zqc.y(3, on6.M0(2131752756, null));
            y.N(this.s);
            arrayList.add(y);
            zqc y2 = zqc.y(4, on6.M0(2131752751, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(zqc.E(null));
            this.c.a(arrayList, kscVar, true);
            arrayList.add(zqc.E(on6.M0(2131752745, null)));
            arrayList.add(zqc.v(on6.M0(2131752747, null)));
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
            gp3 gp3Var = new gp3(this, (byte) 16);
            zqc zqcVar3 = new zqc(14);
            zqcVar3.q = this.e;
            zqcVar3.A = i2;
            zqcVar3.D = gp3Var;
            zqcVar3.C = -1L;
            arrayList.add(zqcVar3);
            arrayList.add(zqc.E(on6.M0(2131752746, null)));
        }
    }

    public final boolean i0() {
        u61 u61Var;
        if (this.f) {
            boolean z = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (z != (tL_businessGreetingMessage != null) || (z && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((u61Var = this.c) != null && u61Var.g())))) {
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
        ah9 d = bh9.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                uy0.H.a();
                View I1 = this.b.I1(2);
                int i = -this.h;
                this.h = i;
                cm.D3(i, I1, null);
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
        getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new ic5(this, (byte) 1));
        getMessagesStorage().p2(Y1, false);
    }

    public final void k0() {
        ksc kscVar;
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
        u61 u61Var = this.c;
        if (u61Var != null) {
            u61Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        }
        qsc qscVar = this.b;
        if (qscVar != null && (kscVar = qscVar.k3) != null) {
            kscVar.O(true);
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
            String M0 = on6.M0(2131743357, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131752743, null);
            alertDialog$Builder.j(on6.M0(2131754201, null), new pg5(this, b));
            alertDialog$Builder.g(on6.M0(2131747186, null), new pg5(this, (byte) 1));
            showDialog(eeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.H1);
        getNotificationCenter().b(this, v18.G0);
        bh9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.H1);
        getNotificationCenter().n(this, v18.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
