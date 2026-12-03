// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class it1 implements q99 {
    public final /* synthetic */ bw1 a;

    public it1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // q99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        t87 t87Var;
        TLRPC.Message message;
        bw1 bw1Var = this.a;
        ht1 ht1Var = bw1Var.Qb;
        SparseArray[] sparseArrayArr = bw1Var.o6;
        if (ht1Var != null) {
            if (bw1Var.a() == bw1Var.getUserConfig().e() && !bw1Var.getUserConfig().p()) {
                new dq8((e) bw1Var, 24, true).show();
                bw1Var.L5(false);
                return;
            }
            boolean contains = bw1Var.Qb.getSelectedReactions().contains(fa9Var);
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
                    t87 t87Var2 = (t87) sparseArrayArr[i3].valueAt(i6);
                    if (t87Var2.z2()) {
                        o87 u7 = bw1Var.u7(t87Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            t87Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (t87Var2.v2(fa9Var) == contains) {
                        int i7 = i3;
                        t87Var = t87Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        bw1Var.wb(bw1Var.L6(t87Var2.e1(), false), t87Var, null, null, 0.0f, 0.0f, fa9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        t87Var = t87Var2;
                    }
                    if (t87Var.k != null) {
                        boolean z7 = bw1Var.D0.O;
                        if (z7) {
                            t87 t87Var3 = (t87) bw1Var.G6[0].get(t87Var.e1());
                            if (t87Var3 != null && (message = t87Var3.k) != null) {
                                message.reactions = t87Var.k.reactions;
                            }
                        } else if (!z7 && bw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (bw1Var.D0.O && !t87Var.v2(bw1Var.F3)) {
                        o87 u72 = bw1Var.u7(t87Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                bw1Var.getMediaDataController().Q1(((t87) arrayList.get(i8)).e1());
                            }
                        } else {
                            bw1Var.getMediaDataController().Q1(t87Var.e1());
                        }
                        dh7 dh7Var = bw1Var.b4;
                        if (dh7Var != null) {
                            dh7Var.f();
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
                long j = fa9Var.g;
                int i9 = ygc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw6.d0(i9).r.get(fa9Var.f);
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

    @Override // q99
    public final boolean l() {
        return true;
    }

    @Override // q99
    public final boolean m() {
        return false;
    }

    @Override // q99
    public final boolean u() {
        return false;
    }

    @Override // q99
    public final void r() {
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
