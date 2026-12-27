// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gz8 extends e {
    public final long a;
    public h5b b;
    public hi6 c;
    public qce d;
    public r3b e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public tc2 s;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz8(long j) {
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
        long k = Utilities.k(z ? j2 : getMessagesController().r4.c.f(), getMessagesController().r4.X1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131746660, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 25));
        this.e = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hrd.h(fqd.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        h5b h5bVar = new h5b(context, this.resourceProvider);
        this.b = h5bVar;
        int i = fqd.X5;
        hrd.h(i, getResourceProvider(), h5bVar);
        hi6 hi6Var = new hi6(context, this, null, true, true);
        this.c = hi6Var;
        hi6Var.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), 0);
        hrd.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        byte b = 2;
        qce qceVar = new qce(context, this.currentAccount, this.classGuid, false, new hy8(this, b), new fz8(this, b), null, this.resourceProvider);
        this.d = qceVar;
        qceVar.z1();
        frameLayout2.addView(this.d, hyg.e(-1, -1, 51));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.d;
    }

    public final void h0(boolean z) {
        boolean j0;
        if (this.e == null || this.w == (j0 = j0())) {
            return;
        }
        this.w = j0;
        this.e.a(j0, z);
    }

    public final String i0() {
        return oo6.a0(null, null, 2131746639, fc.R0(getMessagesController().r4.Y1.f()), String.valueOf(((int) (((this.r * (r0 / 1000.0f)) / 1000.0d) * getMessagesController().r4.I3.i)) / 100.0d));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !j0();
    }

    public final boolean j0() {
        return (this.r == this.h && this.n == this.f) ? false : true;
    }

    public final /* synthetic */ void k0(TLRPC.TL_error tL_error, TLObject tLObject, syc sycVar) {
        if (tL_error != null) {
            this.e.b(false);
            w51.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().j4(updates.chats, false);
        getMessagesController().f4(updates, false);
        if (this.isFinished || this.finishing) {
            return;
        }
        tc2 tc2Var = this.s;
        if (tc2Var != null) {
            tc2Var.run(sycVar.broadcast_messages_allowed ? sycVar.send_paid_messages_stars : -1L);
        }
        finishFragment();
    }

    public final void l0() {
        if (this.e.y.f) {
            return;
        }
        if (!j0()) {
            finishFragment();
            return;
        }
        this.e.b(true);
        syc sycVar = new syc();
        wp7 messagesController = getMessagesController();
        long j = this.a;
        sycVar.channel = messagesController.j1(j);
        boolean z = this.n;
        sycVar.send_paid_messages_stars = z ? this.r : 0L;
        sycVar.broadcast_messages_allowed = z;
        getConnectionsManager().sendRequest(sycVar, new tn7(this, sycVar, (byte) 11));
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
            getMessagesController().h4(O0, true);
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
                getMessagesController().h4(O02, true);
            }
        }
        tc2 tc2Var = this.s;
        if (tc2Var != null) {
            tc2Var.run(this.n ? this.r : -1L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!j0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131748104, null);
            alertDialog$Builder.j(oo6.M0(2131754169, null), new fz8(this, b));
            alertDialog$Builder.g(oo6.M0(2131751329, null), new fz8(this, (byte) 1));
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        kce kceVar;
        super.onFragmentCreate();
        qce qceVar = this.d;
        if (qceVar == null || (kceVar = qceVar.j3) == null) {
            return true;
        }
        kceVar.O(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
