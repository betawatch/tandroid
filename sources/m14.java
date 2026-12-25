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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m14 extends e {
    public i14 H;
    public j14 a;
    public un9 b;
    public j76 c;
    public ImageView d;
    public final ArrayList e;
    public l14 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public m14(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().p4(arrayList2, true);
        getMessagesController().i4(arrayList3, true);
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(uo6.M0(2131742223, null));
        } else {
            aVar.setTitle(uo6.M0(2131742214, null));
        }
        this.actionBar.z().d(1, uo6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 14));
        this.a = new j14(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        f8c.h(d7c.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.setLayoutManager(new bi6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((rh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        j76 j76Var = new j76(new k14(this));
        this.c = j76Var;
        j76Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new la7(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        int i = d7c.k6;
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, i));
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
        cn.h3(new hg3((Object) this, (byte) 26), 1000L);
    }

    public final void k0(Context context, int i) {
        g66 g66Var;
        int i2;
        if (i == this.h) {
            h66 h66Var = new h66(context, this.currentAccount, null, 0L, this, null);
            h66Var.f2 = new yx3((Object) this, (byte) 3);
            v28.f(h66Var.a).b(h66Var, v28.r);
            h66Var.g2 = new ArrayList(cq7.w1(h66Var.a).I);
            h66Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                g66Var = h66Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = im3.y(longValue);
                int i4 = h66Var.a;
                hp5 hp5Var = new hp5(g66Var.getContext(), y ? cq7.w1(i4).O0(Long.valueOf(-longValue)) : cq7.w1(i4).b2(l));
                g66Var.a(hp5Var, false);
                hp5Var.setOnClickListener(h66Var.k2);
                i3++;
            }
            h66Var.J0(false);
            int childCount = g66Var.getChildCount();
            Point point = cn.q;
            boolean z = point.x < point.y;
            if (cn.S1() || z) {
                h66Var.l2 = cn.M(144.0f);
            } else {
                h66Var.l2 = cn.M(56.0f);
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
                View childAt = g66Var.getChildAt(i7);
                if (childAt instanceof hp5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = hd9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = hd9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = cn.M(42.0f) + M2;
            int min = h66Var.f2 != null ? h66Var.Z1 ? Math.min(h66Var.l2, M3) : 0 : y50.d(52.0f, Math.min(h66Var.l2, M3), 0);
            int i8 = h66Var.n2;
            int M4 = h66Var.Y1.m() > 0 ? cn.M(56.0f) : 0;
            h66Var.n2 = M4;
            if (min != h66Var.h2 || i8 != M4) {
                h66Var.h2 = min;
            }
            showDialog(h66Var);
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
        j14 j14Var = this.a;
        if (j14Var != null) {
            j14Var.f();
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
        eq3.F4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
