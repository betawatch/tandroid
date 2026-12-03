// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qla extends hs0 {
    public final /* synthetic */ uoa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qla(uoa uoaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = uoaVar;
    }

    @Override // hs0
    public final boolean c(t87 t87Var) {
        uoa uoaVar = this.H;
        return uoaVar.c1[(t87.B0(t87Var.k) > uoaVar.m1 ? 1 : (t87.B0(t87Var.k) == uoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(t87Var.e1()) >= 0;
    }

    @Override // hs0
    public final boolean e(t87 t87Var) {
        uoa uoaVar = this.H;
        ArrayList arrayList = uoaVar.Q0;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        if (t87Var != null) {
            char c = t87.B0(t87Var.k) == uoaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(t87Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(t87Var.e1(), t87Var);
                    if (!t87Var.s(null, false)) {
                        uoaVar.d1++;
                    }
                    if (uoaVar.F1) {
                        uoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    } else {
                        ol.u1(uoaVar.y1.getParentActivity().getCurrentFocus());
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
                        uoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        uoaVar.e1 = false;
                        uoaVar.l1(true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hs0
    public final boolean g(t87 t87Var) {
        uoa uoaVar = this.H;
        ArrayList arrayList = uoaVar.Q0;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        if (t87Var != null) {
            char c = t87.B0(t87Var.k) == uoaVar.m1 ? (char) 0 : (char) 1;
            if (sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0) {
                sparseArrayArr[c].remove(t87Var.e1());
                if (!t87Var.s(null, false)) {
                    uoaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    ol.u1(uoaVar.y1.getParentActivity().getCurrentFocus());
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
                        ol.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    uoaVar.e1 = false;
                    ol.e3(new f1a(this, (byte) 25), 20L);
                } else {
                    uoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
