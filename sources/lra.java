// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lra extends ps0 {
    public final /* synthetic */ kua I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lra(kua kuaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.I = kuaVar;
    }

    @Override // ps0
    public final boolean c(fc7 fc7Var) {
        kua kuaVar = this.I;
        return kuaVar.P0[(fc7.E0(fc7Var.k) > kuaVar.Z0 ? 1 : (fc7.E0(fc7Var.k) == kuaVar.Z0 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fc7Var.i1()) >= 0;
    }

    @Override // ps0
    public final boolean e(fc7 fc7Var) {
        kua kuaVar = this.I;
        ArrayList arrayList = kuaVar.B0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        if (fc7Var != null) {
            char c = fc7.E0(fc7Var.k) == kuaVar.Z0 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(fc7Var.i1(), fc7Var);
                    if (!fc7Var.s(null, false)) {
                        kuaVar.Q0++;
                    }
                    if (kuaVar.o1) {
                        kuaVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        bm.x1(kuaVar.h1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        kuaVar.W.setVisibility(kuaVar.Q0 == 0 ? 0 : 8);
                        t7 t7Var = kuaVar.i0;
                        if (t7Var != null) {
                            t7Var.setVisibility((kuaVar.getClosestTab() == 8 || kuaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = kuaVar.j0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = kuaVar.k0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = kuaVar.h0;
                        if (t7Var4 != null) {
                            if (kuaVar.getClosestTab() != 8 && kuaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        kuaVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            bm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        kuaVar.R0 = false;
                        kuaVar.r1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ps0
    public final boolean g(fc7 fc7Var) {
        kua kuaVar = this.I;
        ArrayList arrayList = kuaVar.B0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        if (fc7Var != null) {
            char c = fc7.E0(fc7Var.k) == kuaVar.Z0 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(fc7Var.i1());
                if (!fc7Var.s(null, false)) {
                    kuaVar.Q0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.x1(kuaVar.h1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    kuaVar.W.setVisibility(kuaVar.Q0 == 0 ? 0 : 8);
                    t7 t7Var = kuaVar.i0;
                    if (t7Var != null) {
                        t7Var.setVisibility((kuaVar.getClosestTab() == 8 || kuaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = kuaVar.j0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = kuaVar.k0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = kuaVar.h0;
                    if (t7Var4 != null) {
                        if (kuaVar.getClosestTab() != 8 && kuaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        t7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        bm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    kuaVar.R0 = false;
                    bm.h3(new jha(this, (byte) 6), 20L);
                } else {
                    kuaVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ps0
    public final int getStartedTrackingX() {
        return this.I.l1;
    }
}
