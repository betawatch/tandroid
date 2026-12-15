// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bc2 {
    public static final bc2 E;
    public static final bc2 F;
    public static final bc2 G;
    public static final bc2 H;
    public static final bc2 I;
    public static final bc2 J;
    public static final bc2 K;
    public static final bc2 L;
    public static final bc2[] M;
    public static final /* synthetic */ bc2[] N;
    public static final bc2 a;
    public static final bc2 b;
    public static final bc2 c;
    public static final bc2 d;
    public static final bc2 e;
    public static final bc2 f;
    public static final bc2 h;
    public static final bc2 n;
    public static final bc2 r;
    public static final bc2 s;
    public static final bc2 w;
    public static final bc2 x;
    public static final bc2 y;

    static {
        bc2 bc2Var = new bc2("MESSAGE", 0);
        a = bc2Var;
        bc2 bc2Var2 = new bc2("ACTION", 1);
        b = bc2Var2;
        bc2 bc2Var3 = new bc2("UNREAD", 2);
        c = bc2Var3;
        bc2 bc2Var4 = new bc2("BOT_INFO", 3);
        d = bc2Var4;
        bc2 bc2Var5 = new bc2("LOADING", 4);
        e = bc2Var5;
        bc2 bc2Var6 = new bc2("SPACER", 5);
        f = bc2Var6;
        bc2 bc2Var7 = new bc2("USER_INFO", 6);
        h = bc2Var7;
        bc2 bc2Var8 = new bc2("USER_NAME_TIME", 7);
        n = bc2Var8;
        bc2 bc2Var9 = new bc2("BOT_ASK", 8);
        r = bc2Var9;
        bc2 bc2Var10 = new bc2("UNSUPPORTED", 9);
        s = bc2Var10;
        bc2 bc2Var11 = new bc2("BACKGROUND_BUTTONS", 10);
        w = bc2Var11;
        bc2 bc2Var12 = new bc2("MESSAGES_BUTTONS", 11);
        x = bc2Var12;
        bc2 bc2Var13 = new bc2("HIDDEN", 12);
        y = bc2Var13;
        bc2 bc2Var14 = new bc2("ACTION_GIFT", 13);
        E = bc2Var14;
        bc2 bc2Var15 = new bc2("ACTION_OFFER", 14);
        F = bc2Var15;
        bc2 bc2Var16 = new bc2("ACTION_NOTICE", 15);
        G = bc2Var16;
        bc2 bc2Var17 = new bc2("ACTION_UNIQUE_GIFT", 16);
        H = bc2Var17;
        bc2 bc2Var18 = new bc2("ACTION_WALLET", 17);
        I = bc2Var18;
        bc2 bc2Var19 = new bc2("ACTION_BIRTHDAY", 18);
        J = bc2Var19;
        bc2 bc2Var20 = new bc2("ACTION_PHOTO", 19);
        K = bc2Var20;
        bc2 bc2Var21 = new bc2("ACTION_POST_APPROVAL", 20);
        L = bc2Var21;
        N = new bc2[]{bc2Var, bc2Var2, bc2Var3, bc2Var4, bc2Var5, bc2Var6, bc2Var7, bc2Var8, bc2Var9, bc2Var10, bc2Var11, bc2Var12, bc2Var13, bc2Var14, bc2Var15, bc2Var16, bc2Var17, bc2Var18, bc2Var19, bc2Var20, bc2Var21};
        M = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bc2 a(ab7 ab7Var) {
        TLRPC.Message message = ab7Var.k;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return I;
        }
        int i = ab7Var.D;
        if (i == 32) {
            return J;
        }
        if (message != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (!tL_messageActionStarGiftUnique.refunded && (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return H;
                }
            }
        }
        HashMap hashMap = g05.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return E;
        }
        if (i == 33 || i == 35 || i == 34) {
            return F;
        }
        if (i != 37 && i != 21 && i != 22 && !ab7Var.A4()) {
            TLRPC.Message message2 = ab7Var.k;
            TLRPC.MessageAction messageAction2 = message2 != null ? message2.action : null;
            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction2;
                if (!tL_messageActionSuggestedPostApproval.balance_too_low) {
                }
            }
            return ab7Var.D == 11 ? K : (message2 == null || !(message2.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? b : L;
        }
        return G;
    }

    public static bc2 c(ab7 ab7Var) {
        bc2 bc2Var = ab7Var.U;
        return bc2Var == b ? a(ab7Var) : bc2Var;
    }

    public static bc2 valueOf(String str) {
        return (bc2) Enum.valueOf(bc2.class, str);
    }

    public static bc2[] values() {
        return (bc2[]) N.clone();
    }

    public final boolean b() {
        return this == b || this == E || this == F || this == G || this == H || this == I || this == J || this == K || this == L;
    }
}
