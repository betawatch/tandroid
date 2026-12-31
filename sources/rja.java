// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rja extends us0 {
    public final /* synthetic */ tla L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rja(tla tlaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = tlaVar;
    }

    @Override // us0
    public final boolean c(z77 z77Var) {
        tla tlaVar = this.L;
        return tlaVar.S0[(z77.E0(z77Var.k) > tlaVar.c1 ? 1 : (z77.E0(z77Var.k) == tlaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.j1()) >= 0;
    }

    @Override // us0
    public final boolean e(z77 z77Var) {
        tla tlaVar = this.L;
        ArrayList arrayList = tlaVar.E0;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        if (z77Var != null) {
            char c = z77.E0(z77Var.k) == tlaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(z77Var.j1(), z77Var);
                    if (!z77Var.s(false, null)) {
                        tlaVar.T0++;
                    }
                    if (tlaVar.r1) {
                        tlaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        pm.x1(tlaVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        tlaVar.c0.setVisibility(tlaVar.T0 == 0 ? 0 : 8);
                        t7 t7Var = tlaVar.l0;
                        if (t7Var != null) {
                            t7Var.setVisibility((tlaVar.getClosestTab() == 8 || tlaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = tlaVar.m0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = tlaVar.n0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = tlaVar.k0;
                        if (t7Var4 != null) {
                            if (tlaVar.getClosestTab() != 8 && tlaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        tlaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            pm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        tlaVar.U0 = false;
                        tlaVar.s1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // us0
    public final boolean g(z77 z77Var) {
        tla tlaVar = this.L;
        ArrayList arrayList = tlaVar.E0;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        if (z77Var != null) {
            char c = z77.E0(z77Var.k) == tlaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                sparseArrayArr[c].remove(z77Var.j1());
                if (!z77Var.s(false, null)) {
                    tlaVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    pm.x1(tlaVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    tlaVar.c0.setVisibility(tlaVar.T0 == 0 ? 0 : 8);
                    t7 t7Var = tlaVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((tlaVar.getClosestTab() == 8 || tlaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = tlaVar.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = tlaVar.n0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = tlaVar.k0;
                    if (t7Var4 != null) {
                        if (tlaVar.getClosestTab() != 8 && tlaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        t7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        pm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    tlaVar.U0 = false;
                    pm.i3(new d5a(this, (byte) 18), 20L);
                } else {
                    tlaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // us0
    public final int getStartedTrackingX() {
        return this.L.o1;
    }
}
