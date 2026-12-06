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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ed6 extends e {
    public FrameLayout a;
    public ce9 b;
    public l96 c;
    public za3 d;
    public z31 e;
    public int f;
    public final cm3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ed6() {
        super(null);
        this.h = new cm3(this, (byte) 23);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    public final int Z(int i) {
        if (i == 3) {
            return 0;
        }
        if (i == 28700) {
            return 1;
        }
        return i == this.f ? 2 : -1;
    }

    public final void a0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (((yc6) arrayList.get(i2)).e == i) {
                this.b.j1(new kh((Object) this, i2, (byte) 11));
                return;
            }
            i2++;
        }
    }

    public final void b0(int i) {
        int Z = Z(i);
        if (Z == -1) {
            return;
        }
        this.n[Z] = true;
        d0();
        c0();
    }

    public final void c0() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new yc6(1, 0, 0, 0, null));
        arrayList2.add(new yc6(2, 0, 0, 0, wc6.c() <= 0 ? fg6.M0(2131748615, null) : wc6.c() >= 100 ? fg6.M0(2131748614, null) : fg6.a0(null, null, 2131748616, String.format("%d%%", Integer.valueOf(wc6.c())))));
        arrayList2.add(new yc6(0, 0, 0, 0, fg6.M0(2131748592, null)));
        arrayList2.add(yc6.c(R.drawable.msg2_sticker, 3, fg6.M0(2131748594, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(yc6.b(1, fg6.M0(2131748606, null)));
            arrayList2.add(yc6.b(2, fg6.M0(2131748608, null)));
        }
        arrayList2.add(yc6.c(R.drawable.msg2_smile_status, 28700, fg6.M0(2131748599, null)));
        if (zArr[1]) {
            arrayList2.add(yc6.b(16388, fg6.M0(2131748606, null)));
            arrayList2.add(yc6.b(8200, fg6.M0(2131748605, null)));
            arrayList2.add(yc6.b(4112, fg6.M0(2131748608, null)));
        }
        arrayList2.add(yc6.c(R.drawable.msg2_ask_question, this.f, fg6.M0(2131748600, null)));
        if (zArr[2]) {
            arrayList2.add(yc6.b(32, fg6.N0("LiteOptionsBackground")));
            if (!ul.Q1()) {
                arrayList2.add(yc6.b(64, fg6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(yc6.b(128, fg6.N0("LiteOptionsSpoiler")));
            if (fma.e()) {
                arrayList2.add(yc6.b(256, fg6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (fma.o() < 1) {
                    boolean z = j21.a;
                } else {
                    arrayList2.add(yc6.b(262144, fg6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(yc6.b(32768, fg6.N0("LiteOptionsScale")));
            if (avb.c()) {
                arrayList2.add(yc6.b(65536, fg6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(yc6.c(R.drawable.msg2_call_earpiece, 512, fg6.M0(2131748601, null)));
        arrayList2.add(yc6.c(R.drawable.msg2_videocall, 1024, fg6.M0(2131748604, null)));
        arrayList2.add(yc6.c(R.drawable.msg2_gif, 2048, fg6.M0(2131748607, null)));
        arrayList2.add(yc6.c(R.drawable.photo_star, 131072, fg6.M0(2131748597, null)));
        arrayList2.add(new yc6(2, 0, 0, 0, ""));
        arrayList2.add(new yc6(5, 0, 0, 1, fg6.M0(2131748590, null)));
        arrayList2.add(new yc6(2, 0, 0, 0, fg6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fg6.M0(2131746743, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 3));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        ce9 ce9Var2 = this.b;
        l96 l96Var = new l96();
        this.c = l96Var;
        ce9Var2.setLayoutManager(l96Var);
        ce9 ce9Var3 = this.b;
        za3 za3Var = new za3(this, b);
        this.d = za3Var;
        ce9Var3.setAdapter(za3Var);
        this.b.setSectionsDrawBackground(true);
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.b.setItemAnimator(ee3Var);
        this.a.addView(this.b, n0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new d45((Object) this, (byte) 25));
        this.fragmentView = this.a;
        this.f = ul.Q1() ? 360864 : 360928;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= 0) {
                        ArrayList arrayList = this.s;
                        if (S < arrayList.size()) {
                            yc6 yc6Var = (yc6) arrayList.get(S);
                            int i2 = yc6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                dd6 dd6Var = (dd6) childAt;
                                ImageView imageView = dd6Var.e;
                                ed6 ed6Var = dd6Var.E;
                                int i3 = yc6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    dd6Var.w = z;
                                    if (z) {
                                        dd6Var.c(yc6Var, true);
                                        int Z = ed6Var.Z(i3);
                                        imageView.clearAnimation();
                                        er8.t(imageView.animate().rotation((Z < 0 || !ed6Var.n[Z]) ? 0.0f : 180.0f), n63.h, 240L);
                                    }
                                    dd6Var.f.c(wc6.e(i3), true);
                                } else {
                                    dd6Var.h.a(wc6.e(i3), true);
                                }
                                dd6Var.b(wc6.f(), true);
                            } else if (i2 == 1) {
                                ((cd6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || wc6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = wc6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        wc6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        wc6.k();
        jm.t();
        svb.u1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
