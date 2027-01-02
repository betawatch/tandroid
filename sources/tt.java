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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tt extends e implements fq7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final xj6 a;
    public st b;
    public q24 c;
    public h66 d;
    public a89 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public he2 w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public tt(int i) {
        super(null);
        this.a = new xj6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.xi));
        hashSet.add(Integer.valueOf(eve.Bi));
        hashSet.add(Integer.valueOf(eve.Ai));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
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
        sja sjaVar = this.simpleActionBar;
        byte b = 5;
        byte b2 = this.L;
        if (b2 == 0) {
            sjaVar.setTitle(md6.M0(2131754081, null));
        } else if (b2 == 5) {
            sjaVar.setTitle(md6.M0(2131754087, null));
        } else {
            sjaVar.setTitle(md6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new st((byte) 0, context, (Object) this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        q24 q24Var = new q24(context, null);
        this.c = q24Var;
        if (b2 == 0) {
            q24Var.setText(md6.M0(2131754078, null));
        } else {
            q24Var.setText(md6.M0(2131754083, null));
        }
        boolean z = this.M;
        q24 q24Var2 = this.c;
        if (z) {
            q24Var2.b();
        } else {
            q24Var2.c();
        }
        a89 a89Var = new a89(context, null);
        this.e = a89Var;
        a89Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        a89 a89Var2 = this.e;
        h66 h66Var = new h66(1, false);
        this.d = h66Var;
        a89Var2.setLayoutManager(h66Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, f2i.c(-1.0f, -1));
        frameLayout.addView(this.c, f2i.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, b));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a89 a89Var;
        rt rtVar;
        vzc stickersSet;
        ArrayList arrayList;
        if (i != jq7.a1) {
            if (i != jq7.z0 || (a89Var = this.e) == null) {
                return;
            }
            int childCount = a89Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.e.getChildAt(i3);
                if ((childAt instanceof rt) && (stickersSet = (rtVar = (rt) childAt).getStickersSet()) != null) {
                    boolean E0 = ut6.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        nx8 nx8Var = rtVar.f;
                        if (nx8Var != null) {
                            nx8Var.a(false, true);
                        }
                    }
                    rtVar.a(E0, true, false);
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
                if (((vzc) arrayList.get(i4)).set.id == ((vzc) arrayList2.get(size)).set.id) {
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
        j0();
        st stVar = this.b;
        if (stVar != null) {
            stVar.p(this.y, arrayList2.size());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        q24 q24Var = this.c;
        int i = eve.b6;
        arrayList.add(new hwe(q24Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.e, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.e, 196608, new Class[]{rt.class}, new String[]{"addButton"}, (Drawable[]) null, (gwe) null, eve.zi));
        return arrayList;
    }

    public final void h0() {
        if (this.M || this.r) {
            return;
        }
        byte b = 1;
        this.M = true;
        q24 q24Var = this.c;
        if (q24Var != null && !this.n) {
            q24Var.b();
        }
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
        l9e l9eVar = new l9e();
        ArrayList arrayList = this.h;
        l9eVar.offset_id = arrayList.isEmpty() ? 0L : ((vzc) b50.g(1, arrayList)).set.id;
        l9eVar.limit = 15;
        byte b2 = this.L;
        l9eVar.masks = b2 == 1;
        l9eVar.emojis = b2 == 5;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(l9eVar, new jg(this, b)), this.classGuid);
    }

    public final void i0(fld fldVar) {
        if (this.s) {
            this.w = new he2(this, fldVar, (byte) 26);
            return;
        }
        ArrayList<vzc> arrayList = fldVar.sets;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            vzc vzcVar = arrayList.get(i2);
            i2++;
            vzc vzcVar2 = vzcVar;
            Long valueOf = Long.valueOf(vzcVar2.set.id);
            HashSet hashSet = this.f;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(vzcVar2.set.id));
                this.h.add(vzcVar2);
                i++;
            }
        }
        this.r = i <= 0;
        this.M = false;
        this.n = true;
        q24 q24Var = this.c;
        if (q24Var != null) {
            q24Var.c();
        }
        j0();
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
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
        h0();
        j0();
        jq7.f(this.currentAccount).b(this, jq7.a1);
        jq7.f(this.currentAccount).b(this, jq7.z0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.a1);
        jq7.f(this.currentAccount).n(this, jq7.z0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            q24 q24Var = this.c;
            if (q24Var != null) {
                q24Var.setProgressBarColor(eve.v0(null, eve.b6, false));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        he2 he2Var = this.w;
        if (he2Var != null) {
            he2Var.run();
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
