// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rt1 implements mc9 {
    public final /* synthetic */ kw1 a;

    public rt1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // mc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        pa7 pa7Var;
        TLRPC.Message message;
        kw1 kw1Var = this.a;
        qt1 qt1Var = kw1Var.Vb;
        SparseArray[] sparseArrayArr = kw1Var.o6;
        if (qt1Var != null) {
            if (kw1Var.a() == kw1Var.getUserConfig().e() && !kw1Var.getUserConfig().p()) {
                new ys8((e) kw1Var, 24, true).show();
                kw1Var.L5(false);
                return;
            }
            boolean contains = kw1Var.Vb.getSelectedReactions().contains(bd9Var);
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
                    pa7 pa7Var2 = (pa7) sparseArrayArr[i3].valueAt(i6);
                    if (pa7Var2.A2()) {
                        ka7 u7 = kw1Var.u7(pa7Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            pa7Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (pa7Var2.w2(bd9Var) == contains) {
                        int i7 = i3;
                        pa7Var = pa7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        kw1Var.wb(kw1Var.L6(pa7Var2.f1(), false), pa7Var, null, null, 0.0f, 0.0f, bd9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        pa7Var = pa7Var2;
                    }
                    if (pa7Var.k != null) {
                        boolean z7 = kw1Var.D0.O;
                        if (z7) {
                            pa7 pa7Var3 = (pa7) kw1Var.G6[0].get(pa7Var.f1());
                            if (pa7Var3 != null && (message = pa7Var3.k) != null) {
                                message.reactions = pa7Var.k.reactions;
                            }
                        } else if (!z7 && kw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (kw1Var.D0.O && !pa7Var.w2(kw1Var.F3)) {
                        ka7 u72 = kw1Var.u7(pa7Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                kw1Var.getMediaDataController().Q1(((pa7) arrayList.get(i8)).f1());
                            }
                        } else {
                            kw1Var.getMediaDataController().Q1(pa7Var.f1());
                        }
                        bj7 bj7Var = kw1Var.b4;
                        if (bj7Var != null) {
                            bj7Var.f();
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
                kw1Var.Uc(z4);
            }
            kw1Var.L5(true);
            if (i4 > 0) {
                long j = bd9Var.g;
                int i9 = njc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(i9).r.get(bd9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = qm.e(i9, j);
                }
                if (e != null) {
                    m41.b0(kw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // mc9
    public final boolean n() {
        return true;
    }

    @Override // mc9
    public final boolean o() {
        return false;
    }

    @Override // mc9
    public final boolean t() {
        return false;
    }

    @Override // mc9
    public final void s() {
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
