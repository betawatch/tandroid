// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class js1 implements v79 {
    public final /* synthetic */ cv1 a;

    public js1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // v79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        a77 a77Var;
        TLRPC.Message message;
        cv1 cv1Var = this.a;
        is1 is1Var = cv1Var.Qb;
        SparseArray[] sparseArrayArr = cv1Var.o6;
        if (is1Var != null) {
            if (cv1Var.a() == cv1Var.getUserConfig().e() && !cv1Var.getUserConfig().p()) {
                new io8((e) cv1Var, 24, true).show();
                cv1Var.K5(false);
                return;
            }
            boolean contains = cv1Var.Qb.getSelectedReactions().contains(k89Var);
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
                    a77 a77Var2 = (a77) sparseArrayArr[i3].valueAt(i6);
                    if (a77Var2.z2()) {
                        v67 t7 = cv1Var.t7(a77Var2);
                        if (t7 != null && !hashSet2.contains(Long.valueOf(t7.a))) {
                            hashSet2.add(Long.valueOf(t7.a));
                            a77Var2 = t7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (a77Var2.v2(k89Var) == contains) {
                        int i7 = i3;
                        a77Var = a77Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        cv1Var.vb(cv1Var.K6(a77Var2.e1(), false), a77Var, null, null, 0.0f, 0.0f, k89Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        a77Var = a77Var2;
                    }
                    if (a77Var.k != null) {
                        boolean z7 = cv1Var.D0.O;
                        if (z7) {
                            a77 a77Var3 = (a77) cv1Var.G6[0].get(a77Var.e1());
                            if (a77Var3 != null && (message = a77Var3.k) != null) {
                                message.reactions = a77Var.k.reactions;
                            }
                        } else if (!z7 && cv1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (cv1Var.D0.O && !a77Var.v2(cv1Var.F3)) {
                        v67 t72 = cv1Var.t7(a77Var);
                        if (t72 != null) {
                            ArrayList arrayList = t72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                cv1Var.getMediaDataController().Q1(((a77) arrayList.get(i8)).e1());
                            }
                        } else {
                            cv1Var.getMediaDataController().Q1(a77Var.e1());
                        }
                        if7 if7Var = cv1Var.b4;
                        if (if7Var != null) {
                            if7Var.f();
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
                cv1Var.Rc(z4);
            }
            cv1Var.K5(true);
            if (i4 > 0) {
                long j = k89Var.g;
                int i9 = wec.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(i9).r.get(k89Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = wl.e(i9, j);
                }
                if (e != null) {
                    e31.b0(cv1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // v79
    public final boolean b() {
        return true;
    }

    @Override // v79
    public final boolean c() {
        return false;
    }

    @Override // v79
    public final boolean q() {
        return false;
    }

    @Override // v79
    public final void n() {
    }

    @Override // v79
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
