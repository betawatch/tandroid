// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class it1 implements ya9 {
    public final /* synthetic */ bw1 a;

    public it1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // ya9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        e97 e97Var;
        TLRPC.Message message;
        bw1 bw1Var = this.a;
        ht1 ht1Var = bw1Var.Vb;
        SparseArray[] sparseArrayArr = bw1Var.o6;
        if (ht1Var != null) {
            if (bw1Var.a() == bw1Var.getUserConfig().e() && !bw1Var.getUserConfig().p()) {
                new mr8((e) bw1Var, 24, true).show();
                bw1Var.L5(false);
                return;
            }
            boolean contains = bw1Var.Vb.getSelectedReactions().contains(nb9Var);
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
                    e97 e97Var2 = (e97) sparseArrayArr[i3].valueAt(i6);
                    if (e97Var2.A2()) {
                        z87 u7 = bw1Var.u7(e97Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            e97Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (e97Var2.w2(nb9Var) == contains) {
                        int i7 = i3;
                        e97Var = e97Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        bw1Var.wb(bw1Var.L6(e97Var2.f1(), false), e97Var, null, null, 0.0f, 0.0f, nb9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        e97Var = e97Var2;
                    }
                    if (e97Var.k != null) {
                        boolean z7 = bw1Var.D0.O;
                        if (z7) {
                            e97 e97Var3 = (e97) bw1Var.G6[0].get(e97Var.f1());
                            if (e97Var3 != null && (message = e97Var3.k) != null) {
                                message.reactions = e97Var.k.reactions;
                            }
                        } else if (!z7 && bw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (bw1Var.D0.O && !e97Var.w2(bw1Var.F3)) {
                        z87 u72 = bw1Var.u7(e97Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                bw1Var.getMediaDataController().Q1(((e97) arrayList.get(i8)).f1());
                            }
                        } else {
                            bw1Var.getMediaDataController().Q1(e97Var.f1());
                        }
                        oh7 oh7Var = bw1Var.b4;
                        if (oh7Var != null) {
                            oh7Var.f();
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
                bw1Var.Tc(z4);
            }
            bw1Var.L5(true);
            if (i4 > 0) {
                long j = nb9Var.g;
                int i9 = nic.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i9).r.get(nb9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = em.e(i9, j);
                }
                if (e != null) {
                    c41.b0(bw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // ya9
    public final boolean k() {
        return true;
    }

    @Override // ya9
    public final boolean m() {
        return false;
    }

    @Override // ya9
    public final boolean u() {
        return false;
    }

    @Override // ya9
    public final void s() {
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
