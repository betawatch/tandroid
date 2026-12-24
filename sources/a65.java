// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a65 {
    public static final a65 E;
    public static final a65 F;
    public static final a65 G;
    public static final a65 H;
    public static final a65 I;
    public static final a65 J;
    public static final a65 K;
    public static final a65 L;
    public static final a65 M;
    public static final a65 N;
    public static final a65 O;
    public static final a65 P;
    public static final a65 Q;
    public static final a65 R;
    public static final a65 S;
    public static final a65 T;
    public static final /* synthetic */ a65[] U;
    public static final a65 f;
    public static final a65 h;
    public static final a65 n;
    public static final a65 r;
    public static final a65 s;
    public static final a65 w;
    public static final a65 x;
    public static final a65 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    a65 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    a65 EF1;

    static {
        a65 a65Var = new a65("CONTACTS", 0, R.raw.tab_contacts);
        f = a65Var;
        a65 a65Var2 = new a65("NEWS", 1, R.raw.tab_news);
        h = a65Var2;
        a65 a65Var3 = new a65("CALLS", 2, R.raw.tab_calls);
        n = a65Var3;
        a65 a65Var4 = new a65("CHATS", 3, R.raw.tab_chats);
        r = a65Var4;
        a65 a65Var5 = new a65("SETTINGS", 4, R.raw.tab_settings);
        s = a65Var5;
        a65 a65Var6 = new a65(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = a65Var6;
        a65 a65Var7 = new a65(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = a65Var7;
        a65 a65Var8 = new a65(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = a65Var8;
        a65 a65Var9 = new a65(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = a65Var9;
        a65 a65Var10 = new a65(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        a65 a65Var11 = new a65(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = a65Var11;
        a65 a65Var12 = new a65(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = a65Var12;
        a65 a65Var13 = new a65(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = a65Var13;
        a65 a65Var14 = new a65(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = a65Var14;
        a65 a65Var15 = new a65(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = a65Var15;
        a65 a65Var16 = new a65(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = a65Var16;
        a65 a65Var17 = new a65(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = a65Var17;
        a65 a65Var18 = new a65(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = a65Var18;
        a65 a65Var19 = new a65(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        a65 a65Var20 = new a65();
        N = a65Var20;
        a65 a65Var21 = new a65(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = a65Var21;
        a65 a65Var22 = new a65(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = a65Var22;
        a65 a65Var23 = new a65(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = a65Var23;
        a65 a65Var24 = new a65(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = a65Var24;
        a65 a65Var25 = new a65(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = a65Var25;
        a65 a65Var26 = new a65("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = a65Var26;
        U = new a65[]{a65Var, a65Var2, a65Var3, a65Var4, a65Var5, a65Var6, a65Var7, a65Var8, a65Var9, a65Var10, a65Var11, a65Var12, a65Var13, a65Var14, a65Var15, a65Var16, a65Var17, a65Var18, a65Var19, a65Var20, a65Var21, a65Var22, a65Var23, a65Var24, a65Var25, a65Var26};
    }

    public a65() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static a65 valueOf(String str) {
        return (a65) Enum.valueOf(a65.class, str);
    }

    public static a65[] values() {
        return (a65[]) U.clone();
    }

    public a65(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public a65(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public a65(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
