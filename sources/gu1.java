// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gu1 implements gk9 {
    public final /* synthetic */ zw1 a;

    public gu1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    @Override // gk9
    public final boolean E() {
        return false;
    }

    @Override // gk9
    public final boolean S() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // gk9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        ug7 ug7Var;
        TLRPC.Message message;
        zw1 zw1Var = this.a;
        fu1 fu1Var = zw1Var.cc;
        SparseArray[] sparseArrayArr = zw1Var.r6;
        if (fu1Var != null) {
            if (zw1Var.a() == zw1Var.getUserConfig().e() && !zw1Var.getUserConfig().p()) {
                new m09((e) zw1Var, 24, true).show();
                zw1Var.R5(false);
                return;
            }
            boolean contains = zw1Var.cc.getSelectedReactions().contains(vk9Var);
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
                    ug7 ug7Var2 = (ug7) sparseArrayArr[i3].valueAt(i6);
                    if (ug7Var2.E2()) {
                        pg7 y7 = zw1Var.y7(ug7Var2);
                        if (y7 != null && !hashSet2.contains(Long.valueOf(y7.a))) {
                            hashSet2.add(Long.valueOf(y7.a));
                            ug7Var2 = y7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (ug7Var2.z2(vk9Var) == contains) {
                        int i7 = i3;
                        ug7Var = ug7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        zw1Var.Ab(zw1Var.R6(ug7Var2.f1(), false), ug7Var, null, null, 0.0f, 0.0f, vk9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        ug7Var = ug7Var2;
                    }
                    if (ug7Var.k != null) {
                        boolean z7 = zw1Var.G0.R;
                        if (z7) {
                            ug7 ug7Var3 = (ug7) zw1Var.J6[0].get(ug7Var.f1());
                            if (ug7Var3 != null && (message = ug7Var3.k) != null) {
                                message.reactions = ug7Var.k.reactions;
                            }
                        } else if (!z7 && zw1Var.I3 != null) {
                            z5 = true;
                        }
                    }
                    if (zw1Var.G0.R && !ug7Var.z2(zw1Var.I3)) {
                        pg7 y72 = zw1Var.y7(ug7Var);
                        if (y72 != null) {
                            ArrayList arrayList = y72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                zw1Var.getMediaDataController().Q1(((ug7) arrayList.get(i8)).f1());
                            }
                        } else {
                            zw1Var.getMediaDataController().Q1(ug7Var.f1());
                        }
                        ip7 ip7Var = zw1Var.e4;
                        if (ip7Var != null) {
                            ip7Var.f();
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
                zw1Var.Zc(z4);
            }
            zw1Var.R5(true);
            if (i4 > 0) {
                long j = vk9Var.g;
                int i9 = ztc.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i9).r.get(vk9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = rm.e(i9, j);
                }
                if (e != null) {
                    d51.b0(zw1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // gk9
    public final void O() {
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
