// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c35 {
    public static final c35 E;
    public static final c35 F;
    public static final c35 G;
    public static final c35 H;
    public static final c35 I;
    public static final c35 J;
    public static final c35 K;
    public static final c35 L;
    public static final c35 M;
    public static final c35 N;
    public static final c35 O;
    public static final c35 P;
    public static final c35 Q;
    public static final c35 R;
    public static final c35 S;
    public static final c35 T;
    public static final /* synthetic */ c35[] U;
    public static final c35 f;
    public static final c35 h;
    public static final c35 n;
    public static final c35 r;
    public static final c35 s;
    public static final c35 w;
    public static final c35 x;
    public static final c35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    c35 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    c35 EF1;

    static {
        c35 c35Var = new c35("CONTACTS", 0, R.raw.tab_contacts);
        f = c35Var;
        c35 c35Var2 = new c35("NEWS", 1, R.raw.tab_news);
        h = c35Var2;
        c35 c35Var3 = new c35("CALLS", 2, R.raw.tab_calls);
        n = c35Var3;
        c35 c35Var4 = new c35("CHATS", 3, R.raw.tab_chats);
        r = c35Var4;
        c35 c35Var5 = new c35("SETTINGS", 4, R.raw.tab_settings);
        s = c35Var5;
        c35 c35Var6 = new c35(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = c35Var6;
        c35 c35Var7 = new c35(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = c35Var7;
        c35 c35Var8 = new c35(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = c35Var8;
        c35 c35Var9 = new c35(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = c35Var9;
        c35 c35Var10 = new c35(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        c35 c35Var11 = new c35(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = c35Var11;
        c35 c35Var12 = new c35(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = c35Var12;
        c35 c35Var13 = new c35(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = c35Var13;
        c35 c35Var14 = new c35(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = c35Var14;
        c35 c35Var15 = new c35(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = c35Var15;
        c35 c35Var16 = new c35(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = c35Var16;
        c35 c35Var17 = new c35(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = c35Var17;
        c35 c35Var18 = new c35(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = c35Var18;
        c35 c35Var19 = new c35(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        c35 c35Var20 = new c35();
        N = c35Var20;
        c35 c35Var21 = new c35(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = c35Var21;
        c35 c35Var22 = new c35(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = c35Var22;
        c35 c35Var23 = new c35(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = c35Var23;
        c35 c35Var24 = new c35(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = c35Var24;
        c35 c35Var25 = new c35(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = c35Var25;
        c35 c35Var26 = new c35("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = c35Var26;
        U = new c35[]{c35Var, c35Var2, c35Var3, c35Var4, c35Var5, c35Var6, c35Var7, c35Var8, c35Var9, c35Var10, c35Var11, c35Var12, c35Var13, c35Var14, c35Var15, c35Var16, c35Var17, c35Var18, c35Var19, c35Var20, c35Var21, c35Var22, c35Var23, c35Var24, c35Var25, c35Var26};
    }

    public c35() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static c35 valueOf(String str) {
        return (c35) Enum.valueOf(c35.class, str);
    }

    public static c35[] values() {
        return (c35[]) U.clone();
    }

    public c35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public c35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public c35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
