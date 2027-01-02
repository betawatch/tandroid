// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ql8 extends e {
    public final long a;
    public lla b;
    public s66 c;
    public ogf d;
    public vja e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public t82 s;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql8(long j) {
        super(null);
        jlb jlbVar = null;
        this.w = true;
        this.a = j;
        jlb O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null && O0.linked_monoforum_id != 0) {
            jlbVar = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
        }
        long j2 = jlbVar != null ? jlbVar.send_paid_messages_stars : 0L;
        boolean z = O0 != null && O0.broadcast_messages_allowed;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().r4.c.f(), getMessagesController().r4.Z1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131746627, null));
        byte b = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, b));
        this.e = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fwe.h(eve.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        lla llaVar = new lla(context, this.resourceProvider);
        this.b = llaVar;
        int i = eve.X5;
        fwe.h(i, getResourceProvider(), llaVar);
        s66 s66Var = new s66(context, this, null, true, true);
        this.c = s66Var;
        s66Var.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), 0);
        fwe.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        ogf ogfVar = new ogf(context, this.currentAccount, this.classGuid, false, new uk8(this, b), new pl8(this, b), null, this.resourceProvider);
        this.d = ogfVar;
        ogfVar.z1();
        frameLayout2.addView(this.d, f2i.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void e0(boolean z) {
        boolean h0;
        if (this.e == null || this.w == (h0 = h0())) {
            return;
        }
        this.w = h0;
        this.e.a(h0, z);
    }

    public final String g0() {
        return md6.a0(null, null, 2131746606, fc.R0(getMessagesController().r4.a2.f()), String.valueOf(((int) (((this.r * (r0 / 1000.0f)) / 1000.0d) * getMessagesController().r4.K3.i)) / 100.0d));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.d;
    }

    public final boolean h0() {
        return (this.r == this.h && this.n == this.f) ? false : true;
    }

    public final /* synthetic */ void i0(bvb bvbVar, TLObject tLObject, f4e f4eVar) {
        if (bvbVar != null) {
            this.e.b(false);
            d41.c0(bvbVar);
            return;
        }
        k8d k8dVar = (k8d) tLObject;
        getMessagesController().h4(k8dVar.chats, false);
        getMessagesController().d4(k8dVar, false);
        if (this.isFinished || this.finishing) {
            return;
        }
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.run(f4eVar.broadcast_messages_allowed ? f4eVar.send_paid_messages_stars : -1L);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !h0();
    }

    public final void j0() {
        if (this.e.y.f) {
            return;
        }
        if (!h0()) {
            finishFragment();
            return;
        }
        this.e.b(true);
        f4e f4eVar = new f4e();
        rd7 messagesController = getMessagesController();
        long j = this.a;
        f4eVar.channel = messagesController.j1(j);
        boolean z = this.n;
        f4eVar.send_paid_messages_stars = z ? this.r : 0L;
        f4eVar.broadcast_messages_allowed = z;
        getConnectionsManager().sendRequest(f4eVar, new c87(this, f4eVar, (byte) 12));
        jlb O0 = getMessagesController().O0(Long.valueOf(j));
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
            getMessagesController().f4(true, O0);
            jlb O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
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
                getMessagesController().f4(true, O02);
            }
        }
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.run(this.n ? this.r : -1L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!h0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131743186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131748071, null);
            alertDialog$Builder.j(md6.M0(2131754169, null), new pl8(this, b));
            alertDialog$Builder.g(md6.M0(2131751329, null), new pl8(this, (byte) 1));
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jgf jgfVar;
        super.onFragmentCreate();
        ogf ogfVar = this.d;
        if (ogfVar == null || (jgfVar = ogfVar.j3) == null) {
            return true;
        }
        jgfVar.O(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
