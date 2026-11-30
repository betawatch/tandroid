// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q05 {
    public static final q05 E;
    public static final q05 F;
    public static final q05 G;
    public static final q05 H;
    public static final q05 I;
    public static final q05 J;
    public static final q05 K;
    public static final q05 L;
    public static final q05 M;
    public static final q05 N;
    public static final q05 O;
    public static final q05 P;
    public static final q05 Q;
    public static final q05 R;
    public static final q05 S;
    public static final q05 T;
    public static final /* synthetic */ q05[] U;
    public static final q05 f;
    public static final q05 h;
    public static final q05 n;
    public static final q05 r;
    public static final q05 s;
    public static final q05 w;
    public static final q05 x;
    public static final q05 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    q05 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    q05 EF1;

    static {
        q05 q05Var = new q05("CONTACTS", 0, R.raw.tab_contacts);
        f = q05Var;
        q05 q05Var2 = new q05("NEWS", 1, R.raw.tab_news);
        h = q05Var2;
        q05 q05Var3 = new q05("CALLS", 2, R.raw.tab_calls);
        n = q05Var3;
        q05 q05Var4 = new q05("CHATS", 3, R.raw.tab_chats);
        r = q05Var4;
        q05 q05Var5 = new q05("SETTINGS", 4, R.raw.tab_settings);
        s = q05Var5;
        q05 q05Var6 = new q05(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = q05Var6;
        q05 q05Var7 = new q05(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = q05Var7;
        q05 q05Var8 = new q05(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = q05Var8;
        q05 q05Var9 = new q05(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = q05Var9;
        q05 q05Var10 = new q05(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        q05 q05Var11 = new q05(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = q05Var11;
        q05 q05Var12 = new q05(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = q05Var12;
        q05 q05Var13 = new q05(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = q05Var13;
        q05 q05Var14 = new q05(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = q05Var14;
        q05 q05Var15 = new q05(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = q05Var15;
        q05 q05Var16 = new q05(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = q05Var16;
        q05 q05Var17 = new q05(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = q05Var17;
        q05 q05Var18 = new q05(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = q05Var18;
        q05 q05Var19 = new q05(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        q05 q05Var20 = new q05();
        N = q05Var20;
        q05 q05Var21 = new q05(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = q05Var21;
        q05 q05Var22 = new q05(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = q05Var22;
        q05 q05Var23 = new q05(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = q05Var23;
        q05 q05Var24 = new q05(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = q05Var24;
        q05 q05Var25 = new q05(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = q05Var25;
        q05 q05Var26 = new q05("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = q05Var26;
        U = new q05[]{q05Var, q05Var2, q05Var3, q05Var4, q05Var5, q05Var6, q05Var7, q05Var8, q05Var9, q05Var10, q05Var11, q05Var12, q05Var13, q05Var14, q05Var15, q05Var16, q05Var17, q05Var18, q05Var19, q05Var20, q05Var21, q05Var22, q05Var23, q05Var24, q05Var25, q05Var26};
    }

    public q05() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static q05 valueOf(String str) {
        return (q05) Enum.valueOf(q05.class, str);
    }

    public static q05[] values() {
        return (q05[]) U.clone();
    }

    public q05(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public q05(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public q05(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
