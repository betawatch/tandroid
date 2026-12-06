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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bx3 extends e {
    public xw3 E;
    public yw3 a;
    public ce9 b;
    public yy5 c;
    public ImageView d;
    public final ArrayList e;
    public ax3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public bx3(int i, int i2) {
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
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        ul.f3(new hf3(this, (byte) 22), 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(fg6.M0(2131742377, null));
        } else {
            aVar.setTitle(fg6.M0(2131742368, null));
        }
        this.actionBar.x().e(1, fg6.M0(2131751312, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 13));
        this.a = new yw3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        qwb.h(svb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.setLayoutManager(new l96(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ee3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        yy5 yy5Var = new yy5(new zw3(this));
        this.c = yy5Var;
        yy5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new fj2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        ux5 ux5Var;
        int i2;
        if (i == this.h) {
            vx5 vx5Var = new vx5(context, this.currentAccount, null, 0L, this, null);
            vx5Var.c2 = new ow3(this, (byte) 1);
            yt7.f(vx5Var.a).b(vx5Var, yt7.r);
            vx5Var.d2 = new ArrayList(qh7.s1(vx5Var.a).F);
            vx5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                ux5Var = vx5Var.K1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = ai3.y(longValue);
                int i4 = vx5Var.a;
                ih5 ih5Var = new ih5(ux5Var.getContext(), y ? qh7.s1(i4).M0(Long.valueOf(-longValue)) : qh7.s1(i4).X1(l));
                ux5Var.a(ih5Var, false);
                ih5Var.setOnClickListener(vx5Var.h2);
                i3++;
            }
            vx5Var.I0(false);
            int childCount = ux5Var.getChildCount();
            Point point = ul.q;
            byte b = point.x >= point.y ? (byte) 0 : (byte) 1;
            if (ul.Q1() || b != 0) {
                vx5Var.i2 = ul.M(144.0f);
            } else {
                vx5Var.i2 = ul.M(56.0f);
            }
            boolean Q1 = ul.Q1();
            int i5 = point.x;
            if (Q1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (b == 0) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(ul.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - ul.M(26.0f);
            int M2 = ul.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = ux5Var.getChildAt(i7);
                if (childAt instanceof ih5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = to9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = to9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = ul.M(42.0f) + M2;
            int min = vx5Var.c2 != null ? vx5Var.W1 ? Math.min(vx5Var.i2, M3) : 0 : f10.d(52.0f, Math.min(vx5Var.i2, M3), 0);
            int i8 = vx5Var.k2;
            int M4 = vx5Var.V1.m() > 0 ? ul.M(56.0f) : 0;
            vx5Var.k2 = M4;
            if (min != vx5Var.e2 || i8 != M4) {
                vx5Var.e2 = min;
            }
            showDialog(vx5Var);
        }
    }

    public final void e0() {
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
        yw3 yw3Var = this.a;
        if (yw3Var != null) {
            yw3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G8));
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F8));
        int i = svb.q6;
        arrayList.add(new swb(this.b, 0, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.b, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, i));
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
        c0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xl3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
