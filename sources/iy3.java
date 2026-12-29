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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iy3 extends e {
    public fy3 H;
    public s82 a;
    public ch9 b;
    public n16 c;
    public ImageView d;
    public final ArrayList e;
    public hy3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public iy3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().r0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().o4(arrayList2, true);
        getMessagesController().h4(arrayList3, true);
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(fj6.M0(2131742188, null));
        } else {
            aVar.setTitle(fj6.M0(2131742179, null));
        }
        this.actionBar.y().d(1, fj6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 14));
        this.a = new s82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        ane.h(yle.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.setLayoutManager(new xb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((re3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        n16 n16Var = new n16(new gy3(this));
        this.c = n16Var;
        n16Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new ey3(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A8));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.y8));
        arrayList.add(new cne(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.z8));
        int i = yle.k6;
        arrayList.add(new cne(this.b, 0, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b, 0, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, i));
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
        nm.i3(new fd3((Object) this, (byte) 26), 1000L);
    }

    public final void l0(Context context, int i) {
        k06 k06Var;
        int i2;
        if (i == this.h) {
            l06 l06Var = new l06(context, this.currentAccount, null, 0L, this, null);
            l06Var.f2 = new uu3((Object) this, (byte) 3);
            ex7.f(l06Var.a).b(l06Var, ex7.r);
            l06Var.g2 = new ArrayList(mk7.w1(l06Var.a).I);
            l06Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                k06Var = l06Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = gj3.y(longValue);
                int i4 = l06Var.a;
                rj5 rj5Var = new rj5(k06Var.getContext(), y ? mk7.w1(i4).O0(Long.valueOf(-longValue)) : mk7.w1(i4).b2(l));
                k06Var.a(rj5Var, false);
                rj5Var.setOnClickListener(l06Var.k2);
                i3++;
            }
            l06Var.J0(false);
            int childCount = k06Var.getChildCount();
            Point point = nm.q;
            boolean z = point.x < point.y;
            if (nm.S1() || z) {
                l06Var.l2 = nm.M(144.0f);
            } else {
                l06Var.l2 = nm.M(56.0f);
            }
            boolean S1 = nm.S1();
            int i5 = point.x;
            if (S1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (!z) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(nm.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - nm.M(26.0f);
            int M2 = nm.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = k06Var.getChildAt(i7);
                if (childAt instanceof rj5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = y69.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = y69.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = nm.M(42.0f) + M2;
            int min = l06Var.f2 != null ? l06Var.Z1 ? Math.min(l06Var.l2, M3) : 0 : h50.d(52.0f, Math.min(l06Var.l2, M3), 0);
            int i8 = l06Var.n2;
            int M4 = l06Var.Y1.m() > 0 ? nm.M(56.0f) : 0;
            l06Var.n2 = M4;
            if (min != l06Var.h2 || i8 != M4) {
                l06Var.h2 = min;
            }
            showDialog(l06Var);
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
        s82 s82Var = this.a;
        if (s82Var != null) {
            s82Var.f();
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
        an3.F4(j5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
