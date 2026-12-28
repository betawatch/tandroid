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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gw8 extends e implements uv7 {
    public final boolean H;
    public kf9 a;
    public tb6 b;
    public m82 c;
    public g64 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public gw8() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.p6));
        hashSet.add(Integer.valueOf(aje.o6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        mta mtaVar = this.simpleActionBar;
        boolean z = this.H;
        if (z == 1) {
            mtaVar.setTitle(ki6.M0(2131753635, null));
        } else if (z == 2) {
            mtaVar.setTitle(ki6.M0(2131750652, null));
        } else {
            mtaVar.setTitle(ki6.M0(2131747924, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, r2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.d = g64Var;
        if (z == 1) {
            g64Var.setText(ki6.M0(2131747808, null));
        } else {
            g64Var.setText(ki6.M0(2131747792, null));
        }
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.z1();
        this.a.setItemSelectorColorProvider(new ew8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        kf9 kf9Var2 = this.a;
        tb6 tb6Var = new tb6(1, false);
        this.b = tb6Var;
        kf9Var2.setLayoutManager(tb6Var);
        this.a.setVerticalScrollBarEnabled(false);
        kf9 kf9Var3 = this.a;
        m82 m82Var = new m82(this, context, (byte) 20);
        this.c = m82Var;
        kf9Var3.setAdapter(m82Var);
        this.a.setVerticalScrollbarPosition(ki6.a0 ? (byte) 1 : (byte) 2);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        this.a.setOnItemClickListener(new dl4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new ew8(this));
        if (z == 1) {
            this.a.setOnScrollListener(new rc7(this, (byte) 11));
            int i = getMessagesController().D0;
            g64 g64Var2 = this.d;
            if (i < 0) {
                g64Var2.b();
            } else {
                g64Var2.c();
            }
        }
        i0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kf9 kf9Var;
        if (i != 2) {
            if (i == yv7.i0) {
                this.d.c();
                i0();
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = gj7.A5;
        if (((intValue & 2) == 0 && (intValue & 1) == 0) || (kf9Var = this.a) == null) {
            return;
        }
        int childCount = kf9Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.a.getChildAt(i4);
            if (childAt instanceof kq6) {
                ((kq6) childAt).d(intValue);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 6);
        arrayList.add(new eke(this.a, 16, new Class[]{kq6.class, gq6.class, zl5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.a, 0, new Class[]{kq6.class}, new String[]{"statusColor"}, (Drawable[]) null, yb2Var, aje.s6));
        arrayList.add(new eke(this.a, 0, new Class[]{kq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        return arrayList;
    }

    public final void h0(Long l, View view) {
        if (getParentActivity() == null) {
            return;
        }
        g16 K = g16.K(this, view);
        K.Z(new ColorDrawable(aje.v0(null, aje.X5, false)));
        boolean z = this.H;
        K.l(0, ki6.M0(2131743360, null), new fw8(this, l, r3), z);
        boolean z2 = !z;
        K.m(z ? (byte) 0 : (byte) 2131232430, new yt6(this, l), ki6.M0(2131745885, null), z2, true);
        K.j0 = yv7.T2;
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
        m82 m82Var = this.c;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        yv7.f(this.currentAccount).b(this, 2);
        if (this.H) {
            yv7.f(this.currentAccount).b(this, yv7.i0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, 2);
        if (this.H) {
            yv7.f(this.currentAccount).n(this, yv7.i0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.c;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            g64 g64Var = this.d;
            if (g64Var != null) {
                g64Var.setProgressBarColor(aje.v0(null, aje.b6, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
