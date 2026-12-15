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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ux3 extends e {
    public qx3 E;
    public rx3 a;
    public eg9 b;
    public z06 c;
    public ImageView d;
    public final ArrayList e;
    public tx3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public ux3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(ii6.M0(2131742334, null));
        } else {
            aVar.setTitle(ii6.M0(2131742325, null));
        }
        this.actionBar.x().d(1, ii6.M0(2131751313, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 14));
        this.a = new rx3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        gzb.h(eyb.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.setLayoutManager(new ob6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        z06 z06Var = new z06(new sx3(this));
        this.c = z06Var;
        z06Var.h(this.b);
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
        wz5 wz5Var;
        int i2;
        if (i == this.h) {
            xz5 xz5Var = new xz5(context, this.currentAccount, null, 0L, this, null);
            xz5Var.c2 = new hx3(this, (byte) 1);
            sv7.f(xz5Var.a).b(xz5Var, sv7.r);
            xz5Var.d2 = new ArrayList(mj7.s1(xz5Var.a).F);
            xz5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                wz5Var = xz5Var.K1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = si3.y(longValue);
                int i4 = xz5Var.a;
                jj5 jj5Var = new jj5(wz5Var.getContext(), y ? mj7.s1(i4).M0(Long.valueOf(-longValue)) : mj7.s1(i4).X1(l));
                wz5Var.a(jj5Var, false);
                jj5Var.setOnClickListener(xz5Var.h2);
                i3++;
            }
            xz5Var.I0(false);
            int childCount = wz5Var.getChildCount();
            Point point = bm.q;
            byte b = point.x >= point.y ? (byte) 0 : (byte) 1;
            if (bm.R1() || b != 0) {
                xz5Var.i2 = bm.M(144.0f);
            } else {
                xz5Var.i2 = bm.M(56.0f);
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
                View childAt = wz5Var.getChildAt(i7);
                if (childAt instanceof jj5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = qs9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = qs9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = bm.M(42.0f) + M2;
            int min = xz5Var.c2 != null ? xz5Var.W1 ? Math.min(xz5Var.i2, M3) : 0 : o40.d(52.0f, Math.min(xz5Var.i2, M3), 0);
            int i8 = xz5Var.k2;
            int M4 = xz5Var.V1.m() > 0 ? bm.M(56.0f) : 0;
            xz5Var.k2 = M4;
            if (min != xz5Var.e2 || i8 != M4) {
                xz5Var.e2 = min;
            }
            showDialog(xz5Var);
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
        rx3 rx3Var = this.a;
        if (rx3Var != null) {
            rx3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A8));
        arrayList.add(new izb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.y8));
        arrayList.add(new izb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.z8));
        int i = eyb.k6;
        arrayList.add(new izb(this.b, 0, new Class[]{yub.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.b, 0, new Class[]{yub.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, i));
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
