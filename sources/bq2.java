// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bq2 extends e implements nv7 {
    public i55 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public wjc f;
    public aq2 h;
    public ArrayList n;
    public o9d r;

    public final void a0(String str, boolean z) {
        if (!bf2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ug(this, deVar, str, z, (byte) 2), null);
            return;
        }
        lj7 messagesController = getMessagesController();
        long j = this.b;
        xp2 xp2Var = new xp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new tc((byte) 0), new gy4(xp2Var, (byte) 20));
    }

    public final void b0(long j, boolean z) {
        if (bf2.T(this.c) || this.d != null) {
            int i = this.currentAccount;
            long j2 = -this.b;
            lj7.s1(i).Z2(-j2, j, false, z, new tz(this, j2, (byte) 1));
        } else {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new zp2(this, deVar, j, z, (byte) 0), null);
        }
    }

    public final void c0(gic gicVar) {
        bq2 bq2Var;
        if (gicVar.d == 1) {
            bq2Var = this;
            dk.O(getParentActivity(), bq2Var, hi6.M0(2131751865, null), null, hi6.M0(2131751866, null), null, ConnectionsManager.DEFAULT_DATACENTER_ID, hi6.M0(2131751712, null), this.resourceProvider, new yp2(this));
        } else {
            bq2Var = this;
        }
        Object obj = gicVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
            bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), chat, bq2Var.b, new ux1(bq2Var, chat, (byte) 9)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 1));
        i55 i55Var = new i55();
        i55Var.a(getThemedColor(cyb.X5));
        this.a = i55Var;
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(tm0Var, q4e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        ezb.h(cyb.U6, null, frameLayout);
        aq2 aq2Var = new aq2(context, this.resourceProvider);
        this.h = aq2Var;
        aq2Var.setTitle(hi6.M0(2131751806, null));
        this.h.setSubtitle(hi6.M0(this.d != null ? 2131751892 : bf2.V(this.c) ? 2131751891 : 2131751890, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new ad0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new ad0(this.c));
            }
        }
        wjc wjcVar = new wjc(this, new xp2(this, (byte) 0), new yp2(this), new p32(this, (byte) 27));
        this.f = wjcVar;
        wjcVar.setClipToPadding(false);
        wjc wjcVar2 = this.f;
        rjc rjcVar = wjcVar2.h3;
        rjcVar.r = false;
        rjcVar.s = true;
        wjcVar2.y1();
        this.e.addView(this.f, h3f.c(-1.0f, -1));
        this.e.addView(this.actionBar, h3f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (!(I1 instanceof g49)) {
                this.f.h3.O(false);
                return;
            }
            g49 g49Var = (g49) I1;
            ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
            g49Var.setSubLabel(hi6.G(arrayList != null ? arrayList.size() : 0, "Chats", new Object[0]));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().M0(Long.valueOf(-this.b));
        this.d = getMessagesController().X1(Long.valueOf(this.b));
        this.n = getMessagesController().K4;
        lj7 messagesController = getMessagesController();
        ah2 ah2Var = new ah2(this, (byte) 27);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new tc((byte) 0), new xg2(messagesController, ah2Var, (byte) 29)), i);
        rv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        o9d o9dVar = new o9d(notificationCenter, this);
        o9dVar.b(rv7.V);
        this.r = o9dVar;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        o9d o9dVar = this.r;
        if (o9dVar != null) {
            o9dVar.a();
            this.r = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        this.f.setPadding(0, i2, 0, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            i55 i55Var = this.a;
            if (i55Var != null) {
                i55Var.a(getThemedColor(cyb.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
