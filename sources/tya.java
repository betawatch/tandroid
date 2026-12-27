// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tya extends cu0 {
    public final /* synthetic */ s1b L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tya(s1b s1bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = s1bVar;
    }

    @Override // cu0
    public final boolean c(vh7 vh7Var) {
        s1b s1bVar = this.L;
        return s1bVar.S0[(vh7.E0(vh7Var.k) > s1bVar.c1 ? 1 : (vh7.E0(vh7Var.k) == s1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(vh7Var.i1()) >= 0;
    }

    @Override // cu0
    public final boolean e(vh7 vh7Var) {
        s1b s1bVar = this.L;
        ArrayList arrayList = s1bVar.E0;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        if (vh7Var != null) {
            char c = vh7.E0(vh7Var.k) == s1bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(vh7Var.i1(), vh7Var);
                    if (!vh7Var.s(null, false)) {
                        s1bVar.T0++;
                    }
                    if (s1bVar.r1) {
                        s1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        an.x1(s1bVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        s1bVar.c0.setVisibility(s1bVar.T0 == 0 ? 0 : 8);
                        t7 t7Var = s1bVar.l0;
                        if (t7Var != null) {
                            t7Var.setVisibility((s1bVar.getClosestTab() == 8 || s1bVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = s1bVar.m0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = s1bVar.n0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = s1bVar.k0;
                        if (t7Var4 != null) {
                            if (s1bVar.getClosestTab() != 8 && s1bVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        s1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        s1bVar.U0 = false;
                        s1bVar.r1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // cu0
    public final boolean g(vh7 vh7Var) {
        s1b s1bVar = this.L;
        ArrayList arrayList = s1bVar.E0;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        if (vh7Var != null) {
            char c = vh7.E0(vh7Var.k) == s1bVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(vh7Var.i1());
                if (!vh7Var.s(null, false)) {
                    s1bVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    an.x1(s1bVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    s1bVar.c0.setVisibility(s1bVar.T0 == 0 ? 0 : 8);
                    t7 t7Var = s1bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((s1bVar.getClosestTab() == 8 || s1bVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = s1bVar.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = s1bVar.n0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = s1bVar.k0;
                    if (t7Var4 != null) {
                        if (s1bVar.getClosestTab() != 8 && s1bVar.getClosestTab() != 13) {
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
                    s1bVar.U0 = false;
                    an.i3(new yja(this, (byte) 16), 20L);
                } else {
                    s1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
