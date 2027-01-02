// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class us {
    public static final String[] Y3 = {"stories_stealth_future_period", "stories_stealth_past_period", "stories_stealth_cooldown_period", "authorization_autoconfirm_period", "android_mtproto_engine"};
    public final ur2 A;
    public final ur2 A0;
    public final ur2 A1;
    public final ur2 A2;
    public final cs2 A3;
    public final lr2 B;
    public final lr2 B0;
    public final ur2 B1;
    public final ur2 B2;
    public final ur2 B3;
    public final lr2 C;
    public final zr2 C0;
    public final ur2 C1;
    public final ur2 C2;
    public final lr2 C3;
    public final lr2 D;
    public final lr2 D0;
    public final ur2 D1;
    public final ur2 D2;
    public final ur2 D3;
    public final zr2 E;
    public final lr2 E0;
    public final ur2 E1;
    public final ur2 E2;
    public final ur2 E3;
    public final ur2 F;
    public final xr2 F0;
    public final ur2 F1;
    public final lr2 F2;
    public final ur2 F3;
    public final ur2 G;
    public final zr2 G0;
    public final ur2 G1;
    public final zr2 G2;
    public final ur2 G3;
    public final ur2 H;
    public final lr2 H0;
    public final ur2 H1;
    public final ur2 H2;
    public final or2 H3;
    public final cs2 I;
    public final zr2 I0;
    public final ur2 I1;
    public final xr2 I2;
    public final or2 I3;
    public final cs2 J;
    public final lr2 J0;
    public final ur2 J1;
    public final xr2 J2;
    public final or2 J3;
    public final ur2 K;
    public final ur2 K0;
    public final ur2 K1;
    public final ur2 K2;
    public final or2 K3;
    public final ur2 L;
    public final lr2 L0;
    public final ur2 L1;
    public final zr2 L2;
    public final ur2 L3;
    public final ur2 M;
    public final lr2 M0;
    public final ur2 M1;
    public final zr2 M2;
    public final ur2 M3;
    public final lr2 N;
    public final lr2 N0;
    public final ur2 N1;
    public final lr2 N2;
    public final cs2 N3;
    public final zr2 O;
    public final xr2 O0;
    public final ur2 O1;
    public final lr2 O2;
    public final ur2 O3;
    public final zr2 P;
    public final xr2 P0;
    public final ur2 P1;
    public final lr2 P2;
    public final ur2 P3;
    public final ur2 Q;
    public final xr2 Q0;
    public final ur2 Q1;
    public final xr2 Q2;
    public final lr2 Q3;
    public final lr2 R;
    public final xr2 R0;
    public final ur2 R1;
    public final xr2 R2;
    public final lr2 R3;
    public final lr2 S;
    public final xr2 S0;
    public final ur2 S1;
    public final lr2 S2;
    public final zr2 S3;
    public final lr2 T;
    public final lr2 T0;
    public final ur2 T1;
    public final lr2 T2;
    public final zr2 T3;
    public final lr2 U;
    public final lr2 U0;
    public final ur2 U1;
    public final lr2 U2;
    public final zr2 U3;
    public final cs2 V;
    public final lr2 V0;
    public final ur2 V1;
    public final ur2 V2;
    public final zr2 V3;
    public final cs2 W;
    public final zr2 W0;
    public final ur2 W1;
    public final ur2 W2;
    public final zr2 W3;
    public final zr2 X;
    public final ur2 X0;
    public final lr2 X1;
    public final ur2 X2;
    public final zr2 X3;
    public final ur2 Y;
    public final zr2 Y0;
    public final zr2 Y1;
    public final lr2 Y2;
    public final ur2 Z;
    public final lr2 Z0;
    public final xr2 Z1;
    public final ur2 Z2;
    public final qg2 a;
    public final ur2 a0;
    public final zr2 a1;
    public final ur2 a2;
    public final ur2 a3;
    public final int b;
    public final ur2 b0;
    public final lr2 b1;
    public final ur2 b2;
    public final zr2 b3;
    public final ur2 c;
    public final cs2 c0;
    public final lr2 c1;
    public final lr2 c2;
    public final zr2 c3;
    public final ur2 d;
    public final ur2 d0;
    public final lr2 d1;
    public final lr2 d2;
    public final ur2 d3;
    public final ur2 e;
    public final ur2 e0;
    public final ur2 e1;
    public final zr2 e2;
    public final xr2 e3;
    public final ur2 f;
    public final ur2 f0;
    public final ur2 f1;
    public final ur2 f2;
    public final xr2 f3;
    public final ur2 g;
    public final zr2 g0;
    public final ur2 g1;
    public final lr2 g2;
    public final lr2 g3;
    public final cs2 h;
    public final ur2 h0;
    public final ur2 h1;
    public final ur2 h2;
    public final zr2 h3;
    public final cs2 i;
    public final ur2 i0;
    public final lr2 i1;
    public final ur2 i2;
    public final zr2 i3;
    public final cs2 j;
    public final ur2 j0;
    public final ur2 j1;
    public final ur2 j2;
    public final lr2 j3;
    public final or2 k;
    public final ur2 k0;
    public final ur2 k1;
    public final ur2 k2;
    public final lr2 k3;
    public final lr2 l;
    public final ur2 l0;
    public final ur2 l1;
    public final ur2 l2;
    public final lr2 l3;
    public final ur2 m;
    public final lr2 m0;
    public final ur2 m1;
    public final ur2 m2;
    public final lr2 m3;
    public final ur2 n;
    public final ur2 n0;
    public final ur2 n1;
    public final ur2 n2;
    public final lr2 n3;
    public final ur2 o;
    public final ur2 o0;
    public final ur2 o1;
    public final ur2 o2;
    public final ur2 o3;
    public final ur2 p;
    public final ur2 p0;
    public final ur2 p1;
    public final ur2 p2;
    public final xr2 p3;
    public final xr2 q;
    public final ur2 q0;
    public final ur2 q1;
    public final ur2 q2;
    public final xr2 q3;
    public final xr2 r;
    public final ur2 r0;
    public final ur2 r1;
    public final ur2 r2;
    public final zr2 r3;
    public final lr2 s;
    public final zr2 s0;
    public final ur2 s1;
    public final ur2 s2;
    public final lr2 s3;
    public final lr2 t;
    public final zr2 t0;
    public final ur2 t1;
    public final ur2 t2;
    public final rr2 t3;
    public final zr2 u;
    public final zr2 u0;
    public final ur2 u1;
    public final ur2 u2;
    public final xr2 u3;
    public final zr2 v;
    public final lr2 v0;
    public final ur2 v1;
    public final ur2 v2;
    public final cs2 v3;
    public final lr2 w;
    public final lr2 w0;
    public final ur2 w1;
    public final ur2 w2;
    public final cs2 w3;
    public final ur2 x;
    public final ur2 x0;
    public final ur2 x1;
    public final ur2 x2;
    public final ur2 x3;
    public final lr2 y;
    public final ur2 y0;
    public final ur2 y1;
    public final ur2 y2;
    public final ur2 y3;
    public final lr2 z;
    public final ur2 z0;
    public final ur2 z1;
    public final ur2 z2;
    public final ur2 z3;

    /* JADX WARN: Type inference failed for: r3v68, types: [ts] */
    public us(int i) {
        qg2 qg2Var = new qg2((byte) 4);
        this.a = qg2Var;
        this.c = qm8.k(10, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "stars_paid_messages_channel_amount_default");
        this.d = qm8.k(850, 0, 1000, qg2Var, "stars_suggested_post_commission_permille");
        this.e = qm8.k(5, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "stars_suggested_post_amount_min");
        this.f = qm8.k(100000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "stars_suggested_post_amount_max");
        this.g = qm8.k(850, 0, 1000, qg2Var, "ton_suggested_post_commission_permille");
        bs2 e = sr2.e();
        e.o("stars_suggested_post_age_min");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e.f = timeUnit;
        e.v(86400L);
        this.h = e.u(qg2Var);
        bs2 e2 = sr2.e();
        e2.o("stars_suggested_post_future_min");
        e2.f = timeUnit;
        e2.v(300L);
        this.i = e2.u(qg2Var);
        bs2 e3 = sr2.e();
        e3.o("stars_suggested_post_future_max");
        e3.f = timeUnit;
        e3.v(2678400L);
        this.j = e3.u(qg2Var);
        nr2 c = op1.c();
        c.o("ton_usd_rate");
        c.d = 3.0d;
        c.w();
        this.k = c.u(qg2Var);
        yr2 f = sr2.f();
        f.o("stars_rating_learnmore_url");
        f.d = "https://telegram.org/blog/telegram-stars";
        f.w(qg2Var);
        kr2 b = op1.b();
        b.o("need_age_video_verification");
        this.l = b.u(qg2Var);
        this.m = qm8.k(800, 0, 1000, qg2Var, "stars_stargift_resale_commission_permille");
        this.n = qm8.k(800, 0, 1000, qg2Var, "ton_stargift_resale_commission_permille");
        this.o = qm8.k(jq7.I1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "stars_stargift_resale_amount_min");
        this.p = qm8.k(35000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "stars_stargift_resale_amount_max");
        wr2 c2 = sr2.c();
        c2.o("ton_stargift_resale_amount_min");
        c2.d = 10000000L;
        c2.v();
        this.q = c2.u(qg2Var);
        wr2 c3 = sr2.c();
        c3.o("ton_stargift_resale_amount_max");
        c3.d = 10000000000000L;
        c3.v();
        this.r = c3.u(qg2Var);
        kr2 b2 = op1.b();
        b2.o("stargifts_fragment_resale_enabled");
        b2.n();
        this.s = b2.u(qg2Var);
        kr2 b3 = op1.b();
        b3.o("stargifts_fixed_sale_enabled");
        b3.n();
        this.t = b3.u(qg2Var);
        yr2 f2 = sr2.f();
        f2.o("stargifts_stars_resale");
        f2.d = "default";
        f2.n();
        this.u = f2.w(qg2Var);
        yr2 f3 = sr2.f();
        f3.o("stargifts_ton_resale");
        f3.d = "default";
        f3.n();
        this.v = f3.w(qg2Var);
        kr2 b4 = op1.b();
        b4.o("stargifts_merged_resale_enabled");
        b4.n();
        this.w = b4.u(qg2Var);
        final byte b5 = 1;
        this.x = qm8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "stargifts_merged_resale_collections_limit");
        kr2 b6 = op1.b();
        b6.o("stars_resale_ton_topup_enabled");
        b6.n();
        this.y = b6.u(qg2Var);
        kr2 b7 = op1.b();
        b7.o("stargifts_craft_minted_first_source");
        this.z = b7.u(qg2Var);
        tr2 b8 = sr2.b();
        b8.o("map_version");
        b8.w(0);
        b8.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b8.n();
        this.A = b8.v(qg2Var);
        kr2 b9 = op1.b();
        b9.o("sim_bind_diagnostics");
        b9.n();
        this.B = b9.u(qg2Var);
        kr2 b10 = op1.b();
        b10.o("sim_bind_enabled");
        b10.n();
        this.C = b10.u(qg2Var);
        kr2 b11 = op1.b();
        b11.o("sim_bind_native");
        b11.n();
        this.D = b11.u(qg2Var);
        yr2 g = sr2.g();
        g.o("sim_bind_phone_prefixes");
        g.n();
        this.E = g.v(qg2Var);
        tr2 b12 = sr2.b();
        b12.o("sim_bind_prompt_interval");
        b12.w(86400);
        b12.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b12.n();
        this.F = b12.v(qg2Var);
        this.G = qm8.k(100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "stargifts_collections_limit");
        tr2 b13 = sr2.b();
        b13.o("stargifts_collection_gifts_limit");
        b13.w(100);
        b13.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b13.v(qg2Var);
        tr2 b14 = sr2.b();
        b14.o("stories_albums_limit");
        b14.w(100);
        b14.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.H = b14.v(qg2Var);
        tr2 b15 = sr2.b();
        b15.o("stories_album_stories_limit");
        b15.w(100);
        b15.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b15.v(qg2Var);
        bs2 e4 = sr2.e();
        e4.o("message_typing_draft_ttl");
        e4.f = timeUnit;
        e4.v(30L);
        this.I = e4.u(qg2Var);
        bs2 e5 = sr2.e();
        e5.o("group_call_message_ttl");
        e5.f = timeUnit;
        e5.v(10L);
        this.J = e5.u(qg2Var);
        this.K = qm8.k(128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "group_call_message_length_limit");
        this.L = qm8.k(128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "contact_note_length_limit");
        this.M = qm8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "passkeys_account_passkeys_max");
        kr2 b16 = op1.b();
        b16.o("settings_display_passkeys");
        boolean z = i21.a;
        b16.d = true;
        this.N = b16.u(qg2Var);
        yr2 f4 = sr2.f();
        f4.o("android_call_audio_device");
        f4.d = CallAudioDevice.NAME_JAVA;
        this.O = f4.w(qg2Var);
        yr2 f5 = sr2.f();
        f5.o("android_group_call_engine");
        f5.d = GroupCallEngine.NAME_REFERENCE;
        this.P = f5.w(qg2Var);
        tr2 b17 = sr2.b();
        b17.o("group_call_dred_loss");
        b17.w(25);
        b17.x(0, 100);
        b17.u();
        b17.n();
        this.Q = b17.v(qg2Var);
        kr2 b18 = op1.b();
        b18.o("android_killswitch_disable_group_call_dred_receive");
        b18.n();
        this.R = b18.u(qg2Var);
        kr2 b19 = op1.b();
        b19.o("android_killswitch_disable_call_dred");
        b19.n();
        this.S = b19.u(qg2Var);
        kr2 b20 = op1.b();
        b20.o("android_disable_blur_in_light_theme");
        this.T = b20.u(qg2Var);
        kr2 b21 = op1.b();
        b21.o("android_disable_blur_in_dark_theme");
        this.U = b21.u(qg2Var);
        bs2 e6 = sr2.e();
        e6.o("no_forwards_request_expire_period");
        e6.f = timeUnit;
        e6.v(86400L);
        this.V = e6.u(qg2Var);
        bs2 e7 = sr2.e();
        e7.o("poll_close_period_max");
        e7.f = timeUnit;
        e7.v(2592000L);
        this.W = e7.u(qg2Var);
        yr2 f6 = sr2.f();
        f6.o("music_search_username");
        this.X = f6.w(qg2Var);
        this.Y = qm8.k(12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "poll_answers_max");
        this.Z = qm8.k(12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "poll_countries_max");
        this.a0 = qm8.k(100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "poll_answer_length_max");
        tr2 b22 = sr2.b();
        b22.o("poll_question_length_max");
        b22.w(jq7.d4);
        b22.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b22.v(qg2Var);
        tr2 b23 = sr2.b();
        b23.o("poll_solution_length_max");
        b23.w(jq7.d3);
        b23.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b23.v(qg2Var);
        tr2 b24 = sr2.b();
        b24.o("poll_caption_length_max");
        b24.w(jq7.W4);
        b24.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.b0 = b24.v(qg2Var);
        bs2 e8 = sr2.e();
        e8.o("poll_answer_delete_period");
        e8.f = timeUnit;
        e8.v(300L);
        this.c0 = e8.u(qg2Var);
        this.d0 = qm8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "bots_create_limit_default");
        this.e0 = qm8.k(40, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "bots_create_limit_premium");
        this.f0 = qm8.k(2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "bot_additional_usernames_limit");
        yr2 f7 = sr2.f();
        f7.o("phone_country_iso2");
        f7.d = "en";
        this.g0 = f7.w(qg2Var);
        this.h0 = qm8.k(3, 1, 10, qg2Var, "aicompose_tone_examples_num");
        this.i0 = qm8.k(12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "aicompose_tone_title_length_max");
        this.j0 = qm8.k(1024, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "aicompose_tone_prompt_length_max");
        this.k0 = qm8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "aicompose_tone_saved_limit_default");
        this.l0 = qm8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "aicompose_tone_saved_limit_premium");
        kr2 b25 = op1.b();
        b25.o("message_primary_edited_date");
        this.m0 = b25.u(qg2Var);
        this.n0 = qm8.k(32768, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "rich_message_length_limit");
        this.o0 = qm8.k(500, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "rich_message_max_blocks");
        this.p0 = qm8.k(16, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "rich_message_max_depth");
        this.q0 = qm8.k(50, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "rich_message_max_media");
        this.r0 = qm8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "rich_message_max_table_cols");
        yr2 f8 = sr2.f();
        f8.o("rich_message_posting");
        f8.d = "premium";
        this.s0 = f8.w(qg2Var);
        yr2 f9 = sr2.f();
        f9.o("speech_to_text");
        f9.d = "enabled";
        this.t0 = f9.w(qg2Var);
        yr2 f10 = sr2.f();
        f10.o("news_feed");
        f10.d = "premium";
        this.u0 = f10.w(qg2Var);
        kr2 b26 = op1.b();
        b26.o("feed_translations_mode_nopremium");
        b26.n();
        this.v0 = b26.u(qg2Var);
        kr2 b27 = op1.b();
        b27.o("feed_translations_neighbors_nopremium");
        b27.n();
        this.w0 = b27.u(qg2Var);
        tr2 b28 = sr2.b();
        b28.o("community_peers_limit");
        b28.w(100);
        b28.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b28.v(qg2Var);
        tr2 b29 = sr2.b();
        b29.o("community_bot_peers_limit");
        b29.w(100);
        b29.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b29.v(qg2Var);
        tr2 b30 = sr2.b();
        b30.o("message_length_limit_default");
        b30.w(TLObject.FLAG_12);
        b30.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.x0 = b30.v(qg2Var);
        this.y0 = qm8.k(TLObject.FLAG_13, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "message_length_limit_premium");
        this.z0 = qm8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "quick_reply_messages_limit");
        this.A0 = qm8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, qg2Var, "ephemeral_welcome_messages_max");
        kr2 b31 = op1.b();
        b31.o("stars_spend_topup_invoice_disabled");
        this.B0 = b31.u(qg2Var);
        yr2 g2 = sr2.g();
        g2.o("bot_allowed_suffixes");
        g2.d = Collections.singleton("bot");
        this.C0 = g2.v(qg2Var);
        kr2 b32 = op1.b();
        b32.o("wallet_available");
        b32.d = true;
        b32.n();
        this.D0 = b32.u(qg2Var);
        kr2 b33 = op1.b();
        b33.o("wallet_paid_message_recipient_message_amount_check");
        b33.d = true;
        this.E0 = b33.u(qg2Var);
        wr2 c4 = sr2.c();
        c4.o("wallet_transfer_min_nanos");
        c4.d = 100000000L;
        c4.v();
        this.F0 = c4.u(qg2Var);
        wr2 c5 = sr2.c();
        c5.o("wallet_gasless_min_nanos");
        c5.d = 100000000L;
        c5.v();
        c5.u(qg2Var);
        yr2 g3 = sr2.g();
        g3.o("wallet_card_bg_gifts");
        this.G0 = g3.v(qg2Var);
        kr2 b34 = op1.b();
        b34.o("wallet_staking");
        b34.n();
        this.H0 = b34.u(qg2Var);
        yr2 d = sr2.d();
        d.o("agent_bot_ids");
        this.I0 = d.u(qg2Var);
        kr2 b35 = op1.b();
        b35.o("widgets_disabled");
        this.J0 = b35.u(qg2Var);
        this.K0 = qm8.k(6, 1, 8, qg2Var, "widgets_processes");
        kr2 b36 = op1.b();
        b36.o("android_download_improvement_killswitch");
        b36.n();
        this.L0 = b36.u(qg2Var);
        kr2 b37 = op1.b();
        b37.o("pkpass_preview_disabled");
        this.M0 = b37.u(qg2Var);
        kr2 b38 = op1.b();
        b38.o("round_video_effects_enabled");
        b38.n();
        this.N0 = b38.u(qg2Var);
        wr2 c6 = sr2.c();
        c6.o("boosts_per_sent_gift");
        c6.d = 3L;
        this.O0 = c6.u(qg2Var);
        wr2 c7 = sr2.c();
        c7.o("giveaway_boosts_per_premium");
        c7.d = 4L;
        this.P0 = c7.u(qg2Var);
        wr2 c8 = sr2.c();
        c8.o("giveaway_period_max");
        c8.d = 7L;
        this.Q0 = c8.u(qg2Var);
        wr2 c9 = sr2.c();
        c9.o("giveaway_add_peers_max");
        c9.d = 10L;
        this.R0 = c9.u(qg2Var);
        wr2 c10 = sr2.c();
        c10.o("giveaway_countries_max");
        c10.d = 10L;
        this.S0 = c10.u(qg2Var);
        kr2 b39 = op1.b();
        b39.o("premium_gift_text_field_icon");
        b39.t("giftTextFieldIcon");
        this.T0 = b39.u(qg2Var);
        kr2 b40 = op1.b();
        b40.o("premium_gift_attach_menu_icon");
        b40.t("giftAttachMenuIcon");
        this.U0 = b40.u(qg2Var);
        kr2 b41 = op1.b();
        b41.o("upload_markup_video");
        b41.t("uploadMarkupVideo");
        b41.d = true;
        this.V0 = b41.u(qg2Var);
        yr2 f11 = sr2.f();
        f11.o("premium_bot_username");
        f11.t("premiumBotUsername");
        this.W0 = f11.w(qg2Var);
        this.X0 = qm8.l("verify_age_min", "verifyAgeMin", 18, qg2Var);
        yr2 f12 = sr2.f();
        f12.o("premium_invoice_slug");
        f12.t("premiumInvoiceSlug");
        this.Y0 = f12.w(qg2Var);
        kr2 b42 = op1.b();
        b42.o("dialog_filters_enabled");
        b42.t("filtersEnabled");
        this.Z0 = b42.u(qg2Var);
        yr2 f13 = sr2.f();
        f13.o("youtube_pip");
        f13.t("youtubePipType");
        f13.d = "disabled";
        this.a1 = f13.w(qg2Var);
        kr2 b43 = op1.b();
        b43.o("qr_login_camera");
        b43.t("qrLoginCamera");
        b43.d = true;
        this.b1 = b43.u(qg2Var);
        kr2 b44 = op1.b();
        b44.o("save_gifs_with_stickers");
        b44.t("saveGifsWithStickers");
        this.c1 = b44.u(qg2Var);
        kr2 b45 = op1.b();
        b45.o("autoarchive_setting_available");
        b45.t("autoarchiveAvailable");
        this.d1 = b45.u(qg2Var);
        this.e1 = qm8.l("groupcall_video_participants_max", "groipCallVideoMaxParticipants", 30, qg2Var);
        this.f1 = qm8.l("chat_read_mark_size_threshold", "chatReadMarkSizeThreshold", 100, qg2Var);
        this.g1 = qm8.l("chat_read_mark_expire_period", "chatReadMarkExpirePeriod", 604800, qg2Var);
        this.h1 = qm8.l("pm_read_date_expire_period", "pmReadDateExpirePeriod", 604800, qg2Var);
        kr2 b46 = op1.b();
        b46.o("stickers_emoji_suggest_only_api");
        b46.t("suggestStickersApiOnly");
        this.i1 = b46.u(qg2Var);
        this.j1 = qm8.l("ringtone_size_max", "ringtoneSizeMax", 102400, qg2Var);
        this.k1 = qm8.l("ringtone_duration_max", "ringtoneDurationMax", 5, qg2Var);
        this.l1 = qm8.l("saved_gifs_limit_default", "savedGifsLimitDefault", jq7.d3, qg2Var);
        this.m1 = qm8.l("saved_gifs_limit_premium", "savedGifsLimitPremium", 400, qg2Var);
        this.n1 = qm8.l("stickers_faved_limit_default", "stickersFavedLimitDefault", 5, qg2Var);
        this.o1 = qm8.l("stickers_faved_limit_premium", "stickersFavedLimitPremium", jq7.d3, qg2Var);
        this.p1 = qm8.l("pinned_dialogs_count_max_default", "maxPinnedDialogsCountDefault", 5, qg2Var);
        this.q1 = qm8.l("pinned_dialogs_count_max_premium", "maxPinnedDialogsCountPremium", 5, qg2Var);
        this.r1 = qm8.l("dialog_filters_limit_default", "dialogFiltersLimitDefault", 10, qg2Var);
        this.s1 = qm8.l("dialog_filters_limit_premium", "dialogFiltersLimitPremium", 20, qg2Var);
        this.t1 = qm8.l("dialog_filters_chats_limit_default", "dialogFiltersChatsLimitDefault", 100, qg2Var);
        this.u1 = qm8.l("dialog_filters_chats_limit_premium", "dialogFiltersChatsLimitPremium", jq7.d3, qg2Var);
        this.v1 = qm8.l("dialog_filters_pinned_limit_default", "dialogFiltersPinnedLimitDefault", 5, qg2Var);
        this.w1 = qm8.l("dialog_filters_pinned_limit_premium", "dialogFiltersPinnedLimitPremium", 10, qg2Var);
        this.x1 = qm8.l("channels_public_limit_premium", "publicLinksLimitPremium", 20, qg2Var);
        this.y1 = qm8.l("caption_length_limit_default", "captionLengthLimitDefault", 1024, qg2Var);
        this.z1 = qm8.l("caption_length_limit_premium", "captionLengthLimitPremium", TLObject.FLAG_12, qg2Var);
        this.A1 = qm8.l("story_caption_length_limit_default", "storyCaptionLengthLimit", jq7.d3, qg2Var);
        this.B1 = qm8.l("story_caption_length_limit_premium", "storyCaptionLengthLimitPremium", 2048, qg2Var);
        this.C1 = qm8.l("about_length_limit_default", "aboutLengthLimitDefault", 70, qg2Var);
        this.D1 = qm8.l("about_length_limit_premium", "aboutLengthLimitPremium", jq7.V1, qg2Var);
        this.E1 = qm8.l("reactions_user_max_default", "reactionsUserMaxDefault", 1, qg2Var);
        this.F1 = qm8.l("reactions_user_max_premium", "reactionsUserMaxPremium", 3, qg2Var);
        tr2 b47 = sr2.b();
        b47.o("reactions_in_chat_max");
        b47.t("reactionsInChatMax");
        b47.w(3);
        b47.v(qg2Var);
        tr2 b48 = sr2.b();
        b48.o("forum_upgrade_participants_min");
        b48.t("forumUpgradeParticipantsMin");
        b48.w(jq7.d3);
        this.G1 = b48.v(qg2Var);
        this.H1 = qm8.l("topics_pinned_limit", "topicsPinnedLimit", 3, qg2Var);
        this.I1 = qm8.l("telegram_antispam_group_size_min", "telegramAntispamGroupSizeMin", 100, qg2Var);
        this.J1 = qm8.l("hidden_members_group_size_min", "hiddenMembersGroupSizeMin", 100, qg2Var);
        this.K1 = qm8.l("chatlist_update_period", "chatlistUpdatePeriod", 3600, qg2Var);
        tr2 b49 = sr2.b();
        b49.o("android_check_reset_langpack");
        b49.t("checkResetLangpack");
        this.L1 = b49.v(qg2Var);
        this.M1 = qm8.l("chatlist_invites_limit_default", "chatlistInvitesLimitDefault", 3, qg2Var);
        this.N1 = qm8.l("story_expiring_limit_default", "storyExpiringLimitDefault", 50, qg2Var);
        this.O1 = qm8.l("story_expiring_limit_premium", "storyExpiringLimitPremium", 100, qg2Var);
        this.P1 = qm8.l("stories_suggested_reactions_limit_default", "storiesSuggestedReactionsLimitDefault", 1, qg2Var);
        this.Q1 = qm8.l("stories_suggested_reactions_limit_premium", "storiesSuggestedReactionsLimitPremium", 5, qg2Var);
        this.R1 = qm8.l("stories_sent_weekly_limit_default", "storiesSentWeeklyLimitDefault", 7, qg2Var);
        this.S1 = qm8.l("stories_sent_weekly_limit_premium", "storiesSentWeeklyLimitPremium", 70, qg2Var);
        this.T1 = qm8.l("stories_sent_monthly_limit_default", "storiesSentMonthlyLimitDefault", 30, qg2Var);
        this.U1 = qm8.l("stories_sent_monthly_limit_premium", "storiesSentMonthlyLimitPremium", jq7.W4, qg2Var);
        this.V1 = qm8.l("chatlists_joined_limit_default", "chatlistJoinedLimitDefault", 2, qg2Var);
        this.W1 = qm8.l("stargifts_message_length_max", "stargiftsMessageLengthMax", jq7.d4, qg2Var);
        kr2 b50 = op1.b();
        b50.o("bot_fullscreen_blur_disable");
        b50.t("disableBotFullscreenBlur");
        this.X1 = b50.u(qg2Var);
        yr2 f14 = sr2.f();
        f14.o("ton_blockchain_explorer_url");
        f14.t("tonBlockchainExplorerUrl");
        f14.d = "https://tonviewer.com/";
        this.Y1 = f14.w(qg2Var);
        wr2 c11 = sr2.c();
        c11.o("stars_paid_message_amount_max");
        c11.t("starsPaidMessageAmountMax");
        c11.d = 10000L;
        this.Z1 = c11.u(qg2Var);
        this.a2 = qm8.l("stars_paid_message_commission_permille", "starsPaidMessageCommissionPermille", 850, qg2Var);
        this.b2 = qm8.l("stargifts_pinned_to_top_limit", "stargiftsPinnedToTopLimit", 6, qg2Var);
        kr2 b51 = op1.b();
        b51.o("stars_paid_messages_available");
        b51.t("starsPaidMessagesAvailable");
        b51.d = true;
        this.c2 = b51.u(qg2Var);
        kr2 b52 = op1.b();
        b52.o("enable_gifts_in_profile");
        b52.t("enableGiftsInProfile");
        b52.d = true;
        this.d2 = b52.u(qg2Var);
        yr2 f15 = sr2.f();
        f15.o("stories_entities");
        f15.t("storiesEntities");
        f15.d = "premium";
        this.e2 = f15.w(qg2Var);
        kr2 b53 = op1.b();
        b53.o("stories_export_nopublic_link");
        b53.t("storiesExportNopublicLink");
        b53.u(qg2Var);
        tr2 b54 = sr2.b();
        b54.o("quote_length_max");
        b54.t("quoteLengthMax");
        b54.w(1024);
        this.f2 = b54.v(qg2Var);
        kr2 b55 = op1.b();
        b55.o("giveaway_gifts_purchase_available");
        b55.t("giveawayGiftsPurchaseAvailable");
        this.g2 = b55.u(qg2Var);
        this.h2 = qm8.l("transcribe_audio_trial_duration_max", "transcribeAudioTrialDurationMax", jq7.W4, qg2Var);
        this.i2 = qm8.l("recommended_channels_limit_default", "recommendedChannelsLimitDefault", 10, qg2Var);
        this.j2 = qm8.l("recommended_channels_limit_premium", "recommendedChannelsLimitPremium", 100, qg2Var);
        this.k2 = qm8.l("boosts_channel_level_max", "boostsChannelLevelMax", 100, qg2Var);
        this.l2 = qm8.l("channel_restrict_sponsored_level_min", "channelRestrictSponsoredLevelMin", 30, qg2Var);
        this.m2 = qm8.l("channel_autotranslation_level_min", "channelAutotranslationLevelMin", 3, qg2Var);
        this.n2 = qm8.l("channel_bg_icon_level_min", "channelBgIconLevelMin", 1, qg2Var);
        this.o2 = qm8.l("channel_profile_bg_icon_level_min", "channelProfileIconLevelMin", 1, qg2Var);
        this.p2 = qm8.l("channel_emoji_status_level_min", "channelEmojiStatusLevelMin", 1, qg2Var);
        this.q2 = qm8.l("group_custom_wallpaper_level_min", "groupCustomWallpaperLevelMin", 1, qg2Var);
        this.r2 = qm8.l("group_transcribe_level_min", "groupTranscribeLevelMin", 1, qg2Var);
        this.s2 = qm8.l("quick_replies_limit", "quickRepliesLimit", 10, qg2Var);
        this.t2 = qm8.l("group_wallpaper_level_min", "groupWallpaperLevelMin", 1, qg2Var);
        this.u2 = qm8.l("group_emoji_status_level_min", "groupEmojiStatusLevelMin", 1, qg2Var);
        this.v2 = qm8.l("group_emoji_stickers_level_min", "groupEmojiStickersLevelMin", 1, qg2Var);
        this.w2 = qm8.l("group_profile_bg_icon_level_min", "groupProfileBgIconLevelMin", 1, qg2Var);
        this.x2 = qm8.l("channel_wallpaper_level_min", "channelWallpaperLevelMin", 1, qg2Var);
        this.y2 = qm8.l("channel_custom_wallpaper_level_min", "channelCustomWallpaperLevelMin", 1, qg2Var);
        this.z2 = qm8.l("saved_dialogs_pinned_limit_default", "savedDialogsPinnedLimitDefault", 4, qg2Var);
        this.A2 = qm8.l("saved_dialogs_pinned_limit_premium", "savedDialogsPinnedLimitPremium", 6, qg2Var);
        this.B2 = qm8.l("upload_premium_speedup_notify_period", "uploadPremiumSpeedupNotifyPeriod2", 3600, qg2Var);
        this.C2 = qm8.l("intro_title_length_limit", "introTitleLengthLimit", 32, qg2Var);
        this.D2 = qm8.l("intro_description_length_limit", "introDescriptionLengthLimit", 72, qg2Var);
        this.E2 = qm8.l("business_chat_links_limit", "businessChatLinksLimit", 100, qg2Var);
        kr2 b56 = op1.b();
        b56.o("new_noncontact_peers_require_premium_without_ownpremium");
        b56.t("newNoncontactPeersRequirePremiumWithoutOwnpremium");
        this.F2 = b56.u(qg2Var);
        yr2 f16 = sr2.f();
        f16.o("premium_manage_subscription_url");
        f16.t("premiumManageSubscriptionUrl");
        a.t();
        f16.d = "https://play.google.com/store/account/subscriptions?sku=telegram_premium&package=org.telegram.messenger";
        this.G2 = f16.w(qg2Var);
        this.H2 = qm8.l("stories_pinned_to_top_count_max", "storiesPinnedToTopCountMax", 3, qg2Var);
        wr2 c12 = sr2.c();
        c12.o("stars_revenue_withdrawal_min");
        c12.t("starsRevenueWithdrawalMin");
        c12.d = 1000L;
        this.I2 = c12.u(qg2Var);
        wr2 c13 = sr2.c();
        c13.o("stars_paid_post_amount_max");
        c13.t("starsPaidPostAmountMax");
        c13.d = 10000L;
        this.J2 = c13.u(qg2Var);
        this.K2 = qm8.l("bot_preview_medias_max", "botPreviewMediasMax", 10, qg2Var);
        yr2 f17 = sr2.f();
        f17.o("ton_proxy_address");
        f17.t("tonProxyAddress");
        f17.d = "magic.org";
        this.L2 = f17.w(qg2Var);
        yr2 f18 = sr2.f();
        f18.o("weather_search_username");
        f18.t("weatherSearchUsername");
        f18.d = "izweatherbot";
        this.M2 = f18.w(qg2Var);
        kr2 b57 = op1.b();
        b57.o("story_weather_preload");
        b57.t("storyWeatherPreload");
        b57.d = true;
        this.N2 = b57.u(qg2Var);
        kr2 b58 = op1.b();
        b58.o("stars_gifts_enabled");
        b58.t("starsGiftsEnabled");
        b58.d = true;
        this.O2 = b58.u(qg2Var);
        kr2 b59 = op1.b();
        b59.o("stargifts_blocked");
        b59.t("stargiftsBlocked");
        b59.d = true;
        this.P2 = b59.u(qg2Var);
        wr2 c14 = sr2.c();
        c14.o("stars_paid_reaction_amount_max");
        c14.t("starsPaidReactionAmountMax");
        c14.d = 10000L;
        this.Q2 = c14.u(qg2Var);
        wr2 c15 = sr2.c();
        c15.o("stars_subscription_amount_max");
        c15.t("starsSubscriptionAmountMax");
        c15.d = 2500L;
        this.R2 = c15.u(qg2Var);
        kr2 b60 = op1.b();
        b60.o("sponsored_links_inapp_allow");
        b60.t("sponsoredLinksInappAllow");
        this.S2 = b60.u(qg2Var);
        kr2 b61 = op1.b();
        b61.o("starref_program_allowed");
        b61.t("starrefProgramAllowed");
        this.T2 = b61.u(qg2Var);
        kr2 b62 = op1.b();
        b62.o("starref_connect_allowed");
        b62.t("starrefConnectAllowed");
        this.U2 = b62.u(qg2Var);
        this.V2 = qm8.l("starref_min_commission_permille", "starrefMinCommissionPermille", 1, qg2Var);
        this.W2 = qm8.l("starref_max_commission_permille", "starrefMaxCommissionPermille", 400, qg2Var);
        this.X2 = qm8.l("bot_verification_description_length_limit", "botVerificationDescriptionLengthLimit", 70, qg2Var);
        kr2 b63 = op1.b();
        b63.o("call_requests_disabled");
        b63.t("callRequestsDisabled");
        this.Y2 = b63.u(qg2Var);
        this.Z2 = qm8.l("todo_title_length_max", "todoTitleLengthMax", 32, qg2Var);
        this.a3 = qm8.l("todo_item_length_max", "todoItemLengthMax", 64, qg2Var);
        yr2 f19 = sr2.f();
        f19.o("translations_manual_enabled");
        f19.t("translationsManualEnabled");
        f19.d = "enabled";
        this.b3 = f19.w(qg2Var);
        yr2 f20 = sr2.f();
        f20.o("translations_auto_enabled");
        f20.t("translationsAutoEnabled");
        f20.d = "enabled";
        this.c3 = f20.w(qg2Var);
        this.d3 = qm8.l("stars_groupcall_message_amount_max", "starsGroupcallMessageAmountMax", 10000, qg2Var);
        wr2 c16 = sr2.c();
        c16.o("ton_stakedice_stake_amount_min");
        c16.t("tonStakeddiceStakeAmountMin");
        c16.d = 100000000L;
        this.e3 = c16.u(qg2Var);
        wr2 c17 = sr2.c();
        c17.o("ton_stakedice_stake_amount_max");
        c17.t("tonStakeddiceStakeAmountMax");
        c17.d = 50000000000L;
        this.f3 = c17.u(qg2Var);
        kr2 b64 = op1.b();
        b64.o("stars_purchase_blocked");
        b64.t("starsLocked");
        b64.d = true;
        b64.n();
        this.g3 = b64.u(qg2Var);
        yr2 f21 = sr2.f();
        f21.o("verify_age_bot_username");
        f21.t("verifyAgeBotUsername");
        f21.n();
        this.h3 = f21.w(qg2Var);
        yr2 f22 = sr2.f();
        f22.o("verify_age_country");
        f22.t("verifyAgeCountry");
        f22.d = "GB";
        f22.n();
        this.i3 = f22.w(qg2Var);
        kr2 b65 = op1.b();
        b65.o("getfile_experimental_params");
        b65.t("getfileExperimentalParams");
        b65.n();
        this.j3 = b65.u(qg2Var);
        kr2 b66 = op1.b();
        b66.o("smsjobs_sticky_notification_enabled");
        b66.t("smsjobsStickyNotificationEnabled");
        b66.n();
        b66.u(qg2Var);
        kr2 b67 = op1.b();
        b67.o("video_ignore_alt_documents");
        b67.t("videoIgnoreAltDocuments");
        b67.n();
        this.k3 = b67.u(qg2Var);
        kr2 b68 = op1.b();
        b68.o("channel_revenue_withdrawal_enabled");
        b68.t("channelRevenueWithdrawalEnabled");
        b68.n();
        this.l3 = b68.u(qg2Var);
        kr2 b69 = op1.b();
        b69.o("show_annual_per_month");
        b69.t("showAnnualPerMonth");
        b69.n();
        this.m3 = b69.u(qg2Var);
        kr2 b70 = op1.b();
        b70.o("can_edit_factcheck");
        b70.t("canEditFactcheck");
        b70.n();
        this.n3 = b70.u(qg2Var);
        tr2 b71 = sr2.b();
        b71.o("factcheck_length_limit");
        b71.t("factcheckLengthLimit");
        b71.w(1024);
        b71.n();
        this.o3 = b71.v(qg2Var);
        wr2 c18 = sr2.c();
        c18.o("freeze_since_date");
        c18.t("freezeSinceDate");
        c18.n();
        this.p3 = c18.u(qg2Var);
        wr2 c19 = sr2.c();
        c19.o("freeze_until_date");
        c19.t("freezeUntilDate");
        c19.n();
        this.q3 = c19.u(qg2Var);
        yr2 f23 = sr2.f();
        f23.o("freeze_appeal_url");
        f23.t("freezeAppealUrl");
        f23.d = "t.me/spambot";
        f23.n();
        this.r3 = f23.w(qg2Var);
        kr2 b72 = op1.b();
        b72.o("premium_purchase_blocked");
        b72.t("premiumLocked");
        this.s3 = b72.u(qg2Var);
        qr2 d2 = op1.d();
        d2.o("emojies_animated_zoom");
        d2.t("animatedEmojisZoom");
        d2.d = 0.625f;
        this.t3 = d2.u(qg2Var);
        wr2 c20 = sr2.c();
        c20.o("stories_changelog_user_id");
        c20.d = 777000L;
        this.u3 = c20.u(qg2Var);
        bs2 e9 = sr2.e();
        e9.o("stories_stealth_future_period");
        e9.t("storiesStealthFuturePeriodSec");
        e9.f = timeUnit;
        e9.v(1500L);
        this.v3 = e9.u(qg2Var);
        bs2 e10 = sr2.e();
        e10.o("stories_stealth_past_period");
        e10.t("storiesStealthPastPeriodSec");
        e10.f = timeUnit;
        e10.v(300L);
        e10.u(qg2Var);
        bs2 e11 = sr2.e();
        e11.o("stories_stealth_cooldown_period");
        e11.t("storiesStealthCooldownPeriodSec");
        e11.f = timeUnit;
        e11.v(3600L);
        this.w3 = e11.u(qg2Var);
        tr2 b73 = sr2.b();
        b73.o("stories_stealth_stars_amount");
        b73.w(100);
        b73.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b73.n();
        b73.v(qg2Var);
        tr2 b74 = sr2.b();
        b74.o("large_queue_max_active_operations_count");
        b74.t("largeQueueMaxActiveOperations");
        b74.w(2);
        this.x3 = b74.v(qg2Var);
        this.y3 = qm8.l("small_queue_max_active_operations_count", "smallQueueMaxActiveOperations", 5, qg2Var);
        tr2 b75 = sr2.b();
        b75.o("channels_public_limit_default");
        b75.w(10);
        this.z3 = b75.v(qg2Var);
        bs2 e12 = sr2.e();
        e12.o("authorization_autoconfirm_period");
        e12.t("authorizationAutoconfirmPeriodSec");
        e12.f = timeUnit;
        e12.v(604800L);
        this.A3 = e12.u(qg2Var);
        tr2 b76 = sr2.b();
        b76.o("reactions_uniq_max");
        b76.w(11);
        this.B3 = b76.v(qg2Var);
        kr2 b77 = op1.b();
        b77.o("android_collect_device_stats");
        b77.n();
        this.C3 = b77.u(qg2Var);
        this.D3 = qm8.l("channels_limit_default", "channelsLimitDefault", 500, qg2Var);
        tr2 b78 = sr2.b();
        b78.o("channels_limit_premium");
        b78.t("channelsLimitPremium");
        final byte b79 = 0;
        b78.e = new IntSupplier(this) { // from class: ss
            public final /* synthetic */ us b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b80 = b79;
                us usVar = this.b;
                switch (b80) {
                    case 0:
                        f24 = usVar.D3.f();
                        break;
                    case 1:
                        f24 = usVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.E3 = b78.v(qg2Var);
        this.F3 = qm8.l("upload_max_fileparts_default", "uploadMaxFileParts", 4000, qg2Var);
        tr2 b80 = sr2.b();
        b80.o("upload_max_fileparts_premium");
        b80.t("uploadMaxFilePartsPremium");
        b80.e = new IntSupplier(this) { // from class: ss
            public final /* synthetic */ us b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b802 = b5;
                us usVar = this.b;
                switch (b802) {
                    case 0:
                        f24 = usVar.D3.f();
                        break;
                    case 1:
                        f24 = usVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.G3 = b80.v(qg2Var);
        nr2 c21 = op1.c();
        c21.o("upload_premium_speedup_upload");
        c21.d = 10.0d;
        c21.v(0.01d);
        this.H3 = c21.u(qg2Var);
        nr2 c22 = op1.c();
        c22.o("upload_premium_speedup_download");
        c22.d = 10.0d;
        c22.v(0.01d);
        this.I3 = c22.u(qg2Var);
        nr2 c23 = op1.c();
        c23.o("stars_usd_sell_rate_x1000");
        c23.d = 2000.0d;
        c23.v(0.001d);
        this.J3 = c23.u(qg2Var);
        nr2 c24 = op1.c();
        c24.o("stars_usd_withdraw_rate_x1000");
        c24.d = 1200.0d;
        c24.v(0.001d);
        this.K3 = c24.u(qg2Var);
        tr2 b81 = sr2.b();
        b81.o("chatlist_invites_limit_premium");
        b81.t("chatlistInvitesLimitPremium");
        final byte b82 = 2;
        b81.e = new IntSupplier(this) { // from class: ss
            public final /* synthetic */ us b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b802 = b82;
                us usVar = this.b;
                switch (b802) {
                    case 0:
                        f24 = usVar.D3.f();
                        break;
                    case 1:
                        f24 = usVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.L3 = b81.v(qg2Var);
        tr2 b83 = sr2.b();
        b83.o("chatlists_joined_limit_premium");
        b83.t("chatlistJoinedLimitPremium");
        final byte b84 = 3;
        b83.e = new IntSupplier(this) { // from class: ss
            public final /* synthetic */ us b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b802 = b84;
                us usVar = this.b;
                switch (b802) {
                    case 0:
                        f24 = usVar.D3.f();
                        break;
                    case 1:
                        f24 = usVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.M3 = b83.v(qg2Var);
        bs2 e13 = sr2.e();
        e13.o("stargifts_convert_period_max");
        e13.f = timeUnit;
        e13.e = new LongSupplier() { // from class: ts
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return ConnectionsManager.getInstance(us.this.b).isTestBackend() ? 300L : 7776000L;
            }
        };
        this.N3 = e13.u(qg2Var);
        tr2 b85 = sr2.b();
        b85.o("conference_call_size_limit");
        b85.t("conferenceCallSizeLimit");
        final byte b86 = 4;
        b85.e = new IntSupplier(this) { // from class: ss
            public final /* synthetic */ us b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b802 = b86;
                us usVar = this.b;
                switch (b802) {
                    case 0:
                        f24 = usVar.D3.f();
                        break;
                    case 1:
                        f24 = usVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.O3 = b85.v(qg2Var);
        tr2 b87 = sr2.b();
        b87.o("todo_items_max");
        b87.t("todoItemsMax");
        final byte b88 = 5;
        b87.e = new IntSupplier(this) { // from class: ss
            public final /* synthetic */ us b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b802 = b88;
                us usVar = this.b;
                switch (b802) {
                    case 0:
                        f24 = usVar.D3.f();
                        break;
                    case 1:
                        f24 = usVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(usVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.P3 = b87.v(qg2Var);
        kr2 b89 = op1.b();
        b89.o("keep_alive_service");
        b89.t("keepAliveService");
        this.Q3 = b89.u(qg2Var);
        kr2 b90 = op1.b();
        b90.o("background_connection");
        b90.t("backgroundConnection");
        this.R3 = b90.u(qg2Var);
        yr2 g4 = sr2.g();
        g4.o("premium_playmarket_direct_currency_list");
        g4.t("directPaymentsCurrency");
        this.S3 = g4.v(qg2Var);
        yr2 g5 = sr2.g();
        g5.o("url_auth_domains");
        g5.t("authDomains");
        this.T3 = g5.v(qg2Var);
        yr2 g6 = sr2.g();
        g6.o("autologin_domains");
        g6.t("autologinDomains");
        this.U3 = g6.v(qg2Var);
        yr2 g7 = sr2.g();
        g7.o("export_regex");
        g7.t("exportUri2");
        g7.d = new HashSet(Arrays.asList("content://(\\d+@)?com\\.whatsapp\\.provider\\.media/export_chat/", "content://(\\d+@)?com\\.whatsapp\\.w4b\\.provider\\.media/export_chat/", "content://jp\\.naver\\.line\\.android\\.line\\.common\\.FileProvider/export-chat/", ".*WhatsApp.*\\.txt$", ".*WhatsApp.*\\.zip$"));
        this.V3 = g7.v(qg2Var);
        yr2 g8 = sr2.g();
        g8.o("export_group_urls");
        g8.t("exportGroupUri");
        g8.d = Collections.singleton("@g.us/");
        this.W3 = g8.v(qg2Var);
        yr2 g9 = sr2.g();
        g9.o("export_private_urls");
        g9.t("exportPrivateUri");
        g9.d = Collections.singleton("@s.whatsapp.net/");
        this.X3 = g9.v(qg2Var);
        this.b = i;
    }

    public static String c(zr2 zr2Var) {
        String str = (String) zr2Var.g;
        return ("visible".equals(str) || "hidden".equals(str)) ? str : "default";
    }

    public final boolean a(SharedPreferences.Editor editor, j7c j7cVar) {
        qg2 qg2Var = this.a;
        HashMap hashMap = (HashMap) qg2Var.b;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = j7cVar.value.size();
        for (int i = 0; i < size; i++) {
            d7c d7cVar = j7cVar.value.get(i);
            pr2 pr2Var = (pr2) hashMap.get(d7cVar.key);
            if (pr2Var != null && d7cVar.value != null) {
                hashSet.add(pr2Var);
                if (pr2Var.b(editor, d7cVar.value) && !arrayList.contains(pr2Var)) {
                    arrayList.add(pr2Var);
                }
            }
        }
        for (pr2 pr2Var2 : hashMap.values()) {
            if (!hashSet.contains(pr2Var2) && pr2Var2.c(editor)) {
                arrayList.add(pr2Var2);
            }
        }
        ((ArrayList) qg2Var.d).addAll(arrayList);
        return !arrayList.isEmpty();
    }

    public final void b() {
        qg2 qg2Var = this.a;
        qg2Var.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) qg2Var.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            linkedHashSet.addAll(((pr2) arrayList.get(i)).c);
        }
        arrayList.clear();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}
