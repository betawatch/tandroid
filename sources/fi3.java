// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fi3 {
    public long a;
    public long b;
    public boolean c;
    public boolean d;
    public long e;
    public int f;
    public Integer g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public float l;
    public boolean m;
    public int n;
    public boolean o = false;
    public long p;
    public final /* synthetic */ ii3 q;

    public fi3(ii3 ii3Var) {
        this.q = ii3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
    
        if (pk7.u1(r2).j4.f(-r1.H0) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014b, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.message) != false) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ff  */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        Integer num;
        int i;
        long j;
        boolean z;
        boolean z2;
        TLRPC.DraftMessage U;
        ?? r5;
        boolean z3;
        boolean B;
        boolean z4;
        int topicId;
        int topicId2;
        int topicId3;
        int topicId4;
        ii3 ii3Var = this.q;
        int i2 = ii3Var.F0;
        TLRPC.Dialog dialog = (TLRPC.Dialog) pk7.u1(i2).T.f(ii3Var.H0);
        if (dialog == null) {
            if (ii3Var.j1 == 3) {
                long j2 = this.a;
                long j3 = ii3Var.H0;
                if (j2 != j3) {
                    this.a = j3;
                    return true;
                }
            }
            return false;
        }
        fc7 fc7Var = ii3Var.f1;
        int hashCode = fc7Var == null ? 0 : ii3Var.f1.hashCode() + fc7Var.i1();
        long j4 = dialog.read_inbox_max_id + (dialog.read_outbox_max_id << 8) + ((dialog.unread_count + (dialog.unread_mark ? -1 : 0)) << 16) + (dialog.unread_reactions_count > 0 ? 262144 : 0) + (dialog.unread_mentions_count > 0 ? TLObject.FLAG_19 : 0) + (dialog.unread_poll_votes_count > 0 ? TLObject.FLAG_21 : 0);
        if (ii3Var.W()) {
            pk7.u1(i2).j4.i(-ii3Var.H0);
            int[] iArr = sbc.w;
            if (iArr[2] > 0) {
                j4 |= 1048576;
            }
            if (iArr[4] > 0) {
                j4 |= 4194304;
            }
        }
        if (!ii3Var.W() && (ii3Var.N0 || ii3Var.P)) {
            pk7 u1 = pk7.u1(i2);
            long j5 = ii3Var.H0;
            topicId3 = ii3Var.getTopicId();
            if (!TextUtils.isEmpty(u1.E1(j5, topicId3, true))) {
                pk7 u12 = pk7.u1(i2);
                long j6 = ii3Var.H0;
                topicId4 = ii3Var.getTopicId();
                num = u12.F1(j6, topicId4);
                int measuredWidth = ii3Var.getMeasuredWidth() + (ii3Var.getMeasuredHeight() << 16);
                if (ii3Var.W()) {
                    ArrayList m = pk7.u1(i2).j4.m(-ii3Var.H0);
                    i = m == null ? -1 : m.size();
                    if (i == -1) {
                    }
                    if (!ii3Var.P) {
                        j = j4;
                        z = false;
                        if (ii3Var.N0) {
                            z2 = uz6.e0(i2).V(ii3Var.H0, 0L) != null;
                            U = !z2 ? uz6.e0(i2).U(ii3Var.H0, 0L) : null;
                            if (U == null) {
                            }
                            TLRPC.Chat chat = ii3Var.g2;
                            if (chat == null) {
                            }
                            B = pk7.u1(i2).l4.B(ii3Var.H0);
                            if (this.h != measuredWidth) {
                            }
                            if (this.a != ii3Var.H0) {
                            }
                            if (num != null) {
                            }
                            this.a = ii3Var.H0;
                            this.b = hashCode;
                            this.d = dialog.isFolder;
                            this.e = j;
                            this.g = num;
                            this.h = measuredWidth;
                            this.f = r5;
                            this.i = i;
                            this.j = ii3Var.A3;
                            this.k = z3;
                            this.c = B;
                            return true;
                        }
                        z2 = false;
                        U = null;
                        if (U == null) {
                        }
                        TLRPC.Chat chat2 = ii3Var.g2;
                        if (chat2 == null) {
                        }
                        B = pk7.u1(i2).l4.B(ii3Var.H0);
                        if (this.h != measuredWidth) {
                        }
                        if (this.a != ii3Var.H0) {
                        }
                        if (num != null) {
                        }
                        this.a = ii3Var.H0;
                        this.b = hashCode;
                        this.d = dialog.isFolder;
                        this.e = j;
                        this.g = num;
                        this.h = measuredWidth;
                        this.f = r5;
                        this.i = i;
                        this.j = ii3Var.A3;
                        this.k = z3;
                        this.c = B;
                        return true;
                    }
                    uz6 e0 = uz6.e0(i2);
                    long j7 = ii3Var.H0;
                    topicId = ii3Var.getTopicId();
                    z = false;
                    z2 = e0.V(j7, (long) topicId) != null;
                    if (z2) {
                        j = j4;
                        U = null;
                    } else {
                        uz6 e02 = uz6.e0(i2);
                        long j8 = ii3Var.H0;
                        topicId2 = ii3Var.getTopicId();
                        j = j4;
                        U = e02.U(j8, topicId2);
                    }
                    if (U != null) {
                    }
                    if (U == null) {
                        r5 = z;
                    } else {
                        int hashCode2 = U.message.hashCode();
                        TLRPC.InputReplyTo inputReplyTo = U.reply_to;
                        r5 = (inputReplyTo != null ? inputReplyTo.reply_to_msg_id << 16 : z) + hashCode2;
                    }
                    TLRPC.Chat chat22 = ii3Var.g2;
                    z3 = (chat22 == null && chat22.call_active && chat22.call_not_empty) ? true : z;
                    B = pk7.u1(i2).l4.B(ii3Var.H0);
                    if (this.h != measuredWidth && this.b == hashCode && this.c == B && this.a == ii3Var.H0 && this.d == dialog.isFolder && this.e == j && Objects.equals(this.g, num) && this.i == i && r5 == this.f && this.j == ii3Var.A3 && this.k == z3 && ii3Var.k2 == z2) {
                        return z;
                    }
                    if (this.a != ii3Var.H0) {
                        this.l = num == null ? 0.0f : 1.0f;
                        this.o = z;
                    } else if (!Objects.equals(this.g, num) || this.o) {
                        if (this.o) {
                            if (this.b != hashCode) {
                                z4 = false;
                                this.o = false;
                                if (this.b == hashCode) {
                                    this.m = z4;
                                } else {
                                    this.m = true;
                                }
                            }
                        } else if (num == null) {
                            this.o = true;
                            this.p = System.currentTimeMillis();
                        }
                        z4 = false;
                        if (this.b == hashCode) {
                        }
                    }
                    if (num != null) {
                        this.n = num.intValue();
                    }
                    this.a = ii3Var.H0;
                    this.b = hashCode;
                    this.d = dialog.isFolder;
                    this.e = j;
                    this.g = num;
                    this.h = measuredWidth;
                    this.f = r5;
                    this.i = i;
                    this.j = ii3Var.A3;
                    this.k = z3;
                    this.c = B;
                    return true;
                }
                i = 0;
                if (!ii3Var.P) {
                }
            }
        }
        num = null;
        int measuredWidth2 = ii3Var.getMeasuredWidth() + (ii3Var.getMeasuredHeight() << 16);
        if (ii3Var.W()) {
        }
        i = 0;
        if (!ii3Var.P) {
        }
    }

    public final void b() {
        boolean z = this.o;
        ii3 ii3Var = this.q;
        if (z) {
            if (System.currentTimeMillis() - this.p > 100) {
                this.o = false;
            }
            ii3Var.invalidate();
            return;
        }
        Integer num = this.g;
        if (num != null && ii3Var.f3 != null) {
            float f = this.l;
            if (f != 1.0f) {
                this.l = f + 0.08f;
                ii3Var.invalidate();
                this.l = Utilities.i(this.l, 1.0f, 0.0f);
            }
        }
        if (num == null) {
            float f2 = this.l;
            if (f2 != 0.0f) {
                this.l = f2 - 0.08f;
                ii3Var.invalidate();
            }
        }
        this.l = Utilities.i(this.l, 1.0f, 0.0f);
    }
}
