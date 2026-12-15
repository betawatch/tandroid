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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jf6 extends e {
    public FrameLayout a;
    public gg9 b;
    public qb6 c;
    public qb3 d;
    public e41 e;
    public int f;
    public final bi3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public jf6() {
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
            if (((df6) arrayList.get(i2)).e == i) {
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
        this.simpleActionBar.setTitle(ki6.M0(2131746710, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 3));
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        gg9 gg9Var2 = this.b;
        qb6 qb6Var = new qb6();
        this.c = qb6Var;
        gg9Var2.setLayoutManager(qb6Var);
        gg9 gg9Var3 = this.b;
        qb3 qb3Var = new qb3(this, b);
        this.d = qb3Var;
        gg9Var3.setAdapter(qb3Var);
        this.b.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        this.a.addView(this.b, l3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new c65((Object) this, (byte) 25));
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
        arrayList2.add(new df6(1, 0, 0, 0, null));
        arrayList2.add(new df6(2, 0, 0, 0, bf6.c() <= 0 ? ki6.M0(2131748589, null) : bf6.c() >= 100 ? ki6.M0(2131748588, null) : ki6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(bf6.c())))));
        arrayList2.add(new df6(0, 0, 0, 0, ki6.M0(2131748566, null)));
        arrayList2.add(df6.c(R.drawable.msg2_sticker, 3, ki6.M0(2131748568, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(df6.b(1, ki6.M0(2131748580, null)));
            arrayList2.add(df6.b(2, ki6.M0(2131748582, null)));
        }
        arrayList2.add(df6.c(R.drawable.msg2_smile_status, 28700, ki6.M0(2131748573, null)));
        if (zArr[1]) {
            arrayList2.add(df6.b(16388, ki6.M0(2131748580, null)));
            arrayList2.add(df6.b(8200, ki6.M0(2131748579, null)));
            arrayList2.add(df6.b(4112, ki6.M0(2131748582, null)));
        }
        arrayList2.add(df6.c(R.drawable.msg2_ask_question, this.f, ki6.M0(2131748574, null)));
        if (zArr[2]) {
            arrayList2.add(df6.b(32, ki6.N0("LiteOptionsBackground")));
            if (!bm.R1()) {
                arrayList2.add(df6.b(64, ki6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(df6.b(128, ki6.N0("LiteOptionsSpoiler")));
            if (joa.e()) {
                arrayList2.add(df6.b(256, ki6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (joa.o() < 1) {
                    boolean z = o21.a;
                } else {
                    arrayList2.add(df6.b(262144, ki6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(df6.b(32768, ki6.N0("LiteOptionsScale")));
            if (pxb.c()) {
                arrayList2.add(df6.b(65536, ki6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(df6.c(R.drawable.msg2_call_earpiece, 512, ki6.M0(2131748575, null)));
        arrayList2.add(df6.c(R.drawable.msg2_videocall, 1024, ki6.M0(2131748578, null)));
        arrayList2.add(df6.c(R.drawable.msg2_gif, 2048, ki6.M0(2131748581, null)));
        arrayList2.add(df6.c(R.drawable.photo_star, 131072, ki6.M0(2131748571, null)));
        arrayList2.add(new df6(2, 0, 0, 0, ""));
        arrayList2.add(new df6(5, 0, 0, 1, ki6.M0(2131748564, null)));
        arrayList2.add(new df6(2, 0, 0, 0, ki6.N0("LiteSmoothTransitionsInfo")));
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
                            df6 df6Var = (df6) arrayList.get(T);
                            int i2 = df6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                if6 if6Var = (if6) childAt;
                                ImageView imageView = if6Var.e;
                                jf6 jf6Var = if6Var.E;
                                int i3 = df6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    if6Var.w = z;
                                    if (z) {
                                        if6Var.c(df6Var, true);
                                        int a0 = jf6Var.a0(i3);
                                        imageView.clearAnimation();
                                        ft8.u(imageView.animate().rotation((a0 < 0 || !jf6Var.n[a0]) ? 0.0f : 180.0f), f73.h, 240L);
                                    }
                                    if6Var.f.c(bf6.e(i3), true);
                                } else {
                                    if6Var.h.a(bf6.e(i3), true);
                                }
                                if6Var.b(bf6.f(), true);
                            } else if (i2 == 1) {
                                ((hf6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || bf6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = bf6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        bf6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        bf6.k();
        qm.t();
        gyb.s1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
