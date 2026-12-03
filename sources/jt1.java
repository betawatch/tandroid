// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jt1 implements r99 {
    public final /* synthetic */ cw1 a;

    public jt1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        u87 u87Var;
        TLRPC.Message message;
        cw1 cw1Var = this.a;
        it1 it1Var = cw1Var.Qb;
        SparseArray[] sparseArrayArr = cw1Var.o6;
        if (it1Var != null) {
            if (cw1Var.a() == cw1Var.getUserConfig().e() && !cw1Var.getUserConfig().p()) {
                new dq8((e) cw1Var, 24, true).show();
                cw1Var.L5(false);
                return;
            }
            boolean contains = cw1Var.Qb.getSelectedReactions().contains(ga9Var);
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
                    u87 u87Var2 = (u87) sparseArrayArr[i3].valueAt(i6);
                    if (u87Var2.A2()) {
                        p87 u7 = cw1Var.u7(u87Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            u87Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (u87Var2.w2(ga9Var) == contains) {
                        int i7 = i3;
                        u87Var = u87Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        cw1Var.wb(cw1Var.L6(u87Var2.f1(), false), u87Var, null, null, 0.0f, 0.0f, ga9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        u87Var = u87Var2;
                    }
                    if (u87Var.k != null) {
                        boolean z7 = cw1Var.D0.O;
                        if (z7) {
                            u87 u87Var3 = (u87) cw1Var.G6[0].get(u87Var.f1());
                            if (u87Var3 != null && (message = u87Var3.k) != null) {
                                message.reactions = u87Var.k.reactions;
                            }
                        } else if (!z7 && cw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (cw1Var.D0.O && !u87Var.w2(cw1Var.F3)) {
                        p87 u72 = cw1Var.u7(u87Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                cw1Var.getMediaDataController().Q1(((u87) arrayList.get(i8)).f1());
                            }
                        } else {
                            cw1Var.getMediaDataController().Q1(u87Var.f1());
                        }
                        eh7 eh7Var = cw1Var.b4;
                        if (eh7Var != null) {
                            eh7Var.f();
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
                cw1Var.Sc(z4);
            }
            cw1Var.L5(true);
            if (i4 > 0) {
                long j = ga9Var.g;
                int i9 = ygc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i9).r.get(ga9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = em.e(i9, j);
                }
                if (e != null) {
                    c41.b0(cw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // r99
    public final boolean l() {
        return true;
    }

    @Override // r99
    public final boolean m() {
        return false;
    }

    @Override // r99
    public final boolean u() {
        return false;
    }

    @Override // r99
    public final void r() {
    }

    @Override // r99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
