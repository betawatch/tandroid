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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class st extends e implements ax7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final sp6 a;
    public rt b;
    public h64 c;
    public xb6 d;
    public ch9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public pg2 w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public st(int i) {
        super(null);
        this.a = new sp6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.Bi));
        hashSet.add(Integer.valueOf(yle.Ai));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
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
        gva gvaVar = this.simpleActionBar;
        byte b = 5;
        byte b2 = this.L;
        if (b2 == 0) {
            gvaVar.setTitle(fj6.M0(2131754081, null));
        } else if (b2 == 5) {
            gvaVar.setTitle(fj6.M0(2131754087, null));
        } else {
            gvaVar.setTitle(fj6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 2));
        this.b = new rt(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.c = h64Var;
        if (b2 == 0) {
            h64Var.setText(fj6.M0(2131754078, null));
        } else {
            h64Var.setText(fj6.M0(2131754083, null));
        }
        boolean z = this.M;
        h64 h64Var2 = this.c;
        if (z) {
            h64Var2.b();
        } else {
            h64Var2.c();
        }
        ch9 ch9Var = new ch9(context, null);
        this.e = ch9Var;
        ch9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        ch9 ch9Var2 = this.e;
        xb6 xb6Var = new xb6(1, false);
        this.d = xb6Var;
        ch9Var2.setLayoutManager(xb6Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, euh.c(-1.0f, -1));
        frameLayout.addView(this.c, euh.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, b));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ch9 ch9Var;
        pt ptVar;
        juc stickersSet;
        ArrayList arrayList;
        if (i != ex7.a1) {
            if (i != ex7.z0 || (ch9Var = this.e) == null) {
                return;
            }
            int childCount = ch9Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.e.getChildAt(i3);
                if ((childAt instanceof pt) && (stickersSet = (ptVar = (pt) childAt).getStickersSet()) != null) {
                    boolean E0 = zz6.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        d69 d69Var = ptVar.f;
                        if (d69Var != null) {
                            d69Var.a(false, true);
                        }
                    }
                    ptVar.a(E0, true, false);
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
                if (((juc) arrayList.get(i4)).set.id == ((juc) arrayList2.get(size)).set.id) {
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
        rt rtVar = this.b;
        if (rtVar != null) {
            rtVar.p(this.y, arrayList2.size());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        h64 h64Var = this.c;
        int i = yle.b6;
        arrayList.add(new cne(h64Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.e, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.e, 196608, new Class[]{pt.class}, new String[]{"addButton"}, (Drawable[]) null, (bne) null, yle.zi));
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
        h64 h64Var = this.c;
        if (h64Var != null && !this.n) {
            h64Var.b();
        }
        rt rtVar = this.b;
        if (rtVar != null) {
            rtVar.f();
        }
        e0e e0eVar = new e0e();
        ArrayList arrayList = this.h;
        e0eVar.offset_id = arrayList.isEmpty() ? 0L : ((juc) h50.g(1, arrayList)).set.id;
        e0eVar.limit = 15;
        byte b2 = this.L;
        e0eVar.masks = b2 == 1;
        e0eVar.emojis = b2 == 5;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(e0eVar, new fg(this, b)), this.classGuid);
    }

    public final void k0(vcd vcdVar) {
        if (this.s) {
            this.w = new pg2(this, vcdVar, (byte) 26);
            return;
        }
        ArrayList<juc> arrayList = vcdVar.sets;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            juc jucVar = arrayList.get(i2);
            i2++;
            juc jucVar2 = jucVar;
            Long valueOf = Long.valueOf(jucVar2.set.id);
            HashSet hashSet = this.f;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(jucVar2.set.id));
                this.h.add(jucVar2);
                i++;
            }
        }
        this.r = i <= 0;
        this.M = false;
        this.n = true;
        h64 h64Var = this.c;
        if (h64Var != null) {
            h64Var.c();
        }
        l0();
        rt rtVar = this.b;
        if (rtVar != null) {
            rtVar.f();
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
        ex7.f(this.currentAccount).b(this, ex7.a1);
        ex7.f(this.currentAccount).b(this, ex7.z0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.a1);
        ex7.f(this.currentAccount).n(this, ex7.z0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        rt rtVar = this.b;
        if (rtVar != null) {
            rtVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            h64 h64Var = this.c;
            if (h64Var != null) {
                h64Var.setProgressBarColor(yle.v0(null, yle.b6, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        pg2 pg2Var = this.w;
        if (pg2Var != null) {
            pg2Var.run();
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
