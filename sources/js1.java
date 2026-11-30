// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class js1 implements p69 {
    public final /* synthetic */ cv1 a;

    public js1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // p69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        y57 y57Var;
        TLRPC.Message message;
        cv1 cv1Var = this.a;
        is1 is1Var = cv1Var.Nb;
        SparseArray[] sparseArrayArr = cv1Var.o6;
        if (is1Var != null) {
            if (cv1Var.a() == cv1Var.getUserConfig().e() && !cv1Var.getUserConfig().p()) {
                new an8((e) cv1Var, 24, true).show();
                cv1Var.K5(false);
                return;
            }
            boolean contains = cv1Var.Nb.getSelectedReactions().contains(e79Var);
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
                    y57 y57Var2 = (y57) sparseArrayArr[i3].valueAt(i6);
                    if (y57Var2.z2()) {
                        t57 u7 = cv1Var.u7(y57Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            y57Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (y57Var2.v2(e79Var) == contains) {
                        int i7 = i3;
                        y57Var = y57Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        cv1Var.vb(cv1Var.K6(y57Var2.e1(), false), y57Var, null, null, 0.0f, 0.0f, e79Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        y57Var = y57Var2;
                    }
                    if (y57Var.k != null) {
                        boolean z7 = cv1Var.D0.O;
                        if (z7) {
                            y57 y57Var3 = (y57) cv1Var.G6[0].get(y57Var.e1());
                            if (y57Var3 != null && (message = y57Var3.k) != null) {
                                message.reactions = y57Var.k.reactions;
                            }
                        } else if (!z7 && cv1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (cv1Var.D0.O && !y57Var.v2(cv1Var.F3)) {
                        t57 u72 = cv1Var.u7(y57Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                cv1Var.getMediaDataController().Q1(((y57) arrayList.get(i8)).e1());
                            }
                        } else {
                            cv1Var.getMediaDataController().Q1(y57Var.e1());
                        }
                        ge7 ge7Var = cv1Var.b4;
                        if (ge7Var != null) {
                            ge7Var.f();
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
                long j = e79Var.g;
                int i9 = pdc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i9).r.get(e79Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = vl.e(i9, j);
                }
                if (e != null) {
                    e31.b0(cv1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // p69
    public final boolean b() {
        return true;
    }

    @Override // p69
    public final boolean c() {
        return false;
    }

    @Override // p69
    public final boolean n() {
        return false;
    }

    @Override // p69
    public final void k() {
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
