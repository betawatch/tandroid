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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jr8 extends e implements hq7 {
    public final boolean E;
    public ra9 a;
    public e76 b;
    public ir8 c;
    public n34 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public jr8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void Y(Long l, View view) {
        if (getParentActivity() == null) {
            return;
        }
        jw5 K = jw5.K(this, view);
        K.Z(new ColorDrawable(xrb.w0(null, xrb.d6, false)));
        boolean z = this.E;
        K.l(0, xd6.M0(2131743558, null), new er8(this, l, (byte) 2), z);
        boolean z2 = !z;
        K.m(z ? 0 : R.drawable.msg_user_remove, new zi6(this, l), xd6.M0(2131746040, null), z2, true);
        K.d0 = lq7.T2;
        K.c0();
    }

    public final void Z() {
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
        ir8 ir8Var = this.c;
        if (ir8Var != null) {
            ir8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.v6));
        hashSet.add(Integer.valueOf(xrb.u6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        cpa cpaVar = this.simpleActionBar;
        boolean z = this.E;
        if (z == 1) {
            cpaVar.setTitle(xd6.M0(2131753666, null));
        } else if (z == 2) {
            cpaVar.setTitle(xd6.M0(2131750686, null));
        } else {
            cpaVar.setTitle(xd6.M0(2131748036, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.d = n34Var;
        if (z == 1) {
            n34Var.setText(xd6.M0(2131747962, null));
        } else {
            n34Var.setText(xd6.M0(2131747946, null));
        }
        ra9 ra9Var = new ra9(context, null);
        this.a = ra9Var;
        ra9Var.u1();
        this.a.setItemSelectorColorProvider(new hr8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        ra9 ra9Var2 = this.a;
        e76 e76Var = new e76(1, false);
        this.b = e76Var;
        ra9Var2.setLayoutManager(e76Var);
        this.a.setVerticalScrollBarEnabled(false);
        ra9 ra9Var3 = this.a;
        ir8 ir8Var = new ir8(this, context);
        this.c = ir8Var;
        ra9Var3.setAdapter(ir8Var);
        this.a.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        frameLayout.addView(this.d, rwe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new di4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new hr8(this));
        if (z == 1) {
            this.a.setOnScrollListener(new jc8(this, (byte) 6));
            int i = getMessagesController().y0;
            n34 n34Var2 = this.d;
            if (i < 0) {
                n34Var2.b();
            } else {
                n34Var2.c();
            }
        }
        Z();
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ra9 ra9Var;
        if (i != 2) {
            if (i == lq7.g0) {
                this.d.c();
                Z();
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = ef7.s5;
        if (((intValue & 2) == 0 && (intValue & 1) == 0) || (ra9Var = this.a) == null) {
            return;
        }
        int childCount = ra9Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.a.getChildAt(i4);
            if (childAt instanceof ul6) {
                ((ul6) childAt).d(intValue);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 6);
        arrayList.add(new xsb(this.a, 16, new Class[]{ul6.class, rl6.class, oh5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.a, 0, new Class[]{ul6.class}, new String[]{"statusColor"}, (Drawable[]) null, la2Var, xrb.y6));
        arrayList.add(new xsb(this.a, 0, new Class[]{ul6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        lq7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            lq7.f(this.currentAccount).b(this, lq7.g0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            lq7.f(this.currentAccount).n(this, lq7.g0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ir8 ir8Var = this.c;
        if (ir8Var != null) {
            ir8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            n34 n34Var = this.d;
            if (n34Var != null) {
                n34Var.setProgressBarColor(xrb.w0(null, xrb.h6, false));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
