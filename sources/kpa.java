// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kpa extends ts0 {
    public final /* synthetic */ qsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kpa(qsa qsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = qsaVar;
    }

    @Override // ts0
    public final boolean c(ab7 ab7Var) {
        qsa qsaVar = this.H;
        return qsaVar.c1[(ab7.B0(ab7Var.k) > qsaVar.m1 ? 1 : (ab7.B0(ab7Var.k) == qsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ab7Var.f1()) >= 0;
    }

    @Override // ts0
    public final boolean e(ab7 ab7Var) {
        qsa qsaVar = this.H;
        ArrayList arrayList = qsaVar.Q0;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        if (ab7Var != null) {
            char c = ab7.B0(ab7Var.k) == qsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(ab7Var.f1(), ab7Var);
                    if (!ab7Var.s(null, false)) {
                        qsaVar.d1++;
                    }
                    if (qsaVar.F1) {
                        qsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        bm.w1(qsaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        qsaVar.o0.setVisibility(qsaVar.d1 == 0 ? 0 : 8);
                        t7 t7Var = qsaVar.x0;
                        if (t7Var != null) {
                            t7Var.setVisibility((qsaVar.getClosestTab() == 8 || qsaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = qsaVar.y0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = qsaVar.z0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = qsaVar.w0;
                        if (t7Var4 != null) {
                            if (qsaVar.getClosestTab() != 8 && qsaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        qsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        qsaVar.e1 = false;
                        qsaVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ts0
    public final boolean g(ab7 ab7Var) {
        qsa qsaVar = this.H;
        ArrayList arrayList = qsaVar.Q0;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        if (ab7Var != null) {
            char c = ab7.B0(ab7Var.k) == qsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(ab7Var.f1());
                if (!ab7Var.s(null, false)) {
                    qsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(qsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    qsaVar.o0.setVisibility(qsaVar.d1 == 0 ? 0 : 8);
                    t7 t7Var = qsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((qsaVar.getClosestTab() == 8 || qsaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = qsaVar.y0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = qsaVar.z0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = qsaVar.w0;
                    if (t7Var4 != null) {
                        if (qsaVar.getClosestTab() != 8 && qsaVar.getClosestTab() != 13) {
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
                    qsaVar.e1 = false;
                    bm.g3(new zea(this, (byte) 7), 20L);
                } else {
                    qsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
