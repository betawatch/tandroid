// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ot1 implements dc9 {
    public final /* synthetic */ hw1 a;

    public ot1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // dc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        ca7 ca7Var;
        TLRPC.Message message;
        hw1 hw1Var = this.a;
        nt1 nt1Var = hw1Var.Zb;
        SparseArray[] sparseArrayArr = hw1Var.o6;
        if (nt1Var != null) {
            if (hw1Var.a() == hw1Var.getUserConfig().e() && !hw1Var.getUserConfig().p()) {
                new os8((e) hw1Var, 24, true).show();
                hw1Var.M5(false);
                return;
            }
            boolean contains = hw1Var.Zb.getSelectedReactions().contains(sc9Var);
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
                    ca7 ca7Var2 = (ca7) sparseArrayArr[i3].valueAt(i6);
                    if (ca7Var2.A2()) {
                        x97 v7 = hw1Var.v7(ca7Var2);
                        if (v7 != null && !hashSet2.contains(Long.valueOf(v7.a))) {
                            hashSet2.add(Long.valueOf(v7.a));
                            ca7Var2 = v7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (ca7Var2.w2(sc9Var) == contains) {
                        int i7 = i3;
                        ca7Var = ca7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        hw1Var.xb(hw1Var.M6(ca7Var2.f1(), false), ca7Var, null, null, 0.0f, 0.0f, sc9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        ca7Var = ca7Var2;
                    }
                    if (ca7Var.k != null) {
                        boolean z7 = hw1Var.D0.O;
                        if (z7) {
                            ca7 ca7Var3 = (ca7) hw1Var.G6[0].get(ca7Var.f1());
                            if (ca7Var3 != null && (message = ca7Var3.k) != null) {
                                message.reactions = ca7Var.k.reactions;
                            }
                        } else if (!z7 && hw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (hw1Var.D0.O && !ca7Var.w2(hw1Var.F3)) {
                        x97 v72 = hw1Var.v7(ca7Var);
                        if (v72 != null) {
                            ArrayList arrayList = v72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                hw1Var.getMediaDataController().Q1(((ca7) arrayList.get(i8)).f1());
                            }
                        } else {
                            hw1Var.getMediaDataController().Q1(ca7Var.f1());
                        }
                        pi7 pi7Var = hw1Var.b4;
                        if (pi7Var != null) {
                            pi7Var.f();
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
                hw1Var.Vc(z4);
            }
            hw1Var.M5(true);
            if (i4 > 0) {
                long j = sc9Var.g;
                int i9 = djc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i9).r.get(sc9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = pm.e(i9, j);
                }
                if (e != null) {
                    m41.b0(hw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // dc9
    public final boolean n() {
        return true;
    }

    @Override // dc9
    public final boolean o() {
        return false;
    }

    @Override // dc9
    public final boolean y() {
        return false;
    }

    @Override // dc9
    public final void t() {
    }

    @Override // dc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
