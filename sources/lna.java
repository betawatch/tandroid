// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lna extends ns0 {
    public final /* synthetic */ oqa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lna(oqa oqaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = oqaVar;
    }

    @Override // ns0
    public final boolean c(k97 k97Var) {
        oqa oqaVar = this.H;
        return oqaVar.c1[(k97.B0(k97Var.k) > oqaVar.m1 ? 1 : (k97.B0(k97Var.k) == oqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(k97Var.f1()) >= 0;
    }

    @Override // ns0
    public final boolean e(k97 k97Var) {
        oqa oqaVar = this.H;
        ArrayList arrayList = oqaVar.Q0;
        SparseArray[] sparseArrayArr = oqaVar.c1;
        if (k97Var != null) {
            char c = k97.B0(k97Var.k) == oqaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(k97Var.f1(), k97Var);
                    if (!k97Var.s(null, false)) {
                        oqaVar.d1++;
                    }
                    if (oqaVar.F1) {
                        oqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        ul.v1(oqaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        oqaVar.o0.setVisibility(oqaVar.d1 == 0 ? 0 : 8);
                        t7 t7Var = oqaVar.x0;
                        if (t7Var != null) {
                            t7Var.setVisibility((oqaVar.getClosestTab() == 8 || oqaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = oqaVar.y0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = oqaVar.z0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = oqaVar.w0;
                        if (t7Var4 != null) {
                            if (oqaVar.getClosestTab() != 8 && oqaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        oqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            ul.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        oqaVar.e1 = false;
                        oqaVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ns0
    public final boolean g(k97 k97Var) {
        oqa oqaVar = this.H;
        ArrayList arrayList = oqaVar.Q0;
        SparseArray[] sparseArrayArr = oqaVar.c1;
        byte b = 0;
        if (k97Var != null) {
            char c = k97.B0(k97Var.k) == oqaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                sparseArrayArr[c].remove(k97Var.f1());
                if (!k97Var.s(null, false)) {
                    oqaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    ul.v1(oqaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    oqaVar.o0.setVisibility(oqaVar.d1 == 0 ? 0 : 8);
                    t7 t7Var = oqaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((oqaVar.getClosestTab() == 8 || oqaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = oqaVar.y0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = oqaVar.z0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = oqaVar.w0;
                    if (t7Var4 != null) {
                        if (oqaVar.getClosestTab() != 8 && oqaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        t7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        ul.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    oqaVar.e1 = false;
                    ul.f3(new kna(this, b), 20L);
                } else {
                    oqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ns0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
