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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class of6 extends e {
    public FrameLayout a;
    public ch9 b;
    public xb6 c;
    public wa3 d;
    public o41 e;
    public int f;
    public final fn3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public of6() {
        super(null);
        this.h = new fn3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131746599, null));
        byte b2 = 3;
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, b2));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        ch9 ch9Var2 = this.b;
        xb6 xb6Var = new xb6();
        this.c = xb6Var;
        ch9Var2.setLayoutManager(xb6Var);
        ch9 ch9Var3 = this.b;
        wa3 wa3Var = new wa3(this, b2);
        this.d = wa3Var;
        ch9Var3.setAdapter(wa3Var);
        this.b.setSectionsDrawBackground(true);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.b.setItemAnimator(re3Var);
        this.a.addView(this.b, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new b96(this, b));
        this.fragmentView = this.a;
        this.f = nm.S1() ? 360864 : 360928;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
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
            if (((if6) arrayList.get(i2)).e == i) {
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
        arrayList2.add(new if6(1, 0, 0, 0, null));
        arrayList2.add(new if6(2, 0, 0, 0, tuh.c() <= 0 ? fj6.M0(2131748507, null) : tuh.c() >= 100 ? fj6.M0(2131748506, null) : fj6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(tuh.c())))));
        arrayList2.add(new if6(0, 0, 0, 0, fj6.M0(2131748484, null)));
        arrayList2.add(if6.c(R.drawable.msg2_sticker, 3, fj6.M0(2131748486, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(if6.b(1, fj6.M0(2131748498, null)));
            arrayList2.add(if6.b(2, fj6.M0(2131748500, null)));
        }
        arrayList2.add(if6.c(R.drawable.msg2_smile_status, 28700, fj6.M0(2131748491, null)));
        if (zArr[1]) {
            arrayList2.add(if6.b(16388, fj6.M0(2131748498, null)));
            arrayList2.add(if6.b(8200, fj6.M0(2131748497, null)));
            arrayList2.add(if6.b(4112, fj6.M0(2131748500, null)));
        }
        arrayList2.add(if6.c(R.drawable.msg2_ask_question, this.f, fj6.M0(2131748492, null)));
        if (zArr[2]) {
            arrayList2.add(if6.b(32, fj6.N0("LiteOptionsBackground")));
            if (!nm.S1()) {
                arrayList2.add(if6.b(64, fj6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(if6.b(128, fj6.N0("LiteOptionsSpoiler")));
            if (apa.e()) {
                arrayList2.add(if6.b(256, fj6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (apa.o() < 1) {
                    boolean z = z21.a;
                } else {
                    arrayList2.add(if6.b(262144, fj6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(if6.b(32768, fj6.N0("LiteOptionsScale")));
            if (hle.c()) {
                arrayList2.add(if6.b(65536, fj6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(if6.c(R.drawable.msg2_call_earpiece, 512, fj6.M0(2131748493, null)));
        arrayList2.add(if6.c(R.drawable.msg2_videocall, 1024, fj6.M0(2131748496, null)));
        arrayList2.add(if6.c(R.drawable.msg2_gif, 2048, fj6.M0(2131748499, null)));
        arrayList2.add(if6.c(R.drawable.photo_star, 131072, fj6.M0(2131748489, null)));
        arrayList2.add(new if6(2, 0, 0, 0, ""));
        arrayList2.add(new if6(5, 0, 0, 1, fj6.M0(2131748482, null)));
        arrayList2.add(new if6(2, 0, 0, 0, fj6.N0("LiteSmoothTransitionsInfo")));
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
                            if6 if6Var = (if6) arrayList.get(U);
                            int i2 = if6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                nf6 nf6Var = (nf6) childAt;
                                ImageView imageView = nf6Var.e;
                                of6 of6Var = nf6Var.H;
                                int i3 = if6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    nf6Var.w = z;
                                    if (z) {
                                        nf6Var.c(if6Var, true);
                                        int h0 = of6Var.h0(i3);
                                        imageView.clearAnimation();
                                        nu8.u(imageView.animate().rotation((h0 < 0 || !of6Var.n[h0]) ? 0.0f : 180.0f), i63.h, 240L);
                                    }
                                    nf6Var.f.c(tuh.e(i3), true);
                                } else {
                                    nf6Var.h.a(tuh.e(i3), true);
                                }
                                nf6Var.b(tuh.f(), true);
                            } else if (i2 == 1) {
                                ((mf6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || tuh.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = tuh.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        tuh.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        tuh.k();
        cn.s();
        yle.t1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
