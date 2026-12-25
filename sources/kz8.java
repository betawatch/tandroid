// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kz8 extends e {
    public final long a;
    public o5b b;
    public ni6 c;
    public ptc d;
    public y3b e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public ad2 s;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz8(long j) {
        super(null);
        TLRPC.Chat chat = null;
        this.w = true;
        this.a = j;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null && O0.linked_monoforum_id != 0) {
            chat = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
        }
        long j2 = chat != null ? chat.send_paid_messages_stars : 0L;
        boolean z = O0 != null && O0.broadcast_messages_allowed;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().r4.c.f(), getMessagesController().r4.W1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131746660, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 25));
        this.e = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f8c.h(d7c.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        o5b o5bVar = new o5b(context, this.resourceProvider);
        this.b = o5bVar;
        int i = d7c.X5;
        f8c.h(i, getResourceProvider(), o5bVar);
        ni6 ni6Var = new ni6(context, this, null, true, true);
        this.c = ni6Var;
        ni6Var.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), 0);
        f8c.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        byte b = 2;
        ptc ptcVar = new ptc(context, this.currentAccount, this.classGuid, false, new my8(this, b), new jz8(this, b), null, this.resourceProvider);
        this.d = ptcVar;
        ptcVar.z1();
        frameLayout2.addView(this.d, eff.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void g0(boolean z) {
        boolean i0;
        if (this.e == null || this.w == (i0 = i0())) {
            return;
        }
        this.w = i0;
        this.e.a(i0, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.d;
    }

    public final String h0() {
        return uo6.a0(null, null, 2131746639, fc.R0(getMessagesController().r4.X1.f()), String.valueOf(((int) (((this.r * (r0 / 1000.0f)) / 1000.0d) * getMessagesController().r4.H3.i)) / 100.0d));
    }

    public final boolean i0() {
        return (this.r == this.h && this.n == this.f) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !i0();
    }

    public final /* synthetic */ void j0(TLRPC.TL_error tL_error, TLObject tLObject, TLMethod_channels_updatePaidMessagesPrice tLMethod_channels_updatePaidMessagesPrice) {
        if (tL_error != null) {
            this.e.b(false);
            b61.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().i4(updates.chats, false);
        getMessagesController().e4(updates, false);
        if (this.isFinished || this.finishing) {
            return;
        }
        ad2 ad2Var = this.s;
        if (ad2Var != null) {
            ad2Var.run(tLMethod_channels_updatePaidMessagesPrice.broadcast_messages_allowed ? tLMethod_channels_updatePaidMessagesPrice.send_paid_messages_stars : -1L);
        }
        finishFragment();
    }

    public final void k0() {
        if (this.e.y.f) {
            return;
        }
        if (!i0()) {
            finishFragment();
            return;
        }
        this.e.b(true);
        TLMethod_channels_updatePaidMessagesPrice tLMethod_channels_updatePaidMessagesPrice = new TLMethod_channels_updatePaidMessagesPrice();
        cq7 messagesController = getMessagesController();
        long j = this.a;
        tLMethod_channels_updatePaidMessagesPrice.channel = messagesController.j1(j);
        boolean z = this.n;
        tLMethod_channels_updatePaidMessagesPrice.send_paid_messages_stars = z ? this.r : 0L;
        tLMethod_channels_updatePaidMessagesPrice.broadcast_messages_allowed = z;
        getConnectionsManager().sendRequest(tLMethod_channels_updatePaidMessagesPrice, new ao7(this, tLMethod_channels_updatePaidMessagesPrice, (byte) 11));
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null) {
            boolean z2 = this.n;
            int i = O0.flags2;
            if (z2) {
                O0.flags2 = i | 65536;
                O0.broadcast_messages_allowed = true;
            } else {
                O0.flags2 = i & (-65537);
                O0.broadcast_messages_allowed = false;
            }
            getMessagesController().g4(O0, true);
            TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
            if (O02 != null) {
                boolean z3 = this.n;
                int i2 = O02.flags2;
                if (z3) {
                    O02.flags2 = i2 | TLObject.FLAG_14;
                    O02.send_paid_messages_stars = this.r;
                } else {
                    O02.flags2 = i2 & (-16385);
                    O02.send_paid_messages_stars = 0L;
                }
                getMessagesController().g4(O02, true);
            }
        }
        ad2 ad2Var = this.s;
        if (ad2Var != null) {
            ad2Var.run(this.n ? this.r : -1L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!i0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131743284, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131748104, null);
            alertDialog$Builder.j(uo6.M0(2131754169, null), new jz8(this, b));
            alertDialog$Builder.g(uo6.M0(2131751329, null), new jz8(this, (byte) 1));
            showDialog(efVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jtc jtcVar;
        super.onFragmentCreate();
        ptc ptcVar = this.d;
        if (ptcVar == null || (jtcVar = ptcVar.j3) == null) {
            return true;
        }
        jtcVar.O(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
