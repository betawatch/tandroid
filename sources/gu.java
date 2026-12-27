// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gu extends e implements m28 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final dv6 a;
    public fu b;
    public v94 c;
    public vh6 d;
    public pn9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public zi2 w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public gu(int i) {
        super(null);
        this.a = new dv6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.Bi));
        hashSet.add(Integer.valueOf(fqd.Ai));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        o3b o3bVar = this.simpleActionBar;
        byte b = 5;
        byte b2 = this.L;
        if (b2 == 0) {
            o3bVar.setTitle(oo6.M0(2131754081, null));
        } else if (b2 == 5) {
            o3bVar.setTitle(oo6.M0(2131754087, null));
        } else {
            o3bVar.setTitle(oo6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new fu(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.c = v94Var;
        if (b2 == 0) {
            v94Var.setText(oo6.M0(2131754078, null));
        } else {
            v94Var.setText(oo6.M0(2131754083, null));
        }
        boolean z = this.M;
        v94 v94Var2 = this.c;
        if (z) {
            v94Var2.b();
        } else {
            v94Var2.c();
        }
        pn9 pn9Var = new pn9(context, null);
        this.e = pn9Var;
        pn9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        pn9 pn9Var2 = this.e;
        vh6 vh6Var = new vh6(1, false);
        this.d = vh6Var;
        pn9Var2.setLayoutManager(vh6Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, hyg.c(-1.0f, -1));
        frameLayout.addView(this.c, hyg.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, b));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pn9 pn9Var;
        du duVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i != q28.a1) {
            if (i != q28.z0 || (pn9Var = this.e) == null) {
                return;
            }
            int childCount = pn9Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.e.getChildAt(i3);
                if ((childAt instanceof du) && (stickersSet = (duVar = (du) childAt).getStickersSet()) != null) {
                    boolean E0 = c57.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        ic9 ic9Var = duVar.f;
                        if (ic9Var != null) {
                            ic9Var.a(false, true);
                        }
                    }
                    duVar.a(E0, true, false);
                }
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList((List) objArr[0]);
        int size = arrayList2.size() - 1;
        while (true) {
            arrayList = this.h;
            if (size < 0) {
                break;
            }
            int size2 = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    break;
                }
                if (((TLRPC.StickerSetCovered) arrayList.get(i4)).set.id == ((TLRPC.StickerSetCovered) arrayList2.get(size)).set.id) {
                    arrayList2.remove(size);
                    break;
                }
                i4++;
            }
            size--;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.addAll(0, arrayList2);
        l0();
        fu fuVar = this.b;
        if (fuVar != null) {
            fuVar.p(this.y, arrayList2.size());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        v94 v94Var = this.c;
        int i = fqd.b6;
        arrayList.add(new jrd(v94Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.e, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.e, 196608, new Class[]{du.class}, new String[]{"addButton"}, (Drawable[]) null, (ird) null, fqd.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.M || this.r) {
            return;
        }
        byte b = 1;
        this.M = true;
        v94 v94Var = this.c;
        if (v94Var != null && !this.n) {
            v94Var.b();
        }
        fu fuVar = this.b;
        if (fuVar != null) {
            fuVar.f();
        }
        a4d a4dVar = new a4d();
        ArrayList arrayList = this.h;
        a4dVar.offset_id = arrayList.isEmpty() ? 0L : ((TLRPC.StickerSetCovered) w50.g(1, arrayList)).set.id;
        a4dVar.limit = 15;
        byte b2 = this.L;
        a4dVar.masks = b2 == 1;
        a4dVar.emojis = b2 == 5;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(a4dVar, new sg(this, b)), this.classGuid);
    }

    public final void k0(njc njcVar) {
        if (this.s) {
            this.w = new zi2(this, njcVar, (byte) 26);
            return;
        }
        ArrayList<TLRPC.StickerSetCovered> arrayList = njcVar.sets;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(i2);
            i2++;
            TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
            Long valueOf = Long.valueOf(stickerSetCovered2.set.id);
            HashSet hashSet = this.f;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(stickerSetCovered2.set.id));
                this.h.add(stickerSetCovered2);
                i++;
            }
        }
        this.r = i <= 0;
        this.M = false;
        this.n = true;
        v94 v94Var = this.c;
        if (v94Var != null) {
            v94Var.c();
        }
        l0();
        fu fuVar = this.b;
        if (fuVar != null) {
            fuVar.f();
        }
    }

    public final void l0() {
        int i;
        this.K = 0;
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.x = -1;
            this.y = -1;
            this.H = -1;
            this.I = -1;
            this.J = -1;
            return;
        }
        byte b = this.L;
        if (b == 0 || b == 5) {
            i = this.K;
            this.K = i + 1;
        } else {
            i = -1;
        }
        this.x = i;
        int i2 = this.K;
        this.y = i2;
        this.H = arrayList.size() + i2;
        int size = arrayList.size() + this.K;
        this.K = size;
        if (this.r) {
            this.K = size + 1;
            this.J = size;
            this.I = -1;
        } else {
            this.K = size + 1;
            this.I = size;
            this.J = -1;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        j0();
        l0();
        q28.f(this.currentAccount).b(this, q28.a1);
        q28.f(this.currentAccount).b(this, q28.z0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.a1);
        q28.f(this.currentAccount).n(this, q28.z0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fu fuVar = this.b;
        if (fuVar != null) {
            fuVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            v94 v94Var = this.c;
            if (v94Var != null) {
                v94Var.setProgressBarColor(fqd.v0(null, fqd.b6, false));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        zi2 zi2Var = this.w;
        if (zi2Var != null) {
            zi2Var.run();
            this.w = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        this.s = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
