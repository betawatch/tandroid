// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cv1 implements al9 {
    public final /* synthetic */ wx1 a;

    public cv1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override // al9
    public final boolean A() {
        return false;
    }

    @Override // al9
    public final boolean Q() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // al9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        qh7 qh7Var;
        TLRPC.Message message;
        wx1 wx1Var = this.a;
        bv1 bv1Var = wx1Var.ec;
        SparseArray[] sparseArrayArr = wx1Var.s6;
        if (bv1Var != null) {
            if (wx1Var.a() == wx1Var.getUserConfig().e() && !wx1Var.getUserConfig().p()) {
                new a19((e) wx1Var, 24, true).show();
                wx1Var.R5(false);
                return;
            }
            boolean contains = wx1Var.ec.getSelectedReactions().contains(pl9Var);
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
                    qh7 qh7Var2 = (qh7) sparseArrayArr[i3].valueAt(i6);
                    if (qh7Var2.J2()) {
                        lh7 A7 = wx1Var.A7(qh7Var2);
                        if (A7 != null && !hashSet2.contains(Long.valueOf(A7.a))) {
                            hashSet2.add(Long.valueOf(A7.a));
                            qh7Var2 = A7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (qh7Var2.E2(pl9Var) == contains) {
                        int i7 = i3;
                        qh7Var = qh7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        wx1Var.Eb(wx1Var.S6(qh7Var2.i1(), false), qh7Var, null, null, 0.0f, 0.0f, pl9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        qh7Var = qh7Var2;
                    }
                    if (qh7Var.k != null) {
                        boolean z7 = wx1Var.H0.R;
                        if (z7) {
                            qh7 qh7Var3 = (qh7) wx1Var.K6[0].get(qh7Var.i1());
                            if (qh7Var3 != null && (message = qh7Var3.k) != null) {
                                message.reactions = qh7Var.k.reactions;
                            }
                        } else if (!z7 && wx1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (wx1Var.H0.R && !qh7Var.E2(wx1Var.J3)) {
                        lh7 A72 = wx1Var.A7(qh7Var);
                        if (A72 != null) {
                            ArrayList arrayList = A72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                wx1Var.getMediaDataController().R1(((qh7) arrayList.get(i8)).i1());
                            }
                        } else {
                            wx1Var.getMediaDataController().R1(qh7Var.i1());
                        }
                        gq7 gq7Var = wx1Var.f4;
                        if (gq7Var != null) {
                            gq7Var.f();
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
                wx1Var.gd(z4);
            }
            wx1Var.R5(true);
            if (i4 > 0) {
                long j = pl9Var.g;
                int i9 = yuc.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i9).r.get(pl9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = rn.e(i9, j);
                }
                if (e != null) {
                    b61.b0(wx1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // al9
    public final boolean z() {
        return true;
    }

    @Override // al9
    public final void M() {
    }

    @Override // al9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
