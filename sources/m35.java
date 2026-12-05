// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m35 {
    public static final m35 E;
    public static final m35 F;
    public static final m35 G;
    public static final m35 H;
    public static final m35 I;
    public static final m35 J;
    public static final m35 K;
    public static final m35 L;
    public static final m35 M;
    public static final m35 N;
    public static final m35 O;
    public static final m35 P;
    public static final m35 Q;
    public static final m35 R;
    public static final m35 S;
    public static final m35 T;
    public static final /* synthetic */ m35[] U;
    public static final m35 f;
    public static final m35 h;
    public static final m35 n;
    public static final m35 r;
    public static final m35 s;
    public static final m35 w;
    public static final m35 x;
    public static final m35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    m35 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    m35 EF1;

    static {
        m35 m35Var = new m35("CONTACTS", 0, R.raw.tab_contacts);
        f = m35Var;
        m35 m35Var2 = new m35("NEWS", 1, R.raw.tab_news);
        h = m35Var2;
        m35 m35Var3 = new m35("CALLS", 2, R.raw.tab_calls);
        n = m35Var3;
        m35 m35Var4 = new m35("CHATS", 3, R.raw.tab_chats);
        r = m35Var4;
        m35 m35Var5 = new m35("SETTINGS", 4, R.raw.tab_settings);
        s = m35Var5;
        m35 m35Var6 = new m35(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = m35Var6;
        m35 m35Var7 = new m35(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = m35Var7;
        m35 m35Var8 = new m35(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = m35Var8;
        m35 m35Var9 = new m35(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = m35Var9;
        m35 m35Var10 = new m35(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        m35 m35Var11 = new m35(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = m35Var11;
        m35 m35Var12 = new m35(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = m35Var12;
        m35 m35Var13 = new m35(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = m35Var13;
        m35 m35Var14 = new m35(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = m35Var14;
        m35 m35Var15 = new m35(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = m35Var15;
        m35 m35Var16 = new m35(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = m35Var16;
        m35 m35Var17 = new m35(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = m35Var17;
        m35 m35Var18 = new m35(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = m35Var18;
        m35 m35Var19 = new m35(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        m35 m35Var20 = new m35();
        N = m35Var20;
        m35 m35Var21 = new m35(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = m35Var21;
        m35 m35Var22 = new m35(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = m35Var22;
        m35 m35Var23 = new m35(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = m35Var23;
        m35 m35Var24 = new m35(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = m35Var24;
        m35 m35Var25 = new m35(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = m35Var25;
        m35 m35Var26 = new m35("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = m35Var26;
        U = new m35[]{m35Var, m35Var2, m35Var3, m35Var4, m35Var5, m35Var6, m35Var7, m35Var8, m35Var9, m35Var10, m35Var11, m35Var12, m35Var13, m35Var14, m35Var15, m35Var16, m35Var17, m35Var18, m35Var19, m35Var20, m35Var21, m35Var22, m35Var23, m35Var24, m35Var25, m35Var26};
    }

    public m35() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m35 valueOf(String str) {
        return (m35) Enum.valueOf(m35.class, str);
    }

    public static m35[] values() {
        return (m35[]) U.clone();
    }

    public m35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
