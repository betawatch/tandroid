// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lt1 implements me9 {
    public final /* synthetic */ yv1 a;

    public lt1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // me9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        dc7 dc7Var;
        TLRPC.Message message;
        yv1 yv1Var = this.a;
        kt1 kt1Var = yv1Var.fc;
        SparseArray[] sparseArrayArr = yv1Var.t6;
        if (kt1Var != null) {
            if (yv1Var.a() == yv1Var.getUserConfig().e() && !yv1Var.getUserConfig().p()) {
                new dv8((e) yv1Var, 24, true).show();
                yv1Var.S5(false);
                return;
            }
            boolean contains = yv1Var.fc.getSelectedReactions().contains(af9Var);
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
                    dc7 dc7Var2 = (dc7) sparseArrayArr[i3].valueAt(i6);
                    if (dc7Var2.L2()) {
                        xb7 D7 = yv1Var.D7(dc7Var2);
                        if (D7 != null && !hashSet2.contains(Long.valueOf(D7.a))) {
                            hashSet2.add(Long.valueOf(D7.a));
                            dc7Var2 = D7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (dc7Var2.G2(af9Var) == contains) {
                        int i7 = i3;
                        dc7Var = dc7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        yv1Var.Hb(yv1Var.U6(dc7Var2.j1(), false), dc7Var, null, null, 0.0f, 0.0f, af9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        dc7Var = dc7Var2;
                    }
                    if (dc7Var.k != null) {
                        boolean z7 = yv1Var.H0.R;
                        if (z7) {
                            dc7 dc7Var3 = (dc7) yv1Var.L6[0].get(dc7Var.j1());
                            if (dc7Var3 != null && (message = dc7Var3.k) != null) {
                                message.reactions = dc7Var.k.reactions;
                            }
                        } else if (!z7 && yv1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (yv1Var.H0.R && !dc7Var.G2(yv1Var.J3)) {
                        xb7 D72 = yv1Var.D7(dc7Var);
                        if (D72 != null) {
                            ArrayList arrayList = D72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                yv1Var.getMediaDataController().R1(((dc7) arrayList.get(i8)).j1());
                            }
                        } else {
                            yv1Var.getMediaDataController().R1(dc7Var.j1());
                        }
                        qk7 qk7Var = yv1Var.f4;
                        if (qk7Var != null) {
                            qk7Var.f();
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
                yv1Var.md(z4);
            }
            yv1Var.S5(true);
            if (i4 > 0) {
                long j = af9Var.g;
                int i9 = t9f.w0;
                if (j == 0) {
                    lsb lsbVar = (lsb) zz6.e0(i9).r.get(af9Var.f);
                    if (lsbVar == null) {
                        return;
                    } else {
                        e = lsbVar.activate_animation;
                    }
                } else {
                    e = cn.e(i9, j);
                }
                if (e != null) {
                    v41.b0(yv1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    @Override // me9
    public final boolean L() {
        return false;
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }

    @Override // me9
    public final void b0() {
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
