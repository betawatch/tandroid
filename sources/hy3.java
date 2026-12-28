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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hy3 extends e {
    public ey3 H;
    public r82 a;
    public kf9 b;
    public m16 c;
    public ImageView d;
    public final ArrayList e;
    public gy3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public hy3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(ki6.M0(2131742223, null));
        } else {
            aVar.setTitle(ki6.M0(2131742214, null));
        }
        this.actionBar.y().d(1, ki6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 14));
        this.a = new r82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        cke.h(aje.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.setLayoutManager(new tb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((qe3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        m16 m16Var = new m16(new fy3(this));
        this.c = m16Var;
        m16Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new dy3(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A8));
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.y8));
        arrayList.add(new eke(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.z8));
        int i = aje.k6;
        arrayList.add(new eke(this.b, 0, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b, 0, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, i));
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
        nm.i3(new ed3((Object) this, (byte) 26), 1000L);
    }

    public final void l0(Context context, int i) {
        j06 j06Var;
        int i2;
        if (i == this.h) {
            k06 k06Var = new k06(context, this.currentAccount, null, 0L, this, null);
            k06Var.f2 = new tu3((Object) this, (byte) 3);
            yv7.f(k06Var.a).b(k06Var, yv7.r);
            k06Var.g2 = new ArrayList(gj7.w1(k06Var.a).I);
            k06Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                j06Var = k06Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = fj3.y(longValue);
                int i4 = k06Var.a;
                pj5 pj5Var = new pj5(j06Var.getContext(), y ? gj7.w1(i4).O0(Long.valueOf(-longValue)) : gj7.w1(i4).b2(l));
                j06Var.a(pj5Var, false);
                pj5Var.setOnClickListener(k06Var.k2);
                i3++;
            }
            k06Var.J0(false);
            int childCount = j06Var.getChildCount();
            Point point = nm.q;
            boolean z = point.x < point.y;
            if (nm.S1() || z) {
                k06Var.l2 = nm.M(144.0f);
            } else {
                k06Var.l2 = nm.M(56.0f);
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
                View childAt = j06Var.getChildAt(i7);
                if (childAt instanceof pj5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = g59.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = g59.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = nm.M(42.0f) + M2;
            int min = k06Var.f2 != null ? k06Var.Z1 ? Math.min(k06Var.l2, M3) : 0 : h50.d(52.0f, Math.min(k06Var.l2, M3), 0);
            int i8 = k06Var.n2;
            int M4 = k06Var.Y1.m() > 0 ? nm.M(56.0f) : 0;
            k06Var.n2 = M4;
            if (min != k06Var.h2 || i8 != M4) {
                k06Var.h2 = min;
            }
            showDialog(k06Var);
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
        r82 r82Var = this.a;
        if (r82Var != null) {
            r82Var.f();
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
        zm3.F4(j5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
