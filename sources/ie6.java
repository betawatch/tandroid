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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ie6 extends e {
    public FrameLayout a;
    public ye9 b;
    public pa6 c;
    public cb3 d;
    public e41 e;
    public int f;
    public final fm3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ie6() {
        super(null);
        this.h = new fm3(this, (byte) 23);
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
            if (((ce6) arrayList.get(i2)).e == i) {
                this.b.j1(new ph((Object) this, i2, (byte) 11));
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
        this.simpleActionBar.setTitle(jh6.M0(2131746726, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 3));
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        ye9 ye9Var2 = this.b;
        pa6 pa6Var = new pa6();
        this.c = pa6Var;
        ye9Var2.setLayoutManager(pa6Var);
        ye9 ye9Var3 = this.b;
        cb3 cb3Var = new cb3(this, b);
        this.d = cb3Var;
        ye9Var3.setAdapter(cb3Var);
        this.b.setSectionsDrawBackground(true);
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        this.b.setItemAnimator(he3Var);
        this.a.addView(this.b, b1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new c35((Object) this, (byte) 26));
        this.fragmentView = this.a;
        this.f = am.R1() ? 360864 : 360928;
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ce6(1, 0, 0, 0, null));
        arrayList2.add(new ce6(2, 0, 0, 0, ae6.c() <= 0 ? jh6.M0(2131748598, null) : ae6.c() >= 100 ? jh6.M0(2131748597, null) : jh6.a0(null, null, 2131748599, String.format("%d%%", Integer.valueOf(ae6.c())))));
        arrayList2.add(new ce6(0, 0, 0, 0, jh6.M0(2131748575, null)));
        arrayList2.add(ce6.c(R.drawable.msg2_sticker, 3, jh6.M0(2131748577, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ce6.b(1, jh6.M0(2131748589, null)));
            arrayList2.add(ce6.b(2, jh6.M0(2131748591, null)));
        }
        arrayList2.add(ce6.c(R.drawable.msg2_smile_status, 28700, jh6.M0(2131748582, null)));
        if (zArr[1]) {
            arrayList2.add(ce6.b(16388, jh6.M0(2131748589, null)));
            arrayList2.add(ce6.b(8200, jh6.M0(2131748588, null)));
            arrayList2.add(ce6.b(4112, jh6.M0(2131748591, null)));
        }
        arrayList2.add(ce6.c(R.drawable.msg2_ask_question, this.f, jh6.M0(2131748583, null)));
        if (zArr[2]) {
            arrayList2.add(ce6.b(32, jh6.N0("LiteOptionsBackground")));
            if (!am.R1()) {
                arrayList2.add(ce6.b(64, jh6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ce6.b(128, jh6.N0("LiteOptionsSpoiler")));
            if (uma.e()) {
                arrayList2.add(ce6.b(256, jh6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (uma.o() < 1) {
                    boolean z = o21.a;
                } else {
                    arrayList2.add(ce6.b(262144, jh6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ce6.b(32768, jh6.N0("LiteOptionsScale")));
            if (rvb.c()) {
                arrayList2.add(ce6.b(65536, jh6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ce6.c(R.drawable.msg2_call_earpiece, 512, jh6.M0(2131748584, null)));
        arrayList2.add(ce6.c(R.drawable.msg2_videocall, 1024, jh6.M0(2131748587, null)));
        arrayList2.add(ce6.c(R.drawable.msg2_gif, 2048, jh6.M0(2131748590, null)));
        arrayList2.add(ce6.c(R.drawable.photo_star, 131072, jh6.M0(2131748580, null)));
        arrayList2.add(new ce6(2, 0, 0, 0, ""));
        arrayList2.add(new ce6(5, 0, 0, 1, jh6.M0(2131748573, null)));
        arrayList2.add(new ce6(2, 0, 0, 0, jh6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void e0() {
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= 0) {
                        ArrayList arrayList = this.s;
                        if (S < arrayList.size()) {
                            ce6 ce6Var = (ce6) arrayList.get(S);
                            int i2 = ce6Var.a;
                            if (i2 == 3 || i2 == 4) {
                                he6 he6Var = (he6) childAt;
                                ImageView imageView = he6Var.e;
                                ie6 ie6Var = he6Var.E;
                                int i3 = ce6Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    he6Var.w = z;
                                    if (z) {
                                        he6Var.c(ce6Var, true);
                                        int a0 = ie6Var.a0(i3);
                                        imageView.clearAnimation();
                                        zr8.t(imageView.animate().rotation((a0 < 0 || !ie6Var.n[a0]) ? 0.0f : 180.0f), r63.h, 240L);
                                    }
                                    he6Var.f.c(ae6.e(i3), true);
                                } else {
                                    he6Var.h.a(ae6.e(i3), true);
                                }
                                he6Var.b(ae6.f(), true);
                            } else if (i2 == 1) {
                                ((ge6) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || ae6.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = ae6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ae6.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ae6.k();
        pm.t();
        jwb.u1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
