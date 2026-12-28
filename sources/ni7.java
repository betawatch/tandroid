// default package

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ni7 {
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

    public ni7() {
        int i = q;
        q = i + 1;
        this.o = i;
    }

    public final boolean a(j5 j5Var, long j) {
        yxb yxbVar = (yxb) gj7.w1(j5Var.a).W.f(j);
        if (yxbVar == null) {
            return false;
        }
        return b(j5Var, j, yxbVar, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if ((r13 instanceof jyb ? r3.X0(r13) == 0 && !r13.unread_mark && r13.unread_mentions_count == 0 : !r3.w2(r13)) == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(j5 j5Var, long j, yxb yxbVar, boolean z) {
        tub O0;
        int i = j5Var.a;
        if (!gj7.w1(i).H2(j) && !this.i.contains(Long.valueOf(j))) {
            if (!this.h.contains(Long.valueOf(j))) {
                if (yxbVar.folder_id == 0 || (this.g & 128) == 0) {
                    gj7 w1 = gj7.w1(i);
                    hx2 r = hx2.r(i);
                    if ((this.g & 32) == 0 || !w1.t2(yxbVar.id, 0L, null) || yxbVar.unread_mentions_count != 0) {
                        if (!z && (this.g & 64) != 0) {
                        }
                        if (j > 0) {
                            qzc b2 = w1.b2(Long.valueOf(j));
                            if (b2 != null) {
                                if (!b2.bot) {
                                }
                            }
                        } else if (j < 0 && (O0 = w1.O0(Long.valueOf(-j))) != null) {
                            if (pe2.Y(O0)) {
                                int i2 = this.g;
                                int i3 = gj7.B5;
                                if ((i2 & i3) == i3) {
                                }
                            } else if (pe2.X(i, O0) || (!pe2.T(O0) || O0.megagroup ? (this.g & 4) == 0 : (this.g & 8) == 0)) {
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
        int i2 = gj7.A5;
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
        int i2 = gj7.A5;
        return (i & 1024) > 0;
    }
}
