// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hpa extends ts0 {
    public final /* synthetic */ nsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpa(nsa nsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = nsaVar;
    }

    @Override // ts0
    public final boolean c(xa7 xa7Var) {
        nsa nsaVar = this.H;
        return nsaVar.c1[(xa7.B0(xa7Var.k) > nsaVar.m1 ? 1 : (xa7.B0(xa7Var.k) == nsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.f1()) >= 0;
    }

    @Override // ts0
    public final boolean e(xa7 xa7Var) {
        nsa nsaVar = this.H;
        ArrayList arrayList = nsaVar.Q0;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        if (xa7Var != null) {
            char c = xa7.B0(xa7Var.k) == nsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(xa7Var.f1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
                        nsaVar.d1++;
                    }
                    if (nsaVar.F1) {
                        nsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        bm.w1(nsaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        nsaVar.o0.setVisibility(nsaVar.d1 == 0 ? 0 : 8);
                        t7 t7Var = nsaVar.x0;
                        if (t7Var != null) {
                            t7Var.setVisibility((nsaVar.getClosestTab() == 8 || nsaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = nsaVar.y0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = nsaVar.z0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = nsaVar.w0;
                        if (t7Var4 != null) {
                            if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        nsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        nsaVar.e1 = false;
                        nsaVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ts0
    public final boolean g(xa7 xa7Var) {
        nsa nsaVar = this.H;
        ArrayList arrayList = nsaVar.Q0;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        if (xa7Var != null) {
            char c = xa7.B0(xa7Var.k) == nsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(xa7Var.f1());
                if (!xa7Var.s(null, false)) {
                    nsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(nsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    nsaVar.o0.setVisibility(nsaVar.d1 == 0 ? 0 : 8);
                    t7 t7Var = nsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((nsaVar.getClosestTab() == 8 || nsaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = nsaVar.y0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = nsaVar.z0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = nsaVar.w0;
                    if (t7Var4 != null) {
                        if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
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
                    nsaVar.e1 = false;
                    bm.g3(new wea(this, (byte) 7), 20L);
                } else {
                    nsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ts0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
