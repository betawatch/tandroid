// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class i25 {
    public static final i25 E;
    public static final i25 F;
    public static final i25 G;
    public static final i25 H;
    public static final i25 I;
    public static final i25 J;
    public static final i25 K;
    public static final i25 L;
    public static final i25 M;
    public static final i25 N;
    public static final i25 O;
    public static final i25 P;
    public static final i25 Q;
    public static final i25 R;
    public static final i25 S;
    public static final i25 T;
    public static final /* synthetic */ i25[] U;
    public static final i25 f;
    public static final i25 h;
    public static final i25 n;
    public static final i25 r;
    public static final i25 s;
    public static final i25 w;
    public static final i25 x;
    public static final i25 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    i25 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    i25 EF1;

    static {
        i25 i25Var = new i25("CONTACTS", 0, R.raw.tab_contacts);
        f = i25Var;
        i25 i25Var2 = new i25("NEWS", 1, R.raw.tab_news);
        h = i25Var2;
        i25 i25Var3 = new i25("CALLS", 2, R.raw.tab_calls);
        n = i25Var3;
        i25 i25Var4 = new i25("CHATS", 3, R.raw.tab_chats);
        r = i25Var4;
        i25 i25Var5 = new i25("SETTINGS", 4, R.raw.tab_settings);
        s = i25Var5;
        i25 i25Var6 = new i25(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = i25Var6;
        i25 i25Var7 = new i25(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = i25Var7;
        i25 i25Var8 = new i25(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = i25Var8;
        i25 i25Var9 = new i25(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = i25Var9;
        i25 i25Var10 = new i25(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        i25 i25Var11 = new i25(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = i25Var11;
        i25 i25Var12 = new i25(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = i25Var12;
        i25 i25Var13 = new i25(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = i25Var13;
        i25 i25Var14 = new i25(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = i25Var14;
        i25 i25Var15 = new i25(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = i25Var15;
        i25 i25Var16 = new i25(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = i25Var16;
        i25 i25Var17 = new i25(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = i25Var17;
        i25 i25Var18 = new i25(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = i25Var18;
        i25 i25Var19 = new i25(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        i25 i25Var20 = new i25();
        N = i25Var20;
        i25 i25Var21 = new i25(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = i25Var21;
        i25 i25Var22 = new i25(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = i25Var22;
        i25 i25Var23 = new i25(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = i25Var23;
        i25 i25Var24 = new i25(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = i25Var24;
        i25 i25Var25 = new i25(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = i25Var25;
        i25 i25Var26 = new i25("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = i25Var26;
        U = new i25[]{i25Var, i25Var2, i25Var3, i25Var4, i25Var5, i25Var6, i25Var7, i25Var8, i25Var9, i25Var10, i25Var11, i25Var12, i25Var13, i25Var14, i25Var15, i25Var16, i25Var17, i25Var18, i25Var19, i25Var20, i25Var21, i25Var22, i25Var23, i25Var24, i25Var25, i25Var26};
    }

    public i25() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static i25 valueOf(String str) {
        return (i25) Enum.valueOf(i25.class, str);
    }

    public static i25[] values() {
        return (i25[]) U.clone();
    }

    public i25(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public i25(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public i25(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
