// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m45 {
    public static final m45 H;
    public static final m45 I;
    public static final m45 J;
    public static final m45 K;
    public static final m45 L;
    public static final m45 M;
    public static final m45 N;
    public static final m45 O;
    public static final m45 P;
    public static final m45 Q;
    public static final m45 R;
    public static final m45 S;
    public static final m45 T;
    public static final m45 U;
    public static final m45 V;
    public static final m45 W;
    public static final /* synthetic */ m45[] X;
    public static final m45 f;
    public static final m45 h;
    public static final m45 n;
    public static final m45 r;
    public static final m45 s;
    public static final m45 w;
    public static final m45 x;
    public static final m45 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    m45 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    m45 EF1;

    static {
        m45 m45Var = new m45("CONTACTS", 0, R.raw.tab_contacts);
        f = m45Var;
        m45 m45Var2 = new m45("NEWS", 1, R.raw.tab_news);
        h = m45Var2;
        m45 m45Var3 = new m45("CALLS", 2, R.raw.tab_calls);
        n = m45Var3;
        m45 m45Var4 = new m45("CHATS", 3, R.raw.tab_chats);
        r = m45Var4;
        m45 m45Var5 = new m45("SETTINGS", 4, R.raw.tab_settings);
        s = m45Var5;
        m45 m45Var6 = new m45(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = m45Var6;
        m45 m45Var7 = new m45(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = m45Var7;
        m45 m45Var8 = new m45(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = m45Var8;
        m45 m45Var9 = new m45(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        H = m45Var9;
        m45 m45Var10 = new m45(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        m45 m45Var11 = new m45(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        I = m45Var11;
        m45 m45Var12 = new m45(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        J = m45Var12;
        m45 m45Var13 = new m45(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        K = m45Var13;
        m45 m45Var14 = new m45(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        L = m45Var14;
        m45 m45Var15 = new m45(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        M = m45Var15;
        m45 m45Var16 = new m45(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        N = m45Var16;
        m45 m45Var17 = new m45(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        O = m45Var17;
        m45 m45Var18 = new m45(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        P = m45Var18;
        m45 m45Var19 = new m45(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        m45 m45Var20 = new m45();
        Q = m45Var20;
        m45 m45Var21 = new m45(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        R = m45Var21;
        m45 m45Var22 = new m45(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        S = m45Var22;
        m45 m45Var23 = new m45(22, R.raw.boosts, 25, 49, "BOOSTS");
        T = m45Var23;
        m45 m45Var24 = new m45(23, R.raw.monetize, 19, 45, "MONETIZATION");
        U = m45Var24;
        m45 m45Var25 = new m45(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        V = m45Var25;
        m45 m45Var26 = new m45("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        W = m45Var26;
        X = new m45[]{m45Var, m45Var2, m45Var3, m45Var4, m45Var5, m45Var6, m45Var7, m45Var8, m45Var9, m45Var10, m45Var11, m45Var12, m45Var13, m45Var14, m45Var15, m45Var16, m45Var17, m45Var18, m45Var19, m45Var20, m45Var21, m45Var22, m45Var23, m45Var24, m45Var25, m45Var26};
    }

    public m45() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m45 valueOf(String str) {
        return (m45) Enum.valueOf(m45.class, str);
    }

    public static m45[] values() {
        return (m45[]) X.clone();
    }

    public m45(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m45(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m45(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
