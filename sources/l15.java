// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l15 {
    public static final l15 E;
    public static final l15 F;
    public static final l15 G;
    public static final l15 H;
    public static final l15 I;
    public static final l15 J;
    public static final l15 K;
    public static final l15 L;
    public static final l15 M;
    public static final l15 N;
    public static final l15 O;
    public static final l15 P;
    public static final l15 Q;
    public static final l15 R;
    public static final l15 S;
    public static final l15 T;
    public static final /* synthetic */ l15[] U;
    public static final l15 f;
    public static final l15 h;
    public static final l15 n;
    public static final l15 r;
    public static final l15 s;
    public static final l15 w;
    public static final l15 x;
    public static final l15 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    l15 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    l15 EF1;

    static {
        l15 l15Var = new l15("CONTACTS", 0, R.raw.tab_contacts);
        f = l15Var;
        l15 l15Var2 = new l15("NEWS", 1, R.raw.tab_news);
        h = l15Var2;
        l15 l15Var3 = new l15("CALLS", 2, R.raw.tab_calls);
        n = l15Var3;
        l15 l15Var4 = new l15("CHATS", 3, R.raw.tab_chats);
        r = l15Var4;
        l15 l15Var5 = new l15("SETTINGS", 4, R.raw.tab_settings);
        s = l15Var5;
        l15 l15Var6 = new l15(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = l15Var6;
        l15 l15Var7 = new l15(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = l15Var7;
        l15 l15Var8 = new l15(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = l15Var8;
        l15 l15Var9 = new l15(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = l15Var9;
        l15 l15Var10 = new l15(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        l15 l15Var11 = new l15(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = l15Var11;
        l15 l15Var12 = new l15(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = l15Var12;
        l15 l15Var13 = new l15(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = l15Var13;
        l15 l15Var14 = new l15(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = l15Var14;
        l15 l15Var15 = new l15(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = l15Var15;
        l15 l15Var16 = new l15(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = l15Var16;
        l15 l15Var17 = new l15(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = l15Var17;
        l15 l15Var18 = new l15(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = l15Var18;
        l15 l15Var19 = new l15(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        l15 l15Var20 = new l15();
        N = l15Var20;
        l15 l15Var21 = new l15(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = l15Var21;
        l15 l15Var22 = new l15(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = l15Var22;
        l15 l15Var23 = new l15(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = l15Var23;
        l15 l15Var24 = new l15(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = l15Var24;
        l15 l15Var25 = new l15(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = l15Var25;
        l15 l15Var26 = new l15("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = l15Var26;
        U = new l15[]{l15Var, l15Var2, l15Var3, l15Var4, l15Var5, l15Var6, l15Var7, l15Var8, l15Var9, l15Var10, l15Var11, l15Var12, l15Var13, l15Var14, l15Var15, l15Var16, l15Var17, l15Var18, l15Var19, l15Var20, l15Var21, l15Var22, l15Var23, l15Var24, l15Var25, l15Var26};
    }

    public l15() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static l15 valueOf(String str) {
        return (l15) Enum.valueOf(l15.class, str);
    }

    public static l15[] values() {
        return (l15[]) U.clone();
    }

    public l15(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public l15(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public l15(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
