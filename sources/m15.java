// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m15 {
    public static final m15 E;
    public static final m15 F;
    public static final m15 G;
    public static final m15 H;
    public static final m15 I;
    public static final m15 J;
    public static final m15 K;
    public static final m15 L;
    public static final m15 M;
    public static final m15 N;
    public static final m15 O;
    public static final m15 P;
    public static final m15 Q;
    public static final m15 R;
    public static final m15 S;
    public static final m15 T;
    public static final /* synthetic */ m15[] U;
    public static final m15 f;
    public static final m15 h;
    public static final m15 n;
    public static final m15 r;
    public static final m15 s;
    public static final m15 w;
    public static final m15 x;
    public static final m15 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    m15 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    m15 EF1;

    static {
        m15 m15Var = new m15("CONTACTS", 0, R.raw.tab_contacts);
        f = m15Var;
        m15 m15Var2 = new m15("NEWS", 1, R.raw.tab_news);
        h = m15Var2;
        m15 m15Var3 = new m15("CALLS", 2, R.raw.tab_calls);
        n = m15Var3;
        m15 m15Var4 = new m15("CHATS", 3, R.raw.tab_chats);
        r = m15Var4;
        m15 m15Var5 = new m15("SETTINGS", 4, R.raw.tab_settings);
        s = m15Var5;
        m15 m15Var6 = new m15(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = m15Var6;
        m15 m15Var7 = new m15(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = m15Var7;
        m15 m15Var8 = new m15(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = m15Var8;
        m15 m15Var9 = new m15(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = m15Var9;
        m15 m15Var10 = new m15(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        m15 m15Var11 = new m15(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = m15Var11;
        m15 m15Var12 = new m15(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = m15Var12;
        m15 m15Var13 = new m15(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = m15Var13;
        m15 m15Var14 = new m15(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = m15Var14;
        m15 m15Var15 = new m15(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = m15Var15;
        m15 m15Var16 = new m15(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = m15Var16;
        m15 m15Var17 = new m15(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = m15Var17;
        m15 m15Var18 = new m15(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = m15Var18;
        m15 m15Var19 = new m15(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        m15 m15Var20 = new m15();
        N = m15Var20;
        m15 m15Var21 = new m15(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = m15Var21;
        m15 m15Var22 = new m15(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = m15Var22;
        m15 m15Var23 = new m15(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = m15Var23;
        m15 m15Var24 = new m15(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = m15Var24;
        m15 m15Var25 = new m15(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = m15Var25;
        m15 m15Var26 = new m15("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = m15Var26;
        U = new m15[]{m15Var, m15Var2, m15Var3, m15Var4, m15Var5, m15Var6, m15Var7, m15Var8, m15Var9, m15Var10, m15Var11, m15Var12, m15Var13, m15Var14, m15Var15, m15Var16, m15Var17, m15Var18, m15Var19, m15Var20, m15Var21, m15Var22, m15Var23, m15Var24, m15Var25, m15Var26};
    }

    public m15() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m15 valueOf(String str) {
        return (m15) Enum.valueOf(m15.class, str);
    }

    public static m15[] values() {
        return (m15[]) U.clone();
    }

    public m15(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m15(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m15(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
