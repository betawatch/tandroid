// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cg3 {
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
    public final /* synthetic */ fg3 q;

    public cg3(fg3 fg3Var) {
        this.q = fg3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
    
        if (rd7.w1(r2).m4.f(-r1.K0) != false) goto L58;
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
        ysb U;
        ?? r5;
        boolean z3;
        boolean F;
        boolean z4;
        int topicId;
        int topicId2;
        int topicId3;
        int topicId4;
        fg3 fg3Var = this.q;
        int i2 = fg3Var.I0;
        krb krbVar = (krb) rd7.w1(i2).W.f(fg3Var.K0);
        if (krbVar == null) {
            if (fg3Var.m1 == 3) {
                long j2 = this.a;
                long j3 = fg3Var.K0;
                if (j2 != j3) {
                    this.a = j3;
                    return true;
                }
            }
            return false;
        }
        n57 n57Var = fg3Var.i1;
        int hashCode = n57Var == null ? 0 : fg3Var.i1.hashCode() + n57Var.j1();
        long j4 = krbVar.read_inbox_max_id + (krbVar.read_outbox_max_id << 8) + ((krbVar.unread_count + (krbVar.unread_mark ? -1 : 0)) << 16) + (krbVar.unread_reactions_count > 0 ? 262144 : 0) + (krbVar.unread_mentions_count > 0 ? TLObject.FLAG_19 : 0) + (krbVar.unread_poll_votes_count > 0 ? TLObject.FLAG_21 : 0);
        if (fg3Var.S()) {
            rd7.w1(i2).m4.i(-fg3Var.K0);
            int[] iArr = t5f.w;
            if (iArr[2] > 0) {
                j4 |= 1048576;
            }
            if (iArr[4] > 0) {
                j4 |= 4194304;
            }
        }
        if (!fg3Var.S() && (fg3Var.Q0 || fg3Var.S)) {
            rd7 w1 = rd7.w1(i2);
            long j5 = fg3Var.K0;
            topicId3 = fg3Var.getTopicId();
            if (!TextUtils.isEmpty(w1.G1(j5, topicId3, true))) {
                rd7 w12 = rd7.w1(i2);
                long j6 = fg3Var.K0;
                topicId4 = fg3Var.getTopicId();
                num = w12.H1(j6, topicId4);
                int measuredWidth = fg3Var.getMeasuredWidth() + (fg3Var.getMeasuredHeight() << 16);
                if (fg3Var.S()) {
                    ArrayList m = rd7.w1(i2).m4.m(-fg3Var.K0);
                    i = m == null ? -1 : m.size();
                    if (i == -1) {
                    }
                    if (!fg3Var.S) {
                        j = j4;
                        z = false;
                        if (fg3Var.Q0) {
                            z2 = ut6.e0(i2).V(fg3Var.K0, 0L) != null;
                            U = !z2 ? ut6.e0(i2).U(fg3Var.K0, 0L) : null;
                            if (U == null) {
                            }
                            jlb jlbVar = fg3Var.k2;
                            if (jlbVar == null) {
                            }
                            F = rd7.w1(i2).o4.F(fg3Var.K0);
                            if (this.h != measuredWidth) {
                            }
                            if (this.a != fg3Var.K0) {
                            }
                            if (num != null) {
                            }
                            this.a = fg3Var.K0;
                            this.b = hashCode;
                            this.d = krbVar.isFolder;
                            this.e = j;
                            this.g = num;
                            this.h = measuredWidth;
                            this.f = r5;
                            this.i = i;
                            this.j = fg3Var.E3;
                            this.k = z3;
                            this.c = F;
                            return true;
                        }
                        z2 = false;
                        U = null;
                        if (U == null) {
                        }
                        jlb jlbVar2 = fg3Var.k2;
                        if (jlbVar2 == null) {
                        }
                        F = rd7.w1(i2).o4.F(fg3Var.K0);
                        if (this.h != measuredWidth) {
                        }
                        if (this.a != fg3Var.K0) {
                        }
                        if (num != null) {
                        }
                        this.a = fg3Var.K0;
                        this.b = hashCode;
                        this.d = krbVar.isFolder;
                        this.e = j;
                        this.g = num;
                        this.h = measuredWidth;
                        this.f = r5;
                        this.i = i;
                        this.j = fg3Var.E3;
                        this.k = z3;
                        this.c = F;
                        return true;
                    }
                    ut6 e0 = ut6.e0(i2);
                    long j7 = fg3Var.K0;
                    topicId = fg3Var.getTopicId();
                    z = false;
                    z2 = e0.V(j7, (long) topicId) != null;
                    if (z2) {
                        j = j4;
                        U = null;
                    } else {
                        ut6 e02 = ut6.e0(i2);
                        long j8 = fg3Var.K0;
                        topicId2 = fg3Var.getTopicId();
                        j = j4;
                        U = e02.U(j8, topicId2);
                    }
                    if (U != null) {
                    }
                    if (U == null) {
                        r5 = z;
                    } else {
                        int hashCode2 = U.message.hashCode();
                        v3c v3cVar = U.reply_to;
                        r5 = (v3cVar != null ? v3cVar.reply_to_msg_id << 16 : z) + hashCode2;
                    }
                    jlb jlbVar22 = fg3Var.k2;
                    z3 = (jlbVar22 == null && jlbVar22.call_active && jlbVar22.call_not_empty) ? true : z;
                    F = rd7.w1(i2).o4.F(fg3Var.K0);
                    if (this.h != measuredWidth && this.b == hashCode && this.c == F && this.a == fg3Var.K0 && this.d == krbVar.isFolder && this.e == j && Objects.equals(this.g, num) && this.i == i && r5 == this.f && this.j == fg3Var.E3 && this.k == z3 && fg3Var.o2 == z2) {
                        return z;
                    }
                    if (this.a != fg3Var.K0) {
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
                    this.a = fg3Var.K0;
                    this.b = hashCode;
                    this.d = krbVar.isFolder;
                    this.e = j;
                    this.g = num;
                    this.h = measuredWidth;
                    this.f = r5;
                    this.i = i;
                    this.j = fg3Var.E3;
                    this.k = z3;
                    this.c = F;
                    return true;
                }
                i = 0;
                if (!fg3Var.S) {
                }
            }
        }
        num = null;
        int measuredWidth2 = fg3Var.getMeasuredWidth() + (fg3Var.getMeasuredHeight() << 16);
        if (fg3Var.S()) {
        }
        i = 0;
        if (!fg3Var.S) {
        }
    }

    public final void b() {
        boolean z = this.o;
        fg3 fg3Var = this.q;
        if (z) {
            if (System.currentTimeMillis() - this.p > 100) {
                this.o = false;
            }
            fg3Var.invalidate();
            return;
        }
        Integer num = this.g;
        if (num != null && fg3Var.j3 != null) {
            float f = this.l;
            if (f != 1.0f) {
                this.l = f + 0.08f;
                fg3Var.invalidate();
                this.l = Utilities.i(this.l, 1.0f, 0.0f);
            }
        }
        if (num == null) {
            float f2 = this.l;
            if (f2 != 0.0f) {
                this.l = f2 - 0.08f;
                fg3Var.invalidate();
            }
        }
        this.l = Utilities.i(this.l, 1.0f, 0.0f);
    }
}
