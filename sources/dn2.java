// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dn2 extends e implements fq7 {
    public k25 a;
    public long b;
    public jlb c;
    public w8d d;
    public FrameLayout e;
    public ogf f;
    public cn2 h;
    public ArrayList n;
    public f8a r;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ye0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 1));
        k25 k25Var = new k25();
        k25Var.a(getThemedColor(eve.X5));
        this.a = k25Var;
        bn0 bn0Var = new bn0(k25Var, k25Var, k25Var);
        this.actionBar.setBackground(null);
        this.actionBar.U(bn0Var, n3h.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        fwe.h(eve.U6, null, frameLayout);
        cn2 cn2Var = new cn2(context, this.resourceProvider);
        this.h = cn2Var;
        cn2Var.setTitle(md6.M0(2131751770, null));
        this.h.setSubtitle(md6.M0(this.d != null ? 2131751856 : lc2.V(this.c) ? 2131751855 : 2131751854, null));
        this.h.setTag(-33024);
        w8d w8dVar = this.d;
        if (w8dVar != null) {
            this.h.a.h(w8dVar, new md0(0, this.d));
        } else {
            jlb jlbVar = this.c;
            if (jlbVar != null) {
                this.h.a.h(jlbVar, new md0(this.c));
            }
        }
        ogf ogfVar = new ogf(this, new ym2(this, (byte) 0), new zm2(this), new an2(this, (byte) 0));
        this.f = ogfVar;
        ogfVar.setClipToPadding(false);
        ogf ogfVar2 = this.f;
        jgf jgfVar = ogfVar2.j3;
        jgfVar.r = false;
        jgfVar.s = true;
        ogfVar2.z1();
        this.e.addView(this.f, f2i.c(-1.0f, -1));
        this.e.addView(this.actionBar, f2i.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            long j = nlbVar.id;
            View K1 = this.f.K1((int) (j ^ (j >>> 32)));
            if (!(K1 instanceof ww8)) {
                this.f.j3.O(false);
                return;
            }
            ww8 ww8Var = (ww8) K1;
            ArrayList<kpb> arrayList = nlbVar.linked_peers;
            ww8Var.setSubLabel(md6.G(arrayList != null ? arrayList.size() : 0, "Chats", new Object[0]));
        }
    }

    public final void e0(String str, boolean z) {
        if (!lc2.T(this.c) && this.d == null) {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new vh(this, bfVar, str, z, (byte) 2), null);
            return;
        }
        rd7 messagesController = getMessagesController();
        long j = this.b;
        ym2 ym2Var = new ym2(this, (byte) 1);
        messagesController.getClass();
        s4e s4eVar = new s4e();
        s4eVar.title = str;
        s4eVar.peer = messagesController.n1(j);
        s4eVar.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(s4eVar, new mc((byte) 0), new zu4(ym2Var, (byte) 20));
    }

    public final void g0(long j, boolean z) {
        if (lc2.T(this.c) || this.d != null) {
            int i = this.currentAccount;
            long j2 = -this.b;
            rd7.w1(i).b3(-j2, j, false, z, new e00(this, j2, (byte) 1));
        } else {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new bn2(this, bfVar, j, z, (byte) 0), null);
        }
    }

    public final void h0(zef zefVar) {
        dn2 dn2Var;
        if (zefVar.d == 1) {
            dn2Var = this;
            sk.O(getParentActivity(), dn2Var, md6.M0(2131751829, null), null, md6.M0(2131751830, null), null, ConnectionsManager.DEFAULT_DATACENTER_ID, md6.M0(2131751676, null), this.resourceProvider, new zm2(this));
        } else {
            dn2Var = this;
        }
        Object obj = zefVar.H;
        if (obj instanceof jlb) {
            jlb jlbVar = (jlb) obj;
            dn2Var.getMessagesController().O0(Long.valueOf(-dn2Var.b));
            dn2Var.showDialog(new wm2(dn2Var.getParentActivity(), jlbVar, dn2Var.b, new aw1(dn2Var, jlbVar, (byte) 9)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().O0(Long.valueOf(-this.b));
        this.d = getMessagesController().b2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        rd7 messagesController = getMessagesController();
        fe2 fe2Var = new fe2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new jwd((byte) 20), new mc((byte) 0), new pa7(messagesController, fe2Var, (byte) 1)), i);
        jq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f8a f8aVar = new f8a(notificationCenter, this);
        f8aVar.d(jq7.V);
        this.r = f8aVar;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        f8a f8aVar = this.r;
        if (f8aVar != null) {
            f8aVar.c();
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
            k25 k25Var = this.a;
            if (k25Var != null) {
                k25Var.a(getThemedColor(eve.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
