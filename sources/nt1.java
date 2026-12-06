// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nt1 implements hb9 {
    public final /* synthetic */ gw1 a;

    public nt1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // hb9
    public final boolean E() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // hb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        k97 k97Var;
        TLRPC.Message message;
        gw1 gw1Var = this.a;
        mt1 mt1Var = gw1Var.Vb;
        SparseArray[] sparseArrayArr = gw1Var.o6;
        if (mt1Var != null) {
            if (gw1Var.a() == gw1Var.getUserConfig().e() && !gw1Var.getUserConfig().p()) {
                new tr8((e) gw1Var, 24, true).show();
                gw1Var.L5(false);
                return;
            }
            boolean contains = gw1Var.Vb.getSelectedReactions().contains(wb9Var);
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
                    k97 k97Var2 = (k97) sparseArrayArr[i3].valueAt(i6);
                    if (k97Var2.A2()) {
                        f97 u7 = gw1Var.u7(k97Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            k97Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (k97Var2.w2(wb9Var) == contains) {
                        int i7 = i3;
                        k97Var = k97Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        gw1Var.wb(gw1Var.L6(k97Var2.f1(), false), k97Var, null, null, 0.0f, 0.0f, wb9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        k97Var = k97Var2;
                    }
                    if (k97Var.k != null) {
                        boolean z7 = gw1Var.D0.O;
                        if (z7) {
                            k97 k97Var3 = (k97) gw1Var.G6[0].get(k97Var.f1());
                            if (k97Var3 != null && (message = k97Var3.k) != null) {
                                message.reactions = k97Var.k.reactions;
                            }
                        } else if (!z7 && gw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (gw1Var.D0.O && !k97Var.w2(gw1Var.F3)) {
                        f97 u72 = gw1Var.u7(k97Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                gw1Var.getMediaDataController().Q1(((k97) arrayList.get(i8)).f1());
                            }
                        } else {
                            gw1Var.getMediaDataController().Q1(k97Var.f1());
                        }
                        uh7 uh7Var = gw1Var.b4;
                        if (uh7Var != null) {
                            uh7Var.f();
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
                gw1Var.Uc(z4);
            }
            gw1Var.L5(true);
            if (i4 > 0) {
                long j = wb9Var.g;
                int i9 = uic.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i9).r.get(wb9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = jm.e(i9, j);
                }
                if (e != null) {
                    h41.b0(gw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // hb9
    public final boolean r() {
        return true;
    }

    @Override // hb9
    public final boolean s() {
        return false;
    }

    @Override // hb9
    public final void z() {
    }

    @Override // hb9
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
