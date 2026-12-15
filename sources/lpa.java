// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lpa extends ts0 {
    public final /* synthetic */ rsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpa(rsa rsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = rsaVar;
    }

    @Override // ts0
    public final boolean c(bb7 bb7Var) {
        rsa rsaVar = this.H;
        return rsaVar.c1[(bb7.B0(bb7Var.k) > rsaVar.m1 ? 1 : (bb7.B0(bb7Var.k) == rsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(bb7Var.f1()) >= 0;
    }

    @Override // ts0
    public final boolean e(bb7 bb7Var) {
        rsa rsaVar = this.H;
        ArrayList arrayList = rsaVar.Q0;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        if (bb7Var != null) {
            char c = bb7.B0(bb7Var.k) == rsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(bb7Var.f1(), bb7Var);
                    if (!bb7Var.s(null, false)) {
                        rsaVar.d1++;
                    }
                    if (rsaVar.F1) {
                        rsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        bm.w1(rsaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        rsaVar.o0.setVisibility(rsaVar.d1 == 0 ? 0 : 8);
                        t7 t7Var = rsaVar.x0;
                        if (t7Var != null) {
                            t7Var.setVisibility((rsaVar.getClosestTab() == 8 || rsaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = rsaVar.y0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = rsaVar.z0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = rsaVar.w0;
                        if (t7Var4 != null) {
                            if (rsaVar.getClosestTab() != 8 && rsaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        rsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        rsaVar.e1 = false;
                        rsaVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ts0
    public final boolean g(bb7 bb7Var) {
        rsa rsaVar = this.H;
        ArrayList arrayList = rsaVar.Q0;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        if (bb7Var != null) {
            char c = bb7.B0(bb7Var.k) == rsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(bb7Var.f1());
                if (!bb7Var.s(null, false)) {
                    rsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(rsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    rsaVar.o0.setVisibility(rsaVar.d1 == 0 ? 0 : 8);
                    t7 t7Var = rsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((rsaVar.getClosestTab() == 8 || rsaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = rsaVar.y0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = rsaVar.z0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = rsaVar.w0;
                    if (t7Var4 != null) {
                        if (rsaVar.getClosestTab() != 8 && rsaVar.getClosestTab() != 13) {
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
                    rsaVar.e1 = false;
                    bm.g3(new afa(this, (byte) 7), 20L);
                } else {
                    rsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
