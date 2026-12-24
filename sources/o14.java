// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o14 extends e {
    public k14 H;
    public l14 a;
    public uo9 b;
    public m76 c;
    public ImageView d;
    public final ArrayList e;
    public n14 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public o14(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().o4(arrayList2, true);
        getMessagesController().h4(arrayList3, true);
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(xo6.M0(2131742220, null));
        } else {
            aVar.setTitle(xo6.M0(2131742211, null));
        }
        this.actionBar.y().d(1, xo6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 14));
        this.a = new l14(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        n9c.h(l8c.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.setLayoutManager(new di6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((th3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        m76 m76Var = new m76(new m14(this));
        this.c = m76Var;
        m76Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new ab7(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A8));
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.y8));
        arrayList.add(new p9c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.z8));
        int i = l8c.k6;
        arrayList.add(new p9c(this.b, 0, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        cn.h3(new kg3((Object) this, (byte) 25), 1000L);
    }

    public final void k0(Context context, int i) {
        j66 j66Var;
        int i2;
        if (i == this.h) {
            k66 k66Var = new k66(context, this.currentAccount, null, 0L, this, null);
            k66Var.f2 = new ay3((Object) this, (byte) 3);
            j38.f(k66Var.a).b(k66Var, j38.r);
            k66Var.g2 = new ArrayList(pq7.v1(k66Var.a).I);
            k66Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                j66Var = k66Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = km3.y(longValue);
                int i4 = k66Var.a;
                lp5 lp5Var = new lp5(j66Var.getContext(), y ? pq7.v1(i4).N0(Long.valueOf(-longValue)) : pq7.v1(i4).a2(l));
                j66Var.a(lp5Var, false);
                lp5Var.setOnClickListener(k66Var.k2);
                i3++;
            }
            k66Var.J0(false);
            int childCount = j66Var.getChildCount();
            Point point = cn.q;
            boolean z = point.x < point.y;
            if (cn.S1() || z) {
                k66Var.l2 = cn.M(144.0f);
            } else {
                k66Var.l2 = cn.M(56.0f);
            }
            boolean S1 = cn.S1();
            int i5 = point.x;
            if (S1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (!z) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(cn.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - cn.M(26.0f);
            int M2 = cn.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = j66Var.getChildAt(i7);
                if (childAt instanceof lp5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = dg9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = dg9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = cn.M(42.0f) + M2;
            int min = k66Var.f2 != null ? k66Var.Z1 ? Math.min(k66Var.l2, M3) : 0 : y50.d(52.0f, Math.min(k66Var.l2, M3), 0);
            int i8 = k66Var.n2;
            int M4 = k66Var.Y1.m() > 0 ? cn.M(56.0f) : 0;
            k66Var.n2 = M4;
            if (min != k66Var.h2 || i8 != M4) {
                k66Var.h2 = min;
            }
            showDialog(k66Var);
        }
    }

    public final void l0() {
        this.w = 2;
        this.h = true;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i = this.w;
            this.n = i;
            int size = arrayList.size() + i;
            this.w = size;
            this.r = size;
        }
        int i2 = this.w;
        this.w = i2 + 1;
        this.s = i2;
        l14 l14Var = this.a;
        if (l14Var != null) {
            l14Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.H != null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        j0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        gq3.F4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
