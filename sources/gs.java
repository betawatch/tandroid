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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gs {
    public static final String[] V3 = {"stories_stealth_future_period", "stories_stealth_past_period", "stories_stealth_cooldown_period", "authorization_autoconfirm_period"};
    public final iu2 A;
    public final zu2 A0;
    public final qu2 A1;
    public final qu2 A2;
    public final qu2 A3;
    public final iu2 B;
    public final iu2 B0;
    public final qu2 B1;
    public final qu2 B2;
    public final qu2 B3;
    public final iu2 C;
    public final iu2 C0;
    public final qu2 C1;
    public final iu2 C2;
    public final qu2 C3;
    public final iu2 D;
    public final tu2 D0;
    public final qu2 D1;
    public final yu2 D2;
    public final qu2 D3;
    public final zu2 E;
    public final zu2 E0;
    public final qu2 E1;
    public final qu2 E2;
    public final lu2 E3;
    public final qu2 F;
    public final iu2 F0;
    public final qu2 F1;
    public final tu2 F2;
    public final lu2 F3;
    public final qu2 G;
    public final vu2 G0;
    public final qu2 G1;
    public final tu2 G2;
    public final lu2 G3;
    public final qu2 H;
    public final iu2 H0;
    public final qu2 H1;
    public final qu2 H2;
    public final lu2 H3;
    public final cv2 I;
    public final qu2 I0;
    public final qu2 I1;
    public final yu2 I2;
    public final qu2 I3;
    public final cv2 J;
    public final iu2 J0;
    public final qu2 J1;
    public final yu2 J2;
    public final qu2 J3;
    public final qu2 K;
    public final iu2 K0;
    public final qu2 K1;
    public final iu2 K2;
    public final cv2 K3;
    public final qu2 L;
    public final tu2 L0;
    public final qu2 L1;
    public final iu2 L2;
    public final qu2 L3;
    public final qu2 M;
    public final tu2 M0;
    public final qu2 M1;
    public final iu2 M2;
    public final qu2 M3;
    public final iu2 N;
    public final tu2 N0;
    public final qu2 N1;
    public final tu2 N2;
    public final iu2 N3;
    public final yu2 O;
    public final tu2 O0;
    public final qu2 O1;
    public final tu2 O2;
    public final iu2 O3;
    public final yu2 P;
    public final tu2 P0;
    public final qu2 P1;
    public final iu2 P2;
    public final zu2 P3;
    public final qu2 Q;
    public final iu2 Q0;
    public final qu2 Q1;
    public final iu2 Q2;
    public final zu2 Q3;
    public final iu2 R;
    public final iu2 R0;
    public final qu2 R1;
    public final iu2 R2;
    public final zu2 R3;
    public final iu2 S;
    public final iu2 S0;
    public final qu2 S1;
    public final qu2 S2;
    public final zu2 S3;
    public final iu2 T;
    public final yu2 T0;
    public final qu2 T1;
    public final qu2 T2;
    public final zu2 T3;
    public final iu2 U;
    public final qu2 U0;
    public final iu2 U1;
    public final qu2 U2;
    public final zu2 U3;
    public final cv2 V;
    public final yu2 V0;
    public final yu2 V1;
    public final iu2 V2;
    public final cv2 W;
    public final iu2 W0;
    public final tu2 W1;
    public final qu2 W2;
    public final yu2 X;
    public final yu2 X0;
    public final qu2 X1;
    public final qu2 X2;
    public final qu2 Y;
    public final iu2 Y0;
    public final qu2 Y1;
    public final yu2 Y2;
    public final qu2 Z;
    public final iu2 Z0;
    public final iu2 Z1;
    public final yu2 Z2;
    public final wu2 a;
    public final qu2 a0;
    public final iu2 a1;
    public final iu2 a2;
    public final qu2 a3;
    public final int b;
    public final qu2 b0;
    public final qu2 b1;
    public final yu2 b2;
    public final tu2 b3;
    public final qu2 c;
    public final cv2 c0;
    public final qu2 c1;
    public final qu2 c2;
    public final tu2 c3;
    public final qu2 d;
    public final qu2 d0;
    public final qu2 d1;
    public final iu2 d2;
    public final iu2 d3;
    public final qu2 e;
    public final qu2 e0;
    public final qu2 e1;
    public final qu2 e2;
    public final yu2 e3;
    public final qu2 f;
    public final qu2 f0;
    public final iu2 f1;
    public final qu2 f2;
    public final yu2 f3;
    public final qu2 g;
    public final yu2 g0;
    public final qu2 g1;
    public final qu2 g2;
    public final iu2 g3;
    public final cv2 h;
    public final qu2 h0;
    public final qu2 h1;
    public final qu2 h2;
    public final iu2 h3;
    public final cv2 i;
    public final qu2 i0;
    public final qu2 i1;
    public final qu2 i2;
    public final iu2 i3;
    public final cv2 j;
    public final qu2 j0;
    public final qu2 j1;
    public final qu2 j2;
    public final iu2 j3;
    public final lu2 k;
    public final qu2 k0;
    public final qu2 k1;
    public final qu2 k2;
    public final iu2 k3;
    public final iu2 l;
    public final qu2 l0;
    public final qu2 l1;
    public final qu2 l2;
    public final qu2 l3;
    public final qu2 m;
    public final iu2 m0;
    public final qu2 m1;
    public final qu2 m2;
    public final tu2 m3;
    public final qu2 n;
    public final qu2 n0;
    public final qu2 n1;
    public final qu2 n2;
    public final tu2 n3;
    public final qu2 o;
    public final qu2 o0;
    public final qu2 o1;
    public final qu2 o2;
    public final yu2 o3;
    public final qu2 p;
    public final qu2 p0;
    public final qu2 p1;
    public final qu2 p2;
    public final iu2 p3;
    public final tu2 q;
    public final qu2 q0;
    public final qu2 q1;
    public final qu2 q2;
    public final ou2 q3;
    public final tu2 r;
    public final qu2 r0;
    public final qu2 r1;
    public final qu2 r2;
    public final tu2 r3;
    public final iu2 s;
    public final yu2 s0;
    public final qu2 s1;
    public final qu2 s2;
    public final cv2 s3;
    public final iu2 t;
    public final yu2 t0;
    public final qu2 t1;
    public final qu2 t2;
    public final cv2 t3;
    public final yu2 u;
    public final yu2 u0;
    public final qu2 u1;
    public final qu2 u2;
    public final qu2 u3;
    public final yu2 v;
    public final qu2 v0;
    public final qu2 v1;
    public final qu2 v2;
    public final qu2 v3;
    public final qu2 w;
    public final qu2 w0;
    public final qu2 w1;
    public final qu2 w2;
    public final qu2 w3;
    public final iu2 x;
    public final qu2 x0;
    public final qu2 x1;
    public final qu2 x2;
    public final cv2 x3;
    public final iu2 y;
    public final qu2 y0;
    public final qu2 y1;
    public final qu2 y2;
    public final qu2 y3;
    public final qu2 z;
    public final iu2 z0;
    public final qu2 z1;
    public final qu2 z2;
    public final iu2 z3;

    /* JADX WARN: Type inference failed for: r3v25, types: [fs] */
    public gs(int i) {
        wu2 wu2Var = new wu2();
        this.a = wu2Var;
        this.c = vu8.k("stars_paid_messages_channel_amount_default", 10, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.d = vu8.k("stars_suggested_post_commission_permille", 850, 0, 1000, wu2Var);
        this.e = vu8.k("stars_suggested_post_amount_min", 5, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.f = vu8.k("stars_suggested_post_amount_max", 100000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.g = vu8.k("ton_suggested_post_commission_permille", 850, 0, 1000, wu2Var);
        bv2 c = xu2.c();
        c.o("stars_suggested_post_age_min");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c.f = timeUnit;
        c.v(86400L);
        this.h = c.u(wu2Var);
        bv2 c2 = xu2.c();
        c2.o("stars_suggested_post_future_min");
        c2.f = timeUnit;
        c2.v(300L);
        this.i = c2.u(wu2Var);
        bv2 c3 = xu2.c();
        c3.o("stars_suggested_post_future_max");
        c3.f = timeUnit;
        c3.v(2678400L);
        this.j = c3.u(wu2Var);
        ku2 c4 = xr1.c();
        c4.o("ton_usd_rate");
        c4.d = 3.0d;
        c4.w();
        this.k = c4.u(wu2Var);
        uu2 b = xu2.b();
        b.o("stars_rating_learnmore_url");
        b.d = "https://telegram.org/blog/telegram-stars";
        b.v(wu2Var);
        hu2 b2 = xr1.b();
        b2.o("need_age_video_verification");
        this.l = b2.u(wu2Var);
        this.m = vu8.k("stars_stargift_resale_commission_permille", 800, 0, 1000, wu2Var);
        this.n = vu8.k("ton_stargift_resale_commission_permille", 800, 0, 1000, wu2Var);
        this.o = vu8.k("stars_stargift_resale_amount_min", xw7.I1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.p = vu8.k("stars_stargift_resale_amount_max", 35000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        su2 f = xr1.f();
        f.o("ton_stargift_resale_amount_min");
        f.d = 10000000L;
        f.v();
        this.q = f.u(wu2Var);
        su2 f2 = xr1.f();
        f2.o("ton_stargift_resale_amount_max");
        f2.d = 10000000000000L;
        f2.v();
        this.r = f2.u(wu2Var);
        hu2 b3 = xr1.b();
        b3.o("stargifts_fragment_resale_enabled");
        b3.n();
        this.s = b3.u(wu2Var);
        hu2 b4 = xr1.b();
        b4.o("stargifts_fixed_sale_enabled");
        b4.n();
        this.t = b4.u(wu2Var);
        uu2 b5 = xu2.b();
        b5.o("stargifts_stars_resale");
        b5.d = "default";
        b5.n();
        this.u = b5.v(wu2Var);
        uu2 b6 = xu2.b();
        b6.o("stargifts_ton_resale");
        b6.d = "default";
        b6.n();
        this.v = b6.v(wu2Var);
        final byte b7 = 1;
        this.w = vu8.k("stargifts_merged_resale_collections_limit", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        hu2 b8 = xr1.b();
        b8.o("stars_resale_ton_topup_enabled");
        b8.n();
        this.x = b8.u(wu2Var);
        hu2 b9 = xr1.b();
        b9.o("stargifts_craft_minted_first_source");
        this.y = b9.u(wu2Var);
        pu2 e = xr1.e();
        e.o("map_version");
        e.w(0);
        e.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e.n();
        this.z = e.v(wu2Var);
        hu2 b10 = xr1.b();
        b10.o("android_mtproto_engine");
        b10.d = true;
        b10.n();
        this.A = b10.u(wu2Var);
        hu2 b11 = xr1.b();
        b11.o("sim_bind_diagnostics");
        b11.n();
        this.B = b11.u(wu2Var);
        hu2 b12 = xr1.b();
        b12.o("sim_bind_enabled");
        b12.n();
        this.C = b12.u(wu2Var);
        hu2 b13 = xr1.b();
        b13.o("sim_bind_native");
        b13.n();
        this.D = b13.u(wu2Var);
        uu2 d = xu2.d();
        d.o("sim_bind_phone_prefixes");
        d.n();
        this.E = d.w(wu2Var);
        pu2 e2 = xr1.e();
        e2.o("sim_bind_prompt_interval");
        e2.w(86400);
        e2.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e2.n();
        this.F = e2.v(wu2Var);
        this.G = vu8.k("stargifts_collections_limit", 100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        pu2 e3 = xr1.e();
        e3.o("stargifts_collection_gifts_limit");
        e3.w(100);
        e3.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e3.v(wu2Var);
        pu2 e4 = xr1.e();
        e4.o("stories_albums_limit");
        e4.w(100);
        e4.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.H = e4.v(wu2Var);
        pu2 e5 = xr1.e();
        e5.o("stories_album_stories_limit");
        e5.w(100);
        e5.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e5.v(wu2Var);
        bv2 c5 = xu2.c();
        c5.o("message_typing_draft_ttl");
        c5.f = timeUnit;
        c5.v(30L);
        this.I = c5.u(wu2Var);
        bv2 c6 = xu2.c();
        c6.o("group_call_message_ttl");
        c6.f = timeUnit;
        c6.v(10L);
        this.J = c6.u(wu2Var);
        this.K = vu8.k("group_call_message_length_limit", 128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.L = vu8.k("contact_note_length_limit", 128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.M = vu8.k("passkeys_account_passkeys_max", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        hu2 b14 = xr1.b();
        b14.o("settings_display_passkeys");
        boolean z = l21.a;
        b14.d = true;
        this.N = b14.u(wu2Var);
        uu2 b15 = xu2.b();
        b15.o("android_call_audio_device");
        b15.d = CallAudioDevice.NAME_JAVA;
        this.O = b15.v(wu2Var);
        uu2 b16 = xu2.b();
        b16.o("android_group_call_engine");
        b16.d = GroupCallEngine.NAME_REFERENCE;
        this.P = b16.v(wu2Var);
        pu2 e6 = xr1.e();
        e6.o("group_call_dred_loss");
        e6.w(25);
        e6.x(0, 100);
        e6.u();
        e6.n();
        this.Q = e6.v(wu2Var);
        hu2 b17 = xr1.b();
        b17.o("android_killswitch_disable_group_call_dred_receive");
        b17.n();
        this.R = b17.u(wu2Var);
        hu2 b18 = xr1.b();
        b18.o("android_killswitch_disable_call_dred");
        b18.n();
        this.S = b18.u(wu2Var);
        hu2 b19 = xr1.b();
        b19.o("android_disable_blur_in_light_theme");
        this.T = b19.u(wu2Var);
        hu2 b20 = xr1.b();
        b20.o("android_disable_blur_in_dark_theme");
        this.U = b20.u(wu2Var);
        bv2 c7 = xu2.c();
        c7.o("no_forwards_request_expire_period");
        c7.f = timeUnit;
        c7.v(86400L);
        this.V = c7.u(wu2Var);
        bv2 c8 = xu2.c();
        c8.o("poll_close_period_max");
        c8.f = timeUnit;
        c8.v(2592000L);
        this.W = c8.u(wu2Var);
        uu2 b21 = xu2.b();
        b21.o("music_search_username");
        this.X = b21.v(wu2Var);
        this.Y = vu8.k("poll_answers_max", 12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.Z = vu8.k("poll_countries_max", 12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.a0 = vu8.k("poll_answer_length_max", 100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        pu2 e7 = xr1.e();
        e7.o("poll_question_length_max");
        e7.w(xw7.d4);
        e7.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e7.v(wu2Var);
        pu2 e8 = xr1.e();
        e8.o("poll_solution_length_max");
        e8.w(xw7.d3);
        e8.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e8.v(wu2Var);
        pu2 e9 = xr1.e();
        e9.o("poll_caption_length_max");
        e9.w(xw7.W4);
        e9.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.b0 = e9.v(wu2Var);
        bv2 c9 = xu2.c();
        c9.o("poll_answer_delete_period");
        c9.f = timeUnit;
        c9.v(300L);
        this.c0 = c9.u(wu2Var);
        this.d0 = vu8.k("bots_create_limit_default", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.e0 = vu8.k("bots_create_limit_premium", 40, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.f0 = vu8.k("bot_additional_usernames_limit", 2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        uu2 b22 = xu2.b();
        b22.o("phone_country_iso2");
        b22.d = "en";
        this.g0 = b22.v(wu2Var);
        this.h0 = vu8.k("aicompose_tone_examples_num", 3, 1, 10, wu2Var);
        this.i0 = vu8.k("aicompose_tone_title_length_max", 12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.j0 = vu8.k("aicompose_tone_prompt_length_max", 1024, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.k0 = vu8.k("aicompose_tone_saved_limit_default", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.l0 = vu8.k("aicompose_tone_saved_limit_premium", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        hu2 b23 = xr1.b();
        b23.o("message_primary_edited_date");
        this.m0 = b23.u(wu2Var);
        this.n0 = vu8.k("rich_message_length_limit", 32768, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.o0 = vu8.k("rich_message_max_blocks", 500, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.p0 = vu8.k("rich_message_max_depth", 16, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.q0 = vu8.k("rich_message_max_media", 50, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.r0 = vu8.k("rich_message_max_table_cols", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        uu2 b24 = xu2.b();
        b24.o("rich_message_posting");
        b24.d = "premium";
        this.s0 = b24.v(wu2Var);
        uu2 b25 = xu2.b();
        b25.o("speech_to_text");
        b25.d = "enabled";
        this.t0 = b25.v(wu2Var);
        uu2 b26 = xu2.b();
        b26.o("news_feed");
        b26.d = "premium";
        this.u0 = b26.v(wu2Var);
        pu2 e10 = xr1.e();
        e10.o("community_peers_limit");
        e10.w(100);
        e10.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e10.v(wu2Var);
        pu2 e11 = xr1.e();
        e11.o("community_bot_peers_limit");
        e11.w(100);
        e11.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        e11.v(wu2Var);
        pu2 e12 = xr1.e();
        e12.o("message_length_limit_default");
        e12.w(TLObject.FLAG_12);
        e12.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.v0 = e12.v(wu2Var);
        this.w0 = vu8.k("message_length_limit_premium", TLObject.FLAG_13, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.x0 = vu8.k("quick_reply_messages_limit", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        this.y0 = vu8.k("ephemeral_welcome_messages_max", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, wu2Var);
        hu2 b27 = xr1.b();
        b27.o("stars_spend_topup_invoice_disabled");
        this.z0 = b27.u(wu2Var);
        uu2 d2 = xu2.d();
        d2.o("bot_allowed_suffixes");
        d2.d = Collections.singleton("bot");
        this.A0 = d2.w(wu2Var);
        hu2 b28 = xr1.b();
        b28.o("wallet_available");
        b28.d = true;
        b28.n();
        this.B0 = b28.u(wu2Var);
        hu2 b29 = xr1.b();
        b29.o("wallet_paid_message_recipient_message_amount_check");
        b29.d = true;
        this.C0 = b29.u(wu2Var);
        su2 f3 = xr1.f();
        f3.o("wallet_transfer_min_nanos");
        f3.d = 100000000L;
        f3.v();
        this.D0 = f3.u(wu2Var);
        su2 f4 = xr1.f();
        f4.o("wallet_gasless_min_nanos");
        f4.d = 100000000L;
        f4.v();
        f4.u(wu2Var);
        uu2 d3 = xu2.d();
        d3.o("wallet_card_bg_gifts");
        this.E0 = d3.w(wu2Var);
        hu2 b30 = xr1.b();
        b30.o("wallet_staking");
        b30.n();
        this.F0 = b30.u(wu2Var);
        uu2 g = xr1.g();
        g.o("agent_bot_ids");
        this.G0 = g.u(wu2Var);
        hu2 b31 = xr1.b();
        b31.o("widgets_disabled");
        this.H0 = b31.u(wu2Var);
        this.I0 = vu8.k("widgets_processes", 6, 1, 8, wu2Var);
        hu2 b32 = xr1.b();
        b32.o("android_download_improvement_killswitch");
        b32.n();
        this.J0 = b32.u(wu2Var);
        hu2 b33 = xr1.b();
        b33.o("pkpass_preview_disabled");
        this.K0 = b33.u(wu2Var);
        su2 f5 = xr1.f();
        f5.o("boosts_per_sent_gift");
        f5.d = 3L;
        this.L0 = f5.u(wu2Var);
        su2 f6 = xr1.f();
        f6.o("giveaway_boosts_per_premium");
        f6.d = 4L;
        this.M0 = f6.u(wu2Var);
        su2 f7 = xr1.f();
        f7.o("giveaway_period_max");
        f7.d = 7L;
        this.N0 = f7.u(wu2Var);
        su2 f8 = xr1.f();
        f8.o("giveaway_add_peers_max");
        f8.d = 10L;
        this.O0 = f8.u(wu2Var);
        su2 f9 = xr1.f();
        f9.o("giveaway_countries_max");
        f9.d = 10L;
        this.P0 = f9.u(wu2Var);
        hu2 b34 = xr1.b();
        b34.o("premium_gift_text_field_icon");
        b34.t("giftTextFieldIcon");
        this.Q0 = b34.u(wu2Var);
        hu2 b35 = xr1.b();
        b35.o("premium_gift_attach_menu_icon");
        b35.t("giftAttachMenuIcon");
        this.R0 = b35.u(wu2Var);
        hu2 b36 = xr1.b();
        b36.o("upload_markup_video");
        b36.t("uploadMarkupVideo");
        b36.d = true;
        this.S0 = b36.u(wu2Var);
        uu2 b37 = xu2.b();
        b37.o("premium_bot_username");
        b37.t("premiumBotUsername");
        this.T0 = b37.v(wu2Var);
        this.U0 = vu8.l("verify_age_min", "verifyAgeMin", 18, wu2Var);
        uu2 b38 = xu2.b();
        b38.o("premium_invoice_slug");
        b38.t("premiumInvoiceSlug");
        this.V0 = b38.v(wu2Var);
        hu2 b39 = xr1.b();
        b39.o("dialog_filters_enabled");
        b39.t("filtersEnabled");
        this.W0 = b39.u(wu2Var);
        uu2 b40 = xu2.b();
        b40.o("youtube_pip");
        b40.t("youtubePipType");
        b40.d = "disabled";
        this.X0 = b40.v(wu2Var);
        hu2 b41 = xr1.b();
        b41.o("qr_login_camera");
        b41.t("qrLoginCamera");
        b41.d = true;
        this.Y0 = b41.u(wu2Var);
        hu2 b42 = xr1.b();
        b42.o("save_gifs_with_stickers");
        b42.t("saveGifsWithStickers");
        this.Z0 = b42.u(wu2Var);
        hu2 b43 = xr1.b();
        b43.o("autoarchive_setting_available");
        b43.t("autoarchiveAvailable");
        this.a1 = b43.u(wu2Var);
        this.b1 = vu8.l("groupcall_video_participants_max", "groipCallVideoMaxParticipants", 30, wu2Var);
        this.c1 = vu8.l("chat_read_mark_size_threshold", "chatReadMarkSizeThreshold", 100, wu2Var);
        this.d1 = vu8.l("chat_read_mark_expire_period", "chatReadMarkExpirePeriod", 604800, wu2Var);
        this.e1 = vu8.l("pm_read_date_expire_period", "pmReadDateExpirePeriod", 604800, wu2Var);
        hu2 b44 = xr1.b();
        b44.o("stickers_emoji_suggest_only_api");
        b44.t("suggestStickersApiOnly");
        this.f1 = b44.u(wu2Var);
        this.g1 = vu8.l("ringtone_size_max", "ringtoneSizeMax", 102400, wu2Var);
        this.h1 = vu8.l("ringtone_duration_max", "ringtoneDurationMax", 5, wu2Var);
        this.i1 = vu8.l("saved_gifs_limit_default", "savedGifsLimitDefault", xw7.d3, wu2Var);
        this.j1 = vu8.l("saved_gifs_limit_premium", "savedGifsLimitPremium", 400, wu2Var);
        this.k1 = vu8.l("stickers_faved_limit_default", "stickersFavedLimitDefault", 5, wu2Var);
        this.l1 = vu8.l("stickers_faved_limit_premium", "stickersFavedLimitPremium", xw7.d3, wu2Var);
        this.m1 = vu8.l("pinned_dialogs_count_max_default", "maxPinnedDialogsCountDefault", 5, wu2Var);
        this.n1 = vu8.l("pinned_dialogs_count_max_premium", "maxPinnedDialogsCountPremium", 5, wu2Var);
        this.o1 = vu8.l("dialog_filters_limit_default", "dialogFiltersLimitDefault", 10, wu2Var);
        this.p1 = vu8.l("dialog_filters_limit_premium", "dialogFiltersLimitPremium", 20, wu2Var);
        this.q1 = vu8.l("dialog_filters_chats_limit_default", "dialogFiltersChatsLimitDefault", 100, wu2Var);
        this.r1 = vu8.l("dialog_filters_chats_limit_premium", "dialogFiltersChatsLimitPremium", xw7.d3, wu2Var);
        this.s1 = vu8.l("dialog_filters_pinned_limit_default", "dialogFiltersPinnedLimitDefault", 5, wu2Var);
        this.t1 = vu8.l("dialog_filters_pinned_limit_premium", "dialogFiltersPinnedLimitPremium", 10, wu2Var);
        this.u1 = vu8.l("channels_public_limit_premium", "publicLinksLimitPremium", 20, wu2Var);
        this.v1 = vu8.l("caption_length_limit_default", "captionLengthLimitDefault", 1024, wu2Var);
        this.w1 = vu8.l("caption_length_limit_premium", "captionLengthLimitPremium", TLObject.FLAG_12, wu2Var);
        this.x1 = vu8.l("story_caption_length_limit_default", "storyCaptionLengthLimit", xw7.d3, wu2Var);
        this.y1 = vu8.l("story_caption_length_limit_premium", "storyCaptionLengthLimitPremium", 2048, wu2Var);
        this.z1 = vu8.l("about_length_limit_default", "aboutLengthLimitDefault", 70, wu2Var);
        this.A1 = vu8.l("about_length_limit_premium", "aboutLengthLimitPremium", xw7.V1, wu2Var);
        this.B1 = vu8.l("reactions_user_max_default", "reactionsUserMaxDefault", 1, wu2Var);
        this.C1 = vu8.l("reactions_user_max_premium", "reactionsUserMaxPremium", 3, wu2Var);
        pu2 e13 = xr1.e();
        e13.o("reactions_in_chat_max");
        e13.t("reactionsInChatMax");
        e13.w(3);
        e13.v(wu2Var);
        pu2 e14 = xr1.e();
        e14.o("forum_upgrade_participants_min");
        e14.t("forumUpgradeParticipantsMin");
        e14.w(xw7.d3);
        this.D1 = e14.v(wu2Var);
        this.E1 = vu8.l("topics_pinned_limit", "topicsPinnedLimit", 3, wu2Var);
        this.F1 = vu8.l("telegram_antispam_group_size_min", "telegramAntispamGroupSizeMin", 100, wu2Var);
        this.G1 = vu8.l("hidden_members_group_size_min", "hiddenMembersGroupSizeMin", 100, wu2Var);
        this.H1 = vu8.l("chatlist_update_period", "chatlistUpdatePeriod", 3600, wu2Var);
        pu2 e15 = xr1.e();
        e15.o("android_check_reset_langpack");
        e15.t("checkResetLangpack");
        this.I1 = e15.v(wu2Var);
        this.J1 = vu8.l("chatlist_invites_limit_default", "chatlistInvitesLimitDefault", 3, wu2Var);
        this.K1 = vu8.l("story_expiring_limit_default", "storyExpiringLimitDefault", 50, wu2Var);
        this.L1 = vu8.l("story_expiring_limit_premium", "storyExpiringLimitPremium", 100, wu2Var);
        this.M1 = vu8.l("stories_suggested_reactions_limit_default", "storiesSuggestedReactionsLimitDefault", 1, wu2Var);
        this.N1 = vu8.l("stories_suggested_reactions_limit_premium", "storiesSuggestedReactionsLimitPremium", 5, wu2Var);
        this.O1 = vu8.l("stories_sent_weekly_limit_default", "storiesSentWeeklyLimitDefault", 7, wu2Var);
        this.P1 = vu8.l("stories_sent_weekly_limit_premium", "storiesSentWeeklyLimitPremium", 70, wu2Var);
        this.Q1 = vu8.l("stories_sent_monthly_limit_default", "storiesSentMonthlyLimitDefault", 30, wu2Var);
        this.R1 = vu8.l("stories_sent_monthly_limit_premium", "storiesSentMonthlyLimitPremium", xw7.W4, wu2Var);
        this.S1 = vu8.l("chatlists_joined_limit_default", "chatlistJoinedLimitDefault", 2, wu2Var);
        this.T1 = vu8.l("stargifts_message_length_max", "stargiftsMessageLengthMax", xw7.d4, wu2Var);
        hu2 b45 = xr1.b();
        b45.o("bot_fullscreen_blur_disable");
        b45.t("disableBotFullscreenBlur");
        this.U1 = b45.u(wu2Var);
        uu2 b46 = xu2.b();
        b46.o("ton_blockchain_explorer_url");
        b46.t("tonBlockchainExplorerUrl");
        b46.d = "https://tonviewer.com/";
        this.V1 = b46.v(wu2Var);
        su2 f10 = xr1.f();
        f10.o("stars_paid_message_amount_max");
        f10.t("starsPaidMessageAmountMax");
        f10.d = 10000L;
        this.W1 = f10.u(wu2Var);
        this.X1 = vu8.l("stars_paid_message_commission_permille", "starsPaidMessageCommissionPermille", 850, wu2Var);
        this.Y1 = vu8.l("stargifts_pinned_to_top_limit", "stargiftsPinnedToTopLimit", 6, wu2Var);
        hu2 b47 = xr1.b();
        b47.o("stars_paid_messages_available");
        b47.t("starsPaidMessagesAvailable");
        b47.d = true;
        this.Z1 = b47.u(wu2Var);
        hu2 b48 = xr1.b();
        b48.o("enable_gifts_in_profile");
        b48.t("enableGiftsInProfile");
        b48.d = true;
        this.a2 = b48.u(wu2Var);
        uu2 b49 = xu2.b();
        b49.o("stories_entities");
        b49.t("storiesEntities");
        b49.d = "premium";
        this.b2 = b49.v(wu2Var);
        hu2 b50 = xr1.b();
        b50.o("stories_export_nopublic_link");
        b50.t("storiesExportNopublicLink");
        b50.u(wu2Var);
        pu2 e16 = xr1.e();
        e16.o("quote_length_max");
        e16.t("quoteLengthMax");
        e16.w(1024);
        this.c2 = e16.v(wu2Var);
        hu2 b51 = xr1.b();
        b51.o("giveaway_gifts_purchase_available");
        b51.t("giveawayGiftsPurchaseAvailable");
        this.d2 = b51.u(wu2Var);
        this.e2 = vu8.l("transcribe_audio_trial_duration_max", "transcribeAudioTrialDurationMax", xw7.W4, wu2Var);
        this.f2 = vu8.l("recommended_channels_limit_default", "recommendedChannelsLimitDefault", 10, wu2Var);
        this.g2 = vu8.l("recommended_channels_limit_premium", "recommendedChannelsLimitPremium", 100, wu2Var);
        this.h2 = vu8.l("boosts_channel_level_max", "boostsChannelLevelMax", 100, wu2Var);
        this.i2 = vu8.l("channel_restrict_sponsored_level_min", "channelRestrictSponsoredLevelMin", 30, wu2Var);
        this.j2 = vu8.l("channel_autotranslation_level_min", "channelAutotranslationLevelMin", 3, wu2Var);
        this.k2 = vu8.l("channel_bg_icon_level_min", "channelBgIconLevelMin", 1, wu2Var);
        this.l2 = vu8.l("channel_profile_bg_icon_level_min", "channelProfileIconLevelMin", 1, wu2Var);
        this.m2 = vu8.l("channel_emoji_status_level_min", "channelEmojiStatusLevelMin", 1, wu2Var);
        this.n2 = vu8.l("group_custom_wallpaper_level_min", "groupCustomWallpaperLevelMin", 1, wu2Var);
        this.o2 = vu8.l("group_transcribe_level_min", "groupTranscribeLevelMin", 1, wu2Var);
        this.p2 = vu8.l("quick_replies_limit", "quickRepliesLimit", 10, wu2Var);
        this.q2 = vu8.l("group_wallpaper_level_min", "groupWallpaperLevelMin", 1, wu2Var);
        this.r2 = vu8.l("group_emoji_status_level_min", "groupEmojiStatusLevelMin", 1, wu2Var);
        this.s2 = vu8.l("group_emoji_stickers_level_min", "groupEmojiStickersLevelMin", 1, wu2Var);
        this.t2 = vu8.l("group_profile_bg_icon_level_min", "groupProfileBgIconLevelMin", 1, wu2Var);
        this.u2 = vu8.l("channel_wallpaper_level_min", "channelWallpaperLevelMin", 1, wu2Var);
        this.v2 = vu8.l("channel_custom_wallpaper_level_min", "channelCustomWallpaperLevelMin", 1, wu2Var);
        final byte b52 = 4;
        this.w2 = vu8.l("saved_dialogs_pinned_limit_default", "savedDialogsPinnedLimitDefault", 4, wu2Var);
        this.x2 = vu8.l("saved_dialogs_pinned_limit_premium", "savedDialogsPinnedLimitPremium", 6, wu2Var);
        this.y2 = vu8.l("upload_premium_speedup_notify_period", "uploadPremiumSpeedupNotifyPeriod2", 3600, wu2Var);
        this.z2 = vu8.l("intro_title_length_limit", "introTitleLengthLimit", 32, wu2Var);
        this.A2 = vu8.l("intro_description_length_limit", "introDescriptionLengthLimit", 72, wu2Var);
        this.B2 = vu8.l("business_chat_links_limit", "businessChatLinksLimit", 100, wu2Var);
        hu2 b53 = xr1.b();
        b53.o("new_noncontact_peers_require_premium_without_ownpremium");
        b53.t("newNoncontactPeersRequirePremiumWithoutOwnpremium");
        this.C2 = b53.u(wu2Var);
        uu2 b54 = xu2.b();
        b54.o("premium_manage_subscription_url");
        b54.t("premiumManageSubscriptionUrl");
        a.t();
        b54.d = "https://play.google.com/store/account/subscriptions?sku=telegram_premium&package=org.telegram.messenger";
        this.D2 = b54.v(wu2Var);
        this.E2 = vu8.l("stories_pinned_to_top_count_max", "storiesPinnedToTopCountMax", 3, wu2Var);
        su2 f11 = xr1.f();
        f11.o("stars_revenue_withdrawal_min");
        f11.t("starsRevenueWithdrawalMin");
        f11.d = 1000L;
        this.F2 = f11.u(wu2Var);
        su2 f12 = xr1.f();
        f12.o("stars_paid_post_amount_max");
        f12.t("starsPaidPostAmountMax");
        f12.d = 10000L;
        this.G2 = f12.u(wu2Var);
        this.H2 = vu8.l("bot_preview_medias_max", "botPreviewMediasMax", 10, wu2Var);
        uu2 b55 = xu2.b();
        b55.o("ton_proxy_address");
        b55.t("tonProxyAddress");
        b55.d = "magic.org";
        this.I2 = b55.v(wu2Var);
        uu2 b56 = xu2.b();
        b56.o("weather_search_username");
        b56.t("weatherSearchUsername");
        b56.d = "izweatherbot";
        this.J2 = b56.v(wu2Var);
        hu2 b57 = xr1.b();
        b57.o("story_weather_preload");
        b57.t("storyWeatherPreload");
        b57.d = true;
        this.K2 = b57.u(wu2Var);
        hu2 b58 = xr1.b();
        b58.o("stars_gifts_enabled");
        b58.t("starsGiftsEnabled");
        b58.d = true;
        this.L2 = b58.u(wu2Var);
        hu2 b59 = xr1.b();
        b59.o("stargifts_blocked");
        b59.t("stargiftsBlocked");
        b59.d = true;
        this.M2 = b59.u(wu2Var);
        su2 f13 = xr1.f();
        f13.o("stars_paid_reaction_amount_max");
        f13.t("starsPaidReactionAmountMax");
        f13.d = 10000L;
        this.N2 = f13.u(wu2Var);
        su2 f14 = xr1.f();
        f14.o("stars_subscription_amount_max");
        f14.t("starsSubscriptionAmountMax");
        f14.d = 2500L;
        this.O2 = f14.u(wu2Var);
        hu2 b60 = xr1.b();
        b60.o("sponsored_links_inapp_allow");
        b60.t("sponsoredLinksInappAllow");
        this.P2 = b60.u(wu2Var);
        hu2 b61 = xr1.b();
        b61.o("starref_program_allowed");
        b61.t("starrefProgramAllowed");
        this.Q2 = b61.u(wu2Var);
        hu2 b62 = xr1.b();
        b62.o("starref_connect_allowed");
        b62.t("starrefConnectAllowed");
        this.R2 = b62.u(wu2Var);
        this.S2 = vu8.l("starref_min_commission_permille", "starrefMinCommissionPermille", 1, wu2Var);
        this.T2 = vu8.l("starref_max_commission_permille", "starrefMaxCommissionPermille", 400, wu2Var);
        this.U2 = vu8.l("bot_verification_description_length_limit", "botVerificationDescriptionLengthLimit", 70, wu2Var);
        hu2 b63 = xr1.b();
        b63.o("call_requests_disabled");
        b63.t("callRequestsDisabled");
        this.V2 = b63.u(wu2Var);
        this.W2 = vu8.l("todo_title_length_max", "todoTitleLengthMax", 32, wu2Var);
        this.X2 = vu8.l("todo_item_length_max", "todoItemLengthMax", 64, wu2Var);
        uu2 b64 = xu2.b();
        b64.o("translations_manual_enabled");
        b64.t("translationsManualEnabled");
        b64.d = "enabled";
        this.Y2 = b64.v(wu2Var);
        uu2 b65 = xu2.b();
        b65.o("translations_auto_enabled");
        b65.t("translationsAutoEnabled");
        b65.d = "enabled";
        this.Z2 = b65.v(wu2Var);
        this.a3 = vu8.l("stars_groupcall_message_amount_max", "starsGroupcallMessageAmountMax", 10000, wu2Var);
        su2 f15 = xr1.f();
        f15.o("ton_stakedice_stake_amount_min");
        f15.t("tonStakeddiceStakeAmountMin");
        f15.d = 100000000L;
        this.b3 = f15.u(wu2Var);
        su2 f16 = xr1.f();
        f16.o("ton_stakedice_stake_amount_max");
        f16.t("tonStakeddiceStakeAmountMax");
        f16.d = 50000000000L;
        this.c3 = f16.u(wu2Var);
        hu2 b66 = xr1.b();
        b66.o("stars_purchase_blocked");
        b66.t("starsLocked");
        b66.d = true;
        b66.n();
        this.d3 = b66.u(wu2Var);
        uu2 b67 = xu2.b();
        b67.o("verify_age_bot_username");
        b67.t("verifyAgeBotUsername");
        b67.n();
        this.e3 = b67.v(wu2Var);
        uu2 b68 = xu2.b();
        b68.o("verify_age_country");
        b68.t("verifyAgeCountry");
        b68.d = "GB";
        b68.n();
        this.f3 = b68.v(wu2Var);
        hu2 b69 = xr1.b();
        b69.o("getfile_experimental_params");
        b69.t("getfileExperimentalParams");
        b69.n();
        this.g3 = b69.u(wu2Var);
        hu2 b70 = xr1.b();
        b70.o("smsjobs_sticky_notification_enabled");
        b70.t("smsjobsStickyNotificationEnabled");
        b70.n();
        b70.u(wu2Var);
        hu2 b71 = xr1.b();
        b71.o("video_ignore_alt_documents");
        b71.t("videoIgnoreAltDocuments");
        b71.n();
        this.h3 = b71.u(wu2Var);
        hu2 b72 = xr1.b();
        b72.o("channel_revenue_withdrawal_enabled");
        b72.t("channelRevenueWithdrawalEnabled");
        b72.n();
        this.i3 = b72.u(wu2Var);
        hu2 b73 = xr1.b();
        b73.o("show_annual_per_month");
        b73.t("showAnnualPerMonth");
        b73.n();
        this.j3 = b73.u(wu2Var);
        hu2 b74 = xr1.b();
        b74.o("can_edit_factcheck");
        b74.t("canEditFactcheck");
        b74.n();
        this.k3 = b74.u(wu2Var);
        pu2 e17 = xr1.e();
        e17.o("factcheck_length_limit");
        e17.t("factcheckLengthLimit");
        e17.w(1024);
        e17.n();
        this.l3 = e17.v(wu2Var);
        su2 f17 = xr1.f();
        f17.o("freeze_since_date");
        f17.t("freezeSinceDate");
        f17.n();
        this.m3 = f17.u(wu2Var);
        su2 f18 = xr1.f();
        f18.o("freeze_until_date");
        f18.t("freezeUntilDate");
        f18.n();
        this.n3 = f18.u(wu2Var);
        uu2 b75 = xu2.b();
        b75.o("freeze_appeal_url");
        b75.t("freezeAppealUrl");
        b75.d = "t.me/spambot";
        b75.n();
        this.o3 = b75.v(wu2Var);
        hu2 b76 = xr1.b();
        b76.o("premium_purchase_blocked");
        b76.t("premiumLocked");
        this.p3 = b76.u(wu2Var);
        nu2 d4 = xr1.d();
        d4.o("emojies_animated_zoom");
        d4.t("animatedEmojisZoom");
        d4.d = 0.625f;
        this.q3 = d4.u(wu2Var);
        su2 f19 = xr1.f();
        f19.o("stories_changelog_user_id");
        f19.d = 777000L;
        this.r3 = f19.u(wu2Var);
        bv2 c10 = xu2.c();
        c10.o("stories_stealth_future_period");
        c10.t("storiesStealthFuturePeriodSec");
        c10.f = timeUnit;
        c10.v(1500L);
        this.s3 = c10.u(wu2Var);
        bv2 c11 = xu2.c();
        c11.o("stories_stealth_past_period");
        c11.t("storiesStealthPastPeriodSec");
        c11.f = timeUnit;
        c11.v(300L);
        c11.u(wu2Var);
        bv2 c12 = xu2.c();
        c12.o("stories_stealth_cooldown_period");
        c12.t("storiesStealthCooldownPeriodSec");
        c12.f = timeUnit;
        c12.v(3600L);
        this.t3 = c12.u(wu2Var);
        this.u3 = vu8.l("large_queue_max_active_operations_count", "largeQueueMaxActiveOperations", 2, wu2Var);
        this.v3 = vu8.l("small_queue_max_active_operations_count", "smallQueueMaxActiveOperations", 5, wu2Var);
        pu2 e18 = xr1.e();
        e18.o("channels_public_limit_default");
        e18.w(10);
        this.w3 = e18.v(wu2Var);
        bv2 c13 = xu2.c();
        c13.o("authorization_autoconfirm_period");
        c13.t("authorizationAutoconfirmPeriodSec");
        c13.f = timeUnit;
        c13.v(604800L);
        this.x3 = c13.u(wu2Var);
        pu2 e19 = xr1.e();
        e19.o("reactions_uniq_max");
        e19.w(11);
        this.y3 = e19.v(wu2Var);
        hu2 b77 = xr1.b();
        b77.o("android_collect_device_stats");
        b77.n();
        this.z3 = b77.u(wu2Var);
        this.A3 = vu8.l("channels_limit_default", "channelsLimitDefault", 500, wu2Var);
        pu2 e20 = xr1.e();
        e20.o("channels_limit_premium");
        e20.t("channelsLimitPremium");
        final byte b78 = 0;
        e20.e = new IntSupplier(this) { // from class: es
            public final /* synthetic */ gs b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f20;
                byte b79 = b78;
                gs gsVar = this.b;
                switch (b79) {
                    case 0:
                        f20 = gsVar.A3.f();
                        break;
                    case 1:
                        f20 = gsVar.C3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 10 : 30;
                }
                return f20 << 1;
            }
        };
        this.B3 = e20.v(wu2Var);
        this.C3 = vu8.l("upload_max_fileparts_default", "uploadMaxFileParts", 4000, wu2Var);
        pu2 e21 = xr1.e();
        e21.o("upload_max_fileparts_premium");
        e21.t("uploadMaxFilePartsPremium");
        e21.e = new IntSupplier(this) { // from class: es
            public final /* synthetic */ gs b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f20;
                byte b79 = b7;
                gs gsVar = this.b;
                switch (b79) {
                    case 0:
                        f20 = gsVar.A3.f();
                        break;
                    case 1:
                        f20 = gsVar.C3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 10 : 30;
                }
                return f20 << 1;
            }
        };
        this.D3 = e21.v(wu2Var);
        ku2 c14 = xr1.c();
        c14.o("upload_premium_speedup_upload");
        c14.d = 10.0d;
        c14.v(0.01d);
        this.E3 = c14.u(wu2Var);
        ku2 c15 = xr1.c();
        c15.o("upload_premium_speedup_download");
        c15.d = 10.0d;
        c15.v(0.01d);
        this.F3 = c15.u(wu2Var);
        ku2 c16 = xr1.c();
        c16.o("stars_usd_sell_rate_x1000");
        c16.d = 2000.0d;
        c16.v(0.001d);
        this.G3 = c16.u(wu2Var);
        ku2 c17 = xr1.c();
        c17.o("stars_usd_withdraw_rate_x1000");
        c17.d = 1200.0d;
        c17.v(0.001d);
        this.H3 = c17.u(wu2Var);
        pu2 e22 = xr1.e();
        e22.o("chatlist_invites_limit_premium");
        e22.t("chatlistInvitesLimitPremium");
        final byte b79 = 2;
        e22.e = new IntSupplier(this) { // from class: es
            public final /* synthetic */ gs b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f20;
                byte b792 = b79;
                gs gsVar = this.b;
                switch (b792) {
                    case 0:
                        f20 = gsVar.A3.f();
                        break;
                    case 1:
                        f20 = gsVar.C3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 10 : 30;
                }
                return f20 << 1;
            }
        };
        this.I3 = e22.v(wu2Var);
        pu2 e23 = xr1.e();
        e23.o("chatlists_joined_limit_premium");
        e23.t("chatlistJoinedLimitPremium");
        final byte b80 = 3;
        e23.e = new IntSupplier(this) { // from class: es
            public final /* synthetic */ gs b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f20;
                byte b792 = b80;
                gs gsVar = this.b;
                switch (b792) {
                    case 0:
                        f20 = gsVar.A3.f();
                        break;
                    case 1:
                        f20 = gsVar.C3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 10 : 30;
                }
                return f20 << 1;
            }
        };
        this.J3 = e23.v(wu2Var);
        bv2 c18 = xu2.c();
        c18.o("stargifts_convert_period_max");
        c18.f = timeUnit;
        c18.e = new LongSupplier() { // from class: fs
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return ConnectionsManager.getInstance(gs.this.b).isTestBackend() ? 300L : 7776000L;
            }
        };
        this.K3 = c18.u(wu2Var);
        pu2 e24 = xr1.e();
        e24.o("conference_call_size_limit");
        e24.t("conferenceCallSizeLimit");
        e24.e = new IntSupplier(this) { // from class: es
            public final /* synthetic */ gs b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f20;
                byte b792 = b52;
                gs gsVar = this.b;
                switch (b792) {
                    case 0:
                        f20 = gsVar.A3.f();
                        break;
                    case 1:
                        f20 = gsVar.C3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 10 : 30;
                }
                return f20 << 1;
            }
        };
        this.L3 = e24.v(wu2Var);
        pu2 e25 = xr1.e();
        e25.o("todo_items_max");
        e25.t("todoItemsMax");
        final byte b81 = 5;
        e25.e = new IntSupplier(this) { // from class: es
            public final /* synthetic */ gs b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f20;
                byte b792 = b81;
                gs gsVar = this.b;
                switch (b792) {
                    case 0:
                        f20 = gsVar.A3.f();
                        break;
                    case 1:
                        f20 = gsVar.C3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(gsVar.b).isTestBackend() ? 10 : 30;
                }
                return f20 << 1;
            }
        };
        this.M3 = e25.v(wu2Var);
        hu2 b82 = xr1.b();
        b82.o("keep_alive_service");
        b82.t("keepAliveService");
        this.N3 = b82.u(wu2Var);
        hu2 b83 = xr1.b();
        b83.o("background_connection");
        b83.t("backgroundConnection");
        this.O3 = b83.u(wu2Var);
        uu2 d5 = xu2.d();
        d5.o("premium_playmarket_direct_currency_list");
        d5.t("directPaymentsCurrency");
        this.P3 = d5.w(wu2Var);
        uu2 d6 = xu2.d();
        d6.o("url_auth_domains");
        d6.t("authDomains");
        this.Q3 = d6.w(wu2Var);
        uu2 d7 = xu2.d();
        d7.o("autologin_domains");
        d7.t("autologinDomains");
        this.R3 = d7.w(wu2Var);
        uu2 d8 = xu2.d();
        d8.o("export_regex");
        d8.t("exportUri2");
        d8.d = new HashSet(Arrays.asList("content://(\\d+@)?com\\.whatsapp\\.provider\\.media/export_chat/", "content://(\\d+@)?com\\.whatsapp\\.w4b\\.provider\\.media/export_chat/", "content://jp\\.naver\\.line\\.android\\.line\\.common\\.FileProvider/export-chat/", ".*WhatsApp.*\\.txt$", ".*WhatsApp.*\\.zip$"));
        this.S3 = d8.w(wu2Var);
        uu2 d9 = xu2.d();
        d9.o("export_group_urls");
        d9.t("exportGroupUri");
        d9.d = Collections.singleton("@g.us/");
        this.T3 = d9.w(wu2Var);
        uu2 d10 = xu2.d();
        d10.o("export_private_urls");
        d10.t("exportPrivateUri");
        d10.d = Collections.singleton("@s.whatsapp.net/");
        this.U3 = d10.w(wu2Var);
        this.b = i;
    }

    public static String c(yu2 yu2Var) {
        String str = yu2Var.f;
        return ("visible".equals(str) || "hidden".equals(str)) ? str : "default";
    }

    public final boolean a(SharedPreferences.Editor editor, TLRPC.TL_jsonObject tL_jsonObject) {
        wu2 wu2Var = this.a;
        HashMap hashMap = wu2Var.a;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = tL_jsonObject.value.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_jsonObjectValue tL_jsonObjectValue = tL_jsonObject.value.get(i);
            mu2 mu2Var = (mu2) hashMap.get(tL_jsonObjectValue.key);
            if (mu2Var != null && tL_jsonObjectValue.value != null) {
                hashSet.add(mu2Var);
                if (mu2Var.b(editor, tL_jsonObjectValue.value) && !arrayList.contains(mu2Var)) {
                    arrayList.add(mu2Var);
                }
            }
        }
        for (mu2 mu2Var2 : hashMap.values()) {
            if (!hashSet.contains(mu2Var2) && mu2Var2.c(editor)) {
                arrayList.add(mu2Var2);
            }
        }
        wu2Var.c.addAll(arrayList);
        return !arrayList.isEmpty();
    }

    public final void b() {
        wu2 wu2Var = this.a;
        wu2Var.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = wu2Var.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            linkedHashSet.addAll(((mu2) arrayList.get(i)).c);
        }
        arrayList.clear();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
