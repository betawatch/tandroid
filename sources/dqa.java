// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dqa extends ft0 {
    public final /* synthetic */ nsa L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqa(nsa nsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = nsaVar;
    }

    @Override // ft0
    public final boolean c(dc7 dc7Var) {
        nsa nsaVar = this.L;
        return nsaVar.S0[(dc7.E0(dc7Var.k) > nsaVar.c1 ? 1 : (dc7.E0(dc7Var.k) == nsaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(dc7Var.j1()) >= 0;
    }

    @Override // ft0
    public final boolean e(dc7 dc7Var) {
        nsa nsaVar = this.L;
        ArrayList arrayList = nsaVar.E0;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        if (dc7Var != null) {
            char c = dc7.E0(dc7Var.k) == nsaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(dc7Var.j1(), dc7Var);
                    if (!dc7Var.s(null, false)) {
                        nsaVar.T0++;
                    }
                    if (nsaVar.r1) {
                        nsaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        nm.x1(nsaVar.k1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        nsaVar.c0.setVisibility(nsaVar.T0 == 0 ? 0 : 8);
                        r7 r7Var = nsaVar.l0;
                        if (r7Var != null) {
                            r7Var.setVisibility((nsaVar.getClosestTab() == 8 || nsaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = nsaVar.m0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = nsaVar.n0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = nsaVar.k0;
                        if (r7Var4 != null) {
                            if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        nsaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        nsaVar.U0 = false;
                        nsaVar.s1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ft0
    public final boolean g(dc7 dc7Var) {
        nsa nsaVar = this.L;
        ArrayList arrayList = nsaVar.E0;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        if (dc7Var != null) {
            char c = dc7.E0(dc7Var.k) == nsaVar.c1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                sparseArrayArr[c].remove(dc7Var.j1());
                if (!dc7Var.s(null, false)) {
                    nsaVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    nm.x1(nsaVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    nsaVar.c0.setVisibility(nsaVar.T0 == 0 ? 0 : 8);
                    r7 r7Var = nsaVar.l0;
                    if (r7Var != null) {
                        r7Var.setVisibility((nsaVar.getClosestTab() == 8 || nsaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = nsaVar.m0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = nsaVar.n0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = nsaVar.k0;
                    if (r7Var4 != null) {
                        if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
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
                    nsaVar.U0 = false;
                    nm.i3(new l8a(this, (byte) 21), 20L);
                } else {
                    nsaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
