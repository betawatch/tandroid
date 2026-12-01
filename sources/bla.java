// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bla extends vr0 {
    public final /* synthetic */ foa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bla(foa foaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = foaVar;
    }

    @Override // vr0
    public final boolean c(z77 z77Var) {
        foa foaVar = this.H;
        return foaVar.c1[(z77.B0(z77Var.k) > foaVar.m1 ? 1 : (z77.B0(z77Var.k) == foaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.e1()) >= 0;
    }

    @Override // vr0
    public final boolean e(z77 z77Var) {
        foa foaVar = this.H;
        ArrayList arrayList = foaVar.Q0;
        SparseArray[] sparseArrayArr = foaVar.c1;
        if (z77Var != null) {
            char c = z77.B0(z77Var.k) == foaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(z77Var.e1(), z77Var);
                    if (!z77Var.s(null, false)) {
                        foaVar.d1++;
                    }
                    if (foaVar.F1) {
                        foaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        gl.u1(foaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        foaVar.o0.setVisibility(foaVar.d1 == 0 ? 0 : 8);
                        r7 r7Var = foaVar.x0;
                        if (r7Var != null) {
                            r7Var.setVisibility((foaVar.getClosestTab() == 8 || foaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = foaVar.y0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = foaVar.z0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = foaVar.w0;
                        if (r7Var4 != null) {
                            if (foaVar.getClosestTab() != 8 && foaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        foaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        foaVar.e1 = false;
                        foaVar.l1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vr0
    public final boolean g(z77 z77Var) {
        foa foaVar = this.H;
        ArrayList arrayList = foaVar.Q0;
        SparseArray[] sparseArrayArr = foaVar.c1;
        if (z77Var != null) {
            char c = z77.B0(z77Var.k) == foaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                sparseArrayArr[c].remove(z77Var.e1());
                if (!z77Var.s(null, false)) {
                    foaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    gl.u1(foaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    foaVar.o0.setVisibility(foaVar.d1 == 0 ? 0 : 8);
                    r7 r7Var = foaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((foaVar.getClosestTab() == 8 || foaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = foaVar.y0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = foaVar.z0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = foaVar.w0;
                    if (r7Var4 != null) {
                        if (foaVar.getClosestTab() != 8 && foaVar.getClosestTab() != 13) {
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
                    foaVar.e1 = false;
                    gl.e3(new n0a(this, (byte) 26), 20L);
                } else {
                    foaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
