// default package

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mf7 {
    public static int q = 10;
    public int a;
    public String b;
    public int d;
    public volatile int e;
    public int f;
    public int g;
    public int m;
    public boolean n;
    public final int o;
    public boolean p;
    public ArrayList c = new ArrayList();
    public ArrayList h = new ArrayList();
    public ArrayList i = new ArrayList();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public mf7() {
        int i = q;
        q = i + 1;
        this.o = i;
    }

    public final boolean a(l5 l5Var, long j) {
        qub qubVar = (qub) gg7.w1(l5Var.a).W.f(j);
        if (qubVar == null) {
            return false;
        }
        return b(l5Var, j, qubVar, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if ((r13 instanceof fvb ? r3.X0(r13) == 0 && !r13.unread_mark && r13.unread_mentions_count == 0 : !r3.w2(r13)) == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(l5 l5Var, long j, qub qubVar, boolean z) {
        iqb O0;
        int i = l5Var.a;
        if (!gg7.w1(i).H2(j) && !this.i.contains(Long.valueOf(j))) {
            if (!this.h.contains(Long.valueOf(j))) {
                if (qubVar.folder_id == 0 || (this.g & 128) == 0) {
                    gg7 w1 = gg7.w1(i);
                    uv2 r = uv2.r(i);
                    if ((this.g & 32) == 0 || !w1.t2(qubVar.id, 0L, null) || qubVar.unread_mentions_count != 0) {
                        if (!z && (this.g & 64) != 0) {
                        }
                        if (j > 0) {
                            s8d b2 = w1.b2(Long.valueOf(j));
                            if (b2 != null) {
                                if (!b2.bot) {
                                }
                            }
                        } else if (j < 0 && (O0 = w1.O0(Long.valueOf(-j))) != null) {
                            if (gd2.Y(O0)) {
                                int i2 = this.g;
                                int i3 = gg7.B5;
                                if ((i2 & i3) == i3) {
                                }
                            } else if (gd2.X(i, O0) || (!gd2.T(O0) || O0.megagroup ? (this.g & 4) == 0 : (this.g & 8) == 0)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean c() {
        int i = this.g;
        int i2 = gg7.A5;
        return (i & 512) > 0;
    }

    public final boolean d() {
        return this.a == 0;
    }

    public final boolean e() {
        if (!c()) {
            return false;
        }
        int i = this.g;
        int i2 = gg7.A5;
        return (i & 1024) > 0;
    }
}
