// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cza extends hu0 {
    public final /* synthetic */ a2b L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cza(a2b a2bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = a2bVar;
    }

    @Override // hu0
    public final boolean c(fi7 fi7Var) {
        a2b a2bVar = this.L;
        return a2bVar.S0[(fi7.E0(fi7Var.k) > a2bVar.c1 ? 1 : (fi7.E0(fi7Var.k) == a2bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fi7Var.i1()) >= 0;
    }

    @Override // hu0
    public final boolean e(fi7 fi7Var) {
        a2b a2bVar = this.L;
        ArrayList arrayList = a2bVar.E0;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        if (fi7Var != null) {
            char c = fi7.E0(fi7Var.k) == a2bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(fi7Var.i1(), fi7Var);
                    if (!fi7Var.s(null, false)) {
                        a2bVar.T0++;
                    }
                    if (a2bVar.r1) {
                        a2bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        cn.x1(a2bVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        a2bVar.c0.setVisibility(a2bVar.T0 == 0 ? 0 : 8);
                        t7 t7Var = a2bVar.l0;
                        if (t7Var != null) {
                            t7Var.setVisibility((a2bVar.getClosestTab() == 8 || a2bVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = a2bVar.m0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = a2bVar.n0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = a2bVar.k0;
                        if (t7Var4 != null) {
                            if (a2bVar.getClosestTab() != 8 && a2bVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        a2bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            cn.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        a2bVar.U0 = false;
                        a2bVar.r1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hu0
    public final boolean g(fi7 fi7Var) {
        a2b a2bVar = this.L;
        ArrayList arrayList = a2bVar.E0;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        if (fi7Var != null) {
            char c = fi7.E0(fi7Var.k) == a2bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(fi7Var.i1());
                if (!fi7Var.s(null, false)) {
                    a2bVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    cn.x1(a2bVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    a2bVar.c0.setVisibility(a2bVar.T0 == 0 ? 0 : 8);
                    t7 t7Var = a2bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((a2bVar.getClosestTab() == 8 || a2bVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = a2bVar.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = a2bVar.n0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = a2bVar.k0;
                    if (t7Var4 != null) {
                        if (a2bVar.getClosestTab() != 8 && a2bVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        t7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        cn.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    a2bVar.U0 = false;
                    cn.h3(new fka(this, (byte) 16), 20L);
                } else {
                    a2bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // hu0
    public final int getStartedTrackingX() {
        return this.L.o1;
    }
}
