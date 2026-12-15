// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class npa extends ts0 {
    public final /* synthetic */ tsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npa(tsa tsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = tsaVar;
    }

    @Override // ts0
    public final boolean c(db7 db7Var) {
        tsa tsaVar = this.H;
        return tsaVar.c1[(db7.B0(db7Var.k) > tsaVar.m1 ? 1 : (db7.B0(db7Var.k) == tsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(db7Var.f1()) >= 0;
    }

    @Override // ts0
    public final boolean e(db7 db7Var) {
        tsa tsaVar = this.H;
        ArrayList arrayList = tsaVar.Q0;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        if (db7Var != null) {
            char c = db7.B0(db7Var.k) == tsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(db7Var.f1(), db7Var);
                    if (!db7Var.s(null, false)) {
                        tsaVar.d1++;
                    }
                    if (tsaVar.F1) {
                        tsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        bm.w1(tsaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        tsaVar.o0.setVisibility(tsaVar.d1 == 0 ? 0 : 8);
                        t7 t7Var = tsaVar.x0;
                        if (t7Var != null) {
                            t7Var.setVisibility((tsaVar.getClosestTab() == 8 || tsaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        t7 t7Var2 = tsaVar.y0;
                        if (t7Var2 != null) {
                            t7Var2.setVisibility(8);
                        }
                        t7 t7Var3 = tsaVar.z0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = tsaVar.w0;
                        if (t7Var4 != null) {
                            if (tsaVar.getClosestTab() != 8 && tsaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            t7Var4.setVisibility(i);
                        }
                        tsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        tsaVar.e1 = false;
                        tsaVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ts0
    public final boolean g(db7 db7Var) {
        tsa tsaVar = this.H;
        ArrayList arrayList = tsaVar.Q0;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        if (db7Var != null) {
            char c = db7.B0(db7Var.k) == tsaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(db7Var.f1());
                if (!db7Var.s(null, false)) {
                    tsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(tsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    byte b = 8;
                    tsaVar.o0.setVisibility(tsaVar.d1 == 0 ? 0 : 8);
                    t7 t7Var = tsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((tsaVar.getClosestTab() == 8 || tsaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    t7 t7Var2 = tsaVar.y0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    t7 t7Var3 = tsaVar.z0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = tsaVar.w0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility((tsaVar.getClosestTab() == 8 || tsaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        View view = (View) arrayList.get(i);
                        bm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    tsaVar.e1 = false;
                    bm.g3(new bfa(this, b), 20L);
                } else {
                    tsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
