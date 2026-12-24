// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nb5 {
    public static final nb5 H;
    public static final nb5 I;
    public static final nb5 J;
    public static final nb5 K;
    public static final nb5 L;
    public static final nb5 M;
    public static final nb5 N;
    public static final nb5 O;
    public static final nb5 P;
    public static final nb5 Q;
    public static final nb5 R;
    public static final nb5 S;
    public static final nb5 T;
    public static final nb5 U;
    public static final nb5 V;
    public static final nb5 W;
    public static final /* synthetic */ nb5[] X;
    public static final nb5 f;
    public static final nb5 h;
    public static final nb5 n;
    public static final nb5 r;
    public static final nb5 s;
    public static final nb5 w;
    public static final nb5 x;
    public static final nb5 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    nb5 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    nb5 EF1;

    static {
        nb5 nb5Var = new nb5("CONTACTS", 0, R.raw.tab_contacts);
        f = nb5Var;
        nb5 nb5Var2 = new nb5("NEWS", 1, R.raw.tab_news);
        h = nb5Var2;
        nb5 nb5Var3 = new nb5("CALLS", 2, R.raw.tab_calls);
        n = nb5Var3;
        nb5 nb5Var4 = new nb5("CHATS", 3, R.raw.tab_chats);
        r = nb5Var4;
        nb5 nb5Var5 = new nb5("SETTINGS", 4, R.raw.tab_settings);
        s = nb5Var5;
        nb5 nb5Var6 = new nb5(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = nb5Var6;
        nb5 nb5Var7 = new nb5(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = nb5Var7;
        nb5 nb5Var8 = new nb5(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = nb5Var8;
        nb5 nb5Var9 = new nb5(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = nb5Var9;
        nb5 nb5Var10 = new nb5(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        nb5 nb5Var11 = new nb5(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = nb5Var11;
        nb5 nb5Var12 = new nb5(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = nb5Var12;
        nb5 nb5Var13 = new nb5(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = nb5Var13;
        nb5 nb5Var14 = new nb5(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = nb5Var14;
        nb5 nb5Var15 = new nb5(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = nb5Var15;
        nb5 nb5Var16 = new nb5(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = nb5Var16;
        nb5 nb5Var17 = new nb5(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = nb5Var17;
        nb5 nb5Var18 = new nb5(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = nb5Var18;
        nb5 nb5Var19 = new nb5(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        nb5 nb5Var20 = new nb5();
        Q = nb5Var20;
        nb5 nb5Var21 = new nb5(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = nb5Var21;
        nb5 nb5Var22 = new nb5(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = nb5Var22;
        nb5 nb5Var23 = new nb5(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = nb5Var23;
        nb5 nb5Var24 = new nb5(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = nb5Var24;
        nb5 nb5Var25 = new nb5(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = nb5Var25;
        nb5 nb5Var26 = new nb5("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = nb5Var26;
        X = new nb5[]{nb5Var, nb5Var2, nb5Var3, nb5Var4, nb5Var5, nb5Var6, nb5Var7, nb5Var8, nb5Var9, nb5Var10, nb5Var11, nb5Var12, nb5Var13, nb5Var14, nb5Var15, nb5Var16, nb5Var17, nb5Var18, nb5Var19, nb5Var20, nb5Var21, nb5Var22, nb5Var23, nb5Var24, nb5Var25, nb5Var26};
    }

    public nb5() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static nb5 valueOf(String str) {
        return (nb5) Enum.valueOf(nb5.class, str);
    }

    public static nb5[] values() {
        return (nb5[]) X.clone();
    }

    public nb5(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public nb5(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public nb5(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
