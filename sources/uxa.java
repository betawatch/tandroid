// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uxa extends cu0 {
    public final /* synthetic */ t0b L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uxa(t0b t0bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = t0bVar;
    }

    @Override // cu0
    public final boolean c(hh7 hh7Var) {
        t0b t0bVar = this.L;
        return t0bVar.S0[(hh7.E0(hh7Var.k) > t0bVar.c1 ? 1 : (hh7.E0(hh7Var.k) == t0bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(hh7Var.i1()) >= 0;
    }

    @Override // cu0
    public final boolean e(hh7 hh7Var) {
        t0b t0bVar = this.L;
        ArrayList arrayList = t0bVar.E0;
        SparseArray[] sparseArrayArr = t0bVar.S0;
        if (hh7Var != null) {
            char c = hh7.E0(hh7Var.k) == t0bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(hh7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(hh7Var.i1(), hh7Var);
                    if (!hh7Var.s(null, false)) {
                        t0bVar.T0++;
                    }
                    if (t0bVar.r1) {
                        t0bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        an.x1(t0bVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        t0bVar.c0.setVisibility(t0bVar.T0 == 0 ? 0 : 8);
                        t7 t7Var = t0bVar.l0;
                        if (t7Var != null) {
                            t7Var.setVisibility((t0bVar.getClosestTab() == 8 || t0bVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = t0bVar.m0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = t0bVar.n0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = t0bVar.k0;
                        if (t7Var4 != null) {
                            if (t0bVar.getClosestTab() != 8 && t0bVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        t0bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            an.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        t0bVar.U0 = false;
                        t0bVar.r1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // cu0
    public final boolean g(hh7 hh7Var) {
        t0b t0bVar = this.L;
        ArrayList arrayList = t0bVar.E0;
        SparseArray[] sparseArrayArr = t0bVar.S0;
        if (hh7Var != null) {
            char c = hh7.E0(hh7Var.k) == t0bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(hh7Var.i1());
                if (!hh7Var.s(null, false)) {
                    t0bVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    an.x1(t0bVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    t0bVar.c0.setVisibility(t0bVar.T0 == 0 ? 0 : 8);
                    t7 t7Var = t0bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((t0bVar.getClosestTab() == 8 || t0bVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = t0bVar.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = t0bVar.n0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = t0bVar.k0;
                    if (t7Var4 != null) {
                        if (t0bVar.getClosestTab() != 8 && t0bVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        t7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        an.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    t0bVar.U0 = false;
                    an.i3(new xia(this, (byte) 16), 20L);
                } else {
                    t0bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // cu0
    public final int getStartedTrackingX() {
        return this.L.o1;
    }
}
