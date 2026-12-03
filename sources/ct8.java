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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ct8 extends e implements zr7 {
    public final boolean E;
    public lc9 a;
    public u86 b;
    public bt8 c;
    public e54 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public ct8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void Z(Long l, View view) {
        if (getParentActivity() == null) {
            return;
        }
        by5 K = by5.K(this, view);
        K.Z(new ColorDrawable(wtb.w0(null, wtb.d6, false)));
        boolean z = this.E;
        K.l(0, of6.M0(2131743552, null), new ms8(this, l, (byte) 3), z);
        boolean z2 = !z;
        K.m(z ? 0 : R.drawable.msg_user_remove, new qk6(this, l), of6.M0(2131746035, null), z2, true);
        K.d0 = ds7.T2;
        K.c0();
    }

    public final void a0() {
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
        bt8 bt8Var = this.c;
        if (bt8Var != null) {
            bt8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.v6));
        hashSet.add(Integer.valueOf(wtb.u6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ara araVar = this.simpleActionBar;
        boolean z = this.E;
        if (z == 1) {
            araVar.setTitle(of6.M0(2131753666, null));
        } else if (z == 2) {
            araVar.setTitle(of6.M0(2131750686, null));
        } else {
            araVar.setTitle(of6.M0(2131748033, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.d = e54Var;
        if (z == 1) {
            e54Var.setText(of6.M0(2131747957, null));
        } else {
            e54Var.setText(of6.M0(2131747941, null));
        }
        lc9 lc9Var = new lc9(context, null);
        this.a = lc9Var;
        lc9Var.y1();
        this.a.setItemSelectorColorProvider(new zs8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        lc9 lc9Var2 = this.a;
        u86 u86Var = new u86(1, false);
        this.b = u86Var;
        lc9Var2.setLayoutManager(u86Var);
        this.a.setVerticalScrollBarEnabled(false);
        lc9 lc9Var3 = this.a;
        bt8 bt8Var = new bt8(this, context);
        this.c = bt8Var;
        lc9Var3.setAdapter(bt8Var);
        this.a.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        frameLayout.addView(this.d, sye.c(-1.0f, -1));
        this.a.setOnItemClickListener(new uj4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new zs8(this));
        if (z == 1) {
            this.a.setOnScrollListener(new lu7(this, (byte) 7));
            int i = getMessagesController().y0;
            e54 e54Var2 = this.d;
            if (i < 0) {
                e54Var2.b();
            } else {
                e54Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lc9 lc9Var;
        if (i != 2) {
            if (i == ds7.g0) {
                this.d.c();
                a0();
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = yg7.s5;
        if (((intValue & 2) == 0 && (intValue & 1) == 0) || (lc9Var = this.a) == null) {
            return;
        }
        int childCount = lc9Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.a.getChildAt(i4);
            if (childAt instanceof kn6) {
                ((kn6) childAt).d(intValue);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 6);
        arrayList.add(new wub(this.a, 16, new Class[]{kn6.class, hn6.class, fj5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.a, 0, new Class[]{kn6.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, wtb.y6));
        arrayList.add(new wub(this.a, 0, new Class[]{kn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, wtb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ds7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            ds7.f(this.currentAccount).b(this, ds7.g0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            ds7.f(this.currentAccount).n(this, ds7.g0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bt8 bt8Var = this.c;
        if (bt8Var != null) {
            bt8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            e54 e54Var = this.d;
            if (e54Var != null) {
                e54Var.setProgressBarColor(wtb.w0(null, wtb.h6, false));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
