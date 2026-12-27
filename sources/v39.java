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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v39 extends e implements m28 {
    public final boolean H;
    public pn9 a;
    public vh6 b;
    public u39 c;
    public v94 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public v39() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.p6));
        hashSet.add(Integer.valueOf(fqd.o6));
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        o3b o3bVar = this.simpleActionBar;
        boolean z = this.H;
        if (z == 1) {
            o3bVar.setTitle(oo6.M0(2131753635, null));
        } else if (z == 2) {
            o3bVar.setTitle(oo6.M0(2131750652, null));
        } else {
            o3bVar.setTitle(oo6.M0(2131747924, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.d = v94Var;
        if (z == 1) {
            v94Var.setText(oo6.M0(2131747808, null));
        } else {
            v94Var.setText(oo6.M0(2131747792, null));
        }
        pn9 pn9Var = new pn9(context, null);
        this.a = pn9Var;
        pn9Var.z1();
        this.a.setItemSelectorColorProvider(new r39(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        pn9 pn9Var2 = this.a;
        vh6 vh6Var = new vh6(1, false);
        this.b = vh6Var;
        pn9Var2.setLayoutManager(vh6Var);
        this.a.setVerticalScrollBarEnabled(false);
        pn9 pn9Var3 = this.a;
        u39 u39Var = new u39(this, context);
        this.c = u39Var;
        pn9Var3.setAdapter(u39Var);
        this.a.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        frameLayout.addView(this.d, hyg.c(-1.0f, -1));
        this.a.setOnItemClickListener(new to4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new r39(this));
        if (z == 1) {
            this.a.setOnScrollListener(new nj7(this, (byte) 10));
            int i = getMessagesController().D0;
            v94 v94Var2 = this.d;
            if (i < 0) {
                v94Var2.b();
            } else {
                v94Var2.c();
            }
        }
        i0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pn9 pn9Var;
        if (i != 2) {
            if (i == q28.i0) {
                this.d.c();
                i0();
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = wp7.A5;
        if (((intValue & 2) == 0 && (intValue & 1) == 0) || (pn9Var = this.a) == null) {
            return;
        }
        int childCount = pn9Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.a.getChildAt(i4);
            if (childAt instanceof qw6) {
                ((qw6) childAt).d(intValue);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ae2 ae2Var = new ae2(this, (byte) 6);
        arrayList.add(new jrd(this.a, 16, new Class[]{qw6.class, mw6.class, mr5.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        arrayList.add(new jrd(this.a, 0, new Class[]{qw6.class}, new String[]{"statusColor"}, (Drawable[]) null, ae2Var, fqd.s6));
        arrayList.add(new jrd(this.a, 0, new Class[]{qw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ae2Var, fqd.h6));
        return arrayList;
    }

    public final void h0(Long l, View view) {
        if (getParentActivity() == null) {
            return;
        }
        w66 K = w66.K(this, view);
        K.Z(new ColorDrawable(fqd.v0(null, fqd.X5, false)));
        boolean z = this.H;
        K.l(0, oo6.M0(2131743360, null), new s39(this, l, r3), z);
        boolean z2 = !z;
        K.m(z ? (byte) 0 : (byte) 2131232430, new i07(this, l), oo6.M0(2131745885, null), z2, true);
        K.j0 = q28.T2;
        K.c0();
    }

    public final void i0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().D0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.H;
            if (!z) {
                throw null;
            }
            this.e = i + 2;
            this.h = i2;
            int size = getMessagesController().C0.size();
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
        u39 u39Var = this.c;
        if (u39Var != null) {
            u39Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        q28.f(this.currentAccount).b(this, 2);
        if (this.H) {
            q28.f(this.currentAccount).b(this, q28.i0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, 2);
        if (this.H) {
            q28.f(this.currentAccount).n(this, q28.i0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        u39 u39Var = this.c;
        if (u39Var != null) {
            u39Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            v94 v94Var = this.d;
            if (v94Var != null) {
                v94Var.setProgressBarColor(fqd.v0(null, fqd.b6, false));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
