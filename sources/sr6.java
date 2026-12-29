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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sr6 extends e implements ax7 {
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
    public n82 a;
    public boolean a0;
    public ch9 b;
    public int b0;
    public bxb c;
    public Drawable c0;
    public dxb d;
    public Drawable d0;
    public o2c e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public hg9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public c06 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final ru3 u0;
    public boolean v0;
    public int w;
    public final nk4 w0;
    public int x;
    public final cp x0;
    public int y;

    public sr6(long j, int i, long j2) {
        super(null);
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new ru3(this, (byte) 29);
        boolean z = false;
        this.v0 = false;
        this.w0 = new nk4(this);
        this.x0 = new cp((int[]) null);
        this.n = j;
        this.j0 = i;
        bxb O0 = mk7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        this.h = qe2.T(O0) && !this.c.megagroup;
        if (j2 == 0) {
            j2 = t9f.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 == t9f.h(getAccountInstance().a).n || (b2 != null && !b2.bot)) {
            z = true;
        }
        this.t0 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Di));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.i6));
        hashSet.add(Integer.valueOf(yle.p6));
        hashSet.add(Integer.valueOf(yle.o6));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131748782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 7));
        tx5 tx5Var = new tx5((byte) 6, context, this);
        this.fragmentView = tx5Var;
        tx5Var.setTag(Integer.valueOf(yle.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        lt ltVar = new lt((byte) 8, 1, false);
        this.b.setLayoutManager(ltVar);
        ch9 ch9Var2 = this.b;
        n82 n82Var = new n82(this, context, (byte) 11);
        this.a = n82Var;
        ch9Var2.setAdapter(n82Var);
        this.b.setOnScrollListener(new sk1(this, ltVar, (byte) 5));
        this.l0 = new hg9(this.b, false);
        re3 re3Var = new re3();
        re3Var.n(420L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.b.setItemAnimator(re3Var);
        this.b.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new kr6(this));
        this.c0 = context.getDrawable(R.drawable.msg_link_1);
        this.d0 = context.getDrawable(R.drawable.msg_link_2);
        this.e0 = context.getDrawable(R.drawable.large_income);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        w0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var == null || lr5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 10);
        arrayList.add(new cne(this.b, 0, new Class[]{fr6.class}, new String[]{"statusColor"}, (Drawable[]) null, v20Var, yle.s6));
        arrayList.add(new cne(this.b, 0, new Class[]{fr6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, yle.h6));
        arrayList.add(new cne(this.b, 32, new Class[]{b43.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.b, 0, new Class[]{b43.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.e7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        ch9 ch9Var = this.b;
        if (ch9Var != null) {
            int childCount = ch9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof jc6) {
                    ((jc6) childAt).h();
                }
            }
        }
        c06 c06Var = this.p0;
        if (c06Var != null) {
            c06Var.updateColors();
        }
    }

    public final void m0(o2c o2cVar) {
        zyd zydVar = new zyd();
        zydVar.link = o2cVar.link;
        zydVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(zydVar, new ir6(this, o2cVar, (byte) 2));
    }

    public final void n0(o2c o2cVar) {
        if (o2cVar.expire_date > 0) {
            o2cVar.expired = getConnectionsManager().getCurrentTime() >= o2cVar.expire_date;
            return;
        }
        int i = o2cVar.usage_limit;
        if (i > 0) {
            o2cVar.expired = o2cVar.usage >= i;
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
        hg9 hg9Var;
        this.a0 = false;
        ArrayList arrayList = this.q0;
        if (tL_error == null) {
            idd iddVar = (idd) tLObject;
            for (int i = 0; i < iddVar.admins.size(); i++) {
                cxb cxbVar = iddVar.admins.get(i);
                if (cxbVar.admin_id != t9f.h(getAccountInstance().a).n) {
                    arrayList.add(cxbVar);
                }
            }
            for (int i2 = 0; i2 < iddVar.users.size(); i2++) {
                k2d k2dVar = iddVar.users.get(i2);
                this.o0.put(Long.valueOf(k2dVar.id), k2dVar);
            }
        }
        int i3 = this.b0;
        this.i0 = true;
        this.f0 = false;
        if (arrayList.size() > 0 && (hg9Var = this.l0) != null && !this.isPaused && this.k0) {
            hg9Var.b(i3 + 1);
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
        getNotificationCenter().b(this, ex7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.A1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        c06 c06Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (c06Var = this.p0) != null && c06Var.e2) {
                c06Var.show();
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
    public final void p0(o2c o2cVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        mr6 t0 = t0();
        this.a0 = false;
        this.f0 = false;
        if (o2cVar != null) {
            this.e = o2cVar;
            dxb dxbVar = this.d;
            if (dxbVar != null) {
                dxbVar.exported_invite = o2cVar;
            }
        }
        long j = this.f;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.m0;
        if (tL_error == null) {
            ned nedVar = (ned) tLObject;
            if (z) {
                for (int i = 0; i < nedVar.invites.size(); i++) {
                    o2c o2cVar2 = nedVar.invites.get(i);
                    n0(o2cVar2);
                    arrayList.add(o2cVar2);
                }
            } else {
                if (j != t9f.h(getAccountInstance().a).n && arrayList2.size() == 0 && nedVar.invites.size() > 0) {
                    this.e = nedVar.invites.get(0);
                    nedVar.invites.remove(0);
                }
                for (int i2 = 0; i2 < nedVar.invites.size(); i2++) {
                    o2c o2cVar3 = nedVar.invites.get(i2);
                    n0(o2cVar3);
                    arrayList2.add(o2cVar3);
                }
            }
            for (int i3 = 0; i3 < nedVar.users.size(); i3++) {
                this.o0.put(Long.valueOf(nedVar.users.get(i3).id), nedVar.users.get(i3));
            }
            int i4 = this.b0;
            if (nedVar.invites.size() == 0) {
                this.f0 = false;
            } else if (z) {
                this.f0 = arrayList.size() + 1 < nedVar.count;
            } else {
                this.f0 = arrayList2.size() + 1 < nedVar.count;
            }
            if (nedVar.invites.size() <= 0 || !this.k0) {
                z2 = true;
            } else {
                hg9 hg9Var = this.l0;
                if (hg9Var != null && !this.isPaused) {
                    hg9Var.b(i4 + 1);
                }
                z2 = false;
            }
            dxb dxbVar2 = this.d;
            if (dxbVar2 != null && !z) {
                dxbVar2.invitesCount = nedVar.count;
                getMessagesStorage().C1(this.d.invitesCount, this.n);
            }
        } else {
            this.f0 = false;
            z2 = false;
        }
        if (this.f0 || this.v0 || j != t9f.h(getAccountInstance().a).n) {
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
            g1e g1eVar = new g1e();
            g1eVar.peer = getMessagesController().n1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                g1eVar.admin_id = getMessagesController().u1(getUserConfig().f());
            } else {
                g1eVar.admin_id = getMessagesController().s1(j2);
            }
            boolean z3 = this.v0;
            if (z3) {
                g1eVar.revoked = true;
                ArrayList arrayList = this.n0;
                if (!arrayList.isEmpty()) {
                    g1eVar.flags |= 4;
                    g1eVar.offset_link = ((o2c) h50.g(1, arrayList)).link;
                    g1eVar.offset_date = ((o2c) h50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    g1eVar.flags |= 4;
                    g1eVar.offset_link = ((o2c) h50.g(1, arrayList2)).link;
                    g1eVar.offset_date = ((o2c) h50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(g1eVar, new mk1((Object) this, (Object) (this.s0 ? null : this.e), z3, (byte) 5)), getClassGuid());
        } else {
            this.a0 = true;
            c0e c0eVar = new c0e();
            c0eVar.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(c0eVar, new gr6(this, b)), getClassGuid());
        }
        if (z) {
            w0(true);
        }
    }

    public final void r0(o2c o2cVar) {
        uzd uzdVar = new uzd();
        uzdVar.link = o2cVar.link;
        uzdVar.revoked = true;
        uzdVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(uzdVar, new ir6(this, o2cVar, (byte) 1));
    }

    public final void s0() {
        if (this.f != t9f.h(getAccountInstance().a).n) {
            r0(this.e);
            return;
        }
        zzd zzdVar = new zzd();
        zzdVar.peer = getMessagesController().n1(-this.n);
        zzdVar.legacy_revoke_permanent = true;
        o2c o2cVar = this.e;
        this.e = null;
        this.d.exported_invite = null;
        int sendRequest = getConnectionsManager().sendRequest(zzdVar, new ir6(this, o2cVar, (byte) 0));
        nm.a4(this.b);
        getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
    }

    public final mr6 t0() {
        mr6 mr6Var = new mr6(this);
        mr6Var.e(mr6Var.h);
        mr6Var.b = this.H;
        mr6Var.c = this.I;
        mr6Var.d = this.L;
        mr6Var.e = this.M;
        mr6Var.f = this.Y;
        mr6Var.g = this.Z;
        mr6Var.a = this.b0;
        mr6Var.j.clear();
        mr6Var.j.addAll(this.m0);
        mr6Var.k.clear();
        mr6Var.k.addAll(this.n0);
        return mr6Var;
    }

    public final void u0(dxb dxbVar, o2c o2cVar) {
        this.d = dxbVar;
        this.e = o2cVar;
        this.s0 = qe2.t0(this.c);
        q0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(mr6 mr6Var) {
        if (this.isPaused || this.a == null || this.b == null) {
            w0(true);
            return;
        }
        w0(false);
        mr6Var.e(mr6Var.i);
        p88.a(mr6Var, true).c(this.a);
        nm.a4(this.b);
    }

    public final void w0(boolean z) {
        int i;
        n82 n82Var;
        bxb O0 = mk7.w1(this.currentAccount).O0(Long.valueOf(this.n));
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
            boolean z2 = this.f != t9f.h(getAccountInstance().a).n;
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
                    n82Var = this.a;
                    if (n82Var == null && z) {
                        n82Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            n82Var = this.a;
            if (n82Var == null) {
            }
        }
    }
}
