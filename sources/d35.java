// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class d35 {
    public static final d35 E;
    public static final d35 F;
    public static final d35 G;
    public static final d35 H;
    public static final d35 I;
    public static final d35 J;
    public static final d35 K;
    public static final d35 L;
    public static final d35 M;
    public static final d35 N;
    public static final d35 O;
    public static final d35 P;
    public static final d35 Q;
    public static final d35 R;
    public static final d35 S;
    public static final d35 T;
    public static final /* synthetic */ d35[] U;
    public static final d35 f;
    public static final d35 h;
    public static final d35 n;
    public static final d35 r;
    public static final d35 s;
    public static final d35 w;
    public static final d35 x;
    public static final d35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    d35 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    d35 EF1;

    static {
        d35 d35Var = new d35("CONTACTS", 0, R.raw.tab_contacts);
        f = d35Var;
        d35 d35Var2 = new d35("NEWS", 1, R.raw.tab_news);
        h = d35Var2;
        d35 d35Var3 = new d35("CALLS", 2, R.raw.tab_calls);
        n = d35Var3;
        d35 d35Var4 = new d35("CHATS", 3, R.raw.tab_chats);
        r = d35Var4;
        d35 d35Var5 = new d35("SETTINGS", 4, R.raw.tab_settings);
        s = d35Var5;
        d35 d35Var6 = new d35(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = d35Var6;
        d35 d35Var7 = new d35(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = d35Var7;
        d35 d35Var8 = new d35(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = d35Var8;
        d35 d35Var9 = new d35(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = d35Var9;
        d35 d35Var10 = new d35(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        d35 d35Var11 = new d35(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = d35Var11;
        d35 d35Var12 = new d35(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = d35Var12;
        d35 d35Var13 = new d35(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = d35Var13;
        d35 d35Var14 = new d35(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = d35Var14;
        d35 d35Var15 = new d35(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = d35Var15;
        d35 d35Var16 = new d35(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = d35Var16;
        d35 d35Var17 = new d35(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = d35Var17;
        d35 d35Var18 = new d35(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = d35Var18;
        d35 d35Var19 = new d35(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        d35 d35Var20 = new d35();
        N = d35Var20;
        d35 d35Var21 = new d35(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = d35Var21;
        d35 d35Var22 = new d35(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = d35Var22;
        d35 d35Var23 = new d35(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = d35Var23;
        d35 d35Var24 = new d35(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = d35Var24;
        d35 d35Var25 = new d35(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = d35Var25;
        d35 d35Var26 = new d35("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = d35Var26;
        U = new d35[]{d35Var, d35Var2, d35Var3, d35Var4, d35Var5, d35Var6, d35Var7, d35Var8, d35Var9, d35Var10, d35Var11, d35Var12, d35Var13, d35Var14, d35Var15, d35Var16, d35Var17, d35Var18, d35Var19, d35Var20, d35Var21, d35Var22, d35Var23, d35Var24, d35Var25, d35Var26};
    }

    public d35() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static d35 valueOf(String str) {
        return (d35) Enum.valueOf(d35.class, str);
    }

    public static d35[] values() {
        return (d35[]) U.clone();
    }

    public d35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public d35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public d35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
