// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rl3 {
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
    public final /* synthetic */ ul3 q;

    public rl3(ul3 ul3Var) {
        this.q = ul3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
    
        if (wp7.w1(r2).m4.f(-r1.K0) != false) goto L58;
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
        boolean C;
        boolean z4;
        int topicId;
        int topicId2;
        int topicId3;
        int topicId4;
        ul3 ul3Var = this.q;
        int i2 = ul3Var.I0;
        TLRPC.Dialog dialog = (TLRPC.Dialog) wp7.w1(i2).W.f(ul3Var.K0);
        if (dialog == null) {
            if (ul3Var.m1 == 3) {
                long j2 = this.a;
                long j3 = ul3Var.K0;
                if (j2 != j3) {
                    this.a = j3;
                    return true;
                }
            }
            return false;
        }
        hh7 hh7Var = ul3Var.i1;
        int hashCode = hh7Var == null ? 0 : ul3Var.i1.hashCode() + hh7Var.i1();
        long j4 = dialog.read_inbox_max_id + (dialog.read_outbox_max_id << 8) + ((dialog.unread_count + (dialog.unread_mark ? -1 : 0)) << 16) + (dialog.unread_reactions_count > 0 ? 262144 : 0) + (dialog.unread_mentions_count > 0 ? TLObject.FLAG_19 : 0) + (dialog.unread_poll_votes_count > 0 ? TLObject.FLAG_21 : 0);
        if (ul3Var.U()) {
            wp7.w1(i2).m4.i(-ul3Var.K0);
            int[] iArr = h1e.w;
            if (iArr[2] > 0) {
                j4 |= 1048576;
            }
            if (iArr[4] > 0) {
                j4 |= 4194304;
            }
        }
        if (!ul3Var.U() && (ul3Var.Q0 || ul3Var.S)) {
            wp7 w1 = wp7.w1(i2);
            long j5 = ul3Var.K0;
            topicId3 = ul3Var.getTopicId();
            if (!TextUtils.isEmpty(w1.G1(j5, topicId3, true))) {
                wp7 w12 = wp7.w1(i2);
                long j6 = ul3Var.K0;
                topicId4 = ul3Var.getTopicId();
                num = w12.H1(j6, topicId4);
                int measuredWidth = ul3Var.getMeasuredWidth() + (ul3Var.getMeasuredHeight() << 16);
                if (ul3Var.U()) {
                    ArrayList m = wp7.w1(i2).m4.m(-ul3Var.K0);
                    i = m == null ? -1 : m.size();
                    if (i == -1) {
                    }
                    if (!ul3Var.S) {
                        j = j4;
                        z = false;
                        if (ul3Var.Q0) {
                            z2 = c57.e0(i2).V(ul3Var.K0, 0L) != null;
                            U = !z2 ? c57.e0(i2).U(ul3Var.K0, 0L) : null;
                            if (U == null) {
                            }
                            TLRPC.Chat chat = ul3Var.k2;
                            if (chat == null) {
                            }
                            C = wp7.w1(i2).o4.C(ul3Var.K0);
                            if (this.h != measuredWidth) {
                            }
                            if (this.a != ul3Var.K0) {
                            }
                            if (num != null) {
                            }
                            this.a = ul3Var.K0;
                            this.b = hashCode;
                            this.d = dialog.isFolder;
                            this.e = j;
                            this.g = num;
                            this.h = measuredWidth;
                            this.f = r5;
                            this.i = i;
                            this.j = ul3Var.E3;
                            this.k = z3;
                            this.c = C;
                            return true;
                        }
                        z2 = false;
                        U = null;
                        if (U == null) {
                        }
                        TLRPC.Chat chat2 = ul3Var.k2;
                        if (chat2 == null) {
                        }
                        C = wp7.w1(i2).o4.C(ul3Var.K0);
                        if (this.h != measuredWidth) {
                        }
                        if (this.a != ul3Var.K0) {
                        }
                        if (num != null) {
                        }
                        this.a = ul3Var.K0;
                        this.b = hashCode;
                        this.d = dialog.isFolder;
                        this.e = j;
                        this.g = num;
                        this.h = measuredWidth;
                        this.f = r5;
                        this.i = i;
                        this.j = ul3Var.E3;
                        this.k = z3;
                        this.c = C;
                        return true;
                    }
                    c57 e0 = c57.e0(i2);
                    long j7 = ul3Var.K0;
                    topicId = ul3Var.getTopicId();
                    z = false;
                    z2 = e0.V(j7, (long) topicId) != null;
                    if (z2) {
                        j = j4;
                        U = null;
                    } else {
                        c57 e02 = c57.e0(i2);
                        long j8 = ul3Var.K0;
                        topicId2 = ul3Var.getTopicId();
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
                    TLRPC.Chat chat22 = ul3Var.k2;
                    z3 = (chat22 == null && chat22.call_active && chat22.call_not_empty) ? true : z;
                    C = wp7.w1(i2).o4.C(ul3Var.K0);
                    if (this.h != measuredWidth && this.b == hashCode && this.c == C && this.a == ul3Var.K0 && this.d == dialog.isFolder && this.e == j && Objects.equals(this.g, num) && this.i == i && r5 == this.f && this.j == ul3Var.E3 && this.k == z3 && ul3Var.o2 == z2) {
                        return z;
                    }
                    if (this.a != ul3Var.K0) {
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
                    this.a = ul3Var.K0;
                    this.b = hashCode;
                    this.d = dialog.isFolder;
                    this.e = j;
                    this.g = num;
                    this.h = measuredWidth;
                    this.f = r5;
                    this.i = i;
                    this.j = ul3Var.E3;
                    this.k = z3;
                    this.c = C;
                    return true;
                }
                i = 0;
                if (!ul3Var.S) {
                }
            }
        }
        num = null;
        int measuredWidth2 = ul3Var.getMeasuredWidth() + (ul3Var.getMeasuredHeight() << 16);
        if (ul3Var.U()) {
        }
        i = 0;
        if (!ul3Var.S) {
        }
    }

    public final void b() {
        boolean z = this.o;
        ul3 ul3Var = this.q;
        if (z) {
            if (System.currentTimeMillis() - this.p > 100) {
                this.o = false;
            }
            ul3Var.invalidate();
            return;
        }
        Integer num = this.g;
        if (num != null && ul3Var.j3 != null) {
            float f = this.l;
            if (f != 1.0f) {
                this.l = f + 0.08f;
                ul3Var.invalidate();
                this.l = Utilities.i(this.l, 1.0f, 0.0f);
            }
        }
        if (num == null) {
            float f2 = this.l;
            if (f2 != 0.0f) {
                this.l = f2 - 0.08f;
                ul3Var.invalidate();
            }
        }
        this.l = Utilities.i(this.l, 1.0f, 0.0f);
    }
}
