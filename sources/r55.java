// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class r55 {
    public static final r55 E;
    public static final r55 F;
    public static final r55 G;
    public static final r55 H;
    public static final r55 I;
    public static final r55 J;
    public static final r55 K;
    public static final r55 L;
    public static final r55 M;
    public static final r55 N;
    public static final r55 O;
    public static final r55 P;
    public static final r55 Q;
    public static final r55 R;
    public static final r55 S;
    public static final r55 T;
    public static final /* synthetic */ r55[] U;
    public static final r55 f;
    public static final r55 h;
    public static final r55 n;
    public static final r55 r;
    public static final r55 s;
    public static final r55 w;
    public static final r55 x;
    public static final r55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    r55 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    r55 EF1;

    static {
        r55 r55Var = new r55("CONTACTS", 0, R.raw.tab_contacts);
        f = r55Var;
        r55 r55Var2 = new r55("NEWS", 1, R.raw.tab_news);
        h = r55Var2;
        r55 r55Var3 = new r55("CALLS", 2, R.raw.tab_calls);
        n = r55Var3;
        r55 r55Var4 = new r55("CHATS", 3, R.raw.tab_chats);
        r = r55Var4;
        r55 r55Var5 = new r55("SETTINGS", 4, R.raw.tab_settings);
        s = r55Var5;
        r55 r55Var6 = new r55(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = r55Var6;
        r55 r55Var7 = new r55(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = r55Var7;
        r55 r55Var8 = new r55(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = r55Var8;
        r55 r55Var9 = new r55(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = r55Var9;
        r55 r55Var10 = new r55(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        r55 r55Var11 = new r55(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = r55Var11;
        r55 r55Var12 = new r55(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = r55Var12;
        r55 r55Var13 = new r55(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = r55Var13;
        r55 r55Var14 = new r55(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = r55Var14;
        r55 r55Var15 = new r55(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = r55Var15;
        r55 r55Var16 = new r55(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = r55Var16;
        r55 r55Var17 = new r55(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = r55Var17;
        r55 r55Var18 = new r55(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = r55Var18;
        r55 r55Var19 = new r55(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        r55 r55Var20 = new r55();
        N = r55Var20;
        r55 r55Var21 = new r55(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = r55Var21;
        r55 r55Var22 = new r55(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = r55Var22;
        r55 r55Var23 = new r55(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = r55Var23;
        r55 r55Var24 = new r55(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = r55Var24;
        r55 r55Var25 = new r55(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = r55Var25;
        r55 r55Var26 = new r55("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = r55Var26;
        U = new r55[]{r55Var, r55Var2, r55Var3, r55Var4, r55Var5, r55Var6, r55Var7, r55Var8, r55Var9, r55Var10, r55Var11, r55Var12, r55Var13, r55Var14, r55Var15, r55Var16, r55Var17, r55Var18, r55Var19, r55Var20, r55Var21, r55Var22, r55Var23, r55Var24, r55Var25, r55Var26};
    }

    public r55() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static r55 valueOf(String str) {
        return (r55) Enum.valueOf(r55.class, str);
    }

    public static r55[] values() {
        return (r55[]) U.clone();
    }

    public r55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public r55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public r55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
