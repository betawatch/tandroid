// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uf3 {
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
    public final /* synthetic */ xf3 q;

    public uf3(xf3 xf3Var) {
        this.q = xf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
    
        if (ce7.s1(r2).h4.e(-r1.I0) != false) goto L58;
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
        TLRPC.DraftMessage T;
        ?? r5;
        boolean z3;
        boolean A;
        boolean z4;
        int topicId;
        int topicId2;
        int topicId3;
        int topicId4;
        xf3 xf3Var = this.q;
        int i2 = xf3Var.G0;
        TLRPC.Dialog dialog = (TLRPC.Dialog) ce7.s1(i2).R.f(xf3Var.I0);
        if (dialog == null) {
            if (xf3Var.k1 == 3) {
                long j2 = this.a;
                long j3 = xf3Var.I0;
                if (j2 != j3) {
                    this.a = j3;
                    return true;
                }
            }
            return false;
        }
        y57 y57Var = xf3Var.g1;
        int hashCode = y57Var == null ? 0 : xf3Var.g1.hashCode() + y57Var.e1();
        long j4 = dialog.read_inbox_max_id + (dialog.read_outbox_max_id << 8) + ((dialog.unread_count + (dialog.unread_mark ? -1 : 0)) << 16) + (dialog.unread_reactions_count > 0 ? 262144 : 0) + (dialog.unread_mentions_count > 0 ? TLObject.FLAG_19 : 0) + (dialog.unread_poll_votes_count > 0 ? TLObject.FLAG_21 : 0);
        if (xf3Var.Y()) {
            ce7.s1(i2).h4.h(-xf3Var.I0);
            int[] iArr = h1c.w;
            if (iArr[2] > 0) {
                j4 |= 1048576;
            }
            if (iArr[4] > 0) {
                j4 |= 4194304;
            }
        }
        if (!xf3Var.Y() && (xf3Var.O0 || xf3Var.Q)) {
            ce7 s1 = ce7.s1(i2);
            long j5 = xf3Var.I0;
            topicId3 = xf3Var.getTopicId();
            if (!TextUtils.isEmpty(s1.C1(j5, topicId3, true))) {
                ce7 s12 = ce7.s1(i2);
                long j6 = xf3Var.I0;
                topicId4 = xf3Var.getTopicId();
                num = s12.D1(j6, topicId4);
                int measuredWidth = xf3Var.getMeasuredWidth() + (xf3Var.getMeasuredHeight() << 16);
                if (xf3Var.Y()) {
                    ArrayList l = ce7.s1(i2).h4.l(-xf3Var.I0);
                    i = l == null ? -1 : l.size();
                    if (i == -1) {
                    }
                    if (!xf3Var.Q) {
                        j = j4;
                        z = false;
                        if (xf3Var.O0) {
                            z2 = ot6.d0(i2).U(xf3Var.I0, 0L) != null;
                            T = !z2 ? ot6.d0(i2).T(xf3Var.I0, 0L) : null;
                            if (T == null) {
                            }
                            TLRPC.Chat chat = xf3Var.h2;
                            if (chat == null) {
                            }
                            A = ce7.s1(i2).j4.A(xf3Var.I0);
                            if (this.h != measuredWidth) {
                            }
                            if (this.a != xf3Var.I0) {
                            }
                            if (num != null) {
                            }
                            this.a = xf3Var.I0;
                            this.b = hashCode;
                            this.d = dialog.isFolder;
                            this.e = j;
                            this.g = num;
                            this.h = measuredWidth;
                            this.f = r5;
                            this.i = i;
                            this.j = xf3Var.B3;
                            this.k = z3;
                            this.c = A;
                            return true;
                        }
                        z2 = false;
                        T = null;
                        if (T == null) {
                        }
                        TLRPC.Chat chat2 = xf3Var.h2;
                        if (chat2 == null) {
                        }
                        A = ce7.s1(i2).j4.A(xf3Var.I0);
                        if (this.h != measuredWidth) {
                        }
                        if (this.a != xf3Var.I0) {
                        }
                        if (num != null) {
                        }
                        this.a = xf3Var.I0;
                        this.b = hashCode;
                        this.d = dialog.isFolder;
                        this.e = j;
                        this.g = num;
                        this.h = measuredWidth;
                        this.f = r5;
                        this.i = i;
                        this.j = xf3Var.B3;
                        this.k = z3;
                        this.c = A;
                        return true;
                    }
                    ot6 d0 = ot6.d0(i2);
                    long j7 = xf3Var.I0;
                    topicId = xf3Var.getTopicId();
                    z = false;
                    z2 = d0.U(j7, (long) topicId) != null;
                    if (z2) {
                        j = j4;
                        T = null;
                    } else {
                        ot6 d02 = ot6.d0(i2);
                        long j8 = xf3Var.I0;
                        topicId2 = xf3Var.getTopicId();
                        j = j4;
                        T = d02.T(j8, topicId2);
                    }
                    if (T != null) {
                    }
                    if (T == null) {
                        r5 = z;
                    } else {
                        int hashCode2 = T.message.hashCode();
                        TLRPC.InputReplyTo inputReplyTo = T.reply_to;
                        r5 = (inputReplyTo != null ? inputReplyTo.reply_to_msg_id << 16 : z) + hashCode2;
                    }
                    TLRPC.Chat chat22 = xf3Var.h2;
                    z3 = (chat22 == null && chat22.call_active && chat22.call_not_empty) ? true : z;
                    A = ce7.s1(i2).j4.A(xf3Var.I0);
                    if (this.h != measuredWidth && this.b == hashCode && this.c == A && this.a == xf3Var.I0 && this.d == dialog.isFolder && this.e == j && Objects.equals(this.g, num) && this.i == i && r5 == this.f && this.j == xf3Var.B3 && this.k == z3 && xf3Var.l2 == z2) {
                        return z;
                    }
                    if (this.a != xf3Var.I0) {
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
                    this.a = xf3Var.I0;
                    this.b = hashCode;
                    this.d = dialog.isFolder;
                    this.e = j;
                    this.g = num;
                    this.h = measuredWidth;
                    this.f = r5;
                    this.i = i;
                    this.j = xf3Var.B3;
                    this.k = z3;
                    this.c = A;
                    return true;
                }
                i = 0;
                if (!xf3Var.Q) {
                }
            }
        }
        num = null;
        int measuredWidth2 = xf3Var.getMeasuredWidth() + (xf3Var.getMeasuredHeight() << 16);
        if (xf3Var.Y()) {
        }
        i = 0;
        if (!xf3Var.Q) {
        }
    }

    public final void b() {
        boolean z = this.o;
        xf3 xf3Var = this.q;
        if (z) {
            if (System.currentTimeMillis() - this.p > 100) {
                this.o = false;
            }
            xf3Var.invalidate();
            return;
        }
        Integer num = this.g;
        if (num != null && xf3Var.g3 != null) {
            float f = this.l;
            if (f != 1.0f) {
                this.l = f + 0.08f;
                xf3Var.invalidate();
                this.l = Utilities.i(this.l, 1.0f, 0.0f);
            }
        }
        if (num == null) {
            float f2 = this.l;
            if (f2 != 0.0f) {
                this.l = f2 - 0.08f;
                xf3Var.invalidate();
            }
        }
        this.l = Utilities.i(this.l, 1.0f, 0.0f);
    }
}
