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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class av3 extends e {
    public wu3 E;
    public xu3 a;
    public l99 b;
    public mv5 c;
    public ImageView d;
    public final ArrayList e;
    public zu3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public av3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().j4(arrayList2, true);
        getMessagesController().c4(arrayList3, true);
        c0();
    }

    public final void a0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        gl.e3(new ih3(this, (byte) 20), 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0(Context context, int i) {
        ku5 ku5Var;
        int i2;
        if (i == this.h) {
            lu5 lu5Var = new lu5(context, this.currentAccount, null, 0L, this, null);
            lu5Var.g2 = new ou3(this, (byte) 1);
            ep7.f(lu5Var.a).b(lu5Var, ep7.r);
            lu5Var.h2 = new ArrayList(ce7.s1(lu5Var.a).F);
            lu5Var.P0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                ku5Var = lu5Var.O1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = fg3.y(longValue);
                int i4 = lu5Var.a;
                xd5 xd5Var = new xd5(ku5Var.getContext(), y ? ce7.s1(i4).M0(Long.valueOf(-longValue)) : ce7.s1(i4).X1(l));
                ku5Var.a(xd5Var, false);
                xd5Var.setOnClickListener(lu5Var.l2);
                i3++;
            }
            lu5Var.O0(false);
            int childCount = ku5Var.getChildCount();
            Point point = gl.q;
            byte b = point.x >= point.y ? (byte) 0 : (byte) 1;
            if (gl.P1() || b != 0) {
                lu5Var.m2 = gl.M(144.0f);
            } else {
                lu5Var.m2 = gl.M(56.0f);
            }
            boolean P1 = gl.P1();
            int i5 = point.x;
            if (P1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (b == 0) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(gl.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - gl.M(26.0f);
            int M2 = gl.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = ku5Var.getChildAt(i7);
                if (childAt instanceof xd5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = ck9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = ck9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = gl.M(42.0f) + M2;
            int min = lu5Var.g2 != null ? lu5Var.a2 ? Math.min(lu5Var.m2, M3) : 0 : b00.d(52.0f, Math.min(lu5Var.m2, M3), 0);
            int i8 = lu5Var.o2;
            int M4 = lu5Var.Z1.m() > 0 ? gl.M(56.0f) : 0;
            lu5Var.o2 = M4;
            if (min != lu5Var.i2 || i8 != M4) {
                lu5Var.i2 = min;
            }
            showDialog(lu5Var);
        }
    }

    public final void c0() {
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
        xu3 xu3Var = this.a;
        if (xu3Var != null) {
            xu3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(sc6.M0(2131742500, null));
        } else {
            aVar.setTitle(sc6.M0(2131742491, null));
        }
        this.actionBar.u().e(1, sc6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 14));
        this.a = new xu3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        nrb.h(pqb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.setLayoutManager(new a66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ic3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        mv5 mv5Var = new mv5(new yu3(this));
        this.c = mv5Var;
        mv5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new uy6(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G8));
        arrayList.add(new prb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F8));
        int i = pqb.q6;
        arrayList.add(new prb(this.b, 0, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.b, 0, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, i));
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
        a0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dk3.w4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
