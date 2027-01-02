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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ul6 extends e implements fq7 {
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
    public st a;
    public boolean a0;
    public a89 b;
    public int b0;
    public jlb c;
    public Drawable c0;
    public nlb d;
    public Drawable d0;
    public cvb e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public f79 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public ou5 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final ci6 u0;
    public boolean v0;
    public int w;
    public final kg4 w0;
    public int x;
    public final ep x0;
    public int y;

    public ul6(long j, int i, long j2) {
        super(null);
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        boolean z = true;
        z = true;
        this.u0 = new ci6(this, z ? (byte) 1 : (byte) 0);
        this.v0 = false;
        this.w0 = new kg4(this);
        this.x0 = new ep((int[]) null);
        this.n = j;
        this.j0 = i;
        jlb O0 = rd7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        this.h = lc2.T(O0) && !this.c.megagroup;
        if (j2 == 0) {
            j2 = yhf.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 != yhf.h(getAccountInstance().a).n && (b2 == null || b2.bot)) {
            z = false;
        }
        this.t0 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.Di));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.i6));
        hashSet.add(Integer.valueOf(eve.p6));
        hashSet.add(Integer.valueOf(eve.o6));
        hashSet.add(Integer.valueOf(eve.P8));
        hashSet.add(Integer.valueOf(eve.a9));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131748782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 9));
        ks5 ks5Var = new ks5((byte) 6, context, this);
        this.fragmentView = ks5Var;
        ks5Var.setTag(Integer.valueOf(eve.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        nt ntVar = new nt((byte) 8, 1, false);
        this.b.setLayoutManager(ntVar);
        a89 a89Var2 = this.b;
        st stVar = new st((byte) 14, context, (Object) this);
        this.a = stVar;
        a89Var2.setAdapter(stVar);
        this.b.setOnScrollListener(new tj1(this, ntVar, (byte) 5));
        this.l0 = new f79(this.b, false);
        wb3 wb3Var = new wb3();
        wb3Var.n(420L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.b.setItemAnimator(wb3Var);
        this.b.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new nl6(this));
        this.c0 = context.getDrawable(R.drawable.msg_link_1);
        this.d0 = context.getDrawable(R.drawable.msg_link_2);
        this.e0 = context.getDrawable(R.drawable.large_income);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        w0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            hm5 hm5Var = this.parentLayout;
            if (hm5Var == null || hm5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        p20 p20Var = new p20(this, (byte) 10);
        arrayList.add(new hwe(this.b, 0, new Class[]{il6.class}, new String[]{"statusColor"}, (Drawable[]) null, p20Var, eve.s6));
        arrayList.add(new hwe(this.b, 0, new Class[]{il6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, p20Var, eve.h6));
        arrayList.add(new hwe(this.b, 32, new Class[]{j13.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.H6));
        arrayList.add(new hwe(this.b, 0, new Class[]{j13.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.e7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        a89 a89Var = this.b;
        if (a89Var != null) {
            int childCount = a89Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof s66) {
                    ((s66) childAt).h();
                }
            }
        }
        ou5 ou5Var = this.p0;
        if (ou5Var != null) {
            ou5Var.updateColors();
        }
    }

    public final void k0(cvb cvbVar) {
        f8e f8eVar = new f8e();
        f8eVar.link = cvbVar.link;
        f8eVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(f8eVar, new ll6(this, cvbVar, (byte) 2));
    }

    public final void l0(cvb cvbVar) {
        if (cvbVar.expire_date > 0) {
            cvbVar.expired = getConnectionsManager().getCurrentTime() >= cvbVar.expire_date;
            return;
        }
        int i = cvbVar.usage_limit;
        if (i > 0) {
            cvbVar.expired = cvbVar.usage >= i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if ((r1.size() + (r7.n0.size() + r7.m0.size())) >= 5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(bvb bvbVar, TLObject tLObject) {
        f79 f79Var;
        this.a0 = false;
        ArrayList arrayList = this.q0;
        if (bvbVar == null) {
            tld tldVar = (tld) tLObject;
            for (int i = 0; i < tldVar.admins.size(); i++) {
                llb llbVar = tldVar.admins.get(i);
                if (llbVar.admin_id != yhf.h(getAccountInstance().a).n) {
                    arrayList.add(llbVar);
                }
            }
            for (int i2 = 0; i2 < tldVar.users.size(); i2++) {
                w8d w8dVar = tldVar.users.get(i2);
                this.o0.put(Long.valueOf(w8dVar.id), w8dVar);
            }
        }
        int i3 = this.b0;
        this.i0 = true;
        this.f0 = false;
        if (arrayList.size() > 0 && (f79Var = this.l0) != null && !this.isPaused && this.k0) {
            f79Var.b(i3 + 1);
        }
        if (this.f0) {
        }
        resumeDelayedFragmentAnimation();
        if (!this.f0 && !this.v0) {
            this.f0 = true;
            this.v0 = true;
            p0(false);
        }
        w0(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        if ((r9.q0.size() + (r10.size() + r4.size())) >= 5) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(cvb cvbVar, bvb bvbVar, TLObject tLObject, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        pl6 t0 = t0();
        this.a0 = false;
        this.f0 = false;
        if (cvbVar != null) {
            this.e = cvbVar;
            nlb nlbVar = this.d;
            if (nlbVar != null) {
                nlbVar.exported_invite = cvbVar;
            }
        }
        long j = this.f;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.m0;
        if (bvbVar == null) {
            zmd zmdVar = (zmd) tLObject;
            if (z) {
                for (int i = 0; i < zmdVar.invites.size(); i++) {
                    cvb cvbVar2 = zmdVar.invites.get(i);
                    l0(cvbVar2);
                    arrayList.add(cvbVar2);
                }
            } else {
                if (j != yhf.h(getAccountInstance().a).n && arrayList2.size() == 0 && zmdVar.invites.size() > 0) {
                    this.e = zmdVar.invites.get(0);
                    zmdVar.invites.remove(0);
                }
                for (int i2 = 0; i2 < zmdVar.invites.size(); i2++) {
                    cvb cvbVar3 = zmdVar.invites.get(i2);
                    l0(cvbVar3);
                    arrayList2.add(cvbVar3);
                }
            }
            for (int i3 = 0; i3 < zmdVar.users.size(); i3++) {
                this.o0.put(Long.valueOf(zmdVar.users.get(i3).id), zmdVar.users.get(i3));
            }
            int i4 = this.b0;
            if (zmdVar.invites.size() == 0) {
                this.f0 = false;
            } else if (z) {
                this.f0 = arrayList.size() + 1 < zmdVar.count;
            } else {
                this.f0 = arrayList2.size() + 1 < zmdVar.count;
            }
            if (zmdVar.invites.size() <= 0 || !this.k0) {
                z2 = true;
            } else {
                f79 f79Var = this.l0;
                if (f79Var != null && !this.isPaused) {
                    f79Var.b(i4 + 1);
                }
                z2 = false;
            }
            nlb nlbVar2 = this.d;
            if (nlbVar2 != null && !z) {
                nlbVar2.invitesCount = zmdVar.count;
                getMessagesStorage().C1(this.d.invitesCount, this.n);
            }
        } else {
            this.f0 = false;
            z2 = false;
        }
        if (this.f0 || this.v0 || j != yhf.h(getAccountInstance().a).n) {
            z3 = this.f0;
            if (z3 || this.v0) {
                z4 = false;
                if (z3) {
                }
                resumeDelayedFragmentAnimation();
                if (z4) {
                    p0(false);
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.A1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            j0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ou5 ou5Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (ou5Var = this.p0) != null && ou5Var.e2) {
                ou5Var.show();
            }
        }
        this.x0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.x0.d();
    }

    public final void p0(boolean z) {
        boolean z2 = this.h0;
        long j = this.n;
        byte b = 1;
        if (!z2 || this.i0) {
            mae maeVar = new mae();
            maeVar.peer = getMessagesController().n1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                maeVar.admin_id = getMessagesController().u1(getUserConfig().f());
            } else {
                maeVar.admin_id = getMessagesController().s1(j2);
            }
            boolean z3 = this.v0;
            if (z3) {
                maeVar.revoked = true;
                ArrayList arrayList = this.n0;
                if (!arrayList.isEmpty()) {
                    maeVar.flags |= 4;
                    maeVar.offset_link = ((cvb) b50.g(1, arrayList)).link;
                    maeVar.offset_date = ((cvb) b50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    maeVar.flags |= 4;
                    maeVar.offset_link = ((cvb) b50.g(1, arrayList2)).link;
                    maeVar.offset_date = ((cvb) b50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(maeVar, new oj1((Object) this, (Object) (this.s0 ? null : this.e), z3, (byte) 5)), getClassGuid());
        } else {
            this.a0 = true;
            i9e i9eVar = new i9e();
            i9eVar.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(i9eVar, new kl6(this, b)), getClassGuid());
        }
        if (z) {
            w0(true);
        }
    }

    public final void r0(cvb cvbVar) {
        a9e a9eVar = new a9e();
        a9eVar.link = cvbVar.link;
        a9eVar.revoked = true;
        a9eVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(a9eVar, new ll6(this, cvbVar, (byte) 1));
    }

    public final void s0() {
        if (this.f != yhf.h(getAccountInstance().a).n) {
            r0(this.e);
            return;
        }
        f9e f9eVar = new f9e();
        f9eVar.peer = getMessagesController().n1(-this.n);
        f9eVar.legacy_revoke_permanent = true;
        cvb cvbVar = this.e;
        this.e = null;
        this.d.exported_invite = null;
        int sendRequest = getConnectionsManager().sendRequest(f9eVar, new ll6(this, cvbVar, (byte) 0));
        pm.a4(this.b);
        getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
    }

    public final pl6 t0() {
        pl6 pl6Var = new pl6(this);
        pl6Var.e(pl6Var.h);
        pl6Var.b = this.H;
        pl6Var.c = this.I;
        pl6Var.d = this.L;
        pl6Var.e = this.M;
        pl6Var.f = this.Y;
        pl6Var.g = this.Z;
        pl6Var.a = this.b0;
        pl6Var.j.clear();
        pl6Var.j.addAll(this.m0);
        pl6Var.k.clear();
        pl6Var.k.addAll(this.n0);
        return pl6Var;
    }

    public final void u0(nlb nlbVar, cvb cvbVar) {
        this.d = nlbVar;
        this.e = cvbVar;
        this.s0 = lc2.t0(this.c);
        p0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(pl6 pl6Var) {
        if (this.isPaused || this.a == null || this.b == null) {
            w0(true);
            return;
        }
        w0(false);
        pl6Var.e(pl6Var.i);
        vp7.a(pl6Var, true).c(this.a);
        pm.a4(this.b);
    }

    public final void w0(boolean z) {
        int i;
        st stVar;
        jlb O0 = rd7.w1(this.currentAccount).O0(Long.valueOf(this.n));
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
            boolean z2 = this.f != yhf.h(getAccountInstance().a).n;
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
                    stVar = this.a;
                    if (stVar == null && z) {
                        stVar.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            stVar = this.a;
            if (stVar == null) {
            }
        }
    }
}
