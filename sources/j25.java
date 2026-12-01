// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j25 {
    public static final j25 E;
    public static final j25 F;
    public static final j25 G;
    public static final j25 H;
    public static final j25 I;
    public static final j25 J;
    public static final j25 K;
    public static final j25 L;
    public static final j25 M;
    public static final j25 N;
    public static final j25 O;
    public static final j25 P;
    public static final j25 Q;
    public static final j25 R;
    public static final j25 S;
    public static final j25 T;
    public static final /* synthetic */ j25[] U;
    public static final j25 f;
    public static final j25 h;
    public static final j25 n;
    public static final j25 r;
    public static final j25 s;
    public static final j25 w;
    public static final j25 x;
    public static final j25 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    j25 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    j25 EF1;

    static {
        j25 j25Var = new j25("CONTACTS", 0, R.raw.tab_contacts);
        f = j25Var;
        j25 j25Var2 = new j25("NEWS", 1, R.raw.tab_news);
        h = j25Var2;
        j25 j25Var3 = new j25("CALLS", 2, R.raw.tab_calls);
        n = j25Var3;
        j25 j25Var4 = new j25("CHATS", 3, R.raw.tab_chats);
        r = j25Var4;
        j25 j25Var5 = new j25("SETTINGS", 4, R.raw.tab_settings);
        s = j25Var5;
        j25 j25Var6 = new j25(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = j25Var6;
        j25 j25Var7 = new j25(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = j25Var7;
        j25 j25Var8 = new j25(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = j25Var8;
        j25 j25Var9 = new j25(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = j25Var9;
        j25 j25Var10 = new j25(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        j25 j25Var11 = new j25(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = j25Var11;
        j25 j25Var12 = new j25(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = j25Var12;
        j25 j25Var13 = new j25(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = j25Var13;
        j25 j25Var14 = new j25(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = j25Var14;
        j25 j25Var15 = new j25(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = j25Var15;
        j25 j25Var16 = new j25(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = j25Var16;
        j25 j25Var17 = new j25(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = j25Var17;
        j25 j25Var18 = new j25(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = j25Var18;
        j25 j25Var19 = new j25(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        j25 j25Var20 = new j25();
        N = j25Var20;
        j25 j25Var21 = new j25(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = j25Var21;
        j25 j25Var22 = new j25(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = j25Var22;
        j25 j25Var23 = new j25(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = j25Var23;
        j25 j25Var24 = new j25(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = j25Var24;
        j25 j25Var25 = new j25(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = j25Var25;
        j25 j25Var26 = new j25("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = j25Var26;
        U = new j25[]{j25Var, j25Var2, j25Var3, j25Var4, j25Var5, j25Var6, j25Var7, j25Var8, j25Var9, j25Var10, j25Var11, j25Var12, j25Var13, j25Var14, j25Var15, j25Var16, j25Var17, j25Var18, j25Var19, j25Var20, j25Var21, j25Var22, j25Var23, j25Var24, j25Var25, j25Var26};
    }

    public j25() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static j25 valueOf(String str) {
        return (j25) Enum.valueOf(j25.class, str);
    }

    public static j25[] values() {
        return (j25[]) U.clone();
    }

    public j25(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public j25(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public j25(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
