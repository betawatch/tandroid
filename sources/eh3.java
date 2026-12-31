// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eh3 {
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
    public final /* synthetic */ hh3 q;

    public eh3(hh3 hh3Var) {
        this.q = hh3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
    
        if (gg7.w1(r2).m4.f(-r1.K0) != false) goto L58;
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
        svb U;
        ?? r5;
        boolean z3;
        boolean F;
        boolean z4;
        int topicId;
        int topicId2;
        int topicId3;
        int topicId4;
        hh3 hh3Var = this.q;
        int i2 = hh3Var.I0;
        qub qubVar = (qub) gg7.w1(i2).W.f(hh3Var.K0);
        if (qubVar == null) {
            if (hh3Var.m1 == 3) {
                long j2 = this.a;
                long j3 = hh3Var.K0;
                if (j2 != j3) {
                    this.a = j3;
                    return true;
                }
            }
            return false;
        }
        z77 z77Var = hh3Var.i1;
        int hashCode = z77Var == null ? 0 : hh3Var.i1.hashCode() + z77Var.j1();
        long j4 = qubVar.read_inbox_max_id + (qubVar.read_outbox_max_id << 8) + ((qubVar.unread_count + (qubVar.unread_mark ? -1 : 0)) << 16) + (qubVar.unread_reactions_count > 0 ? 262144 : 0) + (qubVar.unread_mentions_count > 0 ? TLObject.FLAG_19 : 0) + (qubVar.unread_poll_votes_count > 0 ? TLObject.FLAG_21 : 0);
        if (hh3Var.V()) {
            gg7.w1(i2).m4.i(-hh3Var.K0);
            int[] iArr = r5f.w;
            if (iArr[2] > 0) {
                j4 |= 1048576;
            }
            if (iArr[4] > 0) {
                j4 |= 4194304;
            }
        }
        if (!hh3Var.V() && (hh3Var.Q0 || hh3Var.S)) {
            gg7 w1 = gg7.w1(i2);
            long j5 = hh3Var.K0;
            topicId3 = hh3Var.getTopicId();
            if (!TextUtils.isEmpty(w1.G1(j5, topicId3, true))) {
                gg7 w12 = gg7.w1(i2);
                long j6 = hh3Var.K0;
                topicId4 = hh3Var.getTopicId();
                num = w12.H1(j6, topicId4);
                int measuredWidth = hh3Var.getMeasuredWidth() + (hh3Var.getMeasuredHeight() << 16);
                if (hh3Var.V()) {
                    ArrayList m = gg7.w1(i2).m4.m(-hh3Var.K0);
                    i = m == null ? -1 : m.size();
                    if (i == -1) {
                    }
                    if (!hh3Var.S) {
                        j = j4;
                        z = false;
                        if (hh3Var.Q0) {
                            z2 = cw6.e0(i2).V(hh3Var.K0, 0L) != null;
                            U = !z2 ? cw6.e0(i2).U(hh3Var.K0, 0L) : null;
                            if (U == null) {
                            }
                            iqb iqbVar = hh3Var.k2;
                            if (iqbVar == null) {
                            }
                            F = gg7.w1(i2).o4.F(hh3Var.K0);
                            if (this.h != measuredWidth) {
                            }
                            if (this.a != hh3Var.K0) {
                            }
                            if (num != null) {
                            }
                            this.a = hh3Var.K0;
                            this.b = hashCode;
                            this.d = qubVar.isFolder;
                            this.e = j;
                            this.g = num;
                            this.h = measuredWidth;
                            this.f = r5;
                            this.i = i;
                            this.j = hh3Var.E3;
                            this.k = z3;
                            this.c = F;
                            return true;
                        }
                        z2 = false;
                        U = null;
                        if (U == null) {
                        }
                        iqb iqbVar2 = hh3Var.k2;
                        if (iqbVar2 == null) {
                        }
                        F = gg7.w1(i2).o4.F(hh3Var.K0);
                        if (this.h != measuredWidth) {
                        }
                        if (this.a != hh3Var.K0) {
                        }
                        if (num != null) {
                        }
                        this.a = hh3Var.K0;
                        this.b = hashCode;
                        this.d = qubVar.isFolder;
                        this.e = j;
                        this.g = num;
                        this.h = measuredWidth;
                        this.f = r5;
                        this.i = i;
                        this.j = hh3Var.E3;
                        this.k = z3;
                        this.c = F;
                        return true;
                    }
                    cw6 e0 = cw6.e0(i2);
                    long j7 = hh3Var.K0;
                    topicId = hh3Var.getTopicId();
                    z = false;
                    z2 = e0.V(j7, (long) topicId) != null;
                    if (z2) {
                        j = j4;
                        U = null;
                    } else {
                        cw6 e02 = cw6.e0(i2);
                        long j8 = hh3Var.K0;
                        topicId2 = hh3Var.getTopicId();
                        j = j4;
                        U = e02.U(j8, topicId2);
                    }
                    if (U != null) {
                    }
                    if (U == null) {
                        r5 = z;
                    } else {
                        int hashCode2 = U.message.hashCode();
                        l5c l5cVar = U.reply_to;
                        r5 = (l5cVar != null ? l5cVar.reply_to_msg_id << 16 : z) + hashCode2;
                    }
                    iqb iqbVar22 = hh3Var.k2;
                    z3 = (iqbVar22 == null && iqbVar22.call_active && iqbVar22.call_not_empty) ? true : z;
                    F = gg7.w1(i2).o4.F(hh3Var.K0);
                    if (this.h != measuredWidth && this.b == hashCode && this.c == F && this.a == hh3Var.K0 && this.d == qubVar.isFolder && this.e == j && Objects.equals(this.g, num) && this.i == i && r5 == this.f && this.j == hh3Var.E3 && this.k == z3 && hh3Var.o2 == z2) {
                        return z;
                    }
                    if (this.a != hh3Var.K0) {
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
                    this.a = hh3Var.K0;
                    this.b = hashCode;
                    this.d = qubVar.isFolder;
                    this.e = j;
                    this.g = num;
                    this.h = measuredWidth;
                    this.f = r5;
                    this.i = i;
                    this.j = hh3Var.E3;
                    this.k = z3;
                    this.c = F;
                    return true;
                }
                i = 0;
                if (!hh3Var.S) {
                }
            }
        }
        num = null;
        int measuredWidth2 = hh3Var.getMeasuredWidth() + (hh3Var.getMeasuredHeight() << 16);
        if (hh3Var.V()) {
        }
        i = 0;
        if (!hh3Var.S) {
        }
    }

    public final void b() {
        boolean z = this.o;
        hh3 hh3Var = this.q;
        if (z) {
            if (System.currentTimeMillis() - this.p > 100) {
                this.o = false;
            }
            hh3Var.invalidate();
            return;
        }
        Integer num = this.g;
        if (num != null && hh3Var.j3 != null) {
            float f = this.l;
            if (f != 1.0f) {
                this.l = f + 0.08f;
                hh3Var.invalidate();
                this.l = Utilities.i(this.l, 1.0f, 0.0f);
            }
        }
        if (num == null) {
            float f2 = this.l;
            if (f2 != 0.0f) {
                this.l = f2 - 0.08f;
                hh3Var.invalidate();
            }
        }
        this.l = Utilities.i(this.l, 1.0f, 0.0f);
    }
}
