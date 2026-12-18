// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ea5 {
    public static final ea5 H;
    public static final ea5 I;
    public static final ea5 J;
    public static final ea5 K;
    public static final ea5 L;
    public static final ea5 M;
    public static final ea5 N;
    public static final ea5 O;
    public static final ea5 P;
    public static final ea5 Q;
    public static final ea5 R;
    public static final ea5 S;
    public static final ea5 T;
    public static final ea5 U;
    public static final ea5 V;
    public static final ea5 W;
    public static final /* synthetic */ ea5[] X;
    public static final ea5 f;
    public static final ea5 h;
    public static final ea5 n;
    public static final ea5 r;
    public static final ea5 s;
    public static final ea5 w;
    public static final ea5 x;
    public static final ea5 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    ea5 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    ea5 EF1;

    static {
        ea5 ea5Var = new ea5("CONTACTS", 0, R.raw.tab_contacts);
        f = ea5Var;
        ea5 ea5Var2 = new ea5("NEWS", 1, R.raw.tab_news);
        h = ea5Var2;
        ea5 ea5Var3 = new ea5("CALLS", 2, R.raw.tab_calls);
        n = ea5Var3;
        ea5 ea5Var4 = new ea5("CHATS", 3, R.raw.tab_chats);
        r = ea5Var4;
        ea5 ea5Var5 = new ea5("SETTINGS", 4, R.raw.tab_settings);
        s = ea5Var5;
        ea5 ea5Var6 = new ea5(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = ea5Var6;
        ea5 ea5Var7 = new ea5(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = ea5Var7;
        ea5 ea5Var8 = new ea5(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = ea5Var8;
        ea5 ea5Var9 = new ea5(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = ea5Var9;
        ea5 ea5Var10 = new ea5(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        ea5 ea5Var11 = new ea5(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = ea5Var11;
        ea5 ea5Var12 = new ea5(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = ea5Var12;
        ea5 ea5Var13 = new ea5(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = ea5Var13;
        ea5 ea5Var14 = new ea5(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = ea5Var14;
        ea5 ea5Var15 = new ea5(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = ea5Var15;
        ea5 ea5Var16 = new ea5(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = ea5Var16;
        ea5 ea5Var17 = new ea5(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = ea5Var17;
        ea5 ea5Var18 = new ea5(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = ea5Var18;
        ea5 ea5Var19 = new ea5(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        ea5 ea5Var20 = new ea5();
        Q = ea5Var20;
        ea5 ea5Var21 = new ea5(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = ea5Var21;
        ea5 ea5Var22 = new ea5(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = ea5Var22;
        ea5 ea5Var23 = new ea5(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = ea5Var23;
        ea5 ea5Var24 = new ea5(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = ea5Var24;
        ea5 ea5Var25 = new ea5(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = ea5Var25;
        ea5 ea5Var26 = new ea5("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = ea5Var26;
        X = new ea5[]{ea5Var, ea5Var2, ea5Var3, ea5Var4, ea5Var5, ea5Var6, ea5Var7, ea5Var8, ea5Var9, ea5Var10, ea5Var11, ea5Var12, ea5Var13, ea5Var14, ea5Var15, ea5Var16, ea5Var17, ea5Var18, ea5Var19, ea5Var20, ea5Var21, ea5Var22, ea5Var23, ea5Var24, ea5Var25, ea5Var26};
    }

    public ea5() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static ea5 valueOf(String str) {
        return (ea5) Enum.valueOf(ea5.class, str);
    }

    public static ea5[] values() {
        return (ea5[]) X.clone();
    }

    public ea5(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public ea5(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public ea5(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
