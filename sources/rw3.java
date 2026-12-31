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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rw3 extends e {
    public ow3 H;
    public l72 a;
    public rb9 b;
    public cy5 c;
    public ImageView d;
    public final ArrayList e;
    public qw3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public rw3(int i, int i2) {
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
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(rf6.M0(2131742186, null));
        } else {
            aVar.setTitle(rf6.M0(2131742177, null));
        }
        this.actionBar.y().d(1, rf6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 14));
        this.a = new l72(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        bwe.h(ave.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.setLayoutManager(new l86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ad3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        cy5 cy5Var = new cy5(new pw3(this));
        this.c = cy5Var;
        cy5Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new nw3(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A8));
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.y8));
        arrayList.add(new dwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.z8));
        int i = ave.k6;
        arrayList.add(new dwe(this.b, 0, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i));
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
        pm.i3(new qb3((Object) this, (byte) 23), 1000L);
    }

    public final void k0(Context context, int i) {
        yw5 yw5Var;
        int i2;
        if (i == this.h) {
            zw5 zw5Var = new zw5(context, this.currentAccount, null, 0L, this, null);
            zw5Var.f2 = new et3((Object) this, (byte) 3);
            ws7.f(zw5Var.a).b(zw5Var, ws7.r);
            zw5Var.g2 = new ArrayList(gg7.w1(zw5Var.a).I);
            zw5Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                yw5Var = zw5Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = nth.y(longValue);
                int i4 = zw5Var.a;
                sg5 sg5Var = new sg5(yw5Var.getContext(), y ? gg7.w1(i4).O0(Long.valueOf(-longValue)) : gg7.w1(i4).b2(l));
                yw5Var.a(sg5Var, false);
                sg5Var.setOnClickListener(zw5Var.k2);
                i3++;
            }
            zw5Var.J0(false);
            int childCount = yw5Var.getChildCount();
            Point point = pm.q;
            boolean z = point.x < point.y;
            if (pm.S1() || z) {
                zw5Var.l2 = pm.M(144.0f);
            } else {
                zw5Var.l2 = pm.M(56.0f);
            }
            boolean S1 = pm.S1();
            int i5 = point.x;
            if (S1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (!z) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(pm.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - pm.M(26.0f);
            int M2 = pm.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = yw5Var.getChildAt(i7);
                if (childAt instanceof sg5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = dd8.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = dd8.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = pm.M(42.0f) + M2;
            int min = zw5Var.f2 != null ? zw5Var.Z1 ? Math.min(zw5Var.l2, M3) : 0 : c50.d(52.0f, Math.min(zw5Var.l2, M3), 0);
            int i8 = zw5Var.n2;
            int M4 = zw5Var.Y1.m() > 0 ? pm.M(56.0f) : 0;
            zw5Var.n2 = M4;
            if (min != zw5Var.h2 || i8 != M4) {
                zw5Var.h2 = min;
            }
            showDialog(zw5Var);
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
        l72 l72Var = this.a;
        if (l72Var != null) {
            l72Var.f();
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
        jl3.F4(l5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
