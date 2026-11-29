// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cm6 extends e implements kp7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public Drawable Z;
    public bm6 a;
    public Drawable a0;
    public u99 b;
    public Drawable b0;
    public TLRPC.Chat c;
    public boolean c0;
    public TLRPC.ChatFull d;
    public boolean d0;
    public TLRPC.TL_chatInviteExported e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final int g0;
    public final boolean h;
    public boolean h0;
    public x89 i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final HashMap l0;
    public wu5 m0;
    public final long n;
    public final ArrayList n0;
    public long o0;
    public boolean p0;
    public final boolean q0;
    public int r;
    public final sl6 r0;
    public int s;
    public boolean s0;
    public final tl6 t0;
    public final qo u0;
    public int w;
    public int x;
    public int y;

    public cm6(long j, int i, long j2) {
        super(null);
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = new ArrayList();
        this.r0 = new sl6(this);
        boolean z = false;
        this.s0 = false;
        this.t0 = new tl6(this);
        this.u0 = new qo((int[]) null);
        this.n = j;
        this.g0 = i;
        TLRPC.Chat N0 = ye7.t1(this.currentAccount).N0(Long.valueOf(j));
        this.c = N0;
        this.h = de2.T(N0) && !this.c.megagroup;
        if (j2 == 0) {
            j2 = aec.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j2));
        if (j2 == aec.h(getAccountInstance().a).n || (Y1 != null && !Y1.bot)) {
            z = true;
        }
        this.q0 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Li));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.o6));
        hashSet.add(Integer.valueOf(brb.v6));
        hashSet.add(Integer.valueOf(brb.u6));
        hashSet.add(Integer.valueOf(brb.V8));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(nd6.M0(2131748862, null));
        byte b = 8;
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, b));
        a46 a46Var = new a46((byte) 3, context, this);
        this.fragmentView = a46Var;
        a46Var.setTag(Integer.valueOf(brb.a7));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        zs zsVar = new zs(b, 1, false);
        this.b.setLayoutManager(zsVar);
        u99 u99Var2 = this.b;
        bm6 bm6Var = new bm6(this, context);
        this.a = bm6Var;
        u99Var2.setAdapter(bm6Var);
        this.b.setOnScrollListener(new ck1(this, zsVar, (byte) 4));
        this.i0 = new x89(this.b, false);
        hd3 hd3Var = new hd3();
        hd3Var.n(420L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.b.setItemAnimator(hd3Var);
        this.b.setVerticalScrollbarPosition(nd6.a0 ? 1 : 2);
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new l0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new ql6(this));
        this.Z = context.getDrawable(R.drawable.msg_link_1);
        this.a0 = context.getDrawable(R.drawable.msg_link_2);
        this.b0 = context.getDrawable(R.drawable.large_income);
        this.Z.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        o0(true);
        this.o0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    public final void d0() {
        u99 u99Var = this.b;
        if (u99Var != null) {
            int childCount = u99Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof g76) {
                    ((g76) childAt).f();
                }
            }
        }
        wu5 wu5Var = this.m0;
        if (wu5Var != null) {
            wu5Var.updateColors();
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            qm5 qm5Var = this.parentLayout;
            if (qm5Var == null || qm5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final void e0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
        tL_messages_deleteExportedChatInvite.link = tL_chatInviteExported.link;
        tL_messages_deleteExportedChatInvite.peer = getMessagesController().k1(-this.n);
        getConnectionsManager().sendRequest(tL_messages_deleteExportedChatInvite, new ol6(this, tL_chatInviteExported, (byte) 2));
    }

    public final void f0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        if (tL_chatInviteExported.expire_date > 0) {
            tL_chatInviteExported.expired = getConnectionsManager().getCurrentTime() >= tL_chatInviteExported.expire_date;
            return;
        }
        int i = tL_chatInviteExported.usage_limit;
        if (i > 0) {
            tL_chatInviteExported.expired = tL_chatInviteExported.usage >= i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if ((r1.size() + (r7.k0.size() + r7.j0.size())) >= 5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        x89 x89Var;
        this.X = false;
        ArrayList arrayList = this.n0;
        if (tL_error == null) {
            TLRPC.TL_messages_chatAdminsWithInvites tL_messages_chatAdminsWithInvites = (TLRPC.TL_messages_chatAdminsWithInvites) tLObject;
            for (int i = 0; i < tL_messages_chatAdminsWithInvites.admins.size(); i++) {
                TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = tL_messages_chatAdminsWithInvites.admins.get(i);
                if (tL_chatAdminWithInvites.admin_id != aec.h(getAccountInstance().a).n) {
                    arrayList.add(tL_chatAdminWithInvites);
                }
            }
            for (int i2 = 0; i2 < tL_messages_chatAdminsWithInvites.users.size(); i2++) {
                TLRPC.User user = tL_messages_chatAdminsWithInvites.users.get(i2);
                this.l0.put(Long.valueOf(user.id), user);
            }
        }
        int i3 = this.Y;
        this.f0 = true;
        this.c0 = false;
        if (arrayList.size() > 0 && (x89Var = this.i0) != null && !this.isPaused && this.h0) {
            x89Var.b(i3 + 1);
        }
        if (this.c0) {
        }
        resumeDelayedFragmentAnimation();
        if (!this.c0 && !this.s0) {
            this.c0 = true;
            this.s0 = true;
            i0(false);
        }
        o0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        t10 t10Var = new t10(this, (byte) 10);
        arrayList.add(new csb(this.b, 0, new Class[]{ll6.class}, new String[]{"statusColor"}, (Drawable[]) null, t10Var, brb.y6));
        arrayList.add(new csb(this.b, 0, new Class[]{ll6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t10Var, brb.n6));
        arrayList.add(new csb(this.b, 32, new Class[]{l33.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.N6));
        arrayList.add(new csb(this.b, 0, new Class[]{l33.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.k7));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        if ((r9.n0.size() + (r10.size() + r4.size())) >= 5) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        ul6 l0 = l0();
        this.X = false;
        this.c0 = false;
        if (tL_chatInviteExported != null) {
            this.e = tL_chatInviteExported;
            TLRPC.ChatFull chatFull = this.d;
            if (chatFull != null) {
                chatFull.exported_invite = tL_chatInviteExported;
            }
        }
        long j = this.f;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.j0;
        if (tL_error == null) {
            TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
            if (z) {
                for (int i = 0; i < tL_messages_exportedChatInvites.invites.size(); i++) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i);
                    f0(tL_chatInviteExported2);
                    arrayList.add(tL_chatInviteExported2);
                }
            } else {
                if (j != aec.h(getAccountInstance().a).n && arrayList2.size() == 0 && tL_messages_exportedChatInvites.invites.size() > 0) {
                    this.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(0);
                    tL_messages_exportedChatInvites.invites.remove(0);
                }
                for (int i2 = 0; i2 < tL_messages_exportedChatInvites.invites.size(); i2++) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i2);
                    f0(tL_chatInviteExported3);
                    arrayList2.add(tL_chatInviteExported3);
                }
            }
            for (int i3 = 0; i3 < tL_messages_exportedChatInvites.users.size(); i3++) {
                this.l0.put(Long.valueOf(tL_messages_exportedChatInvites.users.get(i3).id), tL_messages_exportedChatInvites.users.get(i3));
            }
            int i4 = this.Y;
            if (tL_messages_exportedChatInvites.invites.size() == 0) {
                this.c0 = false;
            } else if (z) {
                this.c0 = arrayList.size() + 1 < tL_messages_exportedChatInvites.count;
            } else {
                this.c0 = arrayList2.size() + 1 < tL_messages_exportedChatInvites.count;
            }
            if (tL_messages_exportedChatInvites.invites.size() <= 0 || !this.h0) {
                z2 = true;
            } else {
                x89 x89Var = this.i0;
                if (x89Var != null && !this.isPaused) {
                    x89Var.b(i4 + 1);
                }
                z2 = false;
            }
            TLRPC.ChatFull chatFull2 = this.d;
            if (chatFull2 != null && !z) {
                chatFull2.invitesCount = tL_messages_exportedChatInvites.count;
                getMessagesStorage().x1(this.d.invitesCount, this.n);
            }
        } else {
            this.c0 = false;
            z2 = false;
        }
        if (this.c0 || this.s0 || j != aec.h(getAccountInstance().a).n) {
            z3 = this.c0;
            if (z3 || this.s0) {
                z4 = false;
                if (z3) {
                }
                resumeDelayedFragmentAnimation();
                if (z4) {
                    i0(false);
                }
                if (!z2 && this.a != null && this.b.getChildCount() > 0) {
                    n0(l0);
                    return;
                }
                o0(true);
            }
            this.c0 = true;
            this.s0 = true;
        } else {
            this.c0 = true;
            this.e0 = true;
        }
        z3 = true;
        z4 = true;
        if (z3) {
        }
        resumeDelayedFragmentAnimation();
        if (z4) {
        }
        if (!z2) {
        }
        o0(true);
    }

    public final void i0(boolean z) {
        boolean z2 = this.e0;
        long j = this.n;
        byte b = 1;
        if (!z2 || this.f0) {
            TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
            tL_messages_getExportedChatInvites.peer = getMessagesController().k1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().r1(getUserConfig().f());
            } else {
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().p1(j2);
            }
            boolean z3 = this.s0;
            if (z3) {
                tL_messages_getExportedChatInvites.revoked = true;
                ArrayList arrayList = this.k0;
                if (!arrayList.isEmpty()) {
                    tL_messages_getExportedChatInvites.flags |= 4;
                    tL_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) b10.g(1, arrayList)).link;
                    tL_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) b10.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.j0;
                if (!arrayList2.isEmpty()) {
                    tL_messages_getExportedChatInvites.flags |= 4;
                    tL_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) b10.g(1, arrayList2)).link;
                    tL_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) b10.g(1, arrayList2)).date;
                }
            }
            this.X = true;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new wj1((Object) this, (Object) (this.p0 ? null : this.e), z3, (byte) 5)), getClassGuid());
        } else {
            this.X = true;
            TLRPC.TL_messages_getAdminsWithInvites tL_messages_getAdminsWithInvites = new TLRPC.TL_messages_getAdminsWithInvites();
            tL_messages_getAdminsWithInvites.peer = getMessagesController().k1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getAdminsWithInvites, new nl6(this, b)), getClassGuid());
        }
        if (z) {
            o0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
        tL_messages_editExportedChatInvite.link = tL_chatInviteExported.link;
        tL_messages_editExportedChatInvite.revoked = true;
        tL_messages_editExportedChatInvite.peer = getMessagesController().k1(-this.n);
        getConnectionsManager().sendRequest(tL_messages_editExportedChatInvite, new ol6(this, tL_chatInviteExported, (byte) 1));
    }

    public final void k0() {
        if (this.f != aec.h(getAccountInstance().a).n) {
            j0(this.e);
            return;
        }
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = getMessagesController().k1(-this.n);
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e;
        this.e = null;
        this.d.exported_invite = null;
        int sendRequest = getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new ol6(this, tL_chatInviteExported, (byte) 0));
        hm.V3(this.b);
        getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
    }

    public final ul6 l0() {
        ul6 ul6Var = new ul6(this);
        ul6Var.e(ul6Var.h);
        ul6Var.b = this.E;
        ul6Var.c = this.F;
        ul6Var.d = this.I;
        ul6Var.e = this.J;
        ul6Var.f = this.V;
        ul6Var.g = this.W;
        ul6Var.a = this.Y;
        ul6Var.j.clear();
        ul6Var.j.addAll(this.j0);
        ul6Var.k.clear();
        ul6Var.k.addAll(this.k0);
        return ul6Var;
    }

    public final void m0(TLRPC.ChatFull chatFull, TLRPC.ExportedChatInvite exportedChatInvite) {
        this.d = chatFull;
        this.e = (TLRPC.TL_chatInviteExported) exportedChatInvite;
        this.p0 = de2.t0(this.c);
        i0(true);
    }

    public final void n0(ul6 ul6Var) {
        if (this.isPaused || this.a == null || this.b == null) {
            o0(true);
            return;
        }
        o0(false);
        ul6Var.e(ul6Var.i);
        l08.a(ul6Var, true).c(this.a);
        hm.V3(this.b);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        int i;
        bm6 bm6Var;
        TLRPC.Chat N0 = ye7.t1(this.currentAccount).N0(Long.valueOf(this.n));
        this.c = N0;
        if (N0 != null) {
            this.R = -1;
            this.S = -1;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.I = -1;
            this.J = -1;
            this.M = -1;
            this.K = -1;
            this.L = -1;
            this.O = -1;
            this.N = -1;
            this.P = -1;
            this.r = -1;
            this.y = -1;
            this.W = -1;
            this.V = -1;
            this.U = -1;
            this.T = -1;
            this.Q = -1;
            this.x = -1;
            this.H = -1;
            this.Y = 0;
            boolean z2 = this.f != aec.h(getAccountInstance().a).n;
            int i2 = this.Y;
            int i3 = i2 + 1;
            if (z2) {
                this.R = i2;
                i = i2 + 2;
                this.Y = i;
                this.S = i3;
            } else {
                this.Y = i3;
                this.r = i2;
                i = i3;
            }
            this.s = i;
            int i4 = i + 2;
            this.Y = i4;
            this.w = i + 1;
            ArrayList arrayList = this.j0;
            if (!z2) {
                this.x = i4;
                this.Y = i + 4;
                this.y = i + 3;
            } else if (!arrayList.isEmpty()) {
                int i5 = this.Y;
                this.x = i5;
                this.Y = i5 + 2;
                this.Q = i5 + 1;
            }
            if (!arrayList.isEmpty()) {
                int i6 = this.Y;
                this.E = i6;
                int size = arrayList.size() + i6;
                this.Y = size;
                this.F = size;
            }
            if (!z2 && arrayList.isEmpty() && this.y >= 0 && (!this.X || this.e0 || this.s0)) {
                int i7 = this.Y;
                this.Y = i7 + 1;
                this.P = i7;
            }
            if (!z2) {
                ArrayList arrayList2 = this.n0;
                if (arrayList2.size() > 0) {
                    if ((!arrayList.isEmpty() || this.y >= 0) && this.P == -1) {
                        int i8 = this.Y;
                        this.Y = i8 + 1;
                        this.U = i8;
                    }
                    int i9 = this.Y;
                    int i10 = i9 + 1;
                    this.Y = i10;
                    this.T = i9;
                    this.V = i10;
                    int size2 = arrayList2.size() + i10;
                    this.Y = size2;
                    this.W = size2;
                }
            }
            ArrayList arrayList3 = this.k0;
            if (!arrayList3.isEmpty()) {
                if (this.V >= 0) {
                    int i11 = this.Y;
                    this.Y = i11 + 1;
                    this.K = i11;
                } else if ((!arrayList.isEmpty() || this.y >= 0) && this.P == -1) {
                    int i12 = this.Y;
                    this.Y = i12 + 1;
                    this.K = i12;
                } else if (z2 && this.E == -1) {
                    int i13 = this.Y;
                    this.Y = i13 + 1;
                    this.K = i13;
                }
                int i14 = this.Y;
                int i15 = i14 + 1;
                this.Y = i15;
                this.M = i14;
                this.I = i15;
                int size3 = arrayList3.size() + i15;
                this.J = size3;
                this.N = size3;
                this.Y = size3 + 2;
                this.O = size3 + 1;
            }
            if (!this.e0 && !this.s0 && ((this.X || this.c0) && !z2)) {
                int i16 = this.Y;
                this.Y = i16 + 1;
                this.G = i16;
            }
            if (!arrayList.isEmpty()) {
                int i17 = this.F;
                int i18 = this.Y;
                if (i17 == i18) {
                    this.Y = i18 + 1;
                    this.H = i18;
                    bm6Var = this.a;
                    if (bm6Var == null && z) {
                        bm6Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.Y;
                this.Y = i19 + 1;
                this.L = i19;
            }
            bm6Var = this.a;
            if (bm6Var == null) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.y1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.y1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm6 bm6Var = this.a;
        if (bm6Var != null) {
            bm6Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wu5 wu5Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.h0 = true;
            if (z2 && (wu5Var = this.m0) != null && wu5Var.f2) {
                wu5Var.show();
            }
        }
        this.u0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.u0.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
