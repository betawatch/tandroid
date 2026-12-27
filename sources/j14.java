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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j14 extends e {
    public f14 H;
    public g14 a;
    public oo9 b;
    public e76 c;
    public ImageView d;
    public final ArrayList e;
    public i14 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public j14(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().q0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().q4(arrayList2, true);
        getMessagesController().j4(arrayList3, true);
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(qo6.M0(2131742223, null));
        } else {
            aVar.setTitle(qo6.M0(2131742214, null));
        }
        this.actionBar.y().d(1, qo6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 14));
        this.a = new g14(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        qsd.h(ord.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.setLayoutManager(new xh6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((lh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        e76 e76Var = new e76(new h14(this));
        this.c = e76Var;
        e76Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new sa7(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        int i = ord.k6;
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        an.i3(new bg3((Object) this, (byte) 24), 1000L);
    }

    public final void l0(Context context, int i) {
        b66 b66Var;
        int i2;
        if (i == this.h) {
            c66 c66Var = new c66(context, this.currentAccount, null, 0L, this, null);
            c66Var.f2 = new ux3((Object) this, (byte) 3);
            e38.f(c66Var.a).b(c66Var, e38.r);
            c66Var.g2 = new ArrayList(kq7.w1(c66Var.a).I);
            c66Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                b66Var = c66Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = dm3.y(longValue);
                int i4 = c66Var.a;
                cp5 cp5Var = new cp5(b66Var.getContext(), y ? kq7.w1(i4).O0(Long.valueOf(-longValue)) : kq7.w1(i4).b2(l));
                b66Var.a(cp5Var, false);
                cp5Var.setOnClickListener(c66Var.k2);
                i3++;
            }
            c66Var.J0(false);
            int childCount = b66Var.getChildCount();
            Point point = an.q;
            boolean z = point.x < point.y;
            if (an.S1() || z) {
                c66Var.l2 = an.M(144.0f);
            } else {
                c66Var.l2 = an.M(56.0f);
            }
            boolean S1 = an.S1();
            int i5 = point.x;
            if (S1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (!z) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(an.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - an.M(26.0f);
            int M2 = an.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = b66Var.getChildAt(i7);
                if (childAt instanceof cp5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = de9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = de9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = an.M(42.0f) + M2;
            int min = c66Var.f2 != null ? c66Var.Z1 ? Math.min(c66Var.l2, M3) : 0 : w50.d(52.0f, Math.min(c66Var.l2, M3), 0);
            int i8 = c66Var.n2;
            int M4 = c66Var.Y1.m() > 0 ? an.M(56.0f) : 0;
            c66Var.n2 = M4;
            if (min != c66Var.h2 || i8 != M4) {
                c66Var.h2 = min;
            }
            showDialog(c66Var);
        }
    }

    public final void m0() {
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
        g14 g14Var = this.a;
        if (g14Var != null) {
            g14Var.f();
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
        k0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        zp3.F4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
