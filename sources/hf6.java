// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hf6 extends e {
    public FrameLayout a;
    public eg9 b;
    public ob6 c;
    public qb3 d;
    public e41 e;
    public int f;
    public final bi3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public hf6() {
        super(null);
        this.h = new bi3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    public final int a0(int i) {
        if (i == 3) {
            return 0;
        }
        if (i == 28700) {
            return 1;
        }
        return i == this.f ? 2 : -1;
    }

    public final void b0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (((bf6) arrayList.get(i2)).e == i) {
                this.b.j1(new qh((Object) this, i2, (byte) 10));
                return;
            }
            i2++;
        }
    }

    public final void c0(int i) {
        int a0 = a0(i);
        if (a0 == -1) {
            return;
        }
        this.n[a0] = true;
        e0();
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ii6.M0(2131746710, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 3));
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        eg9 eg9Var2 = this.b;
        ob6 ob6Var = new ob6();
        this.c = ob6Var;
        eg9Var2.setLayoutManager(ob6Var);
        eg9 eg9Var3 = this.b;
        qb3 qb3Var = new qb3(this, b);
        this.d = qb3Var;
        eg9Var3.setAdapter(qb3Var);
        this.b.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        this.a.addView(this.b, j3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new a65((Object) this, (byte) 25));
        this.fragmentView = this.a;
        this.f = bm.R1() ? 360864 : 360928;
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new bf6(1, 0, 0, 0, null));
        arrayList2.add(new bf6(2, 0, 0, 0, ze6.c() <= 0 ? ii6.M0(2131748589, null) : ze6.c() >= 100 ? ii6.M0(2131748588, null) : ii6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(ze6.c())))));
        arrayList2.add(new bf6(0, 0, 0, 0, ii6.M0(2131748566, null)));
        arrayList2.add(bf6.c(R.drawable.msg2_sticker, 3, ii6.M0(2131748568, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(bf6.b(1, ii6.M0(2131748580, null)));
            arrayList2.add(bf6.b(2, ii6.M0(2131748582, null)));
        }
        arrayList2.add(bf6.c(R.drawable.msg2_smile_status, 28700, ii6.M0(2131748573, null)));
        if (zArr[1]) {
            arrayList2.add(bf6.b(16388, ii6.M0(2131748580, null)));
            arrayList2.add(bf6.b(8200, ii6.M0(2131748579, null)));
            arrayList2.add(bf6.b(4112, ii6.M0(2131748582, null)));
        }
        arrayList2.add(bf6.c(R.drawable.msg2_ask_question, this.f, ii6.M0(2131748574, null)));
        if (zArr[2]) {
            arrayList2.add(bf6.b(32, ii6.N0("LiteOptionsBackground")));
            if (!bm.R1()) {
                arrayList2.add(bf6.b(64, ii6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(bf6.b(128, ii6.N0("LiteOptionsSpoiler")));
            if (hoa.e()) {
                arrayList2.add(bf6.b(256, ii6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (hoa.o() < 1) {
                    boolean z = o21.a;
                } else {
                    arrayList2.add(bf6.b(262144, ii6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(bf6.b(32768, ii6.N0("LiteOptionsScale")));
            if (nxb.c()) {
                arrayList2.add(bf6.b(65536, ii6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(bf6.c(R.drawable.msg2_call_earpiece, 512, ii6.M0(2131748575, null)));
        arrayList2.add(bf6.c(R.drawable.msg2_videocall, 1024, ii6.M0(2131748578, null)));
        arrayList2.add(bf6.c(R.drawable.msg2_gif, 2048, ii6.M0(2131748581, null)));
        arrayList2.add(bf6.c(R.drawable.photo_star, 131072, ii6.M0(2131748571, null)));
        arrayList2.add(new bf6(2, 0, 0, 0, ""));
        arrayList2.add(new bf6(5, 0, 0, 1, ii6.M0(2131748564, null)));
        arrayList2.add(new bf6(2, 0, 0, 0, ii6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void e0() {
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int T = RecyclerView.T(childAt);
                    if (T >= 0) {
                        ArrayList arrayList = this.s;
                        if (T < arrayList.size()) {
                            bf6 bf6Var = (bf6) arrayList.get(T);
                            int i2 = bf6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                gf6 gf6Var = (gf6) childAt;
                                ImageView imageView = gf6Var.e;
                                hf6 hf6Var = gf6Var.E;
                                int i3 = bf6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    gf6Var.w = z;
                                    if (z) {
                                        gf6Var.c(bf6Var, true);
                                        int a0 = hf6Var.a0(i3);
                                        imageView.clearAnimation();
                                        dt8.u(imageView.animate().rotation((a0 < 0 || !hf6Var.n[a0]) ? 0.0f : 180.0f), f73.h, 240L);
                                    }
                                    gf6Var.f.c(ze6.e(i3), true);
                                } else {
                                    gf6Var.h.a(ze6.e(i3), true);
                                }
                                gf6Var.b(ze6.f(), true);
                            } else if (i2 == 1) {
                                ((ff6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || ze6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = ze6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ze6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ze6.k();
        qm.t();
        eyb.s1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
