// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f75 {
    public static final f75 H;
    public static final f75 I;
    public static final f75 J;
    public static final f75 K;
    public static final f75 L;
    public static final f75 M;
    public static final f75 N;
    public static final f75 O;
    public static final f75 P;
    public static final f75 Q;
    public static final f75 R;
    public static final f75 S;
    public static final f75 T;
    public static final f75 U;
    public static final f75 V;
    public static final f75 W;
    public static final /* synthetic */ f75[] X;
    public static final f75 f;
    public static final f75 h;
    public static final f75 n;
    public static final f75 r;
    public static final f75 s;
    public static final f75 w;
    public static final f75 x;
    public static final f75 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    f75 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    f75 EF1;

    static {
        f75 f75Var = new f75("CONTACTS", 0, R.raw.tab_contacts);
        f = f75Var;
        f75 f75Var2 = new f75("NEWS", 1, R.raw.tab_news);
        h = f75Var2;
        f75 f75Var3 = new f75("CALLS", 2, R.raw.tab_calls);
        n = f75Var3;
        f75 f75Var4 = new f75("CHATS", 3, R.raw.tab_chats);
        r = f75Var4;
        f75 f75Var5 = new f75("SETTINGS", 4, R.raw.tab_settings);
        s = f75Var5;
        f75 f75Var6 = new f75(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = f75Var6;
        f75 f75Var7 = new f75(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = f75Var7;
        f75 f75Var8 = new f75(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = f75Var8;
        f75 f75Var9 = new f75(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = f75Var9;
        f75 f75Var10 = new f75(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        f75 f75Var11 = new f75(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = f75Var11;
        f75 f75Var12 = new f75(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = f75Var12;
        f75 f75Var13 = new f75(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = f75Var13;
        f75 f75Var14 = new f75(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = f75Var14;
        f75 f75Var15 = new f75(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = f75Var15;
        f75 f75Var16 = new f75(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = f75Var16;
        f75 f75Var17 = new f75(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = f75Var17;
        f75 f75Var18 = new f75(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = f75Var18;
        f75 f75Var19 = new f75(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        f75 f75Var20 = new f75();
        Q = f75Var20;
        f75 f75Var21 = new f75(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = f75Var21;
        f75 f75Var22 = new f75(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = f75Var22;
        f75 f75Var23 = new f75(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = f75Var23;
        f75 f75Var24 = new f75(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = f75Var24;
        f75 f75Var25 = new f75(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = f75Var25;
        f75 f75Var26 = new f75("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = f75Var26;
        X = new f75[]{f75Var, f75Var2, f75Var3, f75Var4, f75Var5, f75Var6, f75Var7, f75Var8, f75Var9, f75Var10, f75Var11, f75Var12, f75Var13, f75Var14, f75Var15, f75Var16, f75Var17, f75Var18, f75Var19, f75Var20, f75Var21, f75Var22, f75Var23, f75Var24, f75Var25, f75Var26};
    }

    public f75() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static f75 valueOf(String str) {
        return (f75) Enum.valueOf(f75.class, str);
    }

    public static f75[] values() {
        return (f75[]) X.clone();
    }

    public f75(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public f75(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public f75(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
