// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rla extends is0 {
    public final /* synthetic */ uoa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rla(uoa uoaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = uoaVar;
    }

    @Override // is0
    public final boolean c(u87 u87Var) {
        uoa uoaVar = this.H;
        return uoaVar.c1[(u87.B0(u87Var.k) > uoaVar.m1 ? 1 : (u87.B0(u87Var.k) == uoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(u87Var.f1()) >= 0;
    }

    @Override // is0
    public final boolean e(u87 u87Var) {
        uoa uoaVar = this.H;
        ArrayList arrayList = uoaVar.Q0;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        if (u87Var != null) {
            char c = u87.B0(u87Var.k) == uoaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(u87Var.f1(), u87Var);
                    if (!u87Var.s(null, false)) {
                        uoaVar.d1++;
                    }
                    if (uoaVar.F1) {
                        uoaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        pl.v1(uoaVar.y1.getParentActivity().getCurrentFocus());
                        int i = 8;
                        uoaVar.o0.setVisibility(uoaVar.d1 == 0 ? 0 : 8);
                        r7 r7Var = uoaVar.x0;
                        if (r7Var != null) {
                            r7Var.setVisibility((uoaVar.getClosestTab() == 8 || uoaVar.getClosestTab() == 13) ? 8 : 0);
                        }
                        r7 r7Var2 = uoaVar.y0;
                        if (r7Var2 != null) {
                            r7Var2.setVisibility(8);
                        }
                        r7 r7Var3 = uoaVar.z0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = uoaVar.w0;
                        if (r7Var4 != null) {
                            if (uoaVar.getClosestTab() != 8 && uoaVar.getClosestTab() != 13) {
                                i = 0;
                            }
                            r7Var4.setVisibility(i);
                        }
                        uoaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            View view = (View) arrayList.get(i2);
                            pl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        uoaVar.e1 = false;
                        uoaVar.p1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // is0
    public final boolean g(u87 u87Var) {
        uoa uoaVar = this.H;
        ArrayList arrayList = uoaVar.Q0;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        if (u87Var != null) {
            char c = u87.B0(u87Var.k) == uoaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                sparseArrayArr[c].remove(u87Var.f1());
                if (!u87Var.s(null, false)) {
                    uoaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    pl.v1(uoaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    int i = 8;
                    uoaVar.o0.setVisibility(uoaVar.d1 == 0 ? 0 : 8);
                    r7 r7Var = uoaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((uoaVar.getClosestTab() == 8 || uoaVar.getClosestTab() == 13) ? 8 : 0);
                    }
                    r7 r7Var2 = uoaVar.y0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    r7 r7Var3 = uoaVar.z0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = uoaVar.w0;
                    if (r7Var4 != null) {
                        if (uoaVar.getClosestTab() != 8 && uoaVar.getClosestTab() != 13) {
                            i = 0;
                        }
                        r7Var4.setVisibility(i);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        View view = (View) arrayList.get(i2);
                        pl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    uoaVar.e1 = false;
                    pl.f3(new d1a(this, (byte) 26), 20L);
                } else {
                    uoaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override // is0
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
