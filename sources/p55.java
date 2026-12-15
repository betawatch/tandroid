// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class p55 {
    public static final p55 E;
    public static final p55 F;
    public static final p55 G;
    public static final p55 H;
    public static final p55 I;
    public static final p55 J;
    public static final p55 K;
    public static final p55 L;
    public static final p55 M;
    public static final p55 N;
    public static final p55 O;
    public static final p55 P;
    public static final p55 Q;
    public static final p55 R;
    public static final p55 S;
    public static final p55 T;
    public static final /* synthetic */ p55[] U;
    public static final p55 f;
    public static final p55 h;
    public static final p55 n;
    public static final p55 r;
    public static final p55 s;
    public static final p55 w;
    public static final p55 x;
    public static final p55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    p55 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    p55 EF1;

    static {
        p55 p55Var = new p55("CONTACTS", 0, R.raw.tab_contacts);
        f = p55Var;
        p55 p55Var2 = new p55("NEWS", 1, R.raw.tab_news);
        h = p55Var2;
        p55 p55Var3 = new p55("CALLS", 2, R.raw.tab_calls);
        n = p55Var3;
        p55 p55Var4 = new p55("CHATS", 3, R.raw.tab_chats);
        r = p55Var4;
        p55 p55Var5 = new p55("SETTINGS", 4, R.raw.tab_settings);
        s = p55Var5;
        p55 p55Var6 = new p55(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = p55Var6;
        p55 p55Var7 = new p55(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = p55Var7;
        p55 p55Var8 = new p55(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = p55Var8;
        p55 p55Var9 = new p55(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = p55Var9;
        p55 p55Var10 = new p55(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        p55 p55Var11 = new p55(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = p55Var11;
        p55 p55Var12 = new p55(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = p55Var12;
        p55 p55Var13 = new p55(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = p55Var13;
        p55 p55Var14 = new p55(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = p55Var14;
        p55 p55Var15 = new p55(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = p55Var15;
        p55 p55Var16 = new p55(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = p55Var16;
        p55 p55Var17 = new p55(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = p55Var17;
        p55 p55Var18 = new p55(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = p55Var18;
        p55 p55Var19 = new p55(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        p55 p55Var20 = new p55();
        N = p55Var20;
        p55 p55Var21 = new p55(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = p55Var21;
        p55 p55Var22 = new p55(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = p55Var22;
        p55 p55Var23 = new p55(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = p55Var23;
        p55 p55Var24 = new p55(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = p55Var24;
        p55 p55Var25 = new p55(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = p55Var25;
        p55 p55Var26 = new p55("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = p55Var26;
        U = new p55[]{p55Var, p55Var2, p55Var3, p55Var4, p55Var5, p55Var6, p55Var7, p55Var8, p55Var9, p55Var10, p55Var11, p55Var12, p55Var13, p55Var14, p55Var15, p55Var16, p55Var17, p55Var18, p55Var19, p55Var20, p55Var21, p55Var22, p55Var23, p55Var24, p55Var25, p55Var26};
    }

    public p55() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static p55 valueOf(String str) {
        return (p55) Enum.valueOf(p55.class, str);
    }

    public static p55[] values() {
        return (p55[]) U.clone();
    }

    public p55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public p55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public p55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
