// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jt1 implements uc9 {
    public final /* synthetic */ yv1 a;

    public jt1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // uc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        xa7 xa7Var;
        TLRPC.Message message;
        yv1 yv1Var = this.a;
        it1 it1Var = yv1Var.fc;
        SparseArray[] sparseArrayArr = yv1Var.t6;
        if (it1Var != null) {
            if (yv1Var.a() == yv1Var.getUserConfig().e() && !yv1Var.getUserConfig().p()) {
                new lt8((e) yv1Var, 24, true).show();
                yv1Var.S5(false);
                return;
            }
            boolean contains = yv1Var.fc.getSelectedReactions().contains(id9Var);
            HashSet hashSet2 = new HashSet();
            int i3 = 0;
            boolean z3 = false;
            boolean z4 = false;
            int i4 = 0;
            while (i3 < sparseArrayArr.length) {
                boolean z5 = z3;
                boolean z6 = z4;
                int i5 = i4;
                int i6 = 0;
                while (i6 < sparseArrayArr[i3].size()) {
                    xa7 xa7Var2 = (xa7) sparseArrayArr[i3].valueAt(i6);
                    if (xa7Var2.K2()) {
                        ra7 D7 = yv1Var.D7(xa7Var2);
                        if (D7 != null && !hashSet2.contains(Long.valueOf(D7.a))) {
                            hashSet2.add(Long.valueOf(D7.a));
                            xa7Var2 = D7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (xa7Var2.F2(id9Var) == contains) {
                        int i7 = i3;
                        xa7Var = xa7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        yv1Var.Hb(yv1Var.U6(xa7Var2.j1(), false), xa7Var, null, null, 0.0f, 0.0f, id9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        xa7Var = xa7Var2;
                    }
                    if (xa7Var.k != null) {
                        boolean z7 = yv1Var.H0.R;
                        if (z7) {
                            xa7 xa7Var3 = (xa7) yv1Var.L6[0].get(xa7Var.j1());
                            if (xa7Var3 != null && (message = xa7Var3.k) != null) {
                                message.reactions = xa7Var.k.reactions;
                            }
                        } else if (!z7 && yv1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (yv1Var.H0.R && !xa7Var.F2(yv1Var.J3)) {
                        ra7 D72 = yv1Var.D7(xa7Var);
                        if (D72 != null) {
                            ArrayList arrayList = D72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                yv1Var.getMediaDataController().R1(((xa7) arrayList.get(i8)).j1());
                            }
                        } else {
                            yv1Var.getMediaDataController().R1(xa7Var.j1());
                        }
                        kj7 kj7Var = yv1Var.f4;
                        if (kj7Var != null) {
                            kj7Var.f();
                        }
                        z5 = true;
                        z6 = true;
                    }
                    i6 = i2 + 1;
                    i3 = i;
                    hashSet2 = hashSet;
                }
                i3++;
                z3 = z5;
                z4 = z6;
                i4 = i5;
            }
            if (z3) {
                yv1Var.kd(z4);
            }
            yv1Var.S5(true);
            if (i4 > 0) {
                long j = id9Var.g;
                int i9 = b6f.w0;
                if (j == 0) {
                    dqb dqbVar = (dqb) sy6.e0(i9).r.get(id9Var.f);
                    if (dqbVar == null) {
                        return;
                    } else {
                        e = dqbVar.activate_animation;
                    }
                } else {
                    e = cn.e(i9, j);
                }
                if (e != null) {
                    u41.b0(yv1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // uc9
    public final boolean J() {
        return true;
    }

    @Override // uc9
    public final boolean L() {
        return false;
    }

    @Override // uc9
    public final boolean n0() {
        return false;
    }

    @Override // uc9
    public final void b0() {
    }

    @Override // uc9
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
