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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ul6 extends e {
    public FrameLayout a;
    public un9 b;
    public bi6 c;
    public yd3 d;
    public u51 e;
    public int f;
    public final jq3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ul6() {
        super(null);
        this.h = new jq3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131746632, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 3));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        un9 un9Var2 = this.b;
        bi6 bi6Var = new bi6();
        this.c = bi6Var;
        un9Var2.setLayoutManager(bi6Var);
        un9 un9Var3 = this.b;
        yd3 yd3Var = new yd3(this, b);
        this.d = yd3Var;
        un9Var3.setAdapter(yd3Var);
        this.b.setSectionsDrawBackground(true);
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.b.setItemAnimator(rh3Var);
        this.a.addView(this.b, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new w55((Object) this, (byte) 29));
        this.fragmentView = this.a;
        this.f = cn.S1() ? 360864 : 360928;
        j0();
        return this.fragmentView;
    }

    public final int g0(int i) {
        if (i == 3) {
            return 0;
        }
        if (i == 28700) {
            return 1;
        }
        return i == this.f ? 2 : -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (((ol6) arrayList.get(i2)).e == i) {
                this.b.k1(new ri((Object) this, i2, (byte) 11));
                return;
            }
            i2++;
        }
    }

    public final void i0(int i) {
        int g0 = g0(i);
        if (g0 == -1) {
            return;
        }
        this.n[g0] = true;
        k0();
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ol6(1, 0, 0, 0, null));
        arrayList2.add(new ol6(2, 0, 0, 0, ml6.c() <= 0 ? uo6.M0(2131748510, null) : ml6.c() >= 100 ? uo6.M0(2131748509, null) : uo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(ml6.c())))));
        arrayList2.add(new ol6(0, 0, 0, 0, uo6.M0(2131748487, null)));
        arrayList2.add(ol6.c(R.drawable.msg2_sticker, 3, uo6.M0(2131748489, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ol6.b(1, uo6.M0(2131748501, null)));
            arrayList2.add(ol6.b(2, uo6.M0(2131748503, null)));
        }
        arrayList2.add(ol6.c(R.drawable.msg2_smile_status, 28700, uo6.M0(2131748494, null)));
        if (zArr[1]) {
            arrayList2.add(ol6.b(16388, uo6.M0(2131748501, null)));
            arrayList2.add(ol6.b(8200, uo6.M0(2131748500, null)));
            arrayList2.add(ol6.b(4112, uo6.M0(2131748503, null)));
        }
        arrayList2.add(ol6.c(R.drawable.msg2_ask_question, this.f, uo6.M0(2131748495, null)));
        if (zArr[2]) {
            arrayList2.add(ol6.b(32, uo6.N0("LiteOptionsBackground")));
            if (!cn.S1()) {
                arrayList2.add(ol6.b(64, uo6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ol6.b(128, uo6.N0("LiteOptionsSpoiler")));
            if (xwa.e()) {
                arrayList2.add(ol6.b(256, uo6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (xwa.o() < 1) {
                    boolean z = e41.a;
                } else {
                    arrayList2.add(ol6.b(262144, uo6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ol6.b(32768, uo6.N0("LiteOptionsScale")));
            if (m6c.c()) {
                arrayList2.add(ol6.b(65536, uo6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ol6.c(R.drawable.msg2_call_earpiece, 512, uo6.M0(2131748496, null)));
        arrayList2.add(ol6.c(R.drawable.msg2_videocall, 1024, uo6.M0(2131748499, null)));
        arrayList2.add(ol6.c(R.drawable.msg2_gif, 2048, uo6.M0(2131748502, null)));
        arrayList2.add(ol6.c(R.drawable.photo_star, 131072, uo6.M0(2131748492, null)));
        arrayList2.add(new ol6(2, 0, 0, 0, ""));
        arrayList2.add(new ol6(5, 0, 0, 1, uo6.M0(2131748485, null)));
        arrayList2.add(new ol6(2, 0, 0, 0, uo6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void k0() {
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        ArrayList arrayList = this.s;
                        if (U < arrayList.size()) {
                            ol6 ol6Var = (ol6) arrayList.get(U);
                            int i2 = ol6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                tl6 tl6Var = (tl6) childAt;
                                ImageView imageView = tl6Var.e;
                                ul6 ul6Var = tl6Var.H;
                                int i3 = ol6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    tl6Var.w = z;
                                    if (z) {
                                        tl6Var.c(ol6Var, true);
                                        int g0 = ul6Var.g0(i3);
                                        imageView.clearAnimation();
                                        k09.u(imageView.animate().rotation((g0 < 0 || !ul6Var.n[g0]) ? 0.0f : 180.0f), k93.h, 240L);
                                    }
                                    tl6Var.f.c(ml6.e(i3), true);
                                } else {
                                    tl6Var.h.a(ml6.e(i3), true);
                                }
                                tl6Var.b(ml6.f(), true);
                            } else if (i2 == 1) {
                                ((sl6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || ml6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = ml6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ml6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ml6.k();
        rn.s();
        d7c.t1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
