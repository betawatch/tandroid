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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dx3 extends e {
    public zw3 E;
    public ax3 a;
    public ye9 b;
    public a06 c;
    public ImageView d;
    public final ArrayList e;
    public cx3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public dx3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(jh6.M0(2131742354, null));
        } else {
            aVar.setTitle(jh6.M0(2131742345, null));
        }
        this.actionBar.x().d(1, jh6.M0(2131751313, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 14));
        this.a = new ax3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        hxb.h(jwb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.setLayoutManager(new pa6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((he3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        a06 a06Var = new a06(new bx3(this));
        this.c = a06Var;
        a06Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new jj2(this));
        return this.fragmentView;
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        am.g3(new kf3(this, (byte) 22), 1000L);
    }

    public final void e0(Context context, int i) {
        xy5 xy5Var;
        int i2;
        if (i == this.h) {
            yy5 yy5Var = new yy5(context, this.currentAccount, null, 0L, this, null);
            yy5Var.c2 = new lw3(this, (byte) 2);
            ru7.f(yy5Var.a).b(yy5Var, ru7.r);
            yy5Var.d2 = new ArrayList(li7.s1(yy5Var.a).F);
            yy5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                xy5Var = yy5Var.K1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = fi3.y(longValue);
                int i4 = yy5Var.a;
                li5 li5Var = new li5(xy5Var.getContext(), y ? li7.s1(i4).M0(Long.valueOf(-longValue)) : li7.s1(i4).X1(l));
                xy5Var.a(li5Var, false);
                li5Var.setOnClickListener(yy5Var.h2);
                i3++;
            }
            yy5Var.I0(false);
            int childCount = xy5Var.getChildCount();
            Point point = am.q;
            boolean z = point.x < point.y;
            if (am.R1() || z) {
                yy5Var.i2 = am.M(144.0f);
            } else {
                yy5Var.i2 = am.M(56.0f);
            }
            boolean R1 = am.R1();
            int i5 = point.x;
            if (R1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (!z) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(am.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - am.M(26.0f);
            int M2 = am.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = xy5Var.getChildAt(i7);
                if (childAt instanceof li5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = gp9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = gp9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = am.M(42.0f) + M2;
            int min = yy5Var.c2 != null ? yy5Var.W1 ? Math.min(yy5Var.i2, M3) : 0 : j10.d(52.0f, Math.min(yy5Var.i2, M3), 0);
            int i8 = yy5Var.k2;
            int M4 = yy5Var.V1.m() > 0 ? am.M(56.0f) : 0;
            yy5Var.k2 = M4;
            if (min != yy5Var.e2 || i8 != M4) {
                yy5Var.e2 = min;
            }
            showDialog(yy5Var);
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
        ax3 ax3Var = this.a;
        if (ax3Var != null) {
            ax3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G8));
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F8));
        int i = jwb.q6;
        arrayList.add(new jxb(this.b, 0, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.b, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, i));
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
        am3.y4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
