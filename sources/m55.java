// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m55 {
    public static final m55 E;
    public static final m55 F;
    public static final m55 G;
    public static final m55 H;
    public static final m55 I;
    public static final m55 J;
    public static final m55 K;
    public static final m55 L;
    public static final m55 M;
    public static final m55 N;
    public static final m55 O;
    public static final m55 P;
    public static final m55 Q;
    public static final m55 R;
    public static final m55 S;
    public static final m55 T;
    public static final /* synthetic */ m55[] U;
    public static final m55 f;
    public static final m55 h;
    public static final m55 n;
    public static final m55 r;
    public static final m55 s;
    public static final m55 w;
    public static final m55 x;
    public static final m55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    m55 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    m55 EF1;

    static {
        m55 m55Var = new m55("CONTACTS", 0, R.raw.tab_contacts);
        f = m55Var;
        m55 m55Var2 = new m55("NEWS", 1, R.raw.tab_news);
        h = m55Var2;
        m55 m55Var3 = new m55("CALLS", 2, R.raw.tab_calls);
        n = m55Var3;
        m55 m55Var4 = new m55("CHATS", 3, R.raw.tab_chats);
        r = m55Var4;
        m55 m55Var5 = new m55("SETTINGS", 4, R.raw.tab_settings);
        s = m55Var5;
        m55 m55Var6 = new m55(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = m55Var6;
        m55 m55Var7 = new m55(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = m55Var7;
        m55 m55Var8 = new m55(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = m55Var8;
        m55 m55Var9 = new m55(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = m55Var9;
        m55 m55Var10 = new m55(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        m55 m55Var11 = new m55(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = m55Var11;
        m55 m55Var12 = new m55(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = m55Var12;
        m55 m55Var13 = new m55(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = m55Var13;
        m55 m55Var14 = new m55(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = m55Var14;
        m55 m55Var15 = new m55(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = m55Var15;
        m55 m55Var16 = new m55(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = m55Var16;
        m55 m55Var17 = new m55(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = m55Var17;
        m55 m55Var18 = new m55(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = m55Var18;
        m55 m55Var19 = new m55(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        m55 m55Var20 = new m55();
        N = m55Var20;
        m55 m55Var21 = new m55(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = m55Var21;
        m55 m55Var22 = new m55(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = m55Var22;
        m55 m55Var23 = new m55(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = m55Var23;
        m55 m55Var24 = new m55(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = m55Var24;
        m55 m55Var25 = new m55(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = m55Var25;
        m55 m55Var26 = new m55("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = m55Var26;
        U = new m55[]{m55Var, m55Var2, m55Var3, m55Var4, m55Var5, m55Var6, m55Var7, m55Var8, m55Var9, m55Var10, m55Var11, m55Var12, m55Var13, m55Var14, m55Var15, m55Var16, m55Var17, m55Var18, m55Var19, m55Var20, m55Var21, m55Var22, m55Var23, m55Var24, m55Var25, m55Var26};
    }

    public m55() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m55 valueOf(String str) {
        return (m55) Enum.valueOf(m55.class, str);
    }

    public static m55[] values() {
        return (m55[]) U.clone();
    }

    public m55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
