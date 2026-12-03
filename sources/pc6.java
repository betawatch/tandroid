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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pc6 extends e {
    public FrameLayout a;
    public mc9 b;
    public w86 c;
    public va3 d;
    public u31 e;
    public int f;
    public final xl3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public pc6() {
        super(null);
        this.h = new xl3(this, (byte) 23);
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
            if (((jc6) arrayList.get(i2)).e == i) {
                this.b.j1(new eh((Object) this, i2, (byte) 11));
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
        arrayList2.add(new jc6(1, 0, 0, 0, null));
        arrayList2.add(new jc6(2, 0, 0, 0, hc6.c() <= 0 ? qf6.M0(2131748614, null) : hc6.c() >= 100 ? qf6.M0(2131748613, null) : qf6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(hc6.c())))));
        arrayList2.add(new jc6(0, 0, 0, 0, qf6.M0(2131748591, null)));
        arrayList2.add(jc6.c(R.drawable.msg2_sticker, 3, qf6.M0(2131748593, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(jc6.b(1, qf6.M0(2131748605, null)));
            arrayList2.add(jc6.b(2, qf6.M0(2131748607, null)));
        }
        arrayList2.add(jc6.c(R.drawable.msg2_smile_status, 28700, qf6.M0(2131748598, null)));
        if (zArr[1]) {
            arrayList2.add(jc6.b(16388, qf6.M0(2131748605, null)));
            arrayList2.add(jc6.b(8200, qf6.M0(2131748604, null)));
            arrayList2.add(jc6.b(4112, qf6.M0(2131748607, null)));
        }
        arrayList2.add(jc6.c(R.drawable.msg2_ask_question, this.f, qf6.M0(2131748599, null)));
        if (zArr[2]) {
            arrayList2.add(jc6.b(32, qf6.N0("LiteOptionsBackground")));
            if (!pl.Q1()) {
                arrayList2.add(jc6.b(64, qf6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(jc6.b(128, qf6.N0("LiteOptionsSpoiler")));
            if (mka.o() < 1) {
                boolean z = e21.a;
            } else {
                arrayList2.add(jc6.b(256, qf6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (mka.o() < 1) {
                    boolean z2 = e21.a;
                } else {
                    arrayList2.add(jc6.b(262144, qf6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(jc6.b(32768, qf6.N0("LiteOptionsScale")));
            if (ftb.c()) {
                arrayList2.add(jc6.b(65536, qf6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(jc6.c(R.drawable.msg2_call_earpiece, 512, qf6.M0(2131748600, null)));
        arrayList2.add(jc6.c(R.drawable.msg2_videocall, 1024, qf6.M0(2131748603, null)));
        arrayList2.add(jc6.c(R.drawable.msg2_gif, 2048, qf6.M0(2131748606, null)));
        arrayList2.add(jc6.c(R.drawable.photo_star, 131072, qf6.M0(2131748596, null)));
        arrayList2.add(new jc6(2, 0, 0, 0, ""));
        arrayList2.add(new jc6(5, 0, 0, 1, qf6.M0(2131748589, null)));
        arrayList2.add(new jc6(2, 0, 0, 0, qf6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qf6.M0(2131746782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 3));
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        mc9 mc9Var2 = this.b;
        w86 w86Var = new w86();
        this.c = w86Var;
        mc9Var2.setLayoutManager(w86Var);
        mc9 mc9Var3 = this.b;
        va3 va3Var = new va3(this, b);
        this.d = va3Var;
        mc9Var3.setAdapter(va3Var);
        this.b.setSectionsDrawBackground(true);
        zd3 zd3Var = new zd3();
        zd3Var.n(350L);
        zd3Var.o(k63.h);
        zd3Var.C = false;
        zd3Var.m = false;
        this.b.setItemAnimator(zd3Var);
        this.a.addView(this.b, sye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new p35((Object) this, (byte) 25));
        this.fragmentView = this.a;
        this.f = pl.Q1() ? 360864 : 360928;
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
                            jc6 jc6Var = (jc6) arrayList.get(S);
                            int i2 = jc6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                oc6 oc6Var = (oc6) childAt;
                                ImageView imageView = oc6Var.e;
                                pc6 pc6Var = oc6Var.E;
                                int i3 = jc6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    oc6Var.w = z;
                                    if (z) {
                                        oc6Var.c(jc6Var, true);
                                        int Z = pc6Var.Z(i3);
                                        imageView.clearAnimation();
                                        op8.t(imageView.animate().rotation((Z < 0 || !pc6Var.n[Z]) ? 0.0f : 180.0f), k63.h, 240L);
                                    }
                                    oc6Var.f.c(hc6.e(i3), true);
                                } else {
                                    oc6Var.h.a(hc6.e(i3), true);
                                }
                                oc6Var.b(hc6.f(), true);
                            } else if (i2 == 1) {
                                ((nc6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || hc6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = hc6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        hc6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hc6.k();
        em.t();
        wtb.s1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
