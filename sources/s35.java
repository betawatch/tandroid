// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s35 {
    public static final s35 E;
    public static final s35 F;
    public static final s35 G;
    public static final s35 H;
    public static final s35 I;
    public static final s35 J;
    public static final s35 K;
    public static final s35 L;
    public static final s35 M;
    public static final s35 N;
    public static final s35 O;
    public static final s35 P;
    public static final s35 Q;
    public static final s35 R;
    public static final s35 S;
    public static final s35 T;
    public static final /* synthetic */ s35[] U;
    public static final s35 f;
    public static final s35 h;
    public static final s35 n;
    public static final s35 r;
    public static final s35 s;
    public static final s35 w;
    public static final s35 x;
    public static final s35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    s35 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    s35 EF1;

    static {
        s35 s35Var = new s35("CONTACTS", 0, R.raw.tab_contacts);
        f = s35Var;
        s35 s35Var2 = new s35("NEWS", 1, R.raw.tab_news);
        h = s35Var2;
        s35 s35Var3 = new s35("CALLS", 2, R.raw.tab_calls);
        n = s35Var3;
        s35 s35Var4 = new s35("CHATS", 3, R.raw.tab_chats);
        r = s35Var4;
        s35 s35Var5 = new s35("SETTINGS", 4, R.raw.tab_settings);
        s = s35Var5;
        s35 s35Var6 = new s35(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = s35Var6;
        s35 s35Var7 = new s35(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = s35Var7;
        s35 s35Var8 = new s35(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = s35Var8;
        s35 s35Var9 = new s35(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = s35Var9;
        s35 s35Var10 = new s35(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        s35 s35Var11 = new s35(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = s35Var11;
        s35 s35Var12 = new s35(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = s35Var12;
        s35 s35Var13 = new s35(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = s35Var13;
        s35 s35Var14 = new s35(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = s35Var14;
        s35 s35Var15 = new s35(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = s35Var15;
        s35 s35Var16 = new s35(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = s35Var16;
        s35 s35Var17 = new s35(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = s35Var17;
        s35 s35Var18 = new s35(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = s35Var18;
        s35 s35Var19 = new s35(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        s35 s35Var20 = new s35();
        N = s35Var20;
        s35 s35Var21 = new s35(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = s35Var21;
        s35 s35Var22 = new s35(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = s35Var22;
        s35 s35Var23 = new s35(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = s35Var23;
        s35 s35Var24 = new s35(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = s35Var24;
        s35 s35Var25 = new s35(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = s35Var25;
        s35 s35Var26 = new s35("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = s35Var26;
        U = new s35[]{s35Var, s35Var2, s35Var3, s35Var4, s35Var5, s35Var6, s35Var7, s35Var8, s35Var9, s35Var10, s35Var11, s35Var12, s35Var13, s35Var14, s35Var15, s35Var16, s35Var17, s35Var18, s35Var19, s35Var20, s35Var21, s35Var22, s35Var23, s35Var24, s35Var25, s35Var26};
    }

    public s35() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static s35 valueOf(String str) {
        return (s35) Enum.valueOf(s35.class, str);
    }

    public static s35[] values() {
        return (s35[]) U.clone();
    }

    public s35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public s35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public s35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
