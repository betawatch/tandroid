// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g75 {
    public static final g75 H;
    public static final g75 I;
    public static final g75 J;
    public static final g75 K;
    public static final g75 L;
    public static final g75 M;
    public static final g75 N;
    public static final g75 O;
    public static final g75 P;
    public static final g75 Q;
    public static final g75 R;
    public static final g75 S;
    public static final g75 T;
    public static final g75 U;
    public static final g75 V;
    public static final g75 W;
    public static final /* synthetic */ g75[] X;
    public static final g75 f;
    public static final g75 h;
    public static final g75 n;
    public static final g75 r;
    public static final g75 s;
    public static final g75 w;
    public static final g75 x;
    public static final g75 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    g75 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    g75 EF1;

    static {
        g75 g75Var = new g75("CONTACTS", 0, R.raw.tab_contacts);
        f = g75Var;
        g75 g75Var2 = new g75("NEWS", 1, R.raw.tab_news);
        h = g75Var2;
        g75 g75Var3 = new g75("CALLS", 2, R.raw.tab_calls);
        n = g75Var3;
        g75 g75Var4 = new g75("CHATS", 3, R.raw.tab_chats);
        r = g75Var4;
        g75 g75Var5 = new g75("SETTINGS", 4, R.raw.tab_settings);
        s = g75Var5;
        g75 g75Var6 = new g75(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = g75Var6;
        g75 g75Var7 = new g75(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = g75Var7;
        g75 g75Var8 = new g75(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = g75Var8;
        g75 g75Var9 = new g75(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = g75Var9;
        g75 g75Var10 = new g75(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        g75 g75Var11 = new g75(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = g75Var11;
        g75 g75Var12 = new g75(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = g75Var12;
        g75 g75Var13 = new g75(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = g75Var13;
        g75 g75Var14 = new g75(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = g75Var14;
        g75 g75Var15 = new g75(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = g75Var15;
        g75 g75Var16 = new g75(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = g75Var16;
        g75 g75Var17 = new g75(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = g75Var17;
        g75 g75Var18 = new g75(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = g75Var18;
        g75 g75Var19 = new g75(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        g75 g75Var20 = new g75();
        Q = g75Var20;
        g75 g75Var21 = new g75(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = g75Var21;
        g75 g75Var22 = new g75(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = g75Var22;
        g75 g75Var23 = new g75(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = g75Var23;
        g75 g75Var24 = new g75(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = g75Var24;
        g75 g75Var25 = new g75(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = g75Var25;
        g75 g75Var26 = new g75("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = g75Var26;
        X = new g75[]{g75Var, g75Var2, g75Var3, g75Var4, g75Var5, g75Var6, g75Var7, g75Var8, g75Var9, g75Var10, g75Var11, g75Var12, g75Var13, g75Var14, g75Var15, g75Var16, g75Var17, g75Var18, g75Var19, g75Var20, g75Var21, g75Var22, g75Var23, g75Var24, g75Var25, g75Var26};
    }

    public g75() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static g75 valueOf(String str) {
        return (g75) Enum.valueOf(g75.class, str);
    }

    public static g75[] values() {
        return (g75[]) X.clone();
    }

    public g75(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public g75(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public g75(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
