// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lxa extends ht0 {
    public final /* synthetic */ m0b L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxa(m0b m0bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = m0bVar;
    }

    @Override // ht0
    public final boolean c(ug7 ug7Var) {
        m0b m0bVar = this.L;
        return m0bVar.Q0[(ug7.B0(ug7Var.k) > m0bVar.a1 ? 1 : (ug7.B0(ug7Var.k) == m0bVar.a1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ug7Var.f1()) >= 0;
    }

    @Override // ht0
    public final boolean e(ug7 ug7Var) {
        m0b m0bVar = this.L;
        ArrayList arrayList = m0bVar.E0;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        if (ug7Var != null) {
            char c = ug7.B0(ug7Var.k) == m0bVar.a1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(ug7Var.f1(), ug7Var);
                    if (!ug7Var.s(null, false)) {
                        m0bVar.R0++;
                    }
                    if (m0bVar.p1) {
                        m0bVar.o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        cm.w1(m0bVar.i1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        m0bVar.c0.setVisibility(m0bVar.R0 == 0 ? 0 : 8);
                        t7 t7Var = m0bVar.l0;
                        if (t7Var != null) {
                            t7Var.setVisibility((m0bVar.getClosestTab() == 8 || m0bVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = m0bVar.m0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = m0bVar.n0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = m0bVar.k0;
                        if (t7Var4 != null) {
                            if (m0bVar.getClosestTab() != 8 && m0bVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        m0bVar.o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            cm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        m0bVar.S0 = false;
                        m0bVar.q1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ht0
    public final boolean g(ug7 ug7Var) {
        m0b m0bVar = this.L;
        ArrayList arrayList = m0bVar.E0;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        if (ug7Var != null) {
            char c = ug7.B0(ug7Var.k) == m0bVar.a1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(ug7Var.f1());
                if (!ug7Var.s(null, false)) {
                    m0bVar.R0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    cm.w1(m0bVar.i1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    m0bVar.c0.setVisibility(m0bVar.R0 == 0 ? 0 : 8);
                    t7 t7Var = m0bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((m0bVar.getClosestTab() == 8 || m0bVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = m0bVar.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = m0bVar.n0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = m0bVar.k0;
                    if (t7Var4 != null) {
                        if (m0bVar.getClosestTab() != 8 && m0bVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        t7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        cm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    m0bVar.S0 = false;
                    cm.g3(new cla(this, (byte) 12), 20L);
                } else {
                    m0bVar.o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ht0
    public final int getStartedTrackingX() {
        return this.L.m1;
    }
}
