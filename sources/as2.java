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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class as2 extends e implements m28 {
    public ab5 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public qce f;
    public zr2 h;
    public ArrayList n;
    public e4f r;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 1));
        ab5 ab5Var = new ab5();
        ab5Var.a(getThemedColor(fqd.X5));
        this.a = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.actionBar.setBackground(null);
        this.actionBar.U(go0Var, d0g.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        hrd.h(fqd.U6, null, frameLayout);
        zr2 zr2Var = new zr2(context, this.resourceProvider);
        this.h = zr2Var;
        zr2Var.setTitle(oo6.M0(2131751770, null));
        this.h.setSubtitle(oo6.M0(this.d != null ? 2131751856 : xg2.V(this.c) ? 2131751855 : 2131751854, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new je0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new je0(this.c));
            }
        }
        qce qceVar = new qce(this, new vr2(this, (byte) 0), new wr2(this), new xr2(this, (byte) 0));
        this.f = qceVar;
        qceVar.setClipToPadding(false);
        qce qceVar2 = this.f;
        kce kceVar = qceVar2.j3;
        kceVar.r = false;
        kceVar.s = true;
        qceVar2.z1();
        this.e.addView(this.f, hyg.c(-1.0f, -1));
        this.e.addView(this.actionBar, hyg.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View K1 = this.f.K1((int) (j ^ (j >>> 32)));
            if (!(K1 instanceof qb9)) {
                this.f.j3.O(false);
                return;
            }
            qb9 qb9Var = (qb9) K1;
            ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
            qb9Var.setSubLabel(oo6.G(arrayList != null ? arrayList.size() : 0, "Chats", new Object[0]));
        }
    }

    public final void h0(String str, boolean z) {
        if (!xg2.T(this.c) && this.d == null) {
            df dfVar = new df(3, null, getParentActivity());
            dfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new uh(this, dfVar, str, z, (byte) 2), null);
            return;
        }
        wp7 messagesController = getMessagesController();
        long j = this.b;
        vr2 vr2Var = new vr2(this, (byte) 1);
        messagesController.getClass();
        fzc fzcVar = new fzc();
        fzcVar.title = str;
        fzcVar.peer = messagesController.n1(j);
        fzcVar.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(fzcVar, new oc((byte) 0), new i35(vr2Var, (byte) 20));
    }

    public final void i0(long j, boolean z) {
        if (xg2.T(this.c) || this.d != null) {
            int i = this.currentAccount;
            long j2 = -this.b;
            wp7.w1(i).d3(-j2, j, false, z, new y00(this, j2, (byte) 1));
        } else {
            df dfVar = new df(3, null, getParentActivity());
            dfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new yr2(this, dfVar, j, z, (byte) 0), null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(zae zaeVar) {
        as2 as2Var;
        if (zaeVar.d == 1) {
            as2Var = this;
            dl.O(getParentActivity(), as2Var, oo6.M0(2131751829, null), null, oo6.M0(2131751830, null), null, ConnectionsManager.DEFAULT_DATACENTER_ID, oo6.M0(2131751676, null), this.resourceProvider, new wr2(this));
        } else {
            as2Var = this;
        }
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            as2Var.getMessagesController().O0(Long.valueOf(-as2Var.b));
            as2Var.showDialog(new tr2(as2Var.getParentActivity(), chat, as2Var.b, new ow1(as2Var, chat, (byte) 10)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().O0(Long.valueOf(-this.b));
        this.d = getMessagesController().b2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        wp7 messagesController = getMessagesController();
        xi2 xi2Var = new xi2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new sqc((byte) 13), new oc((byte) 0), new pm7(messagesController, xi2Var, (byte) 1)), i);
        q28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        e4f e4fVar = new e4f(notificationCenter, this);
        e4fVar.b(q28.V);
        this.r = e4fVar;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        e4f e4fVar = this.r;
        if (e4fVar != null) {
            e4fVar.a();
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
            ab5 ab5Var = this.a;
            if (ab5Var != null) {
                ab5Var.a(getThemedColor(fqd.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
