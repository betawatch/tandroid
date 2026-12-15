// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ot1 implements id9 {
    public final /* synthetic */ gw1 a;

    public ot1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // id9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        ab7 ab7Var;
        TLRPC.Message message;
        gw1 gw1Var = this.a;
        nt1 nt1Var = gw1Var.Yb;
        SparseArray[] sparseArrayArr = gw1Var.o6;
        if (nt1Var != null) {
            if (gw1Var.a() == gw1Var.getUserConfig().e() && !gw1Var.getUserConfig().p()) {
                new rt8((e) gw1Var, 24, true).show();
                gw1Var.K5(false);
                return;
            }
            boolean contains = gw1Var.Yb.getSelectedReactions().contains(xd9Var);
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
                    ab7 ab7Var2 = (ab7) sparseArrayArr[i3].valueAt(i6);
                    if (ab7Var2.B2()) {
                        va7 r7 = gw1Var.r7(ab7Var2);
                        if (r7 != null && !hashSet2.contains(Long.valueOf(r7.a))) {
                            hashSet2.add(Long.valueOf(r7.a));
                            ab7Var2 = r7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (ab7Var2.w2(xd9Var) == contains) {
                        int i7 = i3;
                        ab7Var = ab7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        gw1Var.tb(gw1Var.K6(ab7Var2.f1(), false), ab7Var, null, null, 0.0f, 0.0f, xd9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        ab7Var = ab7Var2;
                    }
                    if (ab7Var.k != null) {
                        boolean z7 = gw1Var.D0.O;
                        if (z7) {
                            ab7 ab7Var3 = (ab7) gw1Var.G6[0].get(ab7Var.f1());
                            if (ab7Var3 != null && (message = ab7Var3.k) != null) {
                                message.reactions = ab7Var.k.reactions;
                            }
                        } else if (!z7 && gw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (gw1Var.D0.O && !ab7Var.w2(gw1Var.F3)) {
                        va7 r72 = gw1Var.r7(ab7Var);
                        if (r72 != null) {
                            ArrayList arrayList = r72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                gw1Var.getMediaDataController().Q1(((ab7) arrayList.get(i8)).f1());
                            }
                        } else {
                            gw1Var.getMediaDataController().Q1(ab7Var.f1());
                        }
                        pj7 pj7Var = gw1Var.b4;
                        if (pj7Var != null) {
                            pj7Var.f();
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
                gw1Var.Sc(z4);
            }
            gw1Var.K5(true);
            if (i4 > 0) {
                long j = xd9Var.g;
                int i9 = dlc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i9).r.get(xd9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = qm.e(i9, j);
                }
                if (e != null) {
                    m41.b0(gw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // id9
    public final boolean n() {
        return true;
    }

    @Override // id9
    public final boolean o() {
        return false;
    }

    @Override // id9
    public final boolean y() {
        return false;
    }

    @Override // id9
    public final void u() {
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
