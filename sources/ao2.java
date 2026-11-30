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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ao2 extends e implements hq7 {
    public g15 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public odc f;
    public zn2 h;
    public ArrayList n;
    public nca r;

    public final void Y(String str, boolean z) {
        if (!gd2.T(this.c) && this.d == null) {
            id idVar = new id(3, null, getParentActivity());
            idVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ag(this, idVar, str, z, (byte) 2), null);
            return;
        }
        ef7 messagesController = getMessagesController();
        long j = this.b;
        wn2 wn2Var = new wn2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new ic((byte) 0), new iv4(wn2Var, (byte) 20));
    }

    public final void Z(long j, boolean z) {
        if (gd2.T(this.c) || this.d != null) {
            int i = this.currentAccount;
            long j2 = -this.b;
            ef7.s1(i).Z2(-j2, j, false, z, new jy(this, j2, (byte) 1));
        } else {
            id idVar = new id(3, null, getParentActivity());
            idVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new yn2(this, idVar, j, z, (byte) 0), null);
        }
    }

    public final void a0(acc accVar) {
        ao2 ao2Var;
        if (accVar.d == 1) {
            ao2Var = this;
            jj.O(getParentActivity(), ao2Var, xd6.M0(2131751863, null), null, xd6.M0(2131751864, null), null, ConnectionsManager.DEFAULT_DATACENTER_ID, xd6.M0(2131751710, null), this.resourceProvider, new xn2(this));
        } else {
            ao2Var = this;
        }
        Object obj = accVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ao2Var.getMessagesController().M0(Long.valueOf(-ao2Var.b));
            ao2Var.showDialog(new un2(ao2Var.getParentActivity(), chat, ao2Var.b, new ux1(ao2Var, chat, (byte) 8)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 1));
        g15 g15Var = new g15();
        g15Var.a(getThemedColor(xrb.d6));
        this.a = g15Var;
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        this.actionBar.setBackground(null);
        this.actionBar.P(ll0Var, cyd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        vsb.h(xrb.a7, null, frameLayout);
        zn2 zn2Var = new zn2(context, this.resourceProvider);
        this.h = zn2Var;
        zn2Var.setTitle(xd6.M0(2131751804, null));
        this.h.setSubtitle(xd6.M0(this.d != null ? 2131751890 : gd2.V(this.c) ? 2131751889 : 2131751888, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new rb0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new rb0(this.c));
            }
        }
        odc odcVar = new odc(this, new wn2(this, (byte) 0), new xn2(this), new h22(this, (byte) 27));
        this.f = odcVar;
        odcVar.setClipToPadding(false);
        odc odcVar2 = this.f;
        jdc jdcVar = odcVar2.g3;
        jdcVar.r = false;
        jdcVar.s = true;
        odcVar2.u1();
        this.e.addView(this.f, rwe.c(-1.0f, -1));
        this.e.addView(this.actionBar, rwe.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View E1 = this.f.E1((int) (j ^ (j >>> 32)));
            if (!(E1 instanceof qy8)) {
                this.f.g3.O(false);
                return;
            }
            qy8 qy8Var = (qy8) E1;
            ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
            qy8Var.setSubLabel(xd6.G(arrayList != null ? arrayList.size() : 0, "Chats", new Object[0]));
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
        this.n = getMessagesController().G4;
        ef7 messagesController = getMessagesController();
        df2 df2Var = new df2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new ic((byte) 0), new sc7(messagesController, df2Var, (byte) 0)), i);
        lq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar = new nca(notificationCenter, this);
        ncaVar.b(lq7.T);
        this.r = ncaVar;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nca ncaVar = this.r;
        if (ncaVar != null) {
            ncaVar.a();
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
            g15 g15Var = this.a;
            if (g15Var != null) {
                g15Var.a(getThemedColor(xrb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
