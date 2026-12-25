// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ee2 {
    public static final ee2 H;
    public static final ee2 I;
    public static final ee2 J;
    public static final ee2 K;
    public static final ee2 L;
    public static final ee2 M;
    public static final ee2 N;
    public static final ee2 O;
    public static final ee2[] P;
    public static final /* synthetic */ ee2[] Q;
    public static final ee2 a;
    public static final ee2 b;
    public static final ee2 c;
    public static final ee2 d;
    public static final ee2 e;
    public static final ee2 f;
    public static final ee2 h;
    public static final ee2 n;
    public static final ee2 r;
    public static final ee2 s;
    public static final ee2 w;
    public static final ee2 x;
    public static final ee2 y;

    static {
        ee2 ee2Var = new ee2("MESSAGE", 0);
        a = ee2Var;
        ee2 ee2Var2 = new ee2("ACTION", 1);
        b = ee2Var2;
        ee2 ee2Var3 = new ee2("UNREAD", 2);
        c = ee2Var3;
        ee2 ee2Var4 = new ee2("BOT_INFO", 3);
        d = ee2Var4;
        ee2 ee2Var5 = new ee2("LOADING", 4);
        e = ee2Var5;
        ee2 ee2Var6 = new ee2("SPACER", 5);
        f = ee2Var6;
        ee2 ee2Var7 = new ee2("USER_INFO", 6);
        h = ee2Var7;
        ee2 ee2Var8 = new ee2("USER_NAME_TIME", 7);
        n = ee2Var8;
        ee2 ee2Var9 = new ee2("BOT_ASK", 8);
        r = ee2Var9;
        ee2 ee2Var10 = new ee2("UNSUPPORTED", 9);
        s = ee2Var10;
        ee2 ee2Var11 = new ee2("BACKGROUND_BUTTONS", 10);
        w = ee2Var11;
        ee2 ee2Var12 = new ee2("MESSAGES_BUTTONS", 11);
        x = ee2Var12;
        ee2 ee2Var13 = new ee2("HIDDEN", 12);
        y = ee2Var13;
        ee2 ee2Var14 = new ee2("ACTION_GIFT", 13);
        H = ee2Var14;
        ee2 ee2Var15 = new ee2("ACTION_OFFER", 14);
        I = ee2Var15;
        ee2 ee2Var16 = new ee2("ACTION_NOTICE", 15);
        J = ee2Var16;
        ee2 ee2Var17 = new ee2("ACTION_UNIQUE_GIFT", 16);
        K = ee2Var17;
        ee2 ee2Var18 = new ee2("ACTION_WALLET", 17);
        L = ee2Var18;
        ee2 ee2Var19 = new ee2("ACTION_BIRTHDAY", 18);
        M = ee2Var19;
        ee2 ee2Var20 = new ee2("ACTION_PHOTO", 19);
        N = ee2Var20;
        ee2 ee2Var21 = new ee2("ACTION_POST_APPROVAL", 20);
        O = ee2Var21;
        Q = new ee2[]{ee2Var, ee2Var2, ee2Var3, ee2Var4, ee2Var5, ee2Var6, ee2Var7, ee2Var8, ee2Var9, ee2Var10, ee2Var11, ee2Var12, ee2Var13, ee2Var14, ee2Var15, ee2Var16, ee2Var17, ee2Var18, ee2Var19, ee2Var20, ee2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ee2 a(qh7 qh7Var) {
        TLRPC.Message message = qh7Var.k;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return L;
        }
        int i = qh7Var.D;
        if (i == 32) {
            return M;
        }
        if (message != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (!tL_messageActionStarGiftUnique.refunded && (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return K;
                }
            }
        }
        HashMap hashMap = m55.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !qh7Var.K4()) {
            TLRPC.Message message2 = qh7Var.k;
            TLRPC.MessageAction messageAction2 = message2 != null ? message2.action : null;
            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction2;
                if (!tL_messageActionSuggestedPostApproval.balance_too_low) {
                }
            }
            return qh7Var.D == 11 ? N : (message2 == null || !(message2.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? b : O;
        }
        return J;
    }

    public static ee2 c(qh7 qh7Var) {
        ee2 ee2Var = qh7Var.U;
        return ee2Var == b ? a(qh7Var) : ee2Var;
    }

    public static ee2 valueOf(String str) {
        return (ee2) Enum.valueOf(ee2.class, str);
    }

    public static ee2[] values() {
        return (ee2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
