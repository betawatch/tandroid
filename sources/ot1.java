// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ot1 implements ld9 {
    public final /* synthetic */ gw1 a;

    public ot1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // ld9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        db7 db7Var;
        TLRPC.Message message;
        gw1 gw1Var = this.a;
        nt1 nt1Var = gw1Var.Yb;
        SparseArray[] sparseArrayArr = gw1Var.o6;
        if (nt1Var != null) {
            if (gw1Var.a() == gw1Var.getUserConfig().e() && !gw1Var.getUserConfig().p()) {
                new ut8((e) gw1Var, 24, true).show();
                gw1Var.K5(false);
                return;
            }
            boolean contains = gw1Var.Yb.getSelectedReactions().contains(ae9Var);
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
                    db7 db7Var2 = (db7) sparseArrayArr[i3].valueAt(i6);
                    if (db7Var2.B2()) {
                        ya7 r7 = gw1Var.r7(db7Var2);
                        if (r7 != null && !hashSet2.contains(Long.valueOf(r7.a))) {
                            hashSet2.add(Long.valueOf(r7.a));
                            db7Var2 = r7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (db7Var2.w2(ae9Var) == contains) {
                        int i7 = i3;
                        db7Var = db7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        gw1Var.tb(gw1Var.K6(db7Var2.f1(), false), db7Var, null, null, 0.0f, 0.0f, ae9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        db7Var = db7Var2;
                    }
                    if (db7Var.k != null) {
                        boolean z7 = gw1Var.D0.O;
                        if (z7) {
                            db7 db7Var3 = (db7) gw1Var.G6[0].get(db7Var.f1());
                            if (db7Var3 != null && (message = db7Var3.k) != null) {
                                message.reactions = db7Var.k.reactions;
                            }
                        } else if (!z7 && gw1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (gw1Var.D0.O && !db7Var.w2(gw1Var.F3)) {
                        ya7 r72 = gw1Var.r7(db7Var);
                        if (r72 != null) {
                            ArrayList arrayList = r72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                gw1Var.getMediaDataController().Q1(((db7) arrayList.get(i8)).f1());
                            }
                        } else {
                            gw1Var.getMediaDataController().Q1(db7Var.f1());
                        }
                        sj7 sj7Var = gw1Var.b4;
                        if (sj7Var != null) {
                            sj7Var.f();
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
                long j = ae9Var.g;
                int i9 = ilc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i9).r.get(ae9Var.f);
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

    @Override // ld9
    public final boolean n() {
        return true;
    }

    @Override // ld9
    public final boolean o() {
        return false;
    }

    @Override // ld9
    public final boolean y() {
        return false;
    }

    @Override // ld9
    public final void u() {
    }

    @Override // ld9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
