// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ht1 implements w69 {
    public final /* synthetic */ zv1 a;

    public ht1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // w69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        s67 s67Var;
        TLRPC.Message message;
        zv1 zv1Var = this.a;
        gt1 gt1Var = zv1Var.Nb;
        SparseArray[] sparseArrayArr = zv1Var.o6;
        if (gt1Var != null) {
            if (zv1Var.a() == zv1Var.getUserConfig().e() && !zv1Var.getUserConfig().p()) {
                new jn8((e) zv1Var, 24, true).show();
                zv1Var.L5(false);
                return;
            }
            boolean contains = zv1Var.Nb.getSelectedReactions().contains(l79Var);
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
                    s67 s67Var2 = (s67) sparseArrayArr[i3].valueAt(i6);
                    if (s67Var2.z2()) {
                        n67 v7 = zv1Var.v7(s67Var2);
                        if (v7 != null && !hashSet2.contains(Long.valueOf(v7.a))) {
                            hashSet2.add(Long.valueOf(v7.a));
                            s67Var2 = v7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (s67Var2.v2(l79Var) == contains) {
                        int i7 = i3;
                        s67Var = s67Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        zv1Var.wb(zv1Var.L6(s67Var2.e1(), false), s67Var, null, null, 0.0f, 0.0f, l79Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        s67Var = s67Var2;
                    }
                    if (s67Var.k != null) {
                        boolean z7 = zv1Var.D0.O;
                        if (z7) {
                            s67 s67Var3 = (s67) zv1Var.G6[0].get(s67Var.e1());
                            if (s67Var3 != null && (message = s67Var3.k) != null) {
                                message.reactions = s67Var.k.reactions;
                            }
                        } else if (!z7 && zv1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (zv1Var.D0.O && !s67Var.v2(zv1Var.F3)) {
                        n67 v72 = zv1Var.v7(s67Var);
                        if (v72 != null) {
                            ArrayList arrayList = v72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                zv1Var.getMediaDataController().Q1(((s67) arrayList.get(i8)).e1());
                            }
                        } else {
                            zv1Var.getMediaDataController().Q1(s67Var.e1());
                        }
                        cf7 cf7Var = zv1Var.b4;
                        if (cf7Var != null) {
                            cf7Var.f();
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
                zv1Var.Tc(z4);
            }
            zv1Var.L5(true);
            if (i4 > 0) {
                long j = l79Var.g;
                int i9 = aec.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i9).r.get(l79Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = wm.e(i9, j);
                }
                if (e != null) {
                    d41.b0(zv1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // w69
    public final boolean b() {
        return true;
    }

    @Override // w69
    public final boolean c() {
        return false;
    }

    @Override // w69
    public final boolean n() {
        return false;
    }

    @Override // w69
    public final void m() {
    }

    @Override // w69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
