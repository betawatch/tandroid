// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ns1 implements b99 {
    public final /* synthetic */ wu1 a;

    public ns1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override // b99
    public final boolean C0() {
        return false;
    }

    @Override // b99
    public final boolean O1() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // b99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        z77 z77Var;
        fac facVar;
        wu1 wu1Var = this.a;
        ms1 ms1Var = wu1Var.fc;
        SparseArray[] sparseArrayArr = wu1Var.t6;
        if (ms1Var != null) {
            if (wu1Var.a() == wu1Var.getUserConfig().e() && !wu1Var.getUserConfig().p()) {
                new gq8((e) wu1Var, 24, true).show();
                wu1Var.S5(false);
                return;
            }
            boolean contains = wu1Var.fc.getSelectedReactions().contains(p99Var);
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
                    z77 z77Var2 = (z77) sparseArrayArr[i3].valueAt(i6);
                    if (z77Var2.L2()) {
                        u77 D7 = wu1Var.D7(z77Var2);
                        if (D7 != null && !hashSet2.contains(Long.valueOf(D7.a))) {
                            hashSet2.add(Long.valueOf(D7.a));
                            z77Var2 = D7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (z77Var2.G2(p99Var) == contains) {
                        int i7 = i3;
                        z77Var = z77Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        wu1Var.Hb(wu1Var.U6(z77Var2.j1(), false), z77Var, null, null, 0.0f, 0.0f, p99Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        z77Var = z77Var2;
                    }
                    if (z77Var.k != null) {
                        boolean z7 = wu1Var.H0.R;
                        if (z7) {
                            z77 z77Var3 = (z77) wu1Var.L6[0].get(z77Var.j1());
                            if (z77Var3 != null && (facVar = z77Var3.k) != null) {
                                facVar.reactions = z77Var.k.reactions;
                            }
                        } else if (!z7 && wu1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (wu1Var.H0.R && !z77Var.G2(wu1Var.J3)) {
                        u77 D72 = wu1Var.D7(z77Var);
                        if (D72 != null) {
                            ArrayList arrayList = D72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                wu1Var.getMediaDataController().R1(((z77) arrayList.get(i8)).j1());
                            }
                        } else {
                            wu1Var.getMediaDataController().R1(z77Var.j1());
                        }
                        kg7 kg7Var = wu1Var.f4;
                        if (kg7Var != null) {
                            kg7Var.f();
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
                wu1Var.md(z4);
            }
            wu1Var.S5(true);
            if (i4 > 0) {
                long j = p99Var.g;
                int i9 = zhf.w0;
                if (j == 0) {
                    blb blbVar = (blb) cw6.e0(i9).r.get(p99Var.f);
                    if (blbVar == null) {
                        return;
                    } else {
                        e = blbVar.activate_animation;
                    }
                } else {
                    e = en.e(i9, j);
                }
                if (e != null) {
                    j41.b0(wu1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // b99
    public final boolean p0() {
        return true;
    }

    @Override // b99
    public final void p1() {
    }

    @Override // b99
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
