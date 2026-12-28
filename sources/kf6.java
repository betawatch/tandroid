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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kf6 extends e {
    public FrameLayout a;
    public kf9 b;
    public tb6 c;
    public va3 d;
    public n41 e;
    public int f;
    public final en3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public kf6() {
        super(null);
        this.h = new en3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131746632, null));
        byte b = 3;
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, b));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        kf9 kf9Var2 = this.b;
        tb6 tb6Var = new tb6();
        this.c = tb6Var;
        kf9Var2.setLayoutManager(tb6Var);
        kf9 kf9Var3 = this.b;
        va3 va3Var = new va3(this, b);
        this.d = va3Var;
        kf9Var3.setAdapter(va3Var);
        this.b.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        this.a.addView(this.b, nqh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new s15((Object) this, (byte) 29));
        this.fragmentView = this.a;
        this.f = nm.S1() ? 360864 : 360928;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final int h0(int i) {
        if (i == 3) {
            return 0;
        }
        if (i == 28700) {
            return 1;
        }
        return i == this.f ? 2 : -1;
    }

    public final void i0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (((ef6) arrayList.get(i2)).e == i) {
                this.b.k1(new oi((Object) this, i2, (byte) 11));
                return;
            }
            i2++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        int h0 = h0(i);
        if (h0 == -1) {
            return;
        }
        this.n[h0] = true;
        l0();
        k0();
    }

    public final void k0() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ef6(1, 0, 0, 0, null));
        arrayList2.add(new ef6(2, 0, 0, 0, crh.c() <= 0 ? ki6.M0(2131748510, null) : crh.c() >= 100 ? ki6.M0(2131748509, null) : ki6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(crh.c())))));
        arrayList2.add(new ef6(0, 0, 0, 0, ki6.M0(2131748487, null)));
        arrayList2.add(ef6.c(R.drawable.msg2_sticker, 3, ki6.M0(2131748489, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ef6.b(1, ki6.M0(2131748501, null)));
            arrayList2.add(ef6.b(2, ki6.M0(2131748503, null)));
        }
        arrayList2.add(ef6.c(R.drawable.msg2_smile_status, 28700, ki6.M0(2131748494, null)));
        if (zArr[1]) {
            arrayList2.add(ef6.b(16388, ki6.M0(2131748501, null)));
            arrayList2.add(ef6.b(8200, ki6.M0(2131748500, null)));
            arrayList2.add(ef6.b(4112, ki6.M0(2131748503, null)));
        }
        arrayList2.add(ef6.c(R.drawable.msg2_ask_question, this.f, ki6.M0(2131748495, null)));
        if (zArr[2]) {
            arrayList2.add(ef6.b(32, ki6.N0("LiteOptionsBackground")));
            if (!nm.S1()) {
                arrayList2.add(ef6.b(64, ki6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ef6.b(128, ki6.N0("LiteOptionsSpoiler")));
            if (fna.e()) {
                arrayList2.add(ef6.b(256, ki6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (fna.o() < 1) {
                    boolean z = y21.a;
                } else {
                    arrayList2.add(ef6.b(262144, ki6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ef6.b(32768, ki6.N0("LiteOptionsScale")));
            if (jie.c()) {
                arrayList2.add(ef6.b(65536, ki6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ef6.c(R.drawable.msg2_call_earpiece, 512, ki6.M0(2131748496, null)));
        arrayList2.add(ef6.c(R.drawable.msg2_videocall, 1024, ki6.M0(2131748499, null)));
        arrayList2.add(ef6.c(R.drawable.msg2_gif, 2048, ki6.M0(2131748502, null)));
        arrayList2.add(ef6.c(R.drawable.photo_star, 131072, ki6.M0(2131748492, null)));
        arrayList2.add(new ef6(2, 0, 0, 0, ""));
        arrayList2.add(new ef6(5, 0, 0, 1, ki6.M0(2131748485, null)));
        arrayList2.add(new ef6(2, 0, 0, 0, ki6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void l0() {
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        ArrayList arrayList = this.s;
                        if (U < arrayList.size()) {
                            ef6 ef6Var = (ef6) arrayList.get(U);
                            int i2 = ef6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                jf6 jf6Var = (jf6) childAt;
                                ImageView imageView = jf6Var.e;
                                kf6 kf6Var = jf6Var.H;
                                int i3 = ef6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    jf6Var.w = z;
                                    if (z) {
                                        jf6Var.c(ef6Var, true);
                                        int h0 = kf6Var.h0(i3);
                                        imageView.clearAnimation();
                                        vs8.u(imageView.animate().rotation((h0 < 0 || !kf6Var.n[h0]) ? 0.0f : 180.0f), h63.h, 240L);
                                    }
                                    jf6Var.f.c(crh.e(i3), true);
                                } else {
                                    jf6Var.h.a(crh.e(i3), true);
                                }
                                jf6Var.b(crh.f(), true);
                            } else if (i2 == 1) {
                                ((if6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || crh.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = crh.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        crh.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        crh.k();
        cn.s();
        aje.t1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
