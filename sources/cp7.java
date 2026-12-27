// default package

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cp7 {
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

    public cp7() {
        int i = q;
        q = i + 1;
        this.o = i;
    }

    public final boolean a(k5 k5Var, long j) {
        TLRPC.Dialog dialog = (TLRPC.Dialog) wp7.w1(k5Var.a).W.f(j);
        if (dialog == null) {
            return false;
        }
        return b(k5Var, j, dialog, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogCommunity ? r3.X0(r13) == 0 && !r13.unread_mark && r13.unread_mentions_count == 0 : !r3.w2(r13)) == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(k5 k5Var, long j, TLRPC.Dialog dialog, boolean z) {
        TLRPC.Chat O0;
        int i = k5Var.a;
        if (!wp7.w1(i).H2(j) && !this.i.contains(Long.valueOf(j))) {
            if (!this.h.contains(Long.valueOf(j))) {
                if (dialog.folder_id == 0 || (this.g & 128) == 0) {
                    wp7 w1 = wp7.w1(i);
                    a03 r = a03.r(i);
                    if ((this.g & 32) == 0 || !w1.t2(dialog.id, 0L, null) || dialog.unread_mentions_count != 0) {
                        if (!z && (this.g & 64) != 0) {
                        }
                        if (j > 0) {
                            TLRPC.User b2 = w1.b2(Long.valueOf(j));
                            if (b2 != null) {
                                if (!b2.bot) {
                                }
                            }
                        } else if (j < 0 && (O0 = w1.O0(Long.valueOf(-j))) != null) {
                            if (xg2.Y(O0)) {
                                int i2 = this.g;
                                int i3 = wp7.B5;
                                if ((i2 & i3) == i3) {
                                }
                            } else if (xg2.X(i, O0) || (!xg2.T(O0) || O0.megagroup ? (this.g & 4) == 0 : (this.g & 8) == 0)) {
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
        int i2 = wp7.A5;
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
        int i2 = wp7.A5;
        return (i & 1024) > 0;
    }
}
