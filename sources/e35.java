// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e35 {
    public static final e35 E;
    public static final e35 F;
    public static final e35 G;
    public static final e35 H;
    public static final e35 I;
    public static final e35 J;
    public static final e35 K;
    public static final e35 L;
    public static final e35 M;
    public static final e35 N;
    public static final e35 O;
    public static final e35 P;
    public static final e35 Q;
    public static final e35 R;
    public static final e35 S;
    public static final e35 T;
    public static final /* synthetic */ e35[] U;
    public static final e35 f;
    public static final e35 h;
    public static final e35 n;
    public static final e35 r;
    public static final e35 s;
    public static final e35 w;
    public static final e35 x;
    public static final e35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    e35 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    e35 EF1;

    static {
        e35 e35Var = new e35("CONTACTS", 0, R.raw.tab_contacts);
        f = e35Var;
        e35 e35Var2 = new e35("NEWS", 1, R.raw.tab_news);
        h = e35Var2;
        e35 e35Var3 = new e35("CALLS", 2, R.raw.tab_calls);
        n = e35Var3;
        e35 e35Var4 = new e35("CHATS", 3, R.raw.tab_chats);
        r = e35Var4;
        e35 e35Var5 = new e35("SETTINGS", 4, R.raw.tab_settings);
        s = e35Var5;
        e35 e35Var6 = new e35(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = e35Var6;
        e35 e35Var7 = new e35(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = e35Var7;
        e35 e35Var8 = new e35(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = e35Var8;
        e35 e35Var9 = new e35(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = e35Var9;
        e35 e35Var10 = new e35(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        e35 e35Var11 = new e35(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = e35Var11;
        e35 e35Var12 = new e35(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = e35Var12;
        e35 e35Var13 = new e35(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = e35Var13;
        e35 e35Var14 = new e35(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = e35Var14;
        e35 e35Var15 = new e35(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = e35Var15;
        e35 e35Var16 = new e35(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = e35Var16;
        e35 e35Var17 = new e35(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = e35Var17;
        e35 e35Var18 = new e35(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = e35Var18;
        e35 e35Var19 = new e35(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        e35 e35Var20 = new e35();
        N = e35Var20;
        e35 e35Var21 = new e35(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = e35Var21;
        e35 e35Var22 = new e35(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = e35Var22;
        e35 e35Var23 = new e35(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = e35Var23;
        e35 e35Var24 = new e35(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = e35Var24;
        e35 e35Var25 = new e35(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = e35Var25;
        e35 e35Var26 = new e35("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = e35Var26;
        U = new e35[]{e35Var, e35Var2, e35Var3, e35Var4, e35Var5, e35Var6, e35Var7, e35Var8, e35Var9, e35Var10, e35Var11, e35Var12, e35Var13, e35Var14, e35Var15, e35Var16, e35Var17, e35Var18, e35Var19, e35Var20, e35Var21, e35Var22, e35Var23, e35Var24, e35Var25, e35Var26};
    }

    public e35() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static e35 valueOf(String str) {
        return (e35) Enum.valueOf(e35.class, str);
    }

    public static e35[] values() {
        return (e35[]) U.clone();
    }

    public e35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public e35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public e35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
