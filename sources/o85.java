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
public final class o85 extends e implements kr7 {
    public oqa a;
    public vec b;
    public g51 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public o85() {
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
            this.e[i] = ue6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    public final void Z(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(b0(), z);
    }

    public final void a0(ArrayList arrayList, qec qecVar) {
        String M0 = ue6.M0(2131752748, null);
        String M02 = ue6.M0(2131752746, null);
        hdc hdcVar = new hdc(2);
        hdcVar.m = M0;
        hdcVar.p = M02;
        hdcVar.n = "RestrictedEmoji";
        hdcVar.o = "👋";
        arrayList.add(hdcVar);
        hdc i = hdc.i(1, ue6.M0(2131752742, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(hdc.D(null));
        if (this.r) {
            s59 d = t59.f(this.currentAccount).d("hello");
            if (d != null) {
                hdc hdcVar2 = new hdc(17);
                hdcVar2.H = d;
                arrayList.add(hdcVar2);
            } else {
                hdc c = hdc.c(2, R.drawable.msg2_chats_add, ue6.M0(2131752747, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(hdc.D(null));
            arrayList.add(hdc.v(ue6.M0(2131752661, null)));
            hdc y = hdc.y(3, ue6.M0(2131752754, null));
            y.M(this.s);
            arrayList.add(y);
            hdc y2 = hdc.y(4, ue6.M0(2131752749, null));
            y2.M(!this.s);
            arrayList.add(y2);
            arrayList.add(hdc.D(null));
            this.c.a(arrayList, qecVar, true);
            arrayList.add(hdc.D(ue6.M0(2131752743, null)));
            arrayList.add(hdc.v(ue6.M0(2131752745, null)));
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
            dl3 dl3Var = new dl3(this, (byte) 15);
            hdc hdcVar3 = new hdc(14);
            hdcVar3.q = this.e;
            hdcVar3.A = i2;
            hdcVar3.D = dl3Var;
            hdcVar3.C = -1L;
            arrayList.add(hdcVar3);
            arrayList.add(hdc.D(ue6.M0(2131752744, null)));
        }
    }

    public final boolean b0() {
        g51 g51Var;
        if (this.f) {
            boolean z = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (z != (tL_businessGreetingMessage != null) || (z && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((g51Var = this.c) != null && g51Var.g())))) {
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
        s59 d = t59.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                jx0.E.a();
                View H1 = this.b.H1(2);
                int i = -this.h;
                this.h = i;
                gl.B3(i, H1, null);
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
        getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new l45(this, b));
        getMessagesStorage().l2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ue6.M0(2131752748, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 22));
        this.a = this.simpleActionBar.C(1, ue6.M0(2131745664, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        g51 g51Var = new g51(this, new lj4(this, (byte) 29));
        this.c = g51Var;
        g51Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        g51Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        vec vecVar = new vec(this, new ew4((Object) this, (byte) 9), new n85(this, (byte) 2), null);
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

    public final void d0() {
        qec qecVar;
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
        g51 g51Var = this.c;
        if (g51Var != null) {
            g51Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        }
        vec vecVar = this.b;
        if (vecVar != null && (qecVar = vecVar.g3) != null) {
            qecVar.O(true);
        }
        Z(true);
        this.f = true;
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
        byte b = 0;
        if (z) {
            if (!this.r) {
                c0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131743480, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131752741, null);
            alertDialog$Builder.j(ue6.M0(2131754201, null), new n85(this, b));
            alertDialog$Builder.g(ue6.M0(2131747297, null), new n85(this, (byte) 1));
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
