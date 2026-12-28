// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ub2 {
    public static final ub2 H;
    public static final ub2 I;
    public static final ub2 J;
    public static final ub2 K;
    public static final ub2 L;
    public static final ub2 M;
    public static final ub2 N;
    public static final ub2 O;
    public static final ub2[] P;
    public static final /* synthetic */ ub2[] Q;
    public static final ub2 a;
    public static final ub2 b;
    public static final ub2 c;
    public static final ub2 d;
    public static final ub2 e;
    public static final ub2 f;
    public static final ub2 h;
    public static final ub2 n;
    public static final ub2 r;
    public static final ub2 s;
    public static final ub2 w;
    public static final ub2 x;
    public static final ub2 y;

    static {
        ub2 ub2Var = new ub2("MESSAGE", 0);
        a = ub2Var;
        ub2 ub2Var2 = new ub2("ACTION", 1);
        b = ub2Var2;
        ub2 ub2Var3 = new ub2("UNREAD", 2);
        c = ub2Var3;
        ub2 ub2Var4 = new ub2("BOT_INFO", 3);
        d = ub2Var4;
        ub2 ub2Var5 = new ub2("LOADING", 4);
        e = ub2Var5;
        ub2 ub2Var6 = new ub2("SPACER", 5);
        f = ub2Var6;
        ub2 ub2Var7 = new ub2("USER_INFO", 6);
        h = ub2Var7;
        ub2 ub2Var8 = new ub2("USER_NAME_TIME", 7);
        n = ub2Var8;
        ub2 ub2Var9 = new ub2("BOT_ASK", 8);
        r = ub2Var9;
        ub2 ub2Var10 = new ub2("UNSUPPORTED", 9);
        s = ub2Var10;
        ub2 ub2Var11 = new ub2("BACKGROUND_BUTTONS", 10);
        w = ub2Var11;
        ub2 ub2Var12 = new ub2("MESSAGES_BUTTONS", 11);
        x = ub2Var12;
        ub2 ub2Var13 = new ub2("HIDDEN", 12);
        y = ub2Var13;
        ub2 ub2Var14 = new ub2("ACTION_GIFT", 13);
        H = ub2Var14;
        ub2 ub2Var15 = new ub2("ACTION_OFFER", 14);
        I = ub2Var15;
        ub2 ub2Var16 = new ub2("ACTION_NOTICE", 15);
        J = ub2Var16;
        ub2 ub2Var17 = new ub2("ACTION_UNIQUE_GIFT", 16);
        K = ub2Var17;
        ub2 ub2Var18 = new ub2("ACTION_WALLET", 17);
        L = ub2Var18;
        ub2 ub2Var19 = new ub2("ACTION_BIRTHDAY", 18);
        M = ub2Var19;
        ub2 ub2Var20 = new ub2("ACTION_PHOTO", 19);
        N = ub2Var20;
        ub2 ub2Var21 = new ub2("ACTION_POST_APPROVAL", 20);
        O = ub2Var21;
        Q = new ub2[]{ub2Var, ub2Var2, ub2Var3, ub2Var4, ub2Var5, ub2Var6, ub2Var7, ub2Var8, ub2Var9, ub2Var10, ub2Var11, ub2Var12, ub2Var13, ub2Var14, ub2Var15, ub2Var16, ub2Var17, ub2Var18, ub2Var19, ub2Var20, ub2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ub2 a(xa7 xa7Var) {
        TLRPC.Message message = xa7Var.k;
        if (message != null && (message.action instanceof ucc)) {
            return L;
        }
        int i = xa7Var.D;
        if (i == 32) {
            return M;
        }
        if (message != null) {
            ibc ibcVar = message.action;
            if (ibcVar instanceof gec) {
                gec gecVar = (gec) ibcVar;
                if (!gecVar.refunded && (gecVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return K;
                }
            }
        }
        HashMap hashMap = i15.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !xa7Var.L4()) {
            TLRPC.Message message2 = xa7Var.k;
            ibc ibcVar2 = message2 != null ? message2.action : null;
            if (ibcVar2 instanceof tec) {
                tec tecVar = (tec) ibcVar2;
                if (!tecVar.balance_too_low) {
                }
            }
            return xa7Var.D == 11 ? N : (message2 == null || !(message2.action instanceof tec)) ? b : O;
        }
        return J;
    }

    public static ub2 c(xa7 xa7Var) {
        ub2 ub2Var = xa7Var.U;
        return ub2Var == b ? a(xa7Var) : ub2Var;
    }

    public static ub2 valueOf(String str) {
        return (ub2) Enum.valueOf(ub2.class, str);
    }

    public static ub2[] values() {
        return (ub2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
