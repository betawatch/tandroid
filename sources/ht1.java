// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ht1 implements gf9 {
    public final /* synthetic */ zv1 a;

    public ht1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // gf9
    public final boolean B() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // gf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        fc7 fc7Var;
        TLRPC.Message message;
        zv1 zv1Var = this.a;
        gt1 gt1Var = zv1Var.bc;
        SparseArray[] sparseArrayArr = zv1Var.p6;
        if (gt1Var != null) {
            if (zv1Var.a() == zv1Var.getUserConfig().e() && !zv1Var.getUserConfig().p()) {
                new lv8((e) zv1Var, 24, true).show();
                zv1Var.K5(false);
                return;
            }
            boolean contains = zv1Var.bc.getSelectedReactions().contains(vf9Var);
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
                    fc7 fc7Var2 = (fc7) sparseArrayArr[i3].valueAt(i6);
                    if (fc7Var2.F2()) {
                        ac7 s7 = zv1Var.s7(fc7Var2);
                        if (s7 != null && !hashSet2.contains(Long.valueOf(s7.a))) {
                            hashSet2.add(Long.valueOf(s7.a));
                            fc7Var2 = s7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (fc7Var2.A2(vf9Var) == contains) {
                        int i7 = i3;
                        fc7Var = fc7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        zv1Var.vb(zv1Var.K6(fc7Var2.i1(), false), fc7Var, null, null, 0.0f, 0.0f, vf9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        fc7Var = fc7Var2;
                    }
                    if (fc7Var.k != null) {
                        boolean z7 = zv1Var.E0.O;
                        if (z7) {
                            fc7 fc7Var3 = (fc7) zv1Var.H6[0].get(fc7Var.i1());
                            if (fc7Var3 != null && (message = fc7Var3.k) != null) {
                                message.reactions = fc7Var.k.reactions;
                            }
                        } else if (!z7 && zv1Var.G3 != null) {
                            z5 = true;
                        }
                    }
                    if (zv1Var.E0.O && !fc7Var.A2(zv1Var.G3)) {
                        ac7 s72 = zv1Var.s7(fc7Var);
                        if (s72 != null) {
                            ArrayList arrayList = s72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                zv1Var.getMediaDataController().R1(((fc7) arrayList.get(i8)).i1());
                            }
                        } else {
                            zv1Var.getMediaDataController().R1(fc7Var.i1());
                        }
                        tk7 tk7Var = zv1Var.c4;
                        if (tk7Var != null) {
                            tk7Var.f();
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
                zv1Var.Wc(z4);
            }
            zv1Var.K5(true);
            if (i4 > 0) {
                long j = vf9Var.g;
                int i9 = znc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i9).r.get(vf9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = qm.e(i9, j);
                }
                if (e != null) {
                    j41.b0(zv1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // gf9
    public final boolean c() {
        return true;
    }

    @Override // gf9
    public final boolean p() {
        return false;
    }

    @Override // gf9
    public final void y() {
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
