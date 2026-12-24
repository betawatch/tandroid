// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ev1 implements am9 {
    public final /* synthetic */ yx1 a;

    public ev1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override // am9
    public final boolean A() {
        return false;
    }

    @Override // am9
    public final boolean Q() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // am9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        fi7 fi7Var;
        TLRPC.Message message;
        yx1 yx1Var = this.a;
        dv1 dv1Var = yx1Var.ec;
        SparseArray[] sparseArrayArr = yx1Var.s6;
        if (dv1Var != null) {
            if (yx1Var.a() == yx1Var.getUserConfig().e() && !yx1Var.getUserConfig().p()) {
                new z19((e) yx1Var, 24, true).show();
                yx1Var.R5(false);
                return;
            }
            boolean contains = yx1Var.ec.getSelectedReactions().contains(pm9Var);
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
                    fi7 fi7Var2 = (fi7) sparseArrayArr[i3].valueAt(i6);
                    if (fi7Var2.J2()) {
                        ai7 A7 = yx1Var.A7(fi7Var2);
                        if (A7 != null && !hashSet2.contains(Long.valueOf(A7.a))) {
                            hashSet2.add(Long.valueOf(A7.a));
                            fi7Var2 = A7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (fi7Var2.E2(pm9Var) == contains) {
                        int i7 = i3;
                        fi7Var = fi7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        yx1Var.Db(yx1Var.S6(fi7Var2.i1(), false), fi7Var, null, null, 0.0f, 0.0f, pm9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        fi7Var = fi7Var2;
                    }
                    if (fi7Var.k != null) {
                        boolean z7 = yx1Var.H0.R;
                        if (z7) {
                            fi7 fi7Var3 = (fi7) yx1Var.K6[0].get(fi7Var.i1());
                            if (fi7Var3 != null && (message = fi7Var3.k) != null) {
                                message.reactions = fi7Var.k.reactions;
                            }
                        } else if (!z7 && yx1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (yx1Var.H0.R && !fi7Var.E2(yx1Var.J3)) {
                        ai7 A72 = yx1Var.A7(fi7Var);
                        if (A72 != null) {
                            ArrayList arrayList = A72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                yx1Var.getMediaDataController().R1(((fi7) arrayList.get(i8)).i1());
                            }
                        } else {
                            yx1Var.getMediaDataController().R1(fi7Var.i1());
                        }
                        tq7 tq7Var = yx1Var.f4;
                        if (tq7Var != null) {
                            tq7Var.f();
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
                yx1Var.fd(z4);
            }
            yx1Var.R5(true);
            if (i4 > 0) {
                long j = pm9Var.g;
                int i9 = hwc.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i9).r.get(pm9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = rn.e(i9, j);
                }
                if (e != null) {
                    d61.b0(yx1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // am9
    public final boolean z() {
        return true;
    }

    @Override // am9
    public final void M() {
    }

    @Override // am9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
