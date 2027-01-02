// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s92 {
    public static final s92 H;
    public static final s92 I;
    public static final s92 J;
    public static final s92 K;
    public static final s92 L;
    public static final s92 M;
    public static final s92 N;
    public static final s92 O;
    public static final s92[] P;
    public static final /* synthetic */ s92[] Q;
    public static final s92 a;
    public static final s92 b;
    public static final s92 c;
    public static final s92 d;
    public static final s92 e;
    public static final s92 f;
    public static final s92 h;
    public static final s92 n;
    public static final s92 r;
    public static final s92 s;
    public static final s92 w;
    public static final s92 x;
    public static final s92 y;

    static {
        s92 s92Var = new s92("MESSAGE", 0);
        a = s92Var;
        s92 s92Var2 = new s92("ACTION", 1);
        b = s92Var2;
        s92 s92Var3 = new s92("UNREAD", 2);
        c = s92Var3;
        s92 s92Var4 = new s92("BOT_INFO", 3);
        d = s92Var4;
        s92 s92Var5 = new s92("LOADING", 4);
        e = s92Var5;
        s92 s92Var6 = new s92("SPACER", 5);
        f = s92Var6;
        s92 s92Var7 = new s92("USER_INFO", 6);
        h = s92Var7;
        s92 s92Var8 = new s92("USER_NAME_TIME", 7);
        n = s92Var8;
        s92 s92Var9 = new s92("BOT_ASK", 8);
        r = s92Var9;
        s92 s92Var10 = new s92("UNSUPPORTED", 9);
        s = s92Var10;
        s92 s92Var11 = new s92("BACKGROUND_BUTTONS", 10);
        w = s92Var11;
        s92 s92Var12 = new s92("MESSAGES_BUTTONS", 11);
        x = s92Var12;
        s92 s92Var13 = new s92("HIDDEN", 12);
        y = s92Var13;
        s92 s92Var14 = new s92("ACTION_GIFT", 13);
        H = s92Var14;
        s92 s92Var15 = new s92("ACTION_OFFER", 14);
        I = s92Var15;
        s92 s92Var16 = new s92("ACTION_NOTICE", 15);
        J = s92Var16;
        s92 s92Var17 = new s92("ACTION_UNIQUE_GIFT", 16);
        K = s92Var17;
        s92 s92Var18 = new s92("ACTION_WALLET", 17);
        L = s92Var18;
        s92 s92Var19 = new s92("ACTION_BIRTHDAY", 18);
        M = s92Var19;
        s92 s92Var20 = new s92("ACTION_PHOTO", 19);
        N = s92Var20;
        s92 s92Var21 = new s92("ACTION_POST_APPROVAL", 20);
        O = s92Var21;
        Q = new s92[]{s92Var, s92Var2, s92Var3, s92Var4, s92Var5, s92Var6, s92Var7, s92Var8, s92Var9, s92Var10, s92Var11, s92Var12, s92Var13, s92Var14, s92Var15, s92Var16, s92Var17, s92Var18, s92Var19, s92Var20, s92Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s92 a(n57 n57Var) {
        a9c a9cVar = n57Var.k;
        if (a9cVar != null && (a9cVar.action instanceof rac)) {
            return L;
        }
        int i = n57Var.D;
        if (i == 32) {
            return M;
        }
        if (a9cVar != null) {
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof gcc) {
                gcc gccVar = (gcc) b9cVar;
                if (!gccVar.refunded && (gccVar.gift instanceof kxc)) {
                    return K;
                }
            }
        }
        HashMap hashMap = zw4.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !n57Var.M4()) {
            a9c a9cVar2 = n57Var.k;
            b9c b9cVar2 = a9cVar2 != null ? a9cVar2.action : null;
            if (b9cVar2 instanceof lcc) {
                lcc lccVar = (lcc) b9cVar2;
                if (!lccVar.balance_too_low) {
                }
            }
            return n57Var.D == 11 ? N : (a9cVar2 == null || !(a9cVar2.action instanceof lcc)) ? b : O;
        }
        return J;
    }

    public static s92 c(n57 n57Var) {
        s92 s92Var = n57Var.U;
        return s92Var == b ? a(n57Var) : s92Var;
    }

    public static s92 valueOf(String str) {
        return (s92) Enum.valueOf(s92.class, str);
    }

    public static s92[] values() {
        return (s92[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
