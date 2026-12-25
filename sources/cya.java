// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cya extends gu0 {
    public final /* synthetic */ a1b L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cya(a1b a1bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = a1bVar;
    }

    @Override // gu0
    public final boolean c(qh7 qh7Var) {
        a1b a1bVar = this.L;
        return a1bVar.S0[(qh7.E0(qh7Var.k) > a1bVar.c1 ? 1 : (qh7.E0(qh7Var.k) == a1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(qh7Var.i1()) >= 0;
    }

    @Override // gu0
    public final boolean e(qh7 qh7Var) {
        a1b a1bVar = this.L;
        ArrayList arrayList = a1bVar.E0;
        SparseArray[] sparseArrayArr = a1bVar.S0;
        if (qh7Var != null) {
            char c = qh7.E0(qh7Var.k) == a1bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(qh7Var.i1(), qh7Var);
                    if (!qh7Var.s(null, false)) {
                        a1bVar.T0++;
                    }
                    if (a1bVar.r1) {
                        a1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        cn.x1(a1bVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        a1bVar.c0.setVisibility(a1bVar.T0 == 0 ? 0 : 8);
                        t7 t7Var = a1bVar.l0;
                        if (t7Var != null) {
                            t7Var.setVisibility((a1bVar.getClosestTab() == 8 || a1bVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = a1bVar.m0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = a1bVar.n0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = a1bVar.k0;
                        if (t7Var4 != null) {
                            if (a1bVar.getClosestTab() != 8 && a1bVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        a1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        a1bVar.U0 = false;
                        a1bVar.r1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // gu0
    public final boolean g(qh7 qh7Var) {
        a1b a1bVar = this.L;
        ArrayList arrayList = a1bVar.E0;
        SparseArray[] sparseArrayArr = a1bVar.S0;
        if (qh7Var != null) {
            char c = qh7.E0(qh7Var.k) == a1bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(qh7Var.i1());
                if (!qh7Var.s(null, false)) {
                    a1bVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    cn.x1(a1bVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    a1bVar.c0.setVisibility(a1bVar.T0 == 0 ? 0 : 8);
                    t7 t7Var = a1bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((a1bVar.getClosestTab() == 8 || a1bVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = a1bVar.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = a1bVar.n0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = a1bVar.k0;
                    if (t7Var4 != null) {
                        if (a1bVar.getClosestTab() != 8 && a1bVar.getClosestTab() != 13) {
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
                    a1bVar.U0 = false;
                    cn.h3(new kia(this, (byte) 18), 20L);
                } else {
                    a1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // gu0
    public final int getStartedTrackingX() {
        return this.L.o1;
    }
}
