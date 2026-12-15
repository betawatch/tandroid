// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class o55 {
    public static final o55 E;
    public static final o55 F;
    public static final o55 G;
    public static final o55 H;
    public static final o55 I;
    public static final o55 J;
    public static final o55 K;
    public static final o55 L;
    public static final o55 M;
    public static final o55 N;
    public static final o55 O;
    public static final o55 P;
    public static final o55 Q;
    public static final o55 R;
    public static final o55 S;
    public static final o55 T;
    public static final /* synthetic */ o55[] U;
    public static final o55 f;
    public static final o55 h;
    public static final o55 n;
    public static final o55 r;
    public static final o55 s;
    public static final o55 w;
    public static final o55 x;
    public static final o55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    o55 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    o55 EF1;

    static {
        o55 o55Var = new o55("CONTACTS", 0, R.raw.tab_contacts);
        f = o55Var;
        o55 o55Var2 = new o55("NEWS", 1, R.raw.tab_news);
        h = o55Var2;
        o55 o55Var3 = new o55("CALLS", 2, R.raw.tab_calls);
        n = o55Var3;
        o55 o55Var4 = new o55("CHATS", 3, R.raw.tab_chats);
        r = o55Var4;
        o55 o55Var5 = new o55("SETTINGS", 4, R.raw.tab_settings);
        s = o55Var5;
        o55 o55Var6 = new o55(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = o55Var6;
        o55 o55Var7 = new o55(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = o55Var7;
        o55 o55Var8 = new o55(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = o55Var8;
        o55 o55Var9 = new o55(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = o55Var9;
        o55 o55Var10 = new o55(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        o55 o55Var11 = new o55(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = o55Var11;
        o55 o55Var12 = new o55(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = o55Var12;
        o55 o55Var13 = new o55(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = o55Var13;
        o55 o55Var14 = new o55(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = o55Var14;
        o55 o55Var15 = new o55(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = o55Var15;
        o55 o55Var16 = new o55(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = o55Var16;
        o55 o55Var17 = new o55(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = o55Var17;
        o55 o55Var18 = new o55(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = o55Var18;
        o55 o55Var19 = new o55(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        o55 o55Var20 = new o55();
        N = o55Var20;
        o55 o55Var21 = new o55(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = o55Var21;
        o55 o55Var22 = new o55(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = o55Var22;
        o55 o55Var23 = new o55(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = o55Var23;
        o55 o55Var24 = new o55(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = o55Var24;
        o55 o55Var25 = new o55(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = o55Var25;
        o55 o55Var26 = new o55("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = o55Var26;
        U = new o55[]{o55Var, o55Var2, o55Var3, o55Var4, o55Var5, o55Var6, o55Var7, o55Var8, o55Var9, o55Var10, o55Var11, o55Var12, o55Var13, o55Var14, o55Var15, o55Var16, o55Var17, o55Var18, o55Var19, o55Var20, o55Var21, o55Var22, o55Var23, o55Var24, o55Var25, o55Var26};
    }

    public o55() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static o55 valueOf(String str) {
        return (o55) Enum.valueOf(o55.class, str);
    }

    public static o55[] values() {
        return (o55[]) U.clone();
    }

    public o55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public o55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public o55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
