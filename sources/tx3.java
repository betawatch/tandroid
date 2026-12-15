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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tx3 extends e {
    public px3 E;
    public qx3 a;
    public dg9 b;
    public y06 c;
    public ImageView d;
    public final ArrayList e;
    public sx3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public tx3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().k4(arrayList2, true);
        getMessagesController().d4(arrayList3, true);
        f0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(hi6.M0(2131742334, null));
        } else {
            aVar.setTitle(hi6.M0(2131742325, null));
        }
        this.actionBar.x().d(1, hi6.M0(2131751313, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 14));
        this.a = new qx3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        ezb.h(cyb.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.setLayoutManager(new nb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        y06 y06Var = new y06(new rx3(this));
        this.c = y06Var;
        y06Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new vj2(this));
        return this.fragmentView;
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        bm.g3(new xf3(this, (byte) 22), 1000L);
    }

    public final void e0(Context context, int i) {
        vz5 vz5Var;
        int i2;
        if (i == this.h) {
            wz5 wz5Var = new wz5(context, this.currentAccount, null, 0L, this, null);
            wz5Var.c2 = new gx3(this, (byte) 1);
            rv7.f(wz5Var.a).b(wz5Var, rv7.r);
            wz5Var.d2 = new ArrayList(lj7.s1(wz5Var.a).F);
            wz5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                vz5Var = wz5Var.K1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = si3.y(longValue);
                int i4 = wz5Var.a;
                ij5 ij5Var = new ij5(vz5Var.getContext(), y ? lj7.s1(i4).M0(Long.valueOf(-longValue)) : lj7.s1(i4).X1(l));
                vz5Var.a(ij5Var, false);
                ij5Var.setOnClickListener(wz5Var.h2);
                i3++;
            }
            wz5Var.I0(false);
            int childCount = vz5Var.getChildCount();
            Point point = bm.q;
            byte b = point.x >= point.y ? (byte) 0 : (byte) 1;
            if (bm.R1() || b != 0) {
                wz5Var.i2 = bm.M(144.0f);
            } else {
                wz5Var.i2 = bm.M(56.0f);
            }
            boolean R1 = bm.R1();
            int i5 = point.x;
            if (R1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (b == 0) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(bm.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - bm.M(26.0f);
            int M2 = bm.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = vz5Var.getChildAt(i7);
                if (childAt instanceof ij5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = ps9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = ps9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = bm.M(42.0f) + M2;
            int min = wz5Var.c2 != null ? wz5Var.W1 ? Math.min(wz5Var.i2, M3) : 0 : o40.d(52.0f, Math.min(wz5Var.i2, M3), 0);
            int i8 = wz5Var.k2;
            int M4 = wz5Var.V1.m() > 0 ? bm.M(56.0f) : 0;
            wz5Var.k2 = M4;
            if (min != wz5Var.e2 || i8 != M4) {
                wz5Var.e2 = min;
            }
            showDialog(wz5Var);
        }
    }

    public final void f0() {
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
        qx3 qx3Var = this.a;
        if (qx3Var != null) {
            qx3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.A8));
        arrayList.add(new gzb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.y8));
        arrayList.add(new gzb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.z8));
        int i = cyb.k6;
        arrayList.add(new gzb(this.b, 0, new Class[]{wub.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.b, 0, new Class[]{wub.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.E != null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        d0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        om3.y4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
