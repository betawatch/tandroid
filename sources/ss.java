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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ss {
    public static final String[] Y3 = {"stories_stealth_future_period", "stories_stealth_past_period", "stories_stealth_cooldown_period", "authorization_autoconfirm_period", "android_mtproto_engine"};
    public final gu2 A;
    public final gu2 A0;
    public final gu2 A1;
    public final gu2 A2;
    public final ou2 A3;
    public final xt2 B;
    public final xt2 B0;
    public final gu2 B1;
    public final gu2 B2;
    public final gu2 B3;
    public final xt2 C;
    public final lu2 C0;
    public final gu2 C1;
    public final gu2 C2;
    public final xt2 C3;
    public final xt2 D;
    public final xt2 D0;
    public final gu2 D1;
    public final gu2 D2;
    public final gu2 D3;
    public final lu2 E;
    public final xt2 E0;
    public final gu2 E1;
    public final gu2 E2;
    public final gu2 E3;
    public final gu2 F;
    public final ju2 F0;
    public final gu2 F1;
    public final xt2 F2;
    public final gu2 F3;
    public final gu2 G;
    public final lu2 G0;
    public final gu2 G1;
    public final lu2 G2;
    public final gu2 G3;
    public final gu2 H;
    public final xt2 H0;
    public final gu2 H1;
    public final gu2 H2;
    public final au2 H3;
    public final ou2 I;
    public final lu2 I0;
    public final gu2 I1;
    public final ju2 I2;
    public final au2 I3;
    public final ou2 J;
    public final xt2 J0;
    public final gu2 J1;
    public final ju2 J2;
    public final au2 J3;
    public final gu2 K;
    public final gu2 K0;
    public final gu2 K1;
    public final gu2 K2;
    public final au2 K3;
    public final gu2 L;
    public final xt2 L0;
    public final gu2 L1;
    public final lu2 L2;
    public final gu2 L3;
    public final gu2 M;
    public final xt2 M0;
    public final gu2 M1;
    public final lu2 M2;
    public final gu2 M3;
    public final xt2 N;
    public final xt2 N0;
    public final gu2 N1;
    public final xt2 N2;
    public final ou2 N3;
    public final lu2 O;
    public final ju2 O0;
    public final gu2 O1;
    public final xt2 O2;
    public final gu2 O3;
    public final lu2 P;
    public final ju2 P0;
    public final gu2 P1;
    public final xt2 P2;
    public final gu2 P3;
    public final gu2 Q;
    public final ju2 Q0;
    public final gu2 Q1;
    public final ju2 Q2;
    public final xt2 Q3;
    public final xt2 R;
    public final ju2 R0;
    public final gu2 R1;
    public final ju2 R2;
    public final xt2 R3;
    public final xt2 S;
    public final ju2 S0;
    public final gu2 S1;
    public final xt2 S2;
    public final lu2 S3;
    public final xt2 T;
    public final xt2 T0;
    public final gu2 T1;
    public final xt2 T2;
    public final lu2 T3;
    public final xt2 U;
    public final xt2 U0;
    public final gu2 U1;
    public final xt2 U2;
    public final lu2 U3;
    public final ou2 V;
    public final xt2 V0;
    public final gu2 V1;
    public final gu2 V2;
    public final lu2 V3;
    public final ou2 W;
    public final lu2 W0;
    public final gu2 W1;
    public final gu2 W2;
    public final lu2 W3;
    public final lu2 X;
    public final gu2 X0;
    public final xt2 X1;
    public final gu2 X2;
    public final lu2 X3;
    public final gu2 Y;
    public final lu2 Y0;
    public final lu2 Y1;
    public final xt2 Y2;
    public final gu2 Z;
    public final xt2 Z0;
    public final ju2 Z1;
    public final gu2 Z2;
    public final cl2 a;
    public final gu2 a0;
    public final lu2 a1;
    public final gu2 a2;
    public final gu2 a3;
    public final int b;
    public final gu2 b0;
    public final xt2 b1;
    public final gu2 b2;
    public final lu2 b3;
    public final gu2 c;
    public final ou2 c0;
    public final xt2 c1;
    public final xt2 c2;
    public final lu2 c3;
    public final gu2 d;
    public final gu2 d0;
    public final xt2 d1;
    public final xt2 d2;
    public final gu2 d3;
    public final gu2 e;
    public final gu2 e0;
    public final gu2 e1;
    public final lu2 e2;
    public final ju2 e3;
    public final gu2 f;
    public final gu2 f0;
    public final gu2 f1;
    public final gu2 f2;
    public final ju2 f3;
    public final gu2 g;
    public final lu2 g0;
    public final gu2 g1;
    public final xt2 g2;
    public final xt2 g3;
    public final ou2 h;
    public final gu2 h0;
    public final gu2 h1;
    public final gu2 h2;
    public final lu2 h3;
    public final ou2 i;
    public final gu2 i0;
    public final xt2 i1;
    public final gu2 i2;
    public final lu2 i3;
    public final ou2 j;
    public final gu2 j0;
    public final gu2 j1;
    public final gu2 j2;
    public final xt2 j3;
    public final au2 k;
    public final gu2 k0;
    public final gu2 k1;
    public final gu2 k2;
    public final xt2 k3;
    public final xt2 l;
    public final gu2 l0;
    public final gu2 l1;
    public final gu2 l2;
    public final xt2 l3;
    public final gu2 m;
    public final xt2 m0;
    public final gu2 m1;
    public final gu2 m2;
    public final xt2 m3;
    public final gu2 n;
    public final gu2 n0;
    public final gu2 n1;
    public final gu2 n2;
    public final xt2 n3;
    public final gu2 o;
    public final gu2 o0;
    public final gu2 o1;
    public final gu2 o2;
    public final gu2 o3;
    public final gu2 p;
    public final gu2 p0;
    public final gu2 p1;
    public final gu2 p2;
    public final ju2 p3;
    public final ju2 q;
    public final gu2 q0;
    public final gu2 q1;
    public final gu2 q2;
    public final ju2 q3;
    public final ju2 r;
    public final gu2 r0;
    public final gu2 r1;
    public final gu2 r2;
    public final lu2 r3;
    public final xt2 s;
    public final lu2 s0;
    public final gu2 s1;
    public final gu2 s2;
    public final xt2 s3;
    public final xt2 t;
    public final lu2 t0;
    public final gu2 t1;
    public final gu2 t2;
    public final du2 t3;
    public final lu2 u;
    public final lu2 u0;
    public final gu2 u1;
    public final gu2 u2;
    public final ju2 u3;
    public final lu2 v;
    public final xt2 v0;
    public final gu2 v1;
    public final gu2 v2;
    public final ou2 v3;
    public final xt2 w;
    public final xt2 w0;
    public final gu2 w1;
    public final gu2 w2;
    public final ou2 w3;
    public final gu2 x;
    public final gu2 x0;
    public final gu2 x1;
    public final gu2 x2;
    public final gu2 x3;
    public final xt2 y;
    public final gu2 y0;
    public final gu2 y1;
    public final gu2 y2;
    public final gu2 y3;
    public final xt2 z;
    public final gu2 z0;
    public final gu2 z1;
    public final gu2 z2;
    public final gu2 z3;

    /* JADX WARN: Type inference failed for: r3v27, types: [rs] */
    public ss(int i) {
        final byte b = 1;
        cl2 cl2Var = new cl2((byte) 1);
        this.a = cl2Var;
        this.c = nu8.k(10, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "stars_paid_messages_channel_amount_default");
        this.d = nu8.k(850, 0, 1000, cl2Var, "stars_suggested_post_commission_permille");
        final byte b2 = 5;
        this.e = nu8.k(5, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "stars_suggested_post_amount_min");
        this.f = nu8.k(100000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "stars_suggested_post_amount_max");
        this.g = nu8.k(850, 0, 1000, cl2Var, "ton_suggested_post_commission_permille");
        nu2 e = eu2.e();
        e.o("stars_suggested_post_age_min");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e.f = timeUnit;
        e.v(86400L);
        this.h = e.u(cl2Var);
        nu2 e2 = eu2.e();
        e2.o("stars_suggested_post_future_min");
        e2.f = timeUnit;
        e2.v(300L);
        this.i = e2.u(cl2Var);
        nu2 e3 = eu2.e();
        e3.o("stars_suggested_post_future_max");
        e3.f = timeUnit;
        e3.v(2678400L);
        this.j = e3.u(cl2Var);
        zt2 c = oq1.c();
        c.o("ton_usd_rate");
        c.d = 3.0d;
        c.w();
        this.k = c.u(cl2Var);
        ku2 f = eu2.f();
        f.o("stars_rating_learnmore_url");
        f.d = "https://telegram.org/blog/telegram-stars";
        f.w(cl2Var);
        wt2 b3 = oq1.b();
        b3.o("need_age_video_verification");
        this.l = b3.u(cl2Var);
        this.m = nu8.k(800, 0, 1000, cl2Var, "stars_stargift_resale_commission_permille");
        this.n = nu8.k(800, 0, 1000, cl2Var, "ton_stargift_resale_commission_permille");
        this.o = nu8.k(ex7.I1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "stars_stargift_resale_amount_min");
        this.p = nu8.k(35000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "stars_stargift_resale_amount_max");
        iu2 c2 = eu2.c();
        c2.o("ton_stargift_resale_amount_min");
        c2.d = 10000000L;
        c2.v();
        this.q = c2.u(cl2Var);
        iu2 c3 = eu2.c();
        c3.o("ton_stargift_resale_amount_max");
        c3.d = 10000000000000L;
        c3.v();
        this.r = c3.u(cl2Var);
        wt2 b4 = oq1.b();
        b4.o("stargifts_fragment_resale_enabled");
        b4.n();
        this.s = b4.u(cl2Var);
        wt2 b5 = oq1.b();
        b5.o("stargifts_fixed_sale_enabled");
        b5.n();
        this.t = b5.u(cl2Var);
        ku2 f2 = eu2.f();
        f2.o("stargifts_stars_resale");
        f2.d = "default";
        f2.n();
        this.u = f2.w(cl2Var);
        ku2 f3 = eu2.f();
        f3.o("stargifts_ton_resale");
        f3.d = "default";
        f3.n();
        this.v = f3.w(cl2Var);
        wt2 b6 = oq1.b();
        b6.o("stargifts_merged_resale_enabled");
        b6.n();
        this.w = b6.u(cl2Var);
        this.x = nu8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "stargifts_merged_resale_collections_limit");
        wt2 b7 = oq1.b();
        b7.o("stars_resale_ton_topup_enabled");
        b7.n();
        this.y = b7.u(cl2Var);
        wt2 b8 = oq1.b();
        b8.o("stargifts_craft_minted_first_source");
        this.z = b8.u(cl2Var);
        fu2 b9 = eu2.b();
        b9.o("map_version");
        b9.w(0);
        b9.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b9.n();
        this.A = b9.v(cl2Var);
        wt2 b10 = oq1.b();
        b10.o("sim_bind_diagnostics");
        b10.n();
        this.B = b10.u(cl2Var);
        wt2 b11 = oq1.b();
        b11.o("sim_bind_enabled");
        b11.n();
        this.C = b11.u(cl2Var);
        wt2 b12 = oq1.b();
        b12.o("sim_bind_native");
        b12.n();
        this.D = b12.u(cl2Var);
        ku2 g = eu2.g();
        g.o("sim_bind_phone_prefixes");
        g.n();
        this.E = g.v(cl2Var);
        fu2 b13 = eu2.b();
        b13.o("sim_bind_prompt_interval");
        b13.w(86400);
        b13.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b13.n();
        this.F = b13.v(cl2Var);
        this.G = nu8.k(100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "stargifts_collections_limit");
        fu2 b14 = eu2.b();
        b14.o("stargifts_collection_gifts_limit");
        b14.w(100);
        b14.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b14.v(cl2Var);
        fu2 b15 = eu2.b();
        b15.o("stories_albums_limit");
        b15.w(100);
        b15.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.H = b15.v(cl2Var);
        fu2 b16 = eu2.b();
        b16.o("stories_album_stories_limit");
        b16.w(100);
        b16.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b16.v(cl2Var);
        nu2 e4 = eu2.e();
        e4.o("message_typing_draft_ttl");
        e4.f = timeUnit;
        e4.v(30L);
        this.I = e4.u(cl2Var);
        nu2 e5 = eu2.e();
        e5.o("group_call_message_ttl");
        e5.f = timeUnit;
        e5.v(10L);
        this.J = e5.u(cl2Var);
        this.K = nu8.k(128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "group_call_message_length_limit");
        this.L = nu8.k(128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "contact_note_length_limit");
        this.M = nu8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "passkeys_account_passkeys_max");
        wt2 b17 = oq1.b();
        b17.o("settings_display_passkeys");
        boolean z = z21.a;
        b17.d = true;
        this.N = b17.u(cl2Var);
        ku2 f4 = eu2.f();
        f4.o("android_call_audio_device");
        f4.d = CallAudioDevice.NAME_JAVA;
        this.O = f4.w(cl2Var);
        ku2 f5 = eu2.f();
        f5.o("android_group_call_engine");
        f5.d = GroupCallEngine.NAME_REFERENCE;
        this.P = f5.w(cl2Var);
        fu2 b18 = eu2.b();
        b18.o("group_call_dred_loss");
        b18.w(25);
        b18.x(0, 100);
        b18.u();
        b18.n();
        this.Q = b18.v(cl2Var);
        wt2 b19 = oq1.b();
        b19.o("android_killswitch_disable_group_call_dred_receive");
        b19.n();
        this.R = b19.u(cl2Var);
        wt2 b20 = oq1.b();
        b20.o("android_killswitch_disable_call_dred");
        b20.n();
        this.S = b20.u(cl2Var);
        wt2 b21 = oq1.b();
        b21.o("android_disable_blur_in_light_theme");
        this.T = b21.u(cl2Var);
        wt2 b22 = oq1.b();
        b22.o("android_disable_blur_in_dark_theme");
        this.U = b22.u(cl2Var);
        nu2 e6 = eu2.e();
        e6.o("no_forwards_request_expire_period");
        e6.f = timeUnit;
        e6.v(86400L);
        this.V = e6.u(cl2Var);
        nu2 e7 = eu2.e();
        e7.o("poll_close_period_max");
        e7.f = timeUnit;
        e7.v(2592000L);
        this.W = e7.u(cl2Var);
        ku2 f6 = eu2.f();
        f6.o("music_search_username");
        this.X = f6.w(cl2Var);
        this.Y = nu8.k(12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "poll_answers_max");
        this.Z = nu8.k(12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "poll_countries_max");
        this.a0 = nu8.k(100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "poll_answer_length_max");
        fu2 b23 = eu2.b();
        b23.o("poll_question_length_max");
        b23.w(ex7.d4);
        b23.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b23.v(cl2Var);
        fu2 b24 = eu2.b();
        b24.o("poll_solution_length_max");
        b24.w(ex7.d3);
        b24.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b24.v(cl2Var);
        fu2 b25 = eu2.b();
        b25.o("poll_caption_length_max");
        b25.w(ex7.W4);
        b25.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.b0 = b25.v(cl2Var);
        nu2 e8 = eu2.e();
        e8.o("poll_answer_delete_period");
        e8.f = timeUnit;
        e8.v(300L);
        this.c0 = e8.u(cl2Var);
        this.d0 = nu8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "bots_create_limit_default");
        this.e0 = nu8.k(40, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "bots_create_limit_premium");
        this.f0 = nu8.k(2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "bot_additional_usernames_limit");
        ku2 f7 = eu2.f();
        f7.o("phone_country_iso2");
        f7.d = "en";
        this.g0 = f7.w(cl2Var);
        this.h0 = nu8.k(3, 1, 10, cl2Var, "aicompose_tone_examples_num");
        this.i0 = nu8.k(12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "aicompose_tone_title_length_max");
        this.j0 = nu8.k(1024, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "aicompose_tone_prompt_length_max");
        this.k0 = nu8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "aicompose_tone_saved_limit_default");
        this.l0 = nu8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "aicompose_tone_saved_limit_premium");
        wt2 b26 = oq1.b();
        b26.o("message_primary_edited_date");
        this.m0 = b26.u(cl2Var);
        this.n0 = nu8.k(32768, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "rich_message_length_limit");
        this.o0 = nu8.k(500, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "rich_message_max_blocks");
        this.p0 = nu8.k(16, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "rich_message_max_depth");
        this.q0 = nu8.k(50, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "rich_message_max_media");
        this.r0 = nu8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "rich_message_max_table_cols");
        ku2 f8 = eu2.f();
        f8.o("rich_message_posting");
        f8.d = "premium";
        this.s0 = f8.w(cl2Var);
        ku2 f9 = eu2.f();
        f9.o("speech_to_text");
        f9.d = "enabled";
        this.t0 = f9.w(cl2Var);
        ku2 f10 = eu2.f();
        f10.o("news_feed");
        f10.d = "premium";
        this.u0 = f10.w(cl2Var);
        wt2 b27 = oq1.b();
        b27.o("feed_translations_mode_nopremium");
        b27.n();
        this.v0 = b27.u(cl2Var);
        wt2 b28 = oq1.b();
        b28.o("feed_translations_neighbors_nopremium");
        b28.n();
        this.w0 = b28.u(cl2Var);
        fu2 b29 = eu2.b();
        b29.o("community_peers_limit");
        b29.w(100);
        b29.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b29.v(cl2Var);
        fu2 b30 = eu2.b();
        b30.o("community_bot_peers_limit");
        b30.w(100);
        b30.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b30.v(cl2Var);
        fu2 b31 = eu2.b();
        b31.o("message_length_limit_default");
        b31.w(TLObject.FLAG_12);
        b31.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.x0 = b31.v(cl2Var);
        this.y0 = nu8.k(TLObject.FLAG_13, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "message_length_limit_premium");
        this.z0 = nu8.k(20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "quick_reply_messages_limit");
        this.A0 = nu8.k(5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, cl2Var, "ephemeral_welcome_messages_max");
        wt2 b32 = oq1.b();
        b32.o("stars_spend_topup_invoice_disabled");
        this.B0 = b32.u(cl2Var);
        ku2 g2 = eu2.g();
        g2.o("bot_allowed_suffixes");
        g2.d = Collections.singleton("bot");
        this.C0 = g2.v(cl2Var);
        wt2 b33 = oq1.b();
        b33.o("wallet_available");
        b33.d = true;
        b33.n();
        this.D0 = b33.u(cl2Var);
        wt2 b34 = oq1.b();
        b34.o("wallet_paid_message_recipient_message_amount_check");
        b34.d = true;
        this.E0 = b34.u(cl2Var);
        iu2 c4 = eu2.c();
        c4.o("wallet_transfer_min_nanos");
        c4.d = 100000000L;
        c4.v();
        this.F0 = c4.u(cl2Var);
        iu2 c5 = eu2.c();
        c5.o("wallet_gasless_min_nanos");
        c5.d = 100000000L;
        c5.v();
        c5.u(cl2Var);
        ku2 g3 = eu2.g();
        g3.o("wallet_card_bg_gifts");
        this.G0 = g3.v(cl2Var);
        wt2 b35 = oq1.b();
        b35.o("wallet_staking");
        b35.n();
        this.H0 = b35.u(cl2Var);
        ku2 d = eu2.d();
        d.o("agent_bot_ids");
        this.I0 = d.u(cl2Var);
        wt2 b36 = oq1.b();
        b36.o("widgets_disabled");
        this.J0 = b36.u(cl2Var);
        this.K0 = nu8.k(6, 1, 8, cl2Var, "widgets_processes");
        wt2 b37 = oq1.b();
        b37.o("android_download_improvement_killswitch");
        b37.n();
        this.L0 = b37.u(cl2Var);
        wt2 b38 = oq1.b();
        b38.o("pkpass_preview_disabled");
        this.M0 = b38.u(cl2Var);
        wt2 b39 = oq1.b();
        b39.o("round_video_effects_enabled");
        b39.n();
        this.N0 = b39.u(cl2Var);
        iu2 c6 = eu2.c();
        c6.o("boosts_per_sent_gift");
        c6.d = 3L;
        this.O0 = c6.u(cl2Var);
        iu2 c7 = eu2.c();
        c7.o("giveaway_boosts_per_premium");
        c7.d = 4L;
        this.P0 = c7.u(cl2Var);
        iu2 c8 = eu2.c();
        c8.o("giveaway_period_max");
        c8.d = 7L;
        this.Q0 = c8.u(cl2Var);
        iu2 c9 = eu2.c();
        c9.o("giveaway_add_peers_max");
        c9.d = 10L;
        this.R0 = c9.u(cl2Var);
        iu2 c10 = eu2.c();
        c10.o("giveaway_countries_max");
        c10.d = 10L;
        this.S0 = c10.u(cl2Var);
        wt2 b40 = oq1.b();
        b40.o("premium_gift_text_field_icon");
        b40.t("giftTextFieldIcon");
        this.T0 = b40.u(cl2Var);
        wt2 b41 = oq1.b();
        b41.o("premium_gift_attach_menu_icon");
        b41.t("giftAttachMenuIcon");
        this.U0 = b41.u(cl2Var);
        wt2 b42 = oq1.b();
        b42.o("upload_markup_video");
        b42.t("uploadMarkupVideo");
        b42.d = true;
        this.V0 = b42.u(cl2Var);
        ku2 f11 = eu2.f();
        f11.o("premium_bot_username");
        f11.t("premiumBotUsername");
        this.W0 = f11.w(cl2Var);
        this.X0 = nu8.l("verify_age_min", "verifyAgeMin", 18, cl2Var);
        ku2 f12 = eu2.f();
        f12.o("premium_invoice_slug");
        f12.t("premiumInvoiceSlug");
        this.Y0 = f12.w(cl2Var);
        wt2 b43 = oq1.b();
        b43.o("dialog_filters_enabled");
        b43.t("filtersEnabled");
        this.Z0 = b43.u(cl2Var);
        ku2 f13 = eu2.f();
        f13.o("youtube_pip");
        f13.t("youtubePipType");
        f13.d = "disabled";
        this.a1 = f13.w(cl2Var);
        wt2 b44 = oq1.b();
        b44.o("qr_login_camera");
        b44.t("qrLoginCamera");
        b44.d = true;
        this.b1 = b44.u(cl2Var);
        wt2 b45 = oq1.b();
        b45.o("save_gifs_with_stickers");
        b45.t("saveGifsWithStickers");
        this.c1 = b45.u(cl2Var);
        wt2 b46 = oq1.b();
        b46.o("autoarchive_setting_available");
        b46.t("autoarchiveAvailable");
        this.d1 = b46.u(cl2Var);
        this.e1 = nu8.l("groupcall_video_participants_max", "groipCallVideoMaxParticipants", 30, cl2Var);
        this.f1 = nu8.l("chat_read_mark_size_threshold", "chatReadMarkSizeThreshold", 100, cl2Var);
        this.g1 = nu8.l("chat_read_mark_expire_period", "chatReadMarkExpirePeriod", 604800, cl2Var);
        this.h1 = nu8.l("pm_read_date_expire_period", "pmReadDateExpirePeriod", 604800, cl2Var);
        wt2 b47 = oq1.b();
        b47.o("stickers_emoji_suggest_only_api");
        b47.t("suggestStickersApiOnly");
        this.i1 = b47.u(cl2Var);
        this.j1 = nu8.l("ringtone_size_max", "ringtoneSizeMax", 102400, cl2Var);
        this.k1 = nu8.l("ringtone_duration_max", "ringtoneDurationMax", 5, cl2Var);
        this.l1 = nu8.l("saved_gifs_limit_default", "savedGifsLimitDefault", ex7.d3, cl2Var);
        this.m1 = nu8.l("saved_gifs_limit_premium", "savedGifsLimitPremium", 400, cl2Var);
        this.n1 = nu8.l("stickers_faved_limit_default", "stickersFavedLimitDefault", 5, cl2Var);
        this.o1 = nu8.l("stickers_faved_limit_premium", "stickersFavedLimitPremium", ex7.d3, cl2Var);
        this.p1 = nu8.l("pinned_dialogs_count_max_default", "maxPinnedDialogsCountDefault", 5, cl2Var);
        this.q1 = nu8.l("pinned_dialogs_count_max_premium", "maxPinnedDialogsCountPremium", 5, cl2Var);
        this.r1 = nu8.l("dialog_filters_limit_default", "dialogFiltersLimitDefault", 10, cl2Var);
        this.s1 = nu8.l("dialog_filters_limit_premium", "dialogFiltersLimitPremium", 20, cl2Var);
        this.t1 = nu8.l("dialog_filters_chats_limit_default", "dialogFiltersChatsLimitDefault", 100, cl2Var);
        this.u1 = nu8.l("dialog_filters_chats_limit_premium", "dialogFiltersChatsLimitPremium", ex7.d3, cl2Var);
        this.v1 = nu8.l("dialog_filters_pinned_limit_default", "dialogFiltersPinnedLimitDefault", 5, cl2Var);
        this.w1 = nu8.l("dialog_filters_pinned_limit_premium", "dialogFiltersPinnedLimitPremium", 10, cl2Var);
        this.x1 = nu8.l("channels_public_limit_premium", "publicLinksLimitPremium", 20, cl2Var);
        this.y1 = nu8.l("caption_length_limit_default", "captionLengthLimitDefault", 1024, cl2Var);
        this.z1 = nu8.l("caption_length_limit_premium", "captionLengthLimitPremium", TLObject.FLAG_12, cl2Var);
        this.A1 = nu8.l("story_caption_length_limit_default", "storyCaptionLengthLimit", ex7.d3, cl2Var);
        this.B1 = nu8.l("story_caption_length_limit_premium", "storyCaptionLengthLimitPremium", 2048, cl2Var);
        this.C1 = nu8.l("about_length_limit_default", "aboutLengthLimitDefault", 70, cl2Var);
        this.D1 = nu8.l("about_length_limit_premium", "aboutLengthLimitPremium", ex7.V1, cl2Var);
        this.E1 = nu8.l("reactions_user_max_default", "reactionsUserMaxDefault", 1, cl2Var);
        this.F1 = nu8.l("reactions_user_max_premium", "reactionsUserMaxPremium", 3, cl2Var);
        fu2 b48 = eu2.b();
        b48.o("reactions_in_chat_max");
        b48.t("reactionsInChatMax");
        b48.w(3);
        b48.v(cl2Var);
        fu2 b49 = eu2.b();
        b49.o("forum_upgrade_participants_min");
        b49.t("forumUpgradeParticipantsMin");
        b49.w(ex7.d3);
        this.G1 = b49.v(cl2Var);
        this.H1 = nu8.l("topics_pinned_limit", "topicsPinnedLimit", 3, cl2Var);
        this.I1 = nu8.l("telegram_antispam_group_size_min", "telegramAntispamGroupSizeMin", 100, cl2Var);
        this.J1 = nu8.l("hidden_members_group_size_min", "hiddenMembersGroupSizeMin", 100, cl2Var);
        this.K1 = nu8.l("chatlist_update_period", "chatlistUpdatePeriod", 3600, cl2Var);
        fu2 b50 = eu2.b();
        b50.o("android_check_reset_langpack");
        b50.t("checkResetLangpack");
        this.L1 = b50.v(cl2Var);
        this.M1 = nu8.l("chatlist_invites_limit_default", "chatlistInvitesLimitDefault", 3, cl2Var);
        this.N1 = nu8.l("story_expiring_limit_default", "storyExpiringLimitDefault", 50, cl2Var);
        this.O1 = nu8.l("story_expiring_limit_premium", "storyExpiringLimitPremium", 100, cl2Var);
        this.P1 = nu8.l("stories_suggested_reactions_limit_default", "storiesSuggestedReactionsLimitDefault", 1, cl2Var);
        this.Q1 = nu8.l("stories_suggested_reactions_limit_premium", "storiesSuggestedReactionsLimitPremium", 5, cl2Var);
        this.R1 = nu8.l("stories_sent_weekly_limit_default", "storiesSentWeeklyLimitDefault", 7, cl2Var);
        this.S1 = nu8.l("stories_sent_weekly_limit_premium", "storiesSentWeeklyLimitPremium", 70, cl2Var);
        this.T1 = nu8.l("stories_sent_monthly_limit_default", "storiesSentMonthlyLimitDefault", 30, cl2Var);
        this.U1 = nu8.l("stories_sent_monthly_limit_premium", "storiesSentMonthlyLimitPremium", ex7.W4, cl2Var);
        this.V1 = nu8.l("chatlists_joined_limit_default", "chatlistJoinedLimitDefault", 2, cl2Var);
        this.W1 = nu8.l("stargifts_message_length_max", "stargiftsMessageLengthMax", ex7.d4, cl2Var);
        wt2 b51 = oq1.b();
        b51.o("bot_fullscreen_blur_disable");
        b51.t("disableBotFullscreenBlur");
        this.X1 = b51.u(cl2Var);
        ku2 f14 = eu2.f();
        f14.o("ton_blockchain_explorer_url");
        f14.t("tonBlockchainExplorerUrl");
        f14.d = "https://tonviewer.com/";
        this.Y1 = f14.w(cl2Var);
        iu2 c11 = eu2.c();
        c11.o("stars_paid_message_amount_max");
        c11.t("starsPaidMessageAmountMax");
        c11.d = 10000L;
        this.Z1 = c11.u(cl2Var);
        this.a2 = nu8.l("stars_paid_message_commission_permille", "starsPaidMessageCommissionPermille", 850, cl2Var);
        this.b2 = nu8.l("stargifts_pinned_to_top_limit", "stargiftsPinnedToTopLimit", 6, cl2Var);
        wt2 b52 = oq1.b();
        b52.o("stars_paid_messages_available");
        b52.t("starsPaidMessagesAvailable");
        b52.d = true;
        this.c2 = b52.u(cl2Var);
        wt2 b53 = oq1.b();
        b53.o("enable_gifts_in_profile");
        b53.t("enableGiftsInProfile");
        b53.d = true;
        this.d2 = b53.u(cl2Var);
        ku2 f15 = eu2.f();
        f15.o("stories_entities");
        f15.t("storiesEntities");
        f15.d = "premium";
        this.e2 = f15.w(cl2Var);
        wt2 b54 = oq1.b();
        b54.o("stories_export_nopublic_link");
        b54.t("storiesExportNopublicLink");
        b54.u(cl2Var);
        fu2 b55 = eu2.b();
        b55.o("quote_length_max");
        b55.t("quoteLengthMax");
        b55.w(1024);
        this.f2 = b55.v(cl2Var);
        wt2 b56 = oq1.b();
        b56.o("giveaway_gifts_purchase_available");
        b56.t("giveawayGiftsPurchaseAvailable");
        this.g2 = b56.u(cl2Var);
        this.h2 = nu8.l("transcribe_audio_trial_duration_max", "transcribeAudioTrialDurationMax", ex7.W4, cl2Var);
        this.i2 = nu8.l("recommended_channels_limit_default", "recommendedChannelsLimitDefault", 10, cl2Var);
        this.j2 = nu8.l("recommended_channels_limit_premium", "recommendedChannelsLimitPremium", 100, cl2Var);
        this.k2 = nu8.l("boosts_channel_level_max", "boostsChannelLevelMax", 100, cl2Var);
        this.l2 = nu8.l("channel_restrict_sponsored_level_min", "channelRestrictSponsoredLevelMin", 30, cl2Var);
        this.m2 = nu8.l("channel_autotranslation_level_min", "channelAutotranslationLevelMin", 3, cl2Var);
        this.n2 = nu8.l("channel_bg_icon_level_min", "channelBgIconLevelMin", 1, cl2Var);
        this.o2 = nu8.l("channel_profile_bg_icon_level_min", "channelProfileIconLevelMin", 1, cl2Var);
        this.p2 = nu8.l("channel_emoji_status_level_min", "channelEmojiStatusLevelMin", 1, cl2Var);
        this.q2 = nu8.l("group_custom_wallpaper_level_min", "groupCustomWallpaperLevelMin", 1, cl2Var);
        this.r2 = nu8.l("group_transcribe_level_min", "groupTranscribeLevelMin", 1, cl2Var);
        this.s2 = nu8.l("quick_replies_limit", "quickRepliesLimit", 10, cl2Var);
        this.t2 = nu8.l("group_wallpaper_level_min", "groupWallpaperLevelMin", 1, cl2Var);
        this.u2 = nu8.l("group_emoji_status_level_min", "groupEmojiStatusLevelMin", 1, cl2Var);
        this.v2 = nu8.l("group_emoji_stickers_level_min", "groupEmojiStickersLevelMin", 1, cl2Var);
        this.w2 = nu8.l("group_profile_bg_icon_level_min", "groupProfileBgIconLevelMin", 1, cl2Var);
        this.x2 = nu8.l("channel_wallpaper_level_min", "channelWallpaperLevelMin", 1, cl2Var);
        this.y2 = nu8.l("channel_custom_wallpaper_level_min", "channelCustomWallpaperLevelMin", 1, cl2Var);
        this.z2 = nu8.l("saved_dialogs_pinned_limit_default", "savedDialogsPinnedLimitDefault", 4, cl2Var);
        this.A2 = nu8.l("saved_dialogs_pinned_limit_premium", "savedDialogsPinnedLimitPremium", 6, cl2Var);
        this.B2 = nu8.l("upload_premium_speedup_notify_period", "uploadPremiumSpeedupNotifyPeriod2", 3600, cl2Var);
        this.C2 = nu8.l("intro_title_length_limit", "introTitleLengthLimit", 32, cl2Var);
        this.D2 = nu8.l("intro_description_length_limit", "introDescriptionLengthLimit", 72, cl2Var);
        this.E2 = nu8.l("business_chat_links_limit", "businessChatLinksLimit", 100, cl2Var);
        wt2 b57 = oq1.b();
        b57.o("new_noncontact_peers_require_premium_without_ownpremium");
        b57.t("newNoncontactPeersRequirePremiumWithoutOwnpremium");
        this.F2 = b57.u(cl2Var);
        ku2 f16 = eu2.f();
        f16.o("premium_manage_subscription_url");
        f16.t("premiumManageSubscriptionUrl");
        a.t();
        f16.d = "https://play.google.com/store/account/subscriptions?sku=telegram_premium&package=org.telegram.messenger";
        this.G2 = f16.w(cl2Var);
        this.H2 = nu8.l("stories_pinned_to_top_count_max", "storiesPinnedToTopCountMax", 3, cl2Var);
        iu2 c12 = eu2.c();
        c12.o("stars_revenue_withdrawal_min");
        c12.t("starsRevenueWithdrawalMin");
        c12.d = 1000L;
        this.I2 = c12.u(cl2Var);
        iu2 c13 = eu2.c();
        c13.o("stars_paid_post_amount_max");
        c13.t("starsPaidPostAmountMax");
        c13.d = 10000L;
        this.J2 = c13.u(cl2Var);
        this.K2 = nu8.l("bot_preview_medias_max", "botPreviewMediasMax", 10, cl2Var);
        ku2 f17 = eu2.f();
        f17.o("ton_proxy_address");
        f17.t("tonProxyAddress");
        f17.d = "magic.org";
        this.L2 = f17.w(cl2Var);
        ku2 f18 = eu2.f();
        f18.o("weather_search_username");
        f18.t("weatherSearchUsername");
        f18.d = "izweatherbot";
        this.M2 = f18.w(cl2Var);
        wt2 b58 = oq1.b();
        b58.o("story_weather_preload");
        b58.t("storyWeatherPreload");
        b58.d = true;
        this.N2 = b58.u(cl2Var);
        wt2 b59 = oq1.b();
        b59.o("stars_gifts_enabled");
        b59.t("starsGiftsEnabled");
        b59.d = true;
        this.O2 = b59.u(cl2Var);
        wt2 b60 = oq1.b();
        b60.o("stargifts_blocked");
        b60.t("stargiftsBlocked");
        b60.d = true;
        this.P2 = b60.u(cl2Var);
        iu2 c14 = eu2.c();
        c14.o("stars_paid_reaction_amount_max");
        c14.t("starsPaidReactionAmountMax");
        c14.d = 10000L;
        this.Q2 = c14.u(cl2Var);
        iu2 c15 = eu2.c();
        c15.o("stars_subscription_amount_max");
        c15.t("starsSubscriptionAmountMax");
        c15.d = 2500L;
        this.R2 = c15.u(cl2Var);
        wt2 b61 = oq1.b();
        b61.o("sponsored_links_inapp_allow");
        b61.t("sponsoredLinksInappAllow");
        this.S2 = b61.u(cl2Var);
        wt2 b62 = oq1.b();
        b62.o("starref_program_allowed");
        b62.t("starrefProgramAllowed");
        this.T2 = b62.u(cl2Var);
        wt2 b63 = oq1.b();
        b63.o("starref_connect_allowed");
        b63.t("starrefConnectAllowed");
        this.U2 = b63.u(cl2Var);
        this.V2 = nu8.l("starref_min_commission_permille", "starrefMinCommissionPermille", 1, cl2Var);
        this.W2 = nu8.l("starref_max_commission_permille", "starrefMaxCommissionPermille", 400, cl2Var);
        this.X2 = nu8.l("bot_verification_description_length_limit", "botVerificationDescriptionLengthLimit", 70, cl2Var);
        wt2 b64 = oq1.b();
        b64.o("call_requests_disabled");
        b64.t("callRequestsDisabled");
        this.Y2 = b64.u(cl2Var);
        this.Z2 = nu8.l("todo_title_length_max", "todoTitleLengthMax", 32, cl2Var);
        this.a3 = nu8.l("todo_item_length_max", "todoItemLengthMax", 64, cl2Var);
        ku2 f19 = eu2.f();
        f19.o("translations_manual_enabled");
        f19.t("translationsManualEnabled");
        f19.d = "enabled";
        this.b3 = f19.w(cl2Var);
        ku2 f20 = eu2.f();
        f20.o("translations_auto_enabled");
        f20.t("translationsAutoEnabled");
        f20.d = "enabled";
        this.c3 = f20.w(cl2Var);
        this.d3 = nu8.l("stars_groupcall_message_amount_max", "starsGroupcallMessageAmountMax", 10000, cl2Var);
        iu2 c16 = eu2.c();
        c16.o("ton_stakedice_stake_amount_min");
        c16.t("tonStakeddiceStakeAmountMin");
        c16.d = 100000000L;
        this.e3 = c16.u(cl2Var);
        iu2 c17 = eu2.c();
        c17.o("ton_stakedice_stake_amount_max");
        c17.t("tonStakeddiceStakeAmountMax");
        c17.d = 50000000000L;
        this.f3 = c17.u(cl2Var);
        wt2 b65 = oq1.b();
        b65.o("stars_purchase_blocked");
        b65.t("starsLocked");
        b65.d = true;
        b65.n();
        this.g3 = b65.u(cl2Var);
        ku2 f21 = eu2.f();
        f21.o("verify_age_bot_username");
        f21.t("verifyAgeBotUsername");
        f21.n();
        this.h3 = f21.w(cl2Var);
        ku2 f22 = eu2.f();
        f22.o("verify_age_country");
        f22.t("verifyAgeCountry");
        f22.d = "GB";
        f22.n();
        this.i3 = f22.w(cl2Var);
        wt2 b66 = oq1.b();
        b66.o("getfile_experimental_params");
        b66.t("getfileExperimentalParams");
        b66.n();
        this.j3 = b66.u(cl2Var);
        wt2 b67 = oq1.b();
        b67.o("smsjobs_sticky_notification_enabled");
        b67.t("smsjobsStickyNotificationEnabled");
        b67.n();
        b67.u(cl2Var);
        wt2 b68 = oq1.b();
        b68.o("video_ignore_alt_documents");
        b68.t("videoIgnoreAltDocuments");
        b68.n();
        this.k3 = b68.u(cl2Var);
        wt2 b69 = oq1.b();
        b69.o("channel_revenue_withdrawal_enabled");
        b69.t("channelRevenueWithdrawalEnabled");
        b69.n();
        this.l3 = b69.u(cl2Var);
        wt2 b70 = oq1.b();
        b70.o("show_annual_per_month");
        b70.t("showAnnualPerMonth");
        b70.n();
        this.m3 = b70.u(cl2Var);
        wt2 b71 = oq1.b();
        b71.o("can_edit_factcheck");
        b71.t("canEditFactcheck");
        b71.n();
        this.n3 = b71.u(cl2Var);
        fu2 b72 = eu2.b();
        b72.o("factcheck_length_limit");
        b72.t("factcheckLengthLimit");
        b72.w(1024);
        b72.n();
        this.o3 = b72.v(cl2Var);
        iu2 c18 = eu2.c();
        c18.o("freeze_since_date");
        c18.t("freezeSinceDate");
        c18.n();
        this.p3 = c18.u(cl2Var);
        iu2 c19 = eu2.c();
        c19.o("freeze_until_date");
        c19.t("freezeUntilDate");
        c19.n();
        this.q3 = c19.u(cl2Var);
        ku2 f23 = eu2.f();
        f23.o("freeze_appeal_url");
        f23.t("freezeAppealUrl");
        f23.d = "t.me/spambot";
        f23.n();
        this.r3 = f23.w(cl2Var);
        wt2 b73 = oq1.b();
        b73.o("premium_purchase_blocked");
        b73.t("premiumLocked");
        this.s3 = b73.u(cl2Var);
        cu2 d2 = oq1.d();
        d2.o("emojies_animated_zoom");
        d2.t("animatedEmojisZoom");
        d2.d = 0.625f;
        this.t3 = d2.u(cl2Var);
        iu2 c20 = eu2.c();
        c20.o("stories_changelog_user_id");
        c20.d = 777000L;
        this.u3 = c20.u(cl2Var);
        nu2 e9 = eu2.e();
        e9.o("stories_stealth_future_period");
        e9.t("storiesStealthFuturePeriodSec");
        e9.f = timeUnit;
        e9.v(1500L);
        this.v3 = e9.u(cl2Var);
        nu2 e10 = eu2.e();
        e10.o("stories_stealth_past_period");
        e10.t("storiesStealthPastPeriodSec");
        e10.f = timeUnit;
        e10.v(300L);
        e10.u(cl2Var);
        nu2 e11 = eu2.e();
        e11.o("stories_stealth_cooldown_period");
        e11.t("storiesStealthCooldownPeriodSec");
        e11.f = timeUnit;
        e11.v(3600L);
        this.w3 = e11.u(cl2Var);
        this.x3 = nu8.l("large_queue_max_active_operations_count", "largeQueueMaxActiveOperations", 2, cl2Var);
        this.y3 = nu8.l("small_queue_max_active_operations_count", "smallQueueMaxActiveOperations", 5, cl2Var);
        fu2 b74 = eu2.b();
        b74.o("channels_public_limit_default");
        b74.w(10);
        this.z3 = b74.v(cl2Var);
        nu2 e12 = eu2.e();
        e12.o("authorization_autoconfirm_period");
        e12.t("authorizationAutoconfirmPeriodSec");
        e12.f = timeUnit;
        e12.v(604800L);
        this.A3 = e12.u(cl2Var);
        fu2 b75 = eu2.b();
        b75.o("reactions_uniq_max");
        b75.w(11);
        this.B3 = b75.v(cl2Var);
        wt2 b76 = oq1.b();
        b76.o("android_collect_device_stats");
        b76.n();
        this.C3 = b76.u(cl2Var);
        this.D3 = nu8.l("channels_limit_default", "channelsLimitDefault", 500, cl2Var);
        fu2 b77 = eu2.b();
        b77.o("channels_limit_premium");
        b77.t("channelsLimitPremium");
        final byte b78 = 0;
        b77.e = new IntSupplier(this) { // from class: qs
            public final /* synthetic */ ss b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b79 = b78;
                ss ssVar = this.b;
                switch (b79) {
                    case 0:
                        f24 = ssVar.D3.f();
                        break;
                    case 1:
                        f24 = ssVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.E3 = b77.v(cl2Var);
        this.F3 = nu8.l("upload_max_fileparts_default", "uploadMaxFileParts", 4000, cl2Var);
        fu2 b79 = eu2.b();
        b79.o("upload_max_fileparts_premium");
        b79.t("uploadMaxFilePartsPremium");
        b79.e = new IntSupplier(this) { // from class: qs
            public final /* synthetic */ ss b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b792 = b;
                ss ssVar = this.b;
                switch (b792) {
                    case 0:
                        f24 = ssVar.D3.f();
                        break;
                    case 1:
                        f24 = ssVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.G3 = b79.v(cl2Var);
        zt2 c21 = oq1.c();
        c21.o("upload_premium_speedup_upload");
        c21.d = 10.0d;
        c21.v(0.01d);
        this.H3 = c21.u(cl2Var);
        zt2 c22 = oq1.c();
        c22.o("upload_premium_speedup_download");
        c22.d = 10.0d;
        c22.v(0.01d);
        this.I3 = c22.u(cl2Var);
        zt2 c23 = oq1.c();
        c23.o("stars_usd_sell_rate_x1000");
        c23.d = 2000.0d;
        c23.v(0.001d);
        this.J3 = c23.u(cl2Var);
        zt2 c24 = oq1.c();
        c24.o("stars_usd_withdraw_rate_x1000");
        c24.d = 1200.0d;
        c24.v(0.001d);
        this.K3 = c24.u(cl2Var);
        fu2 b80 = eu2.b();
        b80.o("chatlist_invites_limit_premium");
        b80.t("chatlistInvitesLimitPremium");
        final byte b81 = 2;
        b80.e = new IntSupplier(this) { // from class: qs
            public final /* synthetic */ ss b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b792 = b81;
                ss ssVar = this.b;
                switch (b792) {
                    case 0:
                        f24 = ssVar.D3.f();
                        break;
                    case 1:
                        f24 = ssVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.L3 = b80.v(cl2Var);
        fu2 b82 = eu2.b();
        b82.o("chatlists_joined_limit_premium");
        b82.t("chatlistJoinedLimitPremium");
        final byte b83 = 3;
        b82.e = new IntSupplier(this) { // from class: qs
            public final /* synthetic */ ss b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b792 = b83;
                ss ssVar = this.b;
                switch (b792) {
                    case 0:
                        f24 = ssVar.D3.f();
                        break;
                    case 1:
                        f24 = ssVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.M3 = b82.v(cl2Var);
        nu2 e13 = eu2.e();
        e13.o("stargifts_convert_period_max");
        e13.f = timeUnit;
        e13.e = new LongSupplier() { // from class: rs
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return ConnectionsManager.getInstance(ss.this.b).isTestBackend() ? 300L : 7776000L;
            }
        };
        this.N3 = e13.u(cl2Var);
        fu2 b84 = eu2.b();
        b84.o("conference_call_size_limit");
        b84.t("conferenceCallSizeLimit");
        final byte b85 = 4;
        b84.e = new IntSupplier(this) { // from class: qs
            public final /* synthetic */ ss b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b792 = b85;
                ss ssVar = this.b;
                switch (b792) {
                    case 0:
                        f24 = ssVar.D3.f();
                        break;
                    case 1:
                        f24 = ssVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.O3 = b84.v(cl2Var);
        fu2 b86 = eu2.b();
        b86.o("todo_items_max");
        b86.t("todoItemsMax");
        b86.e = new IntSupplier(this) { // from class: qs
            public final /* synthetic */ ss b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b792 = b2;
                ss ssVar = this.b;
                switch (b792) {
                    case 0:
                        f24 = ssVar.D3.f();
                        break;
                    case 1:
                        f24 = ssVar.F3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ssVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.P3 = b86.v(cl2Var);
        wt2 b87 = oq1.b();
        b87.o("keep_alive_service");
        b87.t("keepAliveService");
        this.Q3 = b87.u(cl2Var);
        wt2 b88 = oq1.b();
        b88.o("background_connection");
        b88.t("backgroundConnection");
        this.R3 = b88.u(cl2Var);
        ku2 g4 = eu2.g();
        g4.o("premium_playmarket_direct_currency_list");
        g4.t("directPaymentsCurrency");
        this.S3 = g4.v(cl2Var);
        ku2 g5 = eu2.g();
        g5.o("url_auth_domains");
        g5.t("authDomains");
        this.T3 = g5.v(cl2Var);
        ku2 g6 = eu2.g();
        g6.o("autologin_domains");
        g6.t("autologinDomains");
        this.U3 = g6.v(cl2Var);
        ku2 g7 = eu2.g();
        g7.o("export_regex");
        g7.t("exportUri2");
        g7.d = new HashSet(Arrays.asList("content://(\\d+@)?com\\.whatsapp\\.provider\\.media/export_chat/", "content://(\\d+@)?com\\.whatsapp\\.w4b\\.provider\\.media/export_chat/", "content://jp\\.naver\\.line\\.android\\.line\\.common\\.FileProvider/export-chat/", ".*WhatsApp.*\\.txt$", ".*WhatsApp.*\\.zip$"));
        this.V3 = g7.v(cl2Var);
        ku2 g8 = eu2.g();
        g8.o("export_group_urls");
        g8.t("exportGroupUri");
        g8.d = Collections.singleton("@g.us/");
        this.W3 = g8.v(cl2Var);
        ku2 g9 = eu2.g();
        g9.o("export_private_urls");
        g9.t("exportPrivateUri");
        g9.d = Collections.singleton("@s.whatsapp.net/");
        this.X3 = g9.v(cl2Var);
        this.b = i;
    }

    public static String c(lu2 lu2Var) {
        String str = (String) lu2Var.g;
        return ("visible".equals(str) || "hidden".equals(str)) ? str : "default";
    }

    public final boolean a(SharedPreferences.Editor editor, ucc uccVar) {
        cl2 cl2Var = this.a;
        HashMap hashMap = (HashMap) cl2Var.b;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = uccVar.value.size();
        for (int i = 0; i < size; i++) {
            occ occVar = uccVar.value.get(i);
            bu2 bu2Var = (bu2) hashMap.get(occVar.key);
            if (bu2Var != null && occVar.value != null) {
                hashSet.add(bu2Var);
                if (bu2Var.b(editor, occVar.value) && !arrayList.contains(bu2Var)) {
                    arrayList.add(bu2Var);
                }
            }
        }
        for (bu2 bu2Var2 : hashMap.values()) {
            if (!hashSet.contains(bu2Var2) && bu2Var2.c(editor)) {
                arrayList.add(bu2Var2);
            }
        }
        ((ArrayList) cl2Var.d).addAll(arrayList);
        return !arrayList.isEmpty();
    }

    public final void b() {
        cl2 cl2Var = this.a;
        cl2Var.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) cl2Var.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            linkedHashSet.addAll(((bu2) arrayList.get(i)).c);
        }
        arrayList.clear();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
