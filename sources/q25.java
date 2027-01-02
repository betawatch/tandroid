// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q25 {
    public static final q25 H;
    public static final q25 I;
    public static final q25 J;
    public static final q25 K;
    public static final q25 L;
    public static final q25 M;
    public static final q25 N;
    public static final q25 O;
    public static final q25 P;
    public static final q25 Q;
    public static final q25 R;
    public static final q25 S;
    public static final q25 T;
    public static final q25 U;
    public static final q25 V;
    public static final q25 W;
    public static final /* synthetic */ q25[] X;
    public static final q25 f;
    public static final q25 h;
    public static final q25 n;
    public static final q25 r;
    public static final q25 s;
    public static final q25 w;
    public static final q25 x;
    public static final q25 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    q25 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    q25 EF1;

    static {
        q25 q25Var = new q25("CONTACTS", 0, R.raw.tab_contacts);
        f = q25Var;
        q25 q25Var2 = new q25("NEWS", 1, R.raw.tab_news);
        h = q25Var2;
        q25 q25Var3 = new q25("CALLS", 2, R.raw.tab_calls);
        n = q25Var3;
        q25 q25Var4 = new q25("CHATS", 3, R.raw.tab_chats);
        r = q25Var4;
        q25 q25Var5 = new q25("SETTINGS", 4, R.raw.tab_settings);
        s = q25Var5;
        q25 q25Var6 = new q25(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = q25Var6;
        q25 q25Var7 = new q25(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = q25Var7;
        q25 q25Var8 = new q25(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = q25Var8;
        q25 q25Var9 = new q25(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = q25Var9;
        q25 q25Var10 = new q25(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        q25 q25Var11 = new q25(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = q25Var11;
        q25 q25Var12 = new q25(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = q25Var12;
        q25 q25Var13 = new q25(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = q25Var13;
        q25 q25Var14 = new q25(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = q25Var14;
        q25 q25Var15 = new q25(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = q25Var15;
        q25 q25Var16 = new q25(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = q25Var16;
        q25 q25Var17 = new q25(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = q25Var17;
        q25 q25Var18 = new q25(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = q25Var18;
        q25 q25Var19 = new q25(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        q25 q25Var20 = new q25();
        Q = q25Var20;
        q25 q25Var21 = new q25(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = q25Var21;
        q25 q25Var22 = new q25(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = q25Var22;
        q25 q25Var23 = new q25(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = q25Var23;
        q25 q25Var24 = new q25(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = q25Var24;
        q25 q25Var25 = new q25(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = q25Var25;
        q25 q25Var26 = new q25("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = q25Var26;
        X = new q25[]{q25Var, q25Var2, q25Var3, q25Var4, q25Var5, q25Var6, q25Var7, q25Var8, q25Var9, q25Var10, q25Var11, q25Var12, q25Var13, q25Var14, q25Var15, q25Var16, q25Var17, q25Var18, q25Var19, q25Var20, q25Var21, q25Var22, q25Var23, q25Var24, q25Var25, q25Var26};
    }

    public q25() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static q25 valueOf(String str) {
        return (q25) Enum.valueOf(q25.class, str);
    }

    public static q25[] values() {
        return (q25[]) X.clone();
    }

    public q25(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public q25(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public q25(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
