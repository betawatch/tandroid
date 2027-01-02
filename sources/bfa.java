// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bfa extends rs0 {
    public final /* synthetic */ yga L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bfa(yga ygaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = ygaVar;
    }

    @Override // rs0
    public final boolean c(n57 n57Var) {
        yga ygaVar = this.L;
        return ygaVar.S0[(n57.E0(n57Var.k) > ygaVar.c1 ? 1 : (n57.E0(n57Var.k) == ygaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(n57Var.j1()) >= 0;
    }

    @Override // rs0
    public final boolean e(n57 n57Var) {
        yga ygaVar = this.L;
        ArrayList arrayList = ygaVar.E0;
        SparseArray[] sparseArrayArr = ygaVar.S0;
        if (n57Var != null) {
            char c = n57.E0(n57Var.k) == ygaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(n57Var.j1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(n57Var.j1(), n57Var);
                    if (!n57Var.s(false, null)) {
                        ygaVar.T0++;
                    }
                    if (ygaVar.r1) {
                        ygaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        pm.x1(ygaVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        ygaVar.c0.setVisibility(ygaVar.T0 == 0 ? 0 : 8);
                        t7 t7Var = ygaVar.l0;
                        if (t7Var != null) {
                            t7Var.setVisibility((ygaVar.getClosestTab() == 8 || ygaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = ygaVar.m0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = ygaVar.n0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = ygaVar.k0;
                        if (t7Var4 != null) {
                            if (ygaVar.getClosestTab() != 8 && ygaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        ygaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        ygaVar.U0 = false;
                        ygaVar.s1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // rs0
    public final boolean g(n57 n57Var) {
        yga ygaVar = this.L;
        ArrayList arrayList = ygaVar.E0;
        SparseArray[] sparseArrayArr = ygaVar.S0;
        if (n57Var != null) {
            char c = n57.E0(n57Var.k) == ygaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(n57Var.j1()) >= 0) {
                sparseArrayArr[c].remove(n57Var.j1());
                if (!n57Var.s(false, null)) {
                    ygaVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    pm.x1(ygaVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    ygaVar.c0.setVisibility(ygaVar.T0 == 0 ? 0 : 8);
                    t7 t7Var = ygaVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((ygaVar.getClosestTab() == 8 || ygaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = ygaVar.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = ygaVar.n0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = ygaVar.k0;
                    if (t7Var4 != null) {
                        if (ygaVar.getClosestTab() != 8 && ygaVar.getClosestTab() != 13) {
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
                    ygaVar.U0 = false;
                    pm.i3(new j1a(this, (byte) 17), 20L);
                } else {
                    ygaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // rs0
    public final int getStartedTrackingX() {
        return this.L.o1;
    }
}
