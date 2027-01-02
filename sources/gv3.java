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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gv3 extends e {
    public dv3 H;
    public v62 a;
    public a89 b;
    public zv5 c;
    public ImageView d;
    public final ArrayList e;
    public fv3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public gv3(int i, int i2) {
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
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(md6.M0(2131742124, null));
        } else {
            aVar.setTitle(md6.M0(2131742115, null));
        }
        this.actionBar.y().d(1, md6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 15));
        this.a = new v62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        fwe.h(eve.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.setLayoutManager(new h66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((wb3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        zv5 zv5Var = new zv5(new ev3(this));
        this.c = zv5Var;
        zv5Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new nf3(this));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A8));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.y8));
        arrayList.add(new hwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.z8));
        int i = eve.k6;
        arrayList.add(new hwe(this.b, 0, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.b, 0, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    public final void i0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        pm.i3(new la3((Object) this, (byte) 23), 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0(Context context, int i) {
        wu5 wu5Var;
        int i2;
        if (i == this.h) {
            xu5 xu5Var = new xu5(context, this.currentAccount, null, 0L, this, null);
            xu5Var.f2 = new ur3((Object) this, (byte) 3);
            jq7.f(xu5Var.a).b(xu5Var, jq7.r);
            xu5Var.g2 = new ArrayList(rd7.w1(xu5Var.a).I);
            xu5Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                wu5Var = xu5Var.N1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = pth.y(longValue);
                int i4 = xu5Var.a;
                we5 we5Var = new we5(wu5Var.getContext(), y ? rd7.w1(i4).O0(Long.valueOf(-longValue)) : rd7.w1(i4).b2(l));
                wu5Var.a(we5Var, false);
                we5Var.setOnClickListener(xu5Var.k2);
                i3++;
            }
            xu5Var.J0(false);
            int childCount = wu5Var.getChildCount();
            Point point = pm.q;
            boolean z = point.x < point.y;
            if (pm.S1() || z) {
                xu5Var.l2 = pm.M(144.0f);
            } else {
                xu5Var.l2 = pm.M(56.0f);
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
                View childAt = wu5Var.getChildAt(i7);
                if (childAt instanceof we5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = s98.u(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = s98.u(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = pm.M(42.0f) + M2;
            int min = xu5Var.f2 != null ? xu5Var.Z1 ? Math.min(xu5Var.l2, M3) : 0 : b50.d(52.0f, Math.min(xu5Var.l2, M3), 0);
            int i8 = xu5Var.n2;
            int M4 = xu5Var.Y1.m() > 0 ? pm.M(56.0f) : 0;
            xu5Var.n2 = M4;
            if (min != xu5Var.h2 || i8 != M4) {
                xu5Var.h2 = min;
            }
            showDialog(xu5Var);
        }
    }

    public final void k0() {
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
        v62 v62Var = this.a;
        if (v62Var != null) {
            v62Var.f();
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
        i0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dk3.F4(l5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
