// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pla extends hs0 {
    public final /* synthetic */ toa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pla(toa toaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = toaVar;
    }

    @Override // hs0
    public final boolean c(s87 s87Var) {
        toa toaVar = this.H;
        return toaVar.c1[(s87.B0(s87Var.k) > toaVar.m1 ? 1 : (s87.B0(s87Var.k) == toaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s87Var.e1()) >= 0;
    }

    @Override // hs0
    public final boolean e(s87 s87Var) {
        toa toaVar = this.H;
        ArrayList arrayList = toaVar.Q0;
        SparseArray[] sparseArrayArr = toaVar.c1;
        if (s87Var != null) {
            char c = s87.B0(s87Var.k) == toaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(s87Var.e1(), s87Var);
                    if (!s87Var.s(null, false)) {
                        toaVar.d1++;
                    }
                    if (toaVar.F1) {
                        toaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        ol.u1(toaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        toaVar.o0.setVisibility(toaVar.d1 == 0 ? 0 : 8);
                        r7 r7Var = toaVar.x0;
                        if (r7Var != null) {
                            r7Var.setVisibility((toaVar.getClosestTab() == 8 || toaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = toaVar.y0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = toaVar.z0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = toaVar.w0;
                        if (r7Var4 != null) {
                            if (toaVar.getClosestTab() != 8 && toaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        toaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            ol.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        toaVar.e1 = false;
                        toaVar.l1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hs0
    public final boolean g(s87 s87Var) {
        toa toaVar = this.H;
        ArrayList arrayList = toaVar.Q0;
        SparseArray[] sparseArrayArr = toaVar.c1;
        if (s87Var != null) {
            char c = s87.B0(s87Var.k) == toaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                sparseArrayArr[c].remove(s87Var.e1());
                if (!s87Var.s(null, false)) {
                    toaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    ol.u1(toaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    toaVar.o0.setVisibility(toaVar.d1 == 0 ? 0 : 8);
                    r7 r7Var = toaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((toaVar.getClosestTab() == 8 || toaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = toaVar.y0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = toaVar.z0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = toaVar.w0;
                    if (r7Var4 != null) {
                        if (toaVar.getClosestTab() != 8 && toaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        r7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        ol.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    toaVar.e1 = false;
                    ol.e3(new e1a(this, (byte) 25), 20L);
                } else {
                    toaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // hs0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
