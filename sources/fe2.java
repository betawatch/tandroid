// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fe2 {
    public static final fe2 H;
    public static final fe2 I;
    public static final fe2 J;
    public static final fe2 K;
    public static final fe2 L;
    public static final fe2 M;
    public static final fe2 N;
    public static final fe2 O;
    public static final fe2[] P;
    public static final /* synthetic */ fe2[] Q;
    public static final fe2 a;
    public static final fe2 b;
    public static final fe2 c;
    public static final fe2 d;
    public static final fe2 e;
    public static final fe2 f;
    public static final fe2 h;
    public static final fe2 n;
    public static final fe2 r;
    public static final fe2 s;
    public static final fe2 w;
    public static final fe2 x;
    public static final fe2 y;

    static {
        fe2 fe2Var = new fe2("MESSAGE", 0);
        a = fe2Var;
        fe2 fe2Var2 = new fe2("ACTION", 1);
        b = fe2Var2;
        fe2 fe2Var3 = new fe2("UNREAD", 2);
        c = fe2Var3;
        fe2 fe2Var4 = new fe2("BOT_INFO", 3);
        d = fe2Var4;
        fe2 fe2Var5 = new fe2("LOADING", 4);
        e = fe2Var5;
        fe2 fe2Var6 = new fe2("SPACER", 5);
        f = fe2Var6;
        fe2 fe2Var7 = new fe2("USER_INFO", 6);
        h = fe2Var7;
        fe2 fe2Var8 = new fe2("USER_NAME_TIME", 7);
        n = fe2Var8;
        fe2 fe2Var9 = new fe2("BOT_ASK", 8);
        r = fe2Var9;
        fe2 fe2Var10 = new fe2("UNSUPPORTED", 9);
        s = fe2Var10;
        fe2 fe2Var11 = new fe2("BACKGROUND_BUTTONS", 10);
        w = fe2Var11;
        fe2 fe2Var12 = new fe2("MESSAGES_BUTTONS", 11);
        x = fe2Var12;
        fe2 fe2Var13 = new fe2("HIDDEN", 12);
        y = fe2Var13;
        fe2 fe2Var14 = new fe2("ACTION_GIFT", 13);
        H = fe2Var14;
        fe2 fe2Var15 = new fe2("ACTION_OFFER", 14);
        I = fe2Var15;
        fe2 fe2Var16 = new fe2("ACTION_NOTICE", 15);
        J = fe2Var16;
        fe2 fe2Var17 = new fe2("ACTION_UNIQUE_GIFT", 16);
        K = fe2Var17;
        fe2 fe2Var18 = new fe2("ACTION_WALLET", 17);
        L = fe2Var18;
        fe2 fe2Var19 = new fe2("ACTION_BIRTHDAY", 18);
        M = fe2Var19;
        fe2 fe2Var20 = new fe2("ACTION_PHOTO", 19);
        N = fe2Var20;
        fe2 fe2Var21 = new fe2("ACTION_POST_APPROVAL", 20);
        O = fe2Var21;
        Q = new fe2[]{fe2Var, fe2Var2, fe2Var3, fe2Var4, fe2Var5, fe2Var6, fe2Var7, fe2Var8, fe2Var9, fe2Var10, fe2Var11, fe2Var12, fe2Var13, fe2Var14, fe2Var15, fe2Var16, fe2Var17, fe2Var18, fe2Var19, fe2Var20, fe2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fe2 a(fi7 fi7Var) {
        TLRPC.Message message = fi7Var.k;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return L;
        }
        int i = fi7Var.D;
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
        HashMap hashMap = o55.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !fi7Var.K4()) {
            TLRPC.Message message2 = fi7Var.k;
            TLRPC.MessageAction messageAction2 = message2 != null ? message2.action : null;
            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction2;
                if (!tL_messageActionSuggestedPostApproval.balance_too_low) {
                }
            }
            return fi7Var.D == 11 ? N : (message2 == null || !(message2.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? b : O;
        }
        return J;
    }

    public static fe2 c(fi7 fi7Var) {
        fe2 fe2Var = fi7Var.U;
        return fe2Var == b ? a(fi7Var) : fe2Var;
    }

    public static fe2 valueOf(String str) {
        return (fe2) Enum.valueOf(fe2.class, str);
    }

    public static fe2[] values() {
        return (fe2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
