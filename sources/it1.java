// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class it1 implements p99 {
    public final /* synthetic */ bw1 a;

    public it1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // p99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        s87 s87Var;
        TLRPC.Message message;
        bw1 bw1Var = this.a;
        ht1 ht1Var = bw1Var.Qb;
        SparseArray[] sparseArrayArr = bw1Var.o6;
        if (ht1Var != null) {
            if (bw1Var.a() == bw1Var.getUserConfig().e() && !bw1Var.getUserConfig().p()) {
                new cq8((e) bw1Var, 24, true).show();
                bw1Var.L5(false);
                return;
            }
            boolean contains = bw1Var.Qb.getSelectedReactions().contains(ea9Var);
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
                    s87 s87Var2 = (s87) sparseArrayArr[i3].valueAt(i6);
                    if (s87Var2.z2()) {
                        n87 u7 = bw1Var.u7(s87Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            s87Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (s87Var2.v2(ea9Var) == contains) {
                        int i7 = i3;
                        s87Var = s87Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        bw1Var.wb(bw1Var.L6(s87Var2.e1(), false), s87Var, null, null, 0.0f, 0.0f, ea9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        s87Var = s87Var2;
                    }
                    if (s87Var.k != null) {
                        boolean z7 = bw1Var.D0.O;
                        if (z7) {
                            s87 s87Var3 = (s87) bw1Var.G6[0].get(s87Var.e1());
                            if (s87Var3 != null && (message = s87Var3.k) != null) {
                                message.reactions = s87Var.k.reactions;
                            }
                        } else if (!z7 && bw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (bw1Var.D0.O && !s87Var.v2(bw1Var.F3)) {
                        n87 u72 = bw1Var.u7(s87Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                bw1Var.getMediaDataController().Q1(((s87) arrayList.get(i8)).e1());
                            }
                        } else {
                            bw1Var.getMediaDataController().Q1(s87Var.e1());
                        }
                        ch7 ch7Var = bw1Var.b4;
                        if (ch7Var != null) {
                            ch7Var.f();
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
                bw1Var.Sc(z4);
            }
            bw1Var.L5(true);
            if (i4 > 0) {
                long j = ea9Var.g;
                int i9 = xgc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i9).r.get(ea9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = dm.e(i9, j);
                }
                if (e != null) {
                    b41.b0(bw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // p99
    public final boolean l() {
        return true;
    }

    @Override // p99
    public final boolean m() {
        return false;
    }

    @Override // p99
    public final boolean u() {
        return false;
    }

    @Override // p99
    public final void r() {
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
