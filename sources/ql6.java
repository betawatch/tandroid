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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ql6 extends e {
    public FrameLayout a;
    public oo9 b;
    public xh6 c;
    public sd3 d;
    public q51 e;
    public int f;
    public final eq3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ql6() {
        super(null);
        this.h = new eq3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131746632, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 3));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        oo9 oo9Var2 = this.b;
        xh6 xh6Var = new xh6();
        this.c = xh6Var;
        oo9Var2.setLayoutManager(xh6Var);
        oo9 oo9Var3 = this.b;
        sd3 sd3Var = new sd3(this, b);
        this.d = sd3Var;
        oo9Var3.setAdapter(sd3Var);
        this.b.setSectionsDrawBackground(true);
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.b.setItemAnimator(lh3Var);
        this.a.addView(this.b, tzg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t55((Object) this, (byte) 29));
        this.fragmentView = this.a;
        this.f = an.S1() ? 360864 : 360928;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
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
            if (((kl6) arrayList.get(i2)).e == i) {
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
        arrayList2.add(new kl6(1, 0, 0, 0, null));
        arrayList2.add(new kl6(2, 0, 0, 0, il6.c() <= 0 ? qo6.M0(2131748510, null) : il6.c() >= 100 ? qo6.M0(2131748509, null) : qo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(il6.c())))));
        arrayList2.add(new kl6(0, 0, 0, 0, qo6.M0(2131748487, null)));
        arrayList2.add(kl6.c(R.drawable.msg2_sticker, 3, qo6.M0(2131748489, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(kl6.b(1, qo6.M0(2131748501, null)));
            arrayList2.add(kl6.b(2, qo6.M0(2131748503, null)));
        }
        arrayList2.add(kl6.c(R.drawable.msg2_smile_status, 28700, qo6.M0(2131748494, null)));
        if (zArr[1]) {
            arrayList2.add(kl6.b(16388, qo6.M0(2131748501, null)));
            arrayList2.add(kl6.b(8200, qo6.M0(2131748500, null)));
            arrayList2.add(kl6.b(4112, qo6.M0(2131748503, null)));
        }
        arrayList2.add(kl6.c(R.drawable.msg2_ask_question, this.f, qo6.M0(2131748495, null)));
        if (zArr[2]) {
            arrayList2.add(kl6.b(32, qo6.N0("LiteOptionsBackground")));
            if (!an.S1()) {
                arrayList2.add(kl6.b(64, qo6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(kl6.b(128, qo6.N0("LiteOptionsSpoiler")));
            if (pxa.e()) {
                arrayList2.add(kl6.b(256, qo6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (pxa.o() < 1) {
                    boolean z = a41.a;
                } else {
                    arrayList2.add(kl6.b(262144, qo6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(kl6.b(32768, qo6.N0("LiteOptionsScale")));
            if (xqd.c()) {
                arrayList2.add(kl6.b(65536, qo6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(kl6.c(R.drawable.msg2_call_earpiece, 512, qo6.M0(2131748496, null)));
        arrayList2.add(kl6.c(R.drawable.msg2_videocall, 1024, qo6.M0(2131748499, null)));
        arrayList2.add(kl6.c(R.drawable.msg2_gif, 2048, qo6.M0(2131748502, null)));
        arrayList2.add(kl6.c(R.drawable.photo_star, 131072, qo6.M0(2131748492, null)));
        arrayList2.add(new kl6(2, 0, 0, 0, ""));
        arrayList2.add(new kl6(5, 0, 0, 1, qo6.M0(2131748485, null)));
        arrayList2.add(new kl6(2, 0, 0, 0, qo6.N0("LiteSmoothTransitionsInfo")));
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
                            kl6 kl6Var = (kl6) arrayList.get(U);
                            int i2 = kl6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                pl6 pl6Var = (pl6) childAt;
                                ImageView imageView = pl6Var.e;
                                ql6 ql6Var = pl6Var.H;
                                int i3 = kl6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    pl6Var.w = z;
                                    if (z) {
                                        pl6Var.c(kl6Var, true);
                                        int h0 = ql6Var.h0(i3);
                                        imageView.clearAnimation();
                                        g19.u(imageView.animate().rotation((h0 < 0 || !ql6Var.n[h0]) ? 0.0f : 180.0f), d93.h, 240L);
                                    }
                                    pl6Var.f.c(il6.e(i3), true);
                                } else {
                                    pl6Var.h.a(il6.e(i3), true);
                                }
                                pl6Var.b(il6.f(), true);
                            } else if (i2 == 1) {
                                ((ol6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || il6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = il6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        il6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        il6.k();
        pn.s();
        ord.t1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
