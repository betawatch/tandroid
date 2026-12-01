// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ala extends vr0 {
    public final /* synthetic */ eoa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ala(eoa eoaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = eoaVar;
    }

    @Override // vr0
    public final boolean c(a87 a87Var) {
        eoa eoaVar = this.H;
        return eoaVar.c1[(a87.B0(a87Var.k) > eoaVar.m1 ? 1 : (a87.B0(a87Var.k) == eoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a87Var.e1()) >= 0;
    }

    @Override // vr0
    public final boolean e(a87 a87Var) {
        eoa eoaVar = this.H;
        ArrayList arrayList = eoaVar.Q0;
        SparseArray[] sparseArrayArr = eoaVar.c1;
        if (a87Var != null) {
            char c = a87.B0(a87Var.k) == eoaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(a87Var.e1(), a87Var);
                    if (!a87Var.s(null, false)) {
                        eoaVar.d1++;
                    }
                    if (eoaVar.F1) {
                        eoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        gl.u1(eoaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        eoaVar.o0.setVisibility(eoaVar.d1 == 0 ? 0 : 8);
                        r7 r7Var = eoaVar.x0;
                        if (r7Var != null) {
                            r7Var.setVisibility((eoaVar.getClosestTab() == 8 || eoaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = eoaVar.y0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = eoaVar.z0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = eoaVar.w0;
                        if (r7Var4 != null) {
                            if (eoaVar.getClosestTab() != 8 && eoaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        eoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            gl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        eoaVar.e1 = false;
                        eoaVar.l1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vr0
    public final boolean g(a87 a87Var) {
        eoa eoaVar = this.H;
        ArrayList arrayList = eoaVar.Q0;
        SparseArray[] sparseArrayArr = eoaVar.c1;
        if (a87Var != null) {
            char c = a87.B0(a87Var.k) == eoaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                sparseArrayArr[c].remove(a87Var.e1());
                if (!a87Var.s(null, false)) {
                    eoaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    gl.u1(eoaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    eoaVar.o0.setVisibility(eoaVar.d1 == 0 ? 0 : 8);
                    r7 r7Var = eoaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((eoaVar.getClosestTab() == 8 || eoaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = eoaVar.y0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = eoaVar.z0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = eoaVar.w0;
                    if (r7Var4 != null) {
                        if (eoaVar.getClosestTab() != 8 && eoaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        r7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        gl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    eoaVar.e1 = false;
                    gl.e3(new w0a(this, (byte) 24), 20L);
                } else {
                    eoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // vr0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
