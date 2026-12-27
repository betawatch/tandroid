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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jx6 extends e implements a38 {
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
    public int X;
    public int Y;
    public int Z;
    public ix6 a;
    public boolean a0;
    public oo9 b;
    public int b0;
    public TLRPC.Chat c;
    public Drawable c0;
    public TLRPC.ChatFull d;
    public Drawable d0;
    public TLRPC.TL_chatInviteExported e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public tn9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public s56 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final zw6 u0;
    public boolean v0;
    public int w;
    public final ax6 w0;
    public int x;
    public final pp x0;
    public int y;

    public jx6(long j, int i, long j2) {
        super(null);
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new zw6(this);
        boolean z = false;
        this.v0 = false;
        this.w0 = new ax6(this);
        this.x0 = new pp((int[]) null);
        this.n = j;
        this.j0 = i;
        TLRPC.Chat O0 = kq7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        this.h = yg2.T(O0) && !this.c.megagroup;
        if (j2 == 0) {
            j2 = mfe.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 == mfe.h(getAccountInstance().a).n || (b2 != null && !b2.bot)) {
            z = true;
        }
        this.t0 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.Di));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.i6));
        hashSet.add(Integer.valueOf(ord.p6));
        hashSet.add(Integer.valueOf(ord.o6));
        hashSet.add(Integer.valueOf(ord.P8));
        hashSet.add(Integer.valueOf(ord.a9));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131748782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 7));
        af6 af6Var = new af6((byte) 3, context, this);
        this.fragmentView = af6Var;
        af6Var.setTag(Integer.valueOf(ord.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        yt ytVar = new yt((byte) 8, 1, false);
        this.b.setLayoutManager(ytVar);
        oo9 oo9Var2 = this.b;
        ix6 ix6Var = new ix6(this, context);
        this.a = ix6Var;
        oo9Var2.setAdapter(ix6Var);
        this.b.setOnScrollListener(new cm1(this, ytVar, (byte) 4));
        this.l0 = new tn9(this.b, false);
        lh3 lh3Var = new lh3();
        lh3Var.n(420L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.b.setItemAnimator(lh3Var);
        this.b.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new xw6(this));
        this.c0 = context.getDrawable(R.drawable.msg_link_1);
        this.d0 = context.getDrawable(R.drawable.msg_link_2);
        this.e0 = context.getDrawable(R.drawable.large_income);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        w0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var == null || yw5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 10);
        arrayList.add(new ssd(this.b, 0, new Class[]{sw6.class}, new String[]{"statusColor"}, (Drawable[]) null, k30Var, ord.s6));
        arrayList.add(new ssd(this.b, 0, new Class[]{sw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, k30Var, ord.h6));
        arrayList.add(new ssd(this.b, 32, new Class[]{y63.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.H6));
        arrayList.add(new ssd(this.b, 0, new Class[]{y63.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.e7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        oo9 oo9Var = this.b;
        if (oo9Var != null) {
            int childCount = oo9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof ji6) {
                    ((ji6) childAt).h();
                }
            }
        }
        s56 s56Var = this.p0;
        if (s56Var != null) {
            s56Var.updateColors();
        }
    }

    public final void m0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        c4d c4dVar = new c4d();
        c4dVar.link = tL_chatInviteExported.link;
        c4dVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(c4dVar, new vw6(this, tL_chatInviteExported, (byte) 2));
    }

    public final void n0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        if (tL_chatInviteExported.expire_date > 0) {
            tL_chatInviteExported.expired = getConnectionsManager().getCurrentTime() >= tL_chatInviteExported.expire_date;
            return;
        }
        int i = tL_chatInviteExported.usage_limit;
        if (i > 0) {
            tL_chatInviteExported.expired = tL_chatInviteExported.usage >= i;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if ((r1.size() + (r7.n0.size() + r7.m0.size())) >= 5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        tn9 tn9Var;
        this.a0 = false;
        ArrayList arrayList = this.q0;
        if (tL_error == null) {
            alc alcVar = (alc) tLObject;
            for (int i = 0; i < alcVar.admins.size(); i++) {
                TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = alcVar.admins.get(i);
                if (tL_chatAdminWithInvites.admin_id != mfe.h(getAccountInstance().a).n) {
                    arrayList.add(tL_chatAdminWithInvites);
                }
            }
            for (int i2 = 0; i2 < alcVar.users.size(); i2++) {
                TLRPC.User user = alcVar.users.get(i2);
                this.o0.put(Long.valueOf(user.id), user);
            }
        }
        int i3 = this.b0;
        this.i0 = true;
        this.f0 = false;
        if (arrayList.size() > 0 && (tn9Var = this.l0) != null && !this.isPaused && this.k0) {
            tn9Var.b(i3 + 1);
        }
        if (this.f0) {
        }
        resumeDelayedFragmentAnimation();
        if (!this.f0 && !this.v0) {
            this.f0 = true;
            this.v0 = true;
            q0(false);
        }
        w0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.A1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ix6 ix6Var = this.a;
        if (ix6Var != null) {
            ix6Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        s56 s56Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (s56Var = this.p0) != null && s56Var.e2) {
                s56Var.show();
            }
        }
        this.x0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.x0.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        if ((r9.q0.size() + (r10.size() + r4.size())) >= 5) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        bx6 t0 = t0();
        this.a0 = false;
        this.f0 = false;
        if (tL_chatInviteExported != null) {
            this.e = tL_chatInviteExported;
            TLRPC.ChatFull chatFull = this.d;
            if (chatFull != null) {
                chatFull.exported_invite = tL_chatInviteExported;
            }
        }
        long j = this.f;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.m0;
        if (tL_error == null) {
            ulc ulcVar = (ulc) tLObject;
            if (z) {
                for (int i = 0; i < ulcVar.invites.size(); i++) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ulcVar.invites.get(i);
                    n0(tL_chatInviteExported2);
                    arrayList.add(tL_chatInviteExported2);
                }
            } else {
                if (j != mfe.h(getAccountInstance().a).n && arrayList2.size() == 0 && ulcVar.invites.size() > 0) {
                    this.e = ulcVar.invites.get(0);
                    ulcVar.invites.remove(0);
                }
                for (int i2 = 0; i2 < ulcVar.invites.size(); i2++) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ulcVar.invites.get(i2);
                    n0(tL_chatInviteExported3);
                    arrayList2.add(tL_chatInviteExported3);
                }
            }
            for (int i3 = 0; i3 < ulcVar.users.size(); i3++) {
                this.o0.put(Long.valueOf(ulcVar.users.get(i3).id), ulcVar.users.get(i3));
            }
            int i4 = this.b0;
            if (ulcVar.invites.size() == 0) {
                this.f0 = false;
            } else if (z) {
                this.f0 = arrayList.size() + 1 < ulcVar.count;
            } else {
                this.f0 = arrayList2.size() + 1 < ulcVar.count;
            }
            if (ulcVar.invites.size() <= 0 || !this.k0) {
                z2 = true;
            } else {
                tn9 tn9Var = this.l0;
                if (tn9Var != null && !this.isPaused) {
                    tn9Var.b(i4 + 1);
                }
                z2 = false;
            }
            TLRPC.ChatFull chatFull2 = this.d;
            if (chatFull2 != null && !z) {
                chatFull2.invitesCount = ulcVar.count;
                getMessagesStorage().B1(this.d.invitesCount, this.n);
            }
        } else {
            this.f0 = false;
            z2 = false;
        }
        if (this.f0 || this.v0 || j != mfe.h(getAccountInstance().a).n) {
            z3 = this.f0;
            if (z3 || this.v0) {
                z4 = false;
                if (z3) {
                }
                resumeDelayedFragmentAnimation();
                if (z4) {
                    q0(false);
                }
                if (!z2 && this.a != null && this.b.getChildCount() > 0) {
                    v0(t0);
                    return;
                }
                w0(true);
            }
            this.f0 = true;
            this.v0 = true;
        } else {
            this.f0 = true;
            this.h0 = true;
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
        w0(true);
    }

    public final void q0(boolean z) {
        boolean z2 = this.h0;
        long j = this.n;
        byte b = 1;
        if (!z2 || this.i0) {
            k6d k6dVar = new k6d();
            k6dVar.peer = getMessagesController().n1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                k6dVar.admin_id = getMessagesController().u1(getUserConfig().f());
            } else {
                k6dVar.admin_id = getMessagesController().s1(j2);
            }
            boolean z3 = this.v0;
            if (z3) {
                k6dVar.revoked = true;
                ArrayList arrayList = this.n0;
                if (!arrayList.isEmpty()) {
                    k6dVar.flags |= 4;
                    k6dVar.offset_link = ((TLRPC.TL_chatInviteExported) w50.g(1, arrayList)).link;
                    k6dVar.offset_date = ((TLRPC.TL_chatInviteExported) w50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    k6dVar.flags |= 4;
                    k6dVar.offset_link = ((TLRPC.TL_chatInviteExported) w50.g(1, arrayList2)).link;
                    k6dVar.offset_date = ((TLRPC.TL_chatInviteExported) w50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(k6dVar, new wl1((Object) this, (Object) (this.s0 ? null : this.e), z3, (byte) 5)), getClassGuid());
        } else {
            this.a0 = true;
            f5d f5dVar = new f5d();
            f5dVar.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(f5dVar, new uw6(this, b)), getClassGuid());
        }
        if (z) {
            w0(true);
        }
    }

    public final void r0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        x4d x4dVar = new x4d();
        x4dVar.link = tL_chatInviteExported.link;
        x4dVar.revoked = true;
        x4dVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(x4dVar, new vw6(this, tL_chatInviteExported, (byte) 1));
    }

    public final void s0() {
        if (this.f != mfe.h(getAccountInstance().a).n) {
            r0(this.e);
            return;
        }
        c5d c5dVar = new c5d();
        c5dVar.peer = getMessagesController().n1(-this.n);
        c5dVar.legacy_revoke_permanent = true;
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e;
        this.e = null;
        this.d.exported_invite = null;
        int sendRequest = getConnectionsManager().sendRequest(c5dVar, new vw6(this, tL_chatInviteExported, (byte) 0));
        an.a4(this.b);
        getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
    }

    public final bx6 t0() {
        bx6 bx6Var = new bx6(this);
        bx6Var.e(bx6Var.h);
        bx6Var.b = this.H;
        bx6Var.c = this.I;
        bx6Var.d = this.L;
        bx6Var.e = this.M;
        bx6Var.f = this.Y;
        bx6Var.g = this.Z;
        bx6Var.a = this.b0;
        bx6Var.j.clear();
        bx6Var.j.addAll(this.m0);
        bx6Var.k.clear();
        bx6Var.k.addAll(this.n0);
        return bx6Var;
    }

    public final void u0(TLRPC.ChatFull chatFull, TLRPC.ExportedChatInvite exportedChatInvite) {
        this.d = chatFull;
        this.e = (TLRPC.TL_chatInviteExported) exportedChatInvite;
        this.s0 = yg2.t0(this.c);
        q0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(bx6 bx6Var) {
        if (this.isPaused || this.a == null || this.b == null) {
            w0(true);
            return;
        }
        w0(false);
        bx6Var.e(bx6Var.i);
        re8.a(bx6Var, true).c(this.a);
        an.a4(this.b);
    }

    public final void w0(boolean z) {
        int i;
        ix6 ix6Var;
        TLRPC.Chat O0 = kq7.w1(this.currentAccount).O0(Long.valueOf(this.n));
        this.c = O0;
        if (O0 != null) {
            this.U = -1;
            this.V = -1;
            this.H = -1;
            this.I = -1;
            this.J = -1;
            this.L = -1;
            this.M = -1;
            this.P = -1;
            this.N = -1;
            this.O = -1;
            this.R = -1;
            this.Q = -1;
            this.S = -1;
            this.r = -1;
            this.y = -1;
            this.Z = -1;
            this.Y = -1;
            this.X = -1;
            this.W = -1;
            this.T = -1;
            this.x = -1;
            this.K = -1;
            this.b0 = 0;
            boolean z2 = this.f != mfe.h(getAccountInstance().a).n;
            int i2 = this.b0;
            int i3 = i2 + 1;
            if (z2) {
                this.U = i2;
                i = i2 + 2;
                this.b0 = i;
                this.V = i3;
            } else {
                this.b0 = i3;
                this.r = i2;
                i = i3;
            }
            this.s = i;
            int i4 = i + 2;
            this.b0 = i4;
            this.w = i + 1;
            ArrayList arrayList = this.m0;
            if (!z2) {
                this.x = i4;
                this.b0 = i + 4;
                this.y = i + 3;
            } else if (!arrayList.isEmpty()) {
                int i5 = this.b0;
                this.x = i5;
                this.b0 = i5 + 2;
                this.T = i5 + 1;
            }
            if (!arrayList.isEmpty()) {
                int i6 = this.b0;
                this.H = i6;
                int size = arrayList.size() + i6;
                this.b0 = size;
                this.I = size;
            }
            if (!z2 && arrayList.isEmpty() && this.y >= 0 && (!this.a0 || this.h0 || this.v0)) {
                int i7 = this.b0;
                this.b0 = i7 + 1;
                this.S = i7;
            }
            if (!z2) {
                ArrayList arrayList2 = this.q0;
                if (arrayList2.size() > 0) {
                    if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                        int i8 = this.b0;
                        this.b0 = i8 + 1;
                        this.X = i8;
                    }
                    int i9 = this.b0;
                    int i10 = i9 + 1;
                    this.b0 = i10;
                    this.W = i9;
                    this.Y = i10;
                    int size2 = arrayList2.size() + i10;
                    this.b0 = size2;
                    this.Z = size2;
                }
            }
            ArrayList arrayList3 = this.n0;
            if (!arrayList3.isEmpty()) {
                if (this.Y >= 0) {
                    int i11 = this.b0;
                    this.b0 = i11 + 1;
                    this.N = i11;
                } else if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                    int i12 = this.b0;
                    this.b0 = i12 + 1;
                    this.N = i12;
                } else if (z2 && this.H == -1) {
                    int i13 = this.b0;
                    this.b0 = i13 + 1;
                    this.N = i13;
                }
                int i14 = this.b0;
                int i15 = i14 + 1;
                this.b0 = i15;
                this.P = i14;
                this.L = i15;
                int size3 = arrayList3.size() + i15;
                this.M = size3;
                this.Q = size3;
                this.b0 = size3 + 2;
                this.R = size3 + 1;
            }
            if (!this.h0 && !this.v0 && ((this.a0 || this.f0) && !z2)) {
                int i16 = this.b0;
                this.b0 = i16 + 1;
                this.J = i16;
            }
            if (!arrayList.isEmpty()) {
                int i17 = this.I;
                int i18 = this.b0;
                if (i17 == i18) {
                    this.b0 = i18 + 1;
                    this.K = i18;
                    ix6Var = this.a;
                    if (ix6Var == null && z) {
                        ix6Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            ix6Var = this.a;
            if (ix6Var == null) {
            }
        }
    }
}
