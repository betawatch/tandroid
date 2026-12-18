// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ed2 {
    public static final ed2 H;
    public static final ed2 I;
    public static final ed2 J;
    public static final ed2 K;
    public static final ed2 L;
    public static final ed2 M;
    public static final ed2 N;
    public static final ed2 O;
    public static final ed2[] P;
    public static final /* synthetic */ ed2[] Q;
    public static final ed2 a;
    public static final ed2 b;
    public static final ed2 c;
    public static final ed2 d;
    public static final ed2 e;
    public static final ed2 f;
    public static final ed2 h;
    public static final ed2 n;
    public static final ed2 r;
    public static final ed2 s;
    public static final ed2 w;
    public static final ed2 x;
    public static final ed2 y;

    static {
        ed2 ed2Var = new ed2("MESSAGE", 0);
        a = ed2Var;
        ed2 ed2Var2 = new ed2("ACTION", 1);
        b = ed2Var2;
        ed2 ed2Var3 = new ed2("UNREAD", 2);
        c = ed2Var3;
        ed2 ed2Var4 = new ed2("BOT_INFO", 3);
        d = ed2Var4;
        ed2 ed2Var5 = new ed2("LOADING", 4);
        e = ed2Var5;
        ed2 ed2Var6 = new ed2("SPACER", 5);
        f = ed2Var6;
        ed2 ed2Var7 = new ed2("USER_INFO", 6);
        h = ed2Var7;
        ed2 ed2Var8 = new ed2("USER_NAME_TIME", 7);
        n = ed2Var8;
        ed2 ed2Var9 = new ed2("BOT_ASK", 8);
        r = ed2Var9;
        ed2 ed2Var10 = new ed2("UNSUPPORTED", 9);
        s = ed2Var10;
        ed2 ed2Var11 = new ed2("BACKGROUND_BUTTONS", 10);
        w = ed2Var11;
        ed2 ed2Var12 = new ed2("MESSAGES_BUTTONS", 11);
        x = ed2Var12;
        ed2 ed2Var13 = new ed2("HIDDEN", 12);
        y = ed2Var13;
        ed2 ed2Var14 = new ed2("ACTION_GIFT", 13);
        H = ed2Var14;
        ed2 ed2Var15 = new ed2("ACTION_OFFER", 14);
        I = ed2Var15;
        ed2 ed2Var16 = new ed2("ACTION_NOTICE", 15);
        J = ed2Var16;
        ed2 ed2Var17 = new ed2("ACTION_UNIQUE_GIFT", 16);
        K = ed2Var17;
        ed2 ed2Var18 = new ed2("ACTION_WALLET", 17);
        L = ed2Var18;
        ed2 ed2Var19 = new ed2("ACTION_BIRTHDAY", 18);
        M = ed2Var19;
        ed2 ed2Var20 = new ed2("ACTION_PHOTO", 19);
        N = ed2Var20;
        ed2 ed2Var21 = new ed2("ACTION_POST_APPROVAL", 20);
        O = ed2Var21;
        Q = new ed2[]{ed2Var, ed2Var2, ed2Var3, ed2Var4, ed2Var5, ed2Var6, ed2Var7, ed2Var8, ed2Var9, ed2Var10, ed2Var11, ed2Var12, ed2Var13, ed2Var14, ed2Var15, ed2Var16, ed2Var17, ed2Var18, ed2Var19, ed2Var20, ed2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ed2 a(ug7 ug7Var) {
        TLRPC.Message message = ug7Var.k;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return L;
        }
        int i = ug7Var.D;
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
        HashMap hashMap = k45.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !ug7Var.D4()) {
            TLRPC.Message message2 = ug7Var.k;
            TLRPC.MessageAction messageAction2 = message2 != null ? message2.action : null;
            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction2;
                if (!tL_messageActionSuggestedPostApproval.balance_too_low) {
                }
            }
            return ug7Var.D == 11 ? N : (message2 == null || !(message2.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? b : O;
        }
        return J;
    }

    public static ed2 c(ug7 ug7Var) {
        ed2 ed2Var = ug7Var.U;
        return ed2Var == b ? a(ug7Var) : ed2Var;
    }

    public static ed2 valueOf(String str) {
        return (ed2) Enum.valueOf(ed2.class, str);
    }

    public static ed2[] values() {
        return (ed2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
