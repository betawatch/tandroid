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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class je6 extends e {
    public FrameLayout a;
    public hf9 b;
    public ra6 c;
    public eb3 d;
    public e41 e;
    public int f;
    public final gm3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public je6() {
        super(null);
        this.h = new gm3(this, (byte) 23);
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
            if (((de6) arrayList.get(i2)).e == i) {
                this.b.j1(new qh((Object) this, i2, (byte) 11));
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
        arrayList2.add(new de6(1, 0, 0, 0, null));
        arrayList2.add(new de6(2, 0, 0, 0, be6.c() <= 0 ? kh6.M0(2131748606, null) : be6.c() >= 100 ? kh6.M0(2131748605, null) : kh6.a0(null, null, 2131748607, String.format("%d%%", Integer.valueOf(be6.c())))));
        arrayList2.add(new de6(0, 0, 0, 0, kh6.M0(2131748583, null)));
        arrayList2.add(de6.c(R.drawable.msg2_sticker, 3, kh6.M0(2131748585, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(de6.b(1, kh6.M0(2131748597, null)));
            arrayList2.add(de6.b(2, kh6.M0(2131748599, null)));
        }
        arrayList2.add(de6.c(R.drawable.msg2_smile_status, 28700, kh6.M0(2131748590, null)));
        if (zArr[1]) {
            arrayList2.add(de6.b(16388, kh6.M0(2131748597, null)));
            arrayList2.add(de6.b(8200, kh6.M0(2131748596, null)));
            arrayList2.add(de6.b(4112, kh6.M0(2131748599, null)));
        }
        arrayList2.add(de6.c(R.drawable.msg2_ask_question, this.f, kh6.M0(2131748591, null)));
        if (zArr[2]) {
            arrayList2.add(de6.b(32, kh6.N0("LiteOptionsBackground")));
            if (!bm.R1()) {
                arrayList2.add(de6.b(64, kh6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(de6.b(128, kh6.N0("LiteOptionsSpoiler")));
            if (bna.e()) {
                arrayList2.add(de6.b(256, kh6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (bna.o() < 1) {
                    boolean z = o21.a;
                } else {
                    arrayList2.add(de6.b(262144, kh6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(de6.b(32768, kh6.N0("LiteOptionsScale")));
            if (vvb.c()) {
                arrayList2.add(de6.b(65536, kh6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(de6.c(R.drawable.msg2_call_earpiece, 512, kh6.M0(2131748592, null)));
        arrayList2.add(de6.c(R.drawable.msg2_videocall, 1024, kh6.M0(2131748595, null)));
        arrayList2.add(de6.c(R.drawable.msg2_gif, 2048, kh6.M0(2131748598, null)));
        arrayList2.add(de6.c(R.drawable.photo_star, 131072, kh6.M0(2131748588, null)));
        arrayList2.add(new de6(2, 0, 0, 0, ""));
        arrayList2.add(new de6(5, 0, 0, 1, kh6.M0(2131748581, null)));
        arrayList2.add(new de6(2, 0, 0, 0, kh6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(kh6.M0(2131746734, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 3));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        hf9 hf9Var2 = this.b;
        ra6 ra6Var = new ra6();
        this.c = ra6Var;
        hf9Var2.setLayoutManager(ra6Var);
        hf9 hf9Var3 = this.b;
        eb3 eb3Var = new eb3(this, b);
        this.d = eb3Var;
        hf9Var3.setAdapter(eb3Var);
        this.b.setSectionsDrawBackground(true);
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.b.setItemAnimator(je3Var);
        this.a.addView(this.b, k1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new c35((Object) this, (byte) 26));
        this.fragmentView = this.a;
        this.f = bm.R1() ? 360864 : 360928;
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
                            de6 de6Var = (de6) arrayList.get(S);
                            int i2 = de6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                ie6 ie6Var = (ie6) childAt;
                                ImageView imageView = ie6Var.e;
                                je6 je6Var = ie6Var.E;
                                int i3 = de6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    ie6Var.w = z;
                                    if (z) {
                                        ie6Var.c(de6Var, true);
                                        int Z = je6Var.Z(i3);
                                        imageView.clearAnimation();
                                        js8.t(imageView.animate().rotation((Z < 0 || !je6Var.n[Z]) ? 0.0f : 180.0f), t63.h, 240L);
                                    }
                                    ie6Var.f.c(be6.e(i3), true);
                                } else {
                                    ie6Var.h.a(be6.e(i3), true);
                                }
                                ie6Var.b(be6.f(), true);
                            } else if (i2 == 1) {
                                ((he6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || be6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = be6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        be6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        be6.k();
        qm.t();
        nwb.u1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
