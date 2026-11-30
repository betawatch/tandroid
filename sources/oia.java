// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oia extends kr0 {
    public final /* synthetic */ sla H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oia(sla slaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = slaVar;
    }

    @Override // kr0
    public final boolean c(y57 y57Var) {
        sla slaVar = this.H;
        return slaVar.c1[(y57.B0(y57Var.k) > slaVar.m1 ? 1 : (y57.B0(y57Var.k) == slaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(y57Var.e1()) >= 0;
    }

    @Override // kr0
    public final boolean e(y57 y57Var) {
        sla slaVar = this.H;
        ArrayList arrayList = slaVar.Q0;
        SparseArray[] sparseArrayArr = slaVar.c1;
        if (y57Var != null) {
            char c = y57.B0(y57Var.k) == slaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(y57Var.e1(), y57Var);
                    if (!y57Var.s(null, false)) {
                        slaVar.d1++;
                    }
                    if (slaVar.F1) {
                        slaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        gl.u1(slaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        slaVar.o0.setVisibility(slaVar.d1 == 0 ? 0 : 8);
                        r7 r7Var = slaVar.x0;
                        if (r7Var != null) {
                            r7Var.setVisibility((slaVar.getClosestTab() == 8 || slaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = slaVar.y0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = slaVar.z0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = slaVar.w0;
                        if (r7Var4 != null) {
                            if (slaVar.getClosestTab() != 8 && slaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        slaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        slaVar.e1 = false;
                        slaVar.l1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kr0
    public final boolean g(y57 y57Var) {
        sla slaVar = this.H;
        ArrayList arrayList = slaVar.Q0;
        SparseArray[] sparseArrayArr = slaVar.c1;
        if (y57Var != null) {
            char c = y57.B0(y57Var.k) == slaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                sparseArrayArr[c].remove(y57Var.e1());
                if (!y57Var.s(null, false)) {
                    slaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    gl.u1(slaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    slaVar.o0.setVisibility(slaVar.d1 == 0 ? 0 : 8);
                    r7 r7Var = slaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((slaVar.getClosestTab() == 8 || slaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = slaVar.y0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = slaVar.z0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = slaVar.w0;
                    if (r7Var4 != null) {
                        if (slaVar.getClosestTab() != 8 && slaVar.getClosestTab() != 13) {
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
                    slaVar.e1 = false;
                    gl.e3(new jz9(this, (byte) 22), 20L);
                } else {
                    slaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // kr0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
