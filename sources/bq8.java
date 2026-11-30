// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bq8 extends e implements ap7 {
    public final boolean E;
    public l99 a;
    public a66 b;
    public aq8 c;
    public k34 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public bq8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void X(Long l, View view) {
        if (getParentActivity() == null) {
            return;
        }
        gv5 K = gv5.K(this, view);
        K.Z(new ColorDrawable(pqb.w0(null, pqb.d6, false)));
        boolean z = this.E;
        K.l(0, sc6.M0(2131743558, null), new wp8(this, l, (byte) 1), z);
        boolean z2 = !z;
        K.m(z ? 0 : R.drawable.msg_user_remove, new uh6(this, l), sc6.M0(2131746040, null), z2, true);
        K.d0 = ep7.T2;
        K.c0();
    }

    public final void Y() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().y0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.E;
            if (!z) {
                throw null;
            }
            this.e = i + 2;
            this.h = i2;
            int size = getMessagesController().x0.size();
            if (size != 0) {
                if (z) {
                    int i3 = this.e;
                    this.e = i3 + 1;
                    this.n = i3;
                }
                int i4 = this.e;
                this.r = i4;
                int i5 = i4 + size;
                this.s = i5;
                int i6 = i5 + 1;
                this.e = i6;
                this.w = i5;
                if (!z) {
                    this.e = i5 + 2;
                    this.x = i6;
                }
            } else {
                this.n = -1;
                this.r = -1;
                this.s = -1;
                this.w = -1;
                this.x = -1;
            }
        }
        aq8 aq8Var = this.c;
        if (aq8Var != null) {
            aq8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.v6));
        hashSet.add(Integer.valueOf(pqb.u6));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        vna vnaVar = this.simpleActionBar;
        boolean z = this.E;
        if (z == 1) {
            vnaVar.setTitle(sc6.M0(2131753666, null));
        } else if (z == 2) {
            vnaVar.setTitle(sc6.M0(2131750686, null));
        } else {
            vnaVar.setTitle(sc6.M0(2131748036, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k34 k34Var = new k34(context, null);
        this.d = k34Var;
        if (z == 1) {
            k34Var.setText(sc6.M0(2131747962, null));
        } else {
            k34Var.setText(sc6.M0(2131747946, null));
        }
        l99 l99Var = new l99(context, null);
        this.a = l99Var;
        l99Var.u1();
        this.a.setItemSelectorColorProvider(new zp8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        l99 l99Var2 = this.a;
        a66 a66Var = new a66(1, false);
        this.b = a66Var;
        l99Var2.setLayoutManager(a66Var);
        this.a.setVerticalScrollBarEnabled(false);
        l99 l99Var3 = this.a;
        aq8 aq8Var = new aq8(this, context);
        this.c = aq8Var;
        l99Var3.setAdapter(aq8Var);
        this.a.setVerticalScrollbarPosition(sc6.a0 ? 1 : 2);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        frameLayout.addView(this.d, que.c(-1.0f, -1));
        this.a.setOnItemClickListener(new wh4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new zp8(this));
        if (z == 1) {
            this.a.setOnScrollListener(new cb8(this, (byte) 6));
            int i = getMessagesController().y0;
            k34 k34Var2 = this.d;
            if (i < 0) {
                k34Var2.b();
            } else {
                k34Var2.c();
            }
        }
        Y();
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l99 l99Var;
        if (i != 2) {
            if (i == ep7.g0) {
                this.d.c();
                Y();
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = ce7.s5;
        if (((intValue & 2) == 0 && (intValue & 1) == 0) || (l99Var = this.a) == null) {
            return;
        }
        int childCount = l99Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.a.getChildAt(i4);
            if (childAt instanceof qk6) {
                ((qk6) childAt).d(intValue);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 6);
        arrayList.add(new prb(this.a, 16, new Class[]{qk6.class, nk6.class, kg5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.a, 0, new Class[]{qk6.class}, new String[]{"statusColor"}, (Drawable[]) null, ka2Var, pqb.y6));
        arrayList.add(new prb(this.a, 0, new Class[]{qk6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ep7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            ep7.f(this.currentAccount).b(this, ep7.g0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            ep7.f(this.currentAccount).n(this, ep7.g0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        aq8 aq8Var = this.c;
        if (aq8Var != null) {
            aq8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            k34 k34Var = this.d;
            if (k34Var != null) {
                k34Var.setProgressBarColor(pqb.w0(null, pqb.h6, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
