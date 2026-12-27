// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gb5 {
    public static final gb5 H;
    public static final gb5 I;
    public static final gb5 J;
    public static final gb5 K;
    public static final gb5 L;
    public static final gb5 M;
    public static final gb5 N;
    public static final gb5 O;
    public static final gb5 P;
    public static final gb5 Q;
    public static final gb5 R;
    public static final gb5 S;
    public static final gb5 T;
    public static final gb5 U;
    public static final gb5 V;
    public static final gb5 W;
    public static final /* synthetic */ gb5[] X;
    public static final gb5 f;
    public static final gb5 h;
    public static final gb5 n;
    public static final gb5 r;
    public static final gb5 s;
    public static final gb5 w;
    public static final gb5 x;
    public static final gb5 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    gb5 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    gb5 EF1;

    static {
        gb5 gb5Var = new gb5("CONTACTS", 0, R.raw.tab_contacts);
        f = gb5Var;
        gb5 gb5Var2 = new gb5("NEWS", 1, R.raw.tab_news);
        h = gb5Var2;
        gb5 gb5Var3 = new gb5("CALLS", 2, R.raw.tab_calls);
        n = gb5Var3;
        gb5 gb5Var4 = new gb5("CHATS", 3, R.raw.tab_chats);
        r = gb5Var4;
        gb5 gb5Var5 = new gb5("SETTINGS", 4, R.raw.tab_settings);
        s = gb5Var5;
        gb5 gb5Var6 = new gb5(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = gb5Var6;
        gb5 gb5Var7 = new gb5(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = gb5Var7;
        gb5 gb5Var8 = new gb5(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = gb5Var8;
        gb5 gb5Var9 = new gb5(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = gb5Var9;
        gb5 gb5Var10 = new gb5(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        gb5 gb5Var11 = new gb5(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = gb5Var11;
        gb5 gb5Var12 = new gb5(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = gb5Var12;
        gb5 gb5Var13 = new gb5(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = gb5Var13;
        gb5 gb5Var14 = new gb5(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = gb5Var14;
        gb5 gb5Var15 = new gb5(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = gb5Var15;
        gb5 gb5Var16 = new gb5(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = gb5Var16;
        gb5 gb5Var17 = new gb5(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = gb5Var17;
        gb5 gb5Var18 = new gb5(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = gb5Var18;
        gb5 gb5Var19 = new gb5(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        gb5 gb5Var20 = new gb5();
        Q = gb5Var20;
        gb5 gb5Var21 = new gb5(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = gb5Var21;
        gb5 gb5Var22 = new gb5(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = gb5Var22;
        gb5 gb5Var23 = new gb5(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = gb5Var23;
        gb5 gb5Var24 = new gb5(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = gb5Var24;
        gb5 gb5Var25 = new gb5(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = gb5Var25;
        gb5 gb5Var26 = new gb5("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = gb5Var26;
        X = new gb5[]{gb5Var, gb5Var2, gb5Var3, gb5Var4, gb5Var5, gb5Var6, gb5Var7, gb5Var8, gb5Var9, gb5Var10, gb5Var11, gb5Var12, gb5Var13, gb5Var14, gb5Var15, gb5Var16, gb5Var17, gb5Var18, gb5Var19, gb5Var20, gb5Var21, gb5Var22, gb5Var23, gb5Var24, gb5Var25, gb5Var26};
    }

    public gb5() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static gb5 valueOf(String str) {
        return (gb5) Enum.valueOf(gb5.class, str);
    }

    public static gb5[] values() {
        return (gb5[]) X.clone();
    }

    public gb5(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public gb5(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public gb5(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
