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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bq2 extends e implements kv7 {
    public g55 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public pjc f;
    public aq2 h;
    public ArrayList n;
    public f9d r;

    public final void a0(String str, boolean z) {
        if (!bf2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ug(this, deVar, str, z, (byte) 2), null);
            return;
        }
        ij7 messagesController = getMessagesController();
        long j = this.b;
        xp2 xp2Var = new xp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new tc((byte) 0), new ey4(xp2Var, (byte) 20));
    }

    public final void b0(long j, boolean z) {
        if (bf2.T(this.c) || this.d != null) {
            int i = this.currentAccount;
            long j2 = -this.b;
            ij7.s1(i).Z2(-j2, j, false, z, new tz(this, j2, (byte) 1));
        } else {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new zp2(this, deVar, j, z, (byte) 0), null);
        }
    }

    public final void c0(zhc zhcVar) {
        bq2 bq2Var;
        if (zhcVar.d == 1) {
            bq2Var = this;
            dk.O(getParentActivity(), bq2Var, fi6.M0(2131751865, null), null, fi6.M0(2131751866, null), null, ConnectionsManager.DEFAULT_DATACENTER_ID, fi6.M0(2131751712, null), this.resourceProvider, new yp2(this));
        } else {
            bq2Var = this;
        }
        Object obj = zhcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
            bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), chat, bq2Var.b, new tx1(bq2Var, chat, (byte) 9)));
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
        g55 g55Var = new g55();
        g55Var.a(getThemedColor(vxb.X5));
        this.a = g55Var;
        tm0 tm0Var = new tm0(g55Var, g55Var, g55Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(tm0Var, g4e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        xyb.h(vxb.U6, null, frameLayout);
        aq2 aq2Var = new aq2(context, this.resourceProvider);
        this.h = aq2Var;
        aq2Var.setTitle(fi6.M0(2131751806, null));
        this.h.setSubtitle(fi6.M0(this.d != null ? 2131751892 : bf2.V(this.c) ? 2131751891 : 2131751890, null));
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
        pjc pjcVar = new pjc(this, new xp2(this, (byte) 0), new yp2(this), new p32(this, (byte) 27));
        this.f = pjcVar;
        pjcVar.setClipToPadding(false);
        pjc pjcVar2 = this.f;
        kjc kjcVar = pjcVar2.h3;
        kjcVar.r = false;
        kjcVar.s = true;
        pjcVar2.y1();
        this.e.addView(this.f, x2f.c(-1.0f, -1));
        this.e.addView(this.actionBar, x2f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (!(I1 instanceof d49)) {
                this.f.h3.O(false);
                return;
            }
            d49 d49Var = (d49) I1;
            ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
            d49Var.setSubLabel(fi6.G(arrayList != null ? arrayList.size() : 0, "Chats", new Object[0]));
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
        ij7 messagesController = getMessagesController();
        ah2 ah2Var = new ah2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new tc((byte) 0), new xg2(messagesController, ah2Var, (byte) 29)), i);
        ov7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f9d f9dVar = new f9d(notificationCenter, this);
        f9dVar.b(ov7.V);
        this.r = f9dVar;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        f9d f9dVar = this.r;
        if (f9dVar != null) {
            f9dVar.a();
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
            g55 g55Var = this.a;
            if (g55Var != null) {
                g55Var.a(getThemedColor(vxb.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
