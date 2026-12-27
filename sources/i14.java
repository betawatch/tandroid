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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i14 extends e {
    public e14 H;
    public f14 a;
    public pn9 b;
    public c76 c;
    public ImageView d;
    public final ArrayList e;
    public h14 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public i14(int i, int i2) {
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
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(oo6.M0(2131742223, null));
        } else {
            aVar.setTitle(oo6.M0(2131742214, null));
        }
        this.actionBar.y().d(1, oo6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 14));
        this.a = new f14(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        hrd.h(fqd.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.setLayoutManager(new vh6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((kh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        c76 c76Var = new c76(new g14(this));
        this.c = c76Var;
        c76Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new ea7(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A8));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.y8));
        arrayList.add(new jrd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.z8));
        int i = fqd.k6;
        arrayList.add(new jrd(this.b, 0, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.b, 0, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, i));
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
        an.i3(new ag3((Object) this, (byte) 24), 1000L);
    }

    public final void l0(Context context, int i) {
        z56 z56Var;
        int i2;
        if (i == this.h) {
            a66 a66Var = new a66(context, this.currentAccount, null, 0L, this, null);
            a66Var.f2 = new tx3((Object) this, (byte) 3);
            q28.f(a66Var.a).b(a66Var, q28.r);
            a66Var.g2 = new ArrayList(wp7.w1(a66Var.a).I);
            a66Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                z56Var = a66Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = cm3.y(longValue);
                int i4 = a66Var.a;
                ap5 ap5Var = new ap5(z56Var.getContext(), y ? wp7.w1(i4).O0(Long.valueOf(-longValue)) : wp7.w1(i4).b2(l));
                z56Var.a(ap5Var, false);
                ap5Var.setOnClickListener(a66Var.k2);
                i3++;
            }
            a66Var.J0(false);
            int childCount = z56Var.getChildCount();
            Point point = an.q;
            boolean z = point.x < point.y;
            if (an.S1() || z) {
                a66Var.l2 = an.M(144.0f);
            } else {
                a66Var.l2 = an.M(56.0f);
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
                View childAt = z56Var.getChildAt(i7);
                if (childAt instanceof ap5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = dd9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = dd9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = an.M(42.0f) + M2;
            int min = a66Var.f2 != null ? a66Var.Z1 ? Math.min(a66Var.l2, M3) : 0 : w50.d(52.0f, Math.min(a66Var.l2, M3), 0);
            int i8 = a66Var.n2;
            int M4 = a66Var.Y1.m() > 0 ? an.M(56.0f) : 0;
            a66Var.n2 = M4;
            if (min != a66Var.h2 || i8 != M4) {
                a66Var.h2 = min;
            }
            showDialog(a66Var);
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
        f14 f14Var = this.a;
        if (f14Var != null) {
            f14Var.f();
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
        yp3.F4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
