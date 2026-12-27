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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ol6 extends e {
    public FrameLayout a;
    public pn9 b;
    public vh6 c;
    public rd3 d;
    public p51 e;
    public int f;
    public final dq3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ol6() {
        super(null);
        this.h = new dq3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131746632, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 3));
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        pn9 pn9Var2 = this.b;
        vh6 vh6Var = new vh6();
        this.c = vh6Var;
        pn9Var2.setLayoutManager(vh6Var);
        pn9 pn9Var3 = this.b;
        rd3 rd3Var = new rd3(this, b);
        this.d = rd3Var;
        pn9Var3.setAdapter(rd3Var);
        this.b.setSectionsDrawBackground(true);
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        this.b.setItemAnimator(kh3Var);
        this.a.addView(this.b, hyg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new s55((Object) this, (byte) 29));
        this.fragmentView = this.a;
        this.f = an.S1() ? 360864 : 360928;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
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
            if (((il6) arrayList.get(i2)).e == i) {
                this.b.k1(new qi((Object) this, i2, (byte) 11));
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
        arrayList2.add(new il6(1, 0, 0, 0, null));
        arrayList2.add(new il6(2, 0, 0, 0, gl6.c() <= 0 ? oo6.M0(2131748510, null) : gl6.c() >= 100 ? oo6.M0(2131748509, null) : oo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(gl6.c())))));
        arrayList2.add(new il6(0, 0, 0, 0, oo6.M0(2131748487, null)));
        arrayList2.add(il6.c(R.drawable.msg2_sticker, 3, oo6.M0(2131748489, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(il6.b(1, oo6.M0(2131748501, null)));
            arrayList2.add(il6.b(2, oo6.M0(2131748503, null)));
        }
        arrayList2.add(il6.c(R.drawable.msg2_smile_status, 28700, oo6.M0(2131748494, null)));
        if (zArr[1]) {
            arrayList2.add(il6.b(16388, oo6.M0(2131748501, null)));
            arrayList2.add(il6.b(8200, oo6.M0(2131748500, null)));
            arrayList2.add(il6.b(4112, oo6.M0(2131748503, null)));
        }
        arrayList2.add(il6.c(R.drawable.msg2_ask_question, this.f, oo6.M0(2131748495, null)));
        if (zArr[2]) {
            arrayList2.add(il6.b(32, oo6.N0("LiteOptionsBackground")));
            if (!an.S1()) {
                arrayList2.add(il6.b(64, oo6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(il6.b(128, oo6.N0("LiteOptionsSpoiler")));
            if (pwa.e()) {
                arrayList2.add(il6.b(256, oo6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (pwa.o() < 1) {
                    boolean z = z31.a;
                } else {
                    arrayList2.add(il6.b(262144, oo6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(il6.b(32768, oo6.N0("LiteOptionsScale")));
            if (opd.c()) {
                arrayList2.add(il6.b(65536, oo6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(il6.c(R.drawable.msg2_call_earpiece, 512, oo6.M0(2131748496, null)));
        arrayList2.add(il6.c(R.drawable.msg2_videocall, 1024, oo6.M0(2131748499, null)));
        arrayList2.add(il6.c(R.drawable.msg2_gif, 2048, oo6.M0(2131748502, null)));
        arrayList2.add(il6.c(R.drawable.photo_star, 131072, oo6.M0(2131748492, null)));
        arrayList2.add(new il6(2, 0, 0, 0, ""));
        arrayList2.add(new il6(5, 0, 0, 1, oo6.M0(2131748485, null)));
        arrayList2.add(new il6(2, 0, 0, 0, oo6.N0("LiteSmoothTransitionsInfo")));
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
                            il6 il6Var = (il6) arrayList.get(U);
                            int i2 = il6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                nl6 nl6Var = (nl6) childAt;
                                ImageView imageView = nl6Var.e;
                                ol6 ol6Var = nl6Var.H;
                                int i3 = il6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    nl6Var.w = z;
                                    if (z) {
                                        nl6Var.c(il6Var, true);
                                        int h0 = ol6Var.h0(i3);
                                        imageView.clearAnimation();
                                        g09.u(imageView.animate().rotation((h0 < 0 || !ol6Var.n[h0]) ? 0.0f : 180.0f), c93.h, 240L);
                                    }
                                    nl6Var.f.c(gl6.e(i3), true);
                                } else {
                                    nl6Var.h.a(gl6.e(i3), true);
                                }
                                nl6Var.b(gl6.f(), true);
                            } else if (i2 == 1) {
                                ((ml6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || gl6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = gl6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        gl6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gl6.k();
        pn.s();
        fqd.t1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
