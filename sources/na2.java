// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class na2 {
    public static final na2 H;
    public static final na2 I;
    public static final na2 J;
    public static final na2 K;
    public static final na2 L;
    public static final na2 M;
    public static final na2 N;
    public static final na2 O;
    public static final na2[] P;
    public static final /* synthetic */ na2[] Q;
    public static final na2 a;
    public static final na2 b;
    public static final na2 c;
    public static final na2 d;
    public static final na2 e;
    public static final na2 f;
    public static final na2 h;
    public static final na2 n;
    public static final na2 r;
    public static final na2 s;
    public static final na2 w;
    public static final na2 x;
    public static final na2 y;

    static {
        na2 na2Var = new na2("MESSAGE", 0);
        a = na2Var;
        na2 na2Var2 = new na2("ACTION", 1);
        b = na2Var2;
        na2 na2Var3 = new na2("UNREAD", 2);
        c = na2Var3;
        na2 na2Var4 = new na2("BOT_INFO", 3);
        d = na2Var4;
        na2 na2Var5 = new na2("LOADING", 4);
        e = na2Var5;
        na2 na2Var6 = new na2("SPACER", 5);
        f = na2Var6;
        na2 na2Var7 = new na2("USER_INFO", 6);
        h = na2Var7;
        na2 na2Var8 = new na2("USER_NAME_TIME", 7);
        n = na2Var8;
        na2 na2Var9 = new na2("BOT_ASK", 8);
        r = na2Var9;
        na2 na2Var10 = new na2("UNSUPPORTED", 9);
        s = na2Var10;
        na2 na2Var11 = new na2("BACKGROUND_BUTTONS", 10);
        w = na2Var11;
        na2 na2Var12 = new na2("MESSAGES_BUTTONS", 11);
        x = na2Var12;
        na2 na2Var13 = new na2("HIDDEN", 12);
        y = na2Var13;
        na2 na2Var14 = new na2("ACTION_GIFT", 13);
        H = na2Var14;
        na2 na2Var15 = new na2("ACTION_OFFER", 14);
        I = na2Var15;
        na2 na2Var16 = new na2("ACTION_NOTICE", 15);
        J = na2Var16;
        na2 na2Var17 = new na2("ACTION_UNIQUE_GIFT", 16);
        K = na2Var17;
        na2 na2Var18 = new na2("ACTION_WALLET", 17);
        L = na2Var18;
        na2 na2Var19 = new na2("ACTION_BIRTHDAY", 18);
        M = na2Var19;
        na2 na2Var20 = new na2("ACTION_PHOTO", 19);
        N = na2Var20;
        na2 na2Var21 = new na2("ACTION_POST_APPROVAL", 20);
        O = na2Var21;
        Q = new na2[]{na2Var, na2Var2, na2Var3, na2Var4, na2Var5, na2Var6, na2Var7, na2Var8, na2Var9, na2Var10, na2Var11, na2Var12, na2Var13, na2Var14, na2Var15, na2Var16, na2Var17, na2Var18, na2Var19, na2Var20, na2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static na2 a(z77 z77Var) {
        fac facVar = z77Var.k;
        if (facVar != null && (facVar.action instanceof xbc)) {
            return L;
        }
        int i = z77Var.D;
        if (i == 32) {
            return M;
        }
        if (facVar != null) {
            gac gacVar = facVar.action;
            if (gacVar instanceof ldc) {
                ldc ldcVar = (ldc) gacVar;
                if (!ldcVar.refunded && (ldcVar.gift instanceof nxc)) {
                    return K;
                }
            }
        }
        HashMap hashMap = ty4.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !z77Var.M4()) {
            fac facVar2 = z77Var.k;
            gac gacVar2 = facVar2 != null ? facVar2.action : null;
            if (gacVar2 instanceof udc) {
                udc udcVar = (udc) gacVar2;
                if (!udcVar.balance_too_low) {
                }
            }
            return z77Var.D == 11 ? N : (facVar2 == null || !(facVar2.action instanceof udc)) ? b : O;
        }
        return J;
    }

    public static na2 c(z77 z77Var) {
        na2 na2Var = z77Var.U;
        return na2Var == b ? a(z77Var) : na2Var;
    }

    public static na2 valueOf(String str) {
        return (na2) Enum.valueOf(na2.class, str);
    }

    public static na2[] values() {
        return (na2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
