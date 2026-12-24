// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ac2 {
    public static final ac2 E;
    public static final ac2 F;
    public static final ac2 G;
    public static final ac2 H;
    public static final ac2 I;
    public static final ac2 J;
    public static final ac2 K;
    public static final ac2 L;
    public static final ac2[] M;
    public static final /* synthetic */ ac2[] N;
    public static final ac2 a;
    public static final ac2 b;
    public static final ac2 c;
    public static final ac2 d;
    public static final ac2 e;
    public static final ac2 f;
    public static final ac2 h;
    public static final ac2 n;
    public static final ac2 r;
    public static final ac2 s;
    public static final ac2 w;
    public static final ac2 x;
    public static final ac2 y;

    static {
        ac2 ac2Var = new ac2("MESSAGE", 0);
        a = ac2Var;
        ac2 ac2Var2 = new ac2("ACTION", 1);
        b = ac2Var2;
        ac2 ac2Var3 = new ac2("UNREAD", 2);
        c = ac2Var3;
        ac2 ac2Var4 = new ac2("BOT_INFO", 3);
        d = ac2Var4;
        ac2 ac2Var5 = new ac2("LOADING", 4);
        e = ac2Var5;
        ac2 ac2Var6 = new ac2("SPACER", 5);
        f = ac2Var6;
        ac2 ac2Var7 = new ac2("USER_INFO", 6);
        h = ac2Var7;
        ac2 ac2Var8 = new ac2("USER_NAME_TIME", 7);
        n = ac2Var8;
        ac2 ac2Var9 = new ac2("BOT_ASK", 8);
        r = ac2Var9;
        ac2 ac2Var10 = new ac2("UNSUPPORTED", 9);
        s = ac2Var10;
        ac2 ac2Var11 = new ac2("BACKGROUND_BUTTONS", 10);
        w = ac2Var11;
        ac2 ac2Var12 = new ac2("MESSAGES_BUTTONS", 11);
        x = ac2Var12;
        ac2 ac2Var13 = new ac2("HIDDEN", 12);
        y = ac2Var13;
        ac2 ac2Var14 = new ac2("ACTION_GIFT", 13);
        E = ac2Var14;
        ac2 ac2Var15 = new ac2("ACTION_OFFER", 14);
        F = ac2Var15;
        ac2 ac2Var16 = new ac2("ACTION_NOTICE", 15);
        G = ac2Var16;
        ac2 ac2Var17 = new ac2("ACTION_UNIQUE_GIFT", 16);
        H = ac2Var17;
        ac2 ac2Var18 = new ac2("ACTION_WALLET", 17);
        I = ac2Var18;
        ac2 ac2Var19 = new ac2("ACTION_BIRTHDAY", 18);
        J = ac2Var19;
        ac2 ac2Var20 = new ac2("ACTION_PHOTO", 19);
        K = ac2Var20;
        ac2 ac2Var21 = new ac2("ACTION_POST_APPROVAL", 20);
        L = ac2Var21;
        N = new ac2[]{ac2Var, ac2Var2, ac2Var3, ac2Var4, ac2Var5, ac2Var6, ac2Var7, ac2Var8, ac2Var9, ac2Var10, ac2Var11, ac2Var12, ac2Var13, ac2Var14, ac2Var15, ac2Var16, ac2Var17, ac2Var18, ac2Var19, ac2Var20, ac2Var21};
        M = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ac2 a(fc7 fc7Var) {
        TLRPC.Message message = fc7Var.k;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return I;
        }
        int i = fc7Var.D;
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
        HashMap hashMap = n05.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return E;
        }
        if (i == 33 || i == 35 || i == 34) {
            return F;
        }
        if (i != 37 && i != 21 && i != 22 && !fc7Var.I4()) {
            TLRPC.Message message2 = fc7Var.k;
            TLRPC.MessageAction messageAction2 = message2 != null ? message2.action : null;
            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction2;
                if (!tL_messageActionSuggestedPostApproval.balance_too_low) {
                }
            }
            return fc7Var.D == 11 ? K : (message2 == null || !(message2.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? b : L;
        }
        return G;
    }

    public static ac2 c(fc7 fc7Var) {
        ac2 ac2Var = fc7Var.U;
        return ac2Var == b ? a(fc7Var) : ac2Var;
    }

    public static ac2 valueOf(String str) {
        return (ac2) Enum.valueOf(ac2.class, str);
    }

    public static ac2[] values() {
        return (ac2[]) N.clone();
    }

    public final boolean b() {
        return this == b || this == E || this == F || this == G || this == H || this == I || this == J || this == K || this == L;
    }
}
