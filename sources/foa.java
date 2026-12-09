// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class foa extends ss0 {
    public final /* synthetic */ kra H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public foa(kra kraVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = kraVar;
    }

    @Override // ss0
    public final boolean c(pa7 pa7Var) {
        kra kraVar = this.H;
        return kraVar.c1[(pa7.B0(pa7Var.k) > kraVar.m1 ? 1 : (pa7.B0(pa7Var.k) == kraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(pa7Var.f1()) >= 0;
    }

    @Override // ss0
    public final boolean e(pa7 pa7Var) {
        kra kraVar = this.H;
        ArrayList arrayList = kraVar.Q0;
        SparseArray[] sparseArrayArr = kraVar.c1;
        if (pa7Var != null) {
            char c = pa7.B0(pa7Var.k) == kraVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(pa7Var.f1(), pa7Var);
                    if (!pa7Var.s(null, false)) {
                        kraVar.d1++;
                    }
                    if (kraVar.F1) {
                        kraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        bm.w1(kraVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        kraVar.o0.setVisibility(kraVar.d1 == 0 ? 0 : 8);
                        t7 t7Var = kraVar.x0;
                        if (t7Var != null) {
                            t7Var.setVisibility((kraVar.getClosestTab() == 8 || kraVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = kraVar.y0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = kraVar.z0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = kraVar.w0;
                        if (t7Var4 != null) {
                            if (kraVar.getClosestTab() != 8 && kraVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        kraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        kraVar.e1 = false;
                        kraVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ss0
    public final boolean g(pa7 pa7Var) {
        kra kraVar = this.H;
        ArrayList arrayList = kraVar.Q0;
        SparseArray[] sparseArrayArr = kraVar.c1;
        if (pa7Var != null) {
            char c = pa7.B0(pa7Var.k) == kraVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(pa7Var.f1());
                if (!pa7Var.s(null, false)) {
                    kraVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(kraVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    kraVar.o0.setVisibility(kraVar.d1 == 0 ? 0 : 8);
                    t7 t7Var = kraVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((kraVar.getClosestTab() == 8 || kraVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = kraVar.y0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = kraVar.z0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = kraVar.w0;
                    if (t7Var4 != null) {
                        if (kraVar.getClosestTab() != 8 && kraVar.getClosestTab() != 13) {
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
                    kraVar.e1 = false;
                    bm.g3(new jea(this, (byte) 6), 20L);
                } else {
                    kraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // ss0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
