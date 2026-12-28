// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class koa extends ft0 {
    public final /* synthetic */ uqa L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public koa(uqa uqaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = uqaVar;
    }

    @Override // ft0
    public final boolean c(xa7 xa7Var) {
        uqa uqaVar = this.L;
        return uqaVar.S0[(xa7.E0(xa7Var.k) > uqaVar.c1 ? 1 : (xa7.E0(xa7Var.k) == uqaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.j1()) >= 0;
    }

    @Override // ft0
    public final boolean e(xa7 xa7Var) {
        uqa uqaVar = this.L;
        ArrayList arrayList = uqaVar.E0;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        if (xa7Var != null) {
            char c = xa7.E0(xa7Var.k) == uqaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(xa7Var.j1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
                        uqaVar.T0++;
                    }
                    if (uqaVar.r1) {
                        uqaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        nm.x1(uqaVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        uqaVar.c0.setVisibility(uqaVar.T0 == 0 ? 0 : 8);
                        r7 r7Var = uqaVar.l0;
                        if (r7Var != null) {
                            r7Var.setVisibility((uqaVar.getClosestTab() == 8 || uqaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = uqaVar.m0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = uqaVar.n0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = uqaVar.k0;
                        if (r7Var4 != null) {
                            if (uqaVar.getClosestTab() != 8 && uqaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        uqaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            nm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        uqaVar.U0 = false;
                        uqaVar.s1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ft0
    public final boolean g(xa7 xa7Var) {
        uqa uqaVar = this.L;
        ArrayList arrayList = uqaVar.E0;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        if (xa7Var != null) {
            char c = xa7.E0(xa7Var.k) == uqaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                sparseArrayArr[c].remove(xa7Var.j1());
                if (!xa7Var.s(null, false)) {
                    uqaVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    nm.x1(uqaVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    uqaVar.c0.setVisibility(uqaVar.T0 == 0 ? 0 : 8);
                    r7 r7Var = uqaVar.l0;
                    if (r7Var != null) {
                        r7Var.setVisibility((uqaVar.getClosestTab() == 8 || uqaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = uqaVar.m0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = uqaVar.n0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = uqaVar.k0;
                    if (r7Var4 != null) {
                        if (uqaVar.getClosestTab() != 8 && uqaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        r7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        nm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    uqaVar.U0 = false;
                    nm.i3(new i7a(this, (byte) 19), 20L);
                } else {
                    uqaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ft0
    public final int getStartedTrackingX() {
        return this.L.o1;
    }
}
