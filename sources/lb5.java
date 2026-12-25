// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lb5 {
    public static final lb5 H;
    public static final lb5 I;
    public static final lb5 J;
    public static final lb5 K;
    public static final lb5 L;
    public static final lb5 M;
    public static final lb5 N;
    public static final lb5 O;
    public static final lb5 P;
    public static final lb5 Q;
    public static final lb5 R;
    public static final lb5 S;
    public static final lb5 T;
    public static final lb5 U;
    public static final lb5 V;
    public static final lb5 W;
    public static final /* synthetic */ lb5[] X;
    public static final lb5 f;
    public static final lb5 h;
    public static final lb5 n;
    public static final lb5 r;
    public static final lb5 s;
    public static final lb5 w;
    public static final lb5 x;
    public static final lb5 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    lb5 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    lb5 EF1;

    static {
        lb5 lb5Var = new lb5("CONTACTS", 0, R.raw.tab_contacts);
        f = lb5Var;
        lb5 lb5Var2 = new lb5("NEWS", 1, R.raw.tab_news);
        h = lb5Var2;
        lb5 lb5Var3 = new lb5("CALLS", 2, R.raw.tab_calls);
        n = lb5Var3;
        lb5 lb5Var4 = new lb5("CHATS", 3, R.raw.tab_chats);
        r = lb5Var4;
        lb5 lb5Var5 = new lb5("SETTINGS", 4, R.raw.tab_settings);
        s = lb5Var5;
        lb5 lb5Var6 = new lb5(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = lb5Var6;
        lb5 lb5Var7 = new lb5(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = lb5Var7;
        lb5 lb5Var8 = new lb5(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = lb5Var8;
        lb5 lb5Var9 = new lb5(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = lb5Var9;
        lb5 lb5Var10 = new lb5(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        lb5 lb5Var11 = new lb5(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = lb5Var11;
        lb5 lb5Var12 = new lb5(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = lb5Var12;
        lb5 lb5Var13 = new lb5(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = lb5Var13;
        lb5 lb5Var14 = new lb5(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = lb5Var14;
        lb5 lb5Var15 = new lb5(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = lb5Var15;
        lb5 lb5Var16 = new lb5(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = lb5Var16;
        lb5 lb5Var17 = new lb5(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = lb5Var17;
        lb5 lb5Var18 = new lb5(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = lb5Var18;
        lb5 lb5Var19 = new lb5(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        lb5 lb5Var20 = new lb5();
        Q = lb5Var20;
        lb5 lb5Var21 = new lb5(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = lb5Var21;
        lb5 lb5Var22 = new lb5(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = lb5Var22;
        lb5 lb5Var23 = new lb5(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = lb5Var23;
        lb5 lb5Var24 = new lb5(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = lb5Var24;
        lb5 lb5Var25 = new lb5(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = lb5Var25;
        lb5 lb5Var26 = new lb5("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = lb5Var26;
        X = new lb5[]{lb5Var, lb5Var2, lb5Var3, lb5Var4, lb5Var5, lb5Var6, lb5Var7, lb5Var8, lb5Var9, lb5Var10, lb5Var11, lb5Var12, lb5Var13, lb5Var14, lb5Var15, lb5Var16, lb5Var17, lb5Var18, lb5Var19, lb5Var20, lb5Var21, lb5Var22, lb5Var23, lb5Var24, lb5Var25, lb5Var26};
    }

    public lb5() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static lb5 valueOf(String str) {
        return (lb5) Enum.valueOf(lb5.class, str);
    }

    public static lb5[] values() {
        return (lb5[]) X.clone();
    }

    public lb5(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public lb5(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public lb5(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
