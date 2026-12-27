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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ft {
    public static final String[] W3 = {"stories_stealth_future_period", "stories_stealth_past_period", "stories_stealth_cooldown_period", "authorization_autoconfirm_period", "android_mtproto_engine"};
    public final kw2 A;
    public final kw2 A0;
    public final tw2 A1;
    public final tw2 A2;
    public final kw2 A3;
    public final kw2 B;
    public final bx2 B0;
    public final tw2 B1;
    public final tw2 B2;
    public final tw2 B3;
    public final kw2 C;
    public final kw2 C0;
    public final tw2 C1;
    public final tw2 C2;
    public final tw2 C3;
    public final bx2 D;
    public final kw2 D0;
    public final tw2 D1;
    public final kw2 D2;
    public final tw2 D3;
    public final tw2 E;
    public final ww2 E0;
    public final tw2 E1;
    public final ax2 E2;
    public final tw2 E3;
    public final tw2 F;
    public final bx2 F0;
    public final tw2 F1;
    public final tw2 F2;
    public final nw2 F3;
    public final tw2 G;
    public final kw2 G0;
    public final tw2 G1;
    public final ww2 G2;
    public final nw2 G3;
    public final ex2 H;
    public final yw2 H0;
    public final tw2 H1;
    public final ww2 H2;
    public final nw2 H3;
    public final ex2 I;
    public final kw2 I0;
    public final tw2 I1;
    public final tw2 I2;
    public final nw2 I3;
    public final tw2 J;
    public final tw2 J0;
    public final tw2 J1;
    public final ax2 J2;
    public final tw2 J3;
    public final tw2 K;
    public final kw2 K0;
    public final tw2 K1;
    public final ax2 K2;
    public final tw2 K3;
    public final tw2 L;
    public final kw2 L0;
    public final tw2 L1;
    public final kw2 L2;
    public final ex2 L3;
    public final kw2 M;
    public final ww2 M0;
    public final tw2 M1;
    public final kw2 M2;
    public final tw2 M3;
    public final ax2 N;
    public final ww2 N0;
    public final tw2 N1;
    public final kw2 N2;
    public final tw2 N3;
    public final ax2 O;
    public final ww2 O0;
    public final tw2 O1;
    public final ww2 O2;
    public final kw2 O3;
    public final tw2 P;
    public final ww2 P0;
    public final tw2 P1;
    public final ww2 P2;
    public final kw2 P3;
    public final kw2 Q;
    public final ww2 Q0;
    public final tw2 Q1;
    public final kw2 Q2;
    public final bx2 Q3;
    public final kw2 R;
    public final kw2 R0;
    public final tw2 R1;
    public final kw2 R2;
    public final bx2 R3;
    public final kw2 S;
    public final kw2 S0;
    public final tw2 S1;
    public final kw2 S2;
    public final bx2 S3;
    public final kw2 T;
    public final kw2 T0;
    public final tw2 T1;
    public final tw2 T2;
    public final bx2 T3;
    public final ex2 U;
    public final ax2 U0;
    public final tw2 U1;
    public final tw2 U2;
    public final bx2 U3;
    public final ex2 V;
    public final tw2 V0;
    public final kw2 V1;
    public final tw2 V2;
    public final bx2 V3;
    public final ax2 W;
    public final ax2 W0;
    public final ax2 W1;
    public final kw2 W2;
    public final tw2 X;
    public final kw2 X0;
    public final ww2 X1;
    public final tw2 X2;
    public final tw2 Y;
    public final ax2 Y0;
    public final tw2 Y1;
    public final tw2 Y2;
    public final tw2 Z;
    public final kw2 Z0;
    public final tw2 Z1;
    public final ax2 Z2;
    public final zw2 a;
    public final tw2 a0;
    public final kw2 a1;
    public final kw2 a2;
    public final ax2 a3;
    public final int b;
    public final ex2 b0;
    public final kw2 b1;
    public final kw2 b2;
    public final tw2 b3;
    public final tw2 c;
    public final tw2 c0;
    public final tw2 c1;
    public final ax2 c2;
    public final ww2 c3;
    public final tw2 d;
    public final tw2 d0;
    public final tw2 d1;
    public final tw2 d2;
    public final ww2 d3;
    public final tw2 e;
    public final tw2 e0;
    public final tw2 e1;
    public final kw2 e2;
    public final kw2 e3;
    public final tw2 f;
    public final ax2 f0;
    public final tw2 f1;
    public final tw2 f2;
    public final ax2 f3;
    public final tw2 g;
    public final tw2 g0;
    public final kw2 g1;
    public final tw2 g2;
    public final ax2 g3;
    public final ex2 h;
    public final tw2 h0;
    public final tw2 h1;
    public final tw2 h2;
    public final kw2 h3;
    public final ex2 i;
    public final tw2 i0;
    public final tw2 i1;
    public final tw2 i2;
    public final kw2 i3;
    public final ex2 j;
    public final tw2 j0;
    public final tw2 j1;
    public final tw2 j2;
    public final kw2 j3;
    public final nw2 k;
    public final tw2 k0;
    public final tw2 k1;
    public final tw2 k2;
    public final kw2 k3;
    public final kw2 l;
    public final kw2 l0;
    public final tw2 l1;
    public final tw2 l2;
    public final kw2 l3;
    public final tw2 m;
    public final tw2 m0;
    public final tw2 m1;
    public final tw2 m2;
    public final tw2 m3;
    public final tw2 n;
    public final tw2 n0;
    public final tw2 n1;
    public final tw2 n2;
    public final ww2 n3;
    public final tw2 o;
    public final tw2 o0;
    public final tw2 o1;
    public final tw2 o2;
    public final ww2 o3;
    public final tw2 p;
    public final tw2 p0;
    public final tw2 p1;
    public final tw2 p2;
    public final ax2 p3;
    public final ww2 q;
    public final tw2 q0;
    public final tw2 q1;
    public final tw2 q2;
    public final kw2 q3;
    public final ww2 r;
    public final ax2 r0;
    public final tw2 r1;
    public final tw2 r2;
    public final qw2 r3;
    public final kw2 s;
    public final ax2 s0;
    public final tw2 s1;
    public final tw2 s2;
    public final ww2 s3;
    public final kw2 t;
    public final ax2 t0;
    public final tw2 t1;
    public final tw2 t2;
    public final ex2 t3;
    public final ax2 u;
    public final kw2 u0;
    public final tw2 u1;
    public final tw2 u2;
    public final ex2 u3;
    public final ax2 v;
    public final kw2 v0;
    public final tw2 v1;
    public final tw2 v2;
    public final tw2 v3;
    public final kw2 w;
    public final tw2 w0;
    public final tw2 w1;
    public final tw2 w2;
    public final tw2 w3;
    public final tw2 x;
    public final tw2 x0;
    public final tw2 x1;
    public final tw2 x2;
    public final tw2 x3;
    public final kw2 y;
    public final tw2 y0;
    public final tw2 y1;
    public final tw2 y2;
    public final ex2 y3;
    public final kw2 z;
    public final tw2 z0;
    public final tw2 z1;
    public final tw2 z2;
    public final tw2 z3;

    /* JADX WARN: Type inference failed for: r3v25, types: [et] */
    public ft(int i) {
        zw2 zw2Var = new zw2();
        this.a = zw2Var;
        this.c = g09.k("stars_paid_messages_channel_amount_default", 10, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.d = g09.k("stars_suggested_post_commission_permille", 850, 0, 1000, zw2Var);
        this.e = g09.k("stars_suggested_post_amount_min", 5, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.f = g09.k("stars_suggested_post_amount_max", 100000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.g = g09.k("ton_suggested_post_commission_permille", 850, 0, 1000, zw2Var);
        dx2 e = rw2.e();
        e.o("stars_suggested_post_age_min");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e.f = timeUnit;
        e.v(86400L);
        this.h = e.u(zw2Var);
        dx2 e2 = rw2.e();
        e2.o("stars_suggested_post_future_min");
        e2.f = timeUnit;
        e2.v(300L);
        this.i = e2.u(zw2Var);
        dx2 e3 = rw2.e();
        e3.o("stars_suggested_post_future_max");
        e3.f = timeUnit;
        e3.v(2678400L);
        this.j = e3.u(zw2Var);
        mw2 c = wr1.c();
        c.o("ton_usd_rate");
        c.d = 3.0d;
        c.w();
        this.k = c.u(zw2Var);
        xw2 f = rw2.f();
        f.o("stars_rating_learnmore_url");
        f.d = "https://telegram.org/blog/telegram-stars";
        f.v(zw2Var);
        jw2 b = wr1.b();
        b.o("need_age_video_verification");
        this.l = b.u(zw2Var);
        this.m = g09.k("stars_stargift_resale_commission_permille", 800, 0, 1000, zw2Var);
        this.n = g09.k("ton_stargift_resale_commission_permille", 800, 0, 1000, zw2Var);
        this.o = g09.k("stars_stargift_resale_amount_min", q28.I1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.p = g09.k("stars_stargift_resale_amount_max", 35000, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        vw2 c2 = rw2.c();
        c2.o("ton_stargift_resale_amount_min");
        c2.d = 10000000L;
        c2.v();
        this.q = c2.u(zw2Var);
        vw2 c3 = rw2.c();
        c3.o("ton_stargift_resale_amount_max");
        c3.d = 10000000000000L;
        c3.v();
        this.r = c3.u(zw2Var);
        jw2 b2 = wr1.b();
        b2.o("stargifts_fragment_resale_enabled");
        b2.n();
        this.s = b2.u(zw2Var);
        jw2 b3 = wr1.b();
        b3.o("stargifts_fixed_sale_enabled");
        b3.n();
        this.t = b3.u(zw2Var);
        xw2 f2 = rw2.f();
        f2.o("stargifts_stars_resale");
        f2.d = "default";
        f2.n();
        this.u = f2.v(zw2Var);
        xw2 f3 = rw2.f();
        f3.o("stargifts_ton_resale");
        f3.d = "default";
        f3.n();
        this.v = f3.v(zw2Var);
        jw2 b4 = wr1.b();
        b4.o("stargifts_merged_resale_enabled");
        b4.n();
        this.w = b4.u(zw2Var);
        final byte b5 = 1;
        this.x = g09.k("stargifts_merged_resale_collections_limit", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        jw2 b6 = wr1.b();
        b6.o("stars_resale_ton_topup_enabled");
        b6.n();
        this.y = b6.u(zw2Var);
        jw2 b7 = wr1.b();
        b7.o("stargifts_craft_minted_first_source");
        this.z = b7.u(zw2Var);
        jw2 b8 = wr1.b();
        b8.o("sim_bind_diagnostics");
        b8.n();
        this.A = b8.u(zw2Var);
        jw2 b9 = wr1.b();
        b9.o("sim_bind_enabled");
        b9.n();
        this.B = b9.u(zw2Var);
        jw2 b10 = wr1.b();
        b10.o("sim_bind_native");
        b10.n();
        this.C = b10.u(zw2Var);
        xw2 g = rw2.g();
        g.o("sim_bind_phone_prefixes");
        g.n();
        this.D = g.w(zw2Var);
        sw2 b11 = rw2.b();
        b11.o("sim_bind_prompt_interval");
        b11.w(86400);
        b11.x(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b11.n();
        this.E = b11.v(zw2Var);
        this.F = g09.k("stargifts_collections_limit", 100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        sw2 b12 = rw2.b();
        b12.o("stargifts_collection_gifts_limit");
        b12.w(100);
        b12.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b12.v(zw2Var);
        sw2 b13 = rw2.b();
        b13.o("stories_albums_limit");
        b13.w(100);
        b13.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.G = b13.v(zw2Var);
        sw2 b14 = rw2.b();
        b14.o("stories_album_stories_limit");
        b14.w(100);
        b14.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b14.v(zw2Var);
        dx2 e4 = rw2.e();
        e4.o("message_typing_draft_ttl");
        e4.f = timeUnit;
        e4.v(30L);
        this.H = e4.u(zw2Var);
        dx2 e5 = rw2.e();
        e5.o("group_call_message_ttl");
        e5.f = timeUnit;
        e5.v(10L);
        this.I = e5.u(zw2Var);
        this.J = g09.k("group_call_message_length_limit", 128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.K = g09.k("contact_note_length_limit", 128, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.L = g09.k("passkeys_account_passkeys_max", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        jw2 b15 = wr1.b();
        b15.o("settings_display_passkeys");
        boolean z = z31.a;
        b15.d = true;
        this.M = b15.u(zw2Var);
        xw2 f4 = rw2.f();
        f4.o("android_call_audio_device");
        f4.d = CallAudioDevice.NAME_JAVA;
        this.N = f4.v(zw2Var);
        xw2 f5 = rw2.f();
        f5.o("android_group_call_engine");
        f5.d = GroupCallEngine.NAME_REFERENCE;
        this.O = f5.v(zw2Var);
        sw2 b16 = rw2.b();
        b16.o("group_call_dred_loss");
        b16.w(25);
        b16.x(0, 100);
        b16.u();
        b16.n();
        this.P = b16.v(zw2Var);
        jw2 b17 = wr1.b();
        b17.o("android_killswitch_disable_group_call_dred_receive");
        b17.n();
        this.Q = b17.u(zw2Var);
        jw2 b18 = wr1.b();
        b18.o("android_killswitch_disable_call_dred");
        b18.n();
        this.R = b18.u(zw2Var);
        jw2 b19 = wr1.b();
        b19.o("android_disable_blur_in_light_theme");
        this.S = b19.u(zw2Var);
        jw2 b20 = wr1.b();
        b20.o("android_disable_blur_in_dark_theme");
        this.T = b20.u(zw2Var);
        dx2 e6 = rw2.e();
        e6.o("no_forwards_request_expire_period");
        e6.f = timeUnit;
        e6.v(86400L);
        this.U = e6.u(zw2Var);
        dx2 e7 = rw2.e();
        e7.o("poll_close_period_max");
        e7.f = timeUnit;
        e7.v(2592000L);
        this.V = e7.u(zw2Var);
        xw2 f6 = rw2.f();
        f6.o("music_search_username");
        this.W = f6.v(zw2Var);
        this.X = g09.k("poll_answers_max", 12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.Y = g09.k("poll_countries_max", 12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.Z = g09.k("poll_answer_length_max", 100, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        sw2 b21 = rw2.b();
        b21.o("poll_question_length_max");
        b21.w(q28.d4);
        b21.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b21.v(zw2Var);
        sw2 b22 = rw2.b();
        b22.o("poll_solution_length_max");
        b22.w(q28.d3);
        b22.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b22.v(zw2Var);
        sw2 b23 = rw2.b();
        b23.o("poll_caption_length_max");
        b23.w(q28.W4);
        b23.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.a0 = b23.v(zw2Var);
        dx2 e8 = rw2.e();
        e8.o("poll_answer_delete_period");
        e8.f = timeUnit;
        e8.v(300L);
        this.b0 = e8.u(zw2Var);
        this.c0 = g09.k("bots_create_limit_default", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.d0 = g09.k("bots_create_limit_premium", 40, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.e0 = g09.k("bot_additional_usernames_limit", 2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        xw2 f7 = rw2.f();
        f7.o("phone_country_iso2");
        f7.d = "en";
        this.f0 = f7.v(zw2Var);
        this.g0 = g09.k("aicompose_tone_examples_num", 3, 1, 10, zw2Var);
        this.h0 = g09.k("aicompose_tone_title_length_max", 12, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.i0 = g09.k("aicompose_tone_prompt_length_max", 1024, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.j0 = g09.k("aicompose_tone_saved_limit_default", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.k0 = g09.k("aicompose_tone_saved_limit_premium", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        jw2 b24 = wr1.b();
        b24.o("message_primary_edited_date");
        this.l0 = b24.u(zw2Var);
        this.m0 = g09.k("rich_message_length_limit", 32768, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.n0 = g09.k("rich_message_max_blocks", 500, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.o0 = g09.k("rich_message_max_depth", 16, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.p0 = g09.k("rich_message_max_media", 50, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.q0 = g09.k("rich_message_max_table_cols", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        xw2 f8 = rw2.f();
        f8.o("rich_message_posting");
        f8.d = "premium";
        this.r0 = f8.v(zw2Var);
        xw2 f9 = rw2.f();
        f9.o("speech_to_text");
        f9.d = "enabled";
        this.s0 = f9.v(zw2Var);
        xw2 f10 = rw2.f();
        f10.o("news_feed");
        f10.d = "premium";
        this.t0 = f10.v(zw2Var);
        jw2 b25 = wr1.b();
        b25.o("feed_translations_mode_nopremium");
        b25.n();
        this.u0 = b25.u(zw2Var);
        jw2 b26 = wr1.b();
        b26.o("feed_translations_neighbors_nopremium");
        b26.n();
        this.v0 = b26.u(zw2Var);
        sw2 b27 = rw2.b();
        b27.o("community_peers_limit");
        b27.w(100);
        b27.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b27.v(zw2Var);
        sw2 b28 = rw2.b();
        b28.o("community_bot_peers_limit");
        b28.w(100);
        b28.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        b28.v(zw2Var);
        sw2 b29 = rw2.b();
        b29.o("message_length_limit_default");
        b29.w(TLObject.FLAG_12);
        b29.x(1, ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.w0 = b29.v(zw2Var);
        this.x0 = g09.k("message_length_limit_premium", TLObject.FLAG_13, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.y0 = g09.k("quick_reply_messages_limit", 20, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        this.z0 = g09.k("ephemeral_welcome_messages_max", 5, 1, ConnectionsManager.DEFAULT_DATACENTER_ID, zw2Var);
        jw2 b30 = wr1.b();
        b30.o("stars_spend_topup_invoice_disabled");
        this.A0 = b30.u(zw2Var);
        xw2 g2 = rw2.g();
        g2.o("bot_allowed_suffixes");
        g2.d = Collections.singleton("bot");
        this.B0 = g2.w(zw2Var);
        jw2 b31 = wr1.b();
        b31.o("wallet_available");
        b31.d = true;
        b31.n();
        this.C0 = b31.u(zw2Var);
        jw2 b32 = wr1.b();
        b32.o("wallet_paid_message_recipient_message_amount_check");
        b32.d = true;
        this.D0 = b32.u(zw2Var);
        vw2 c4 = rw2.c();
        c4.o("wallet_transfer_min_nanos");
        c4.d = 100000000L;
        c4.v();
        this.E0 = c4.u(zw2Var);
        vw2 c5 = rw2.c();
        c5.o("wallet_gasless_min_nanos");
        c5.d = 100000000L;
        c5.v();
        c5.u(zw2Var);
        xw2 g3 = rw2.g();
        g3.o("wallet_card_bg_gifts");
        this.F0 = g3.w(zw2Var);
        jw2 b33 = wr1.b();
        b33.o("wallet_staking");
        b33.n();
        this.G0 = b33.u(zw2Var);
        xw2 d = rw2.d();
        d.o("agent_bot_ids");
        this.H0 = d.u(zw2Var);
        jw2 b34 = wr1.b();
        b34.o("widgets_disabled");
        this.I0 = b34.u(zw2Var);
        this.J0 = g09.k("widgets_processes", 6, 1, 8, zw2Var);
        jw2 b35 = wr1.b();
        b35.o("android_download_improvement_killswitch");
        b35.n();
        this.K0 = b35.u(zw2Var);
        jw2 b36 = wr1.b();
        b36.o("pkpass_preview_disabled");
        this.L0 = b36.u(zw2Var);
        vw2 c6 = rw2.c();
        c6.o("boosts_per_sent_gift");
        c6.d = 3L;
        this.M0 = c6.u(zw2Var);
        vw2 c7 = rw2.c();
        c7.o("giveaway_boosts_per_premium");
        c7.d = 4L;
        this.N0 = c7.u(zw2Var);
        vw2 c8 = rw2.c();
        c8.o("giveaway_period_max");
        c8.d = 7L;
        this.O0 = c8.u(zw2Var);
        vw2 c9 = rw2.c();
        c9.o("giveaway_add_peers_max");
        c9.d = 10L;
        this.P0 = c9.u(zw2Var);
        vw2 c10 = rw2.c();
        c10.o("giveaway_countries_max");
        c10.d = 10L;
        this.Q0 = c10.u(zw2Var);
        jw2 b37 = wr1.b();
        b37.o("premium_gift_text_field_icon");
        b37.t("giftTextFieldIcon");
        this.R0 = b37.u(zw2Var);
        jw2 b38 = wr1.b();
        b38.o("premium_gift_attach_menu_icon");
        b38.t("giftAttachMenuIcon");
        this.S0 = b38.u(zw2Var);
        jw2 b39 = wr1.b();
        b39.o("upload_markup_video");
        b39.t("uploadMarkupVideo");
        b39.d = true;
        this.T0 = b39.u(zw2Var);
        xw2 f11 = rw2.f();
        f11.o("premium_bot_username");
        f11.t("premiumBotUsername");
        this.U0 = f11.v(zw2Var);
        this.V0 = g09.l("verify_age_min", "verifyAgeMin", 18, zw2Var);
        xw2 f12 = rw2.f();
        f12.o("premium_invoice_slug");
        f12.t("premiumInvoiceSlug");
        this.W0 = f12.v(zw2Var);
        jw2 b40 = wr1.b();
        b40.o("dialog_filters_enabled");
        b40.t("filtersEnabled");
        this.X0 = b40.u(zw2Var);
        xw2 f13 = rw2.f();
        f13.o("youtube_pip");
        f13.t("youtubePipType");
        f13.d = "disabled";
        this.Y0 = f13.v(zw2Var);
        jw2 b41 = wr1.b();
        b41.o("qr_login_camera");
        b41.t("qrLoginCamera");
        b41.d = true;
        this.Z0 = b41.u(zw2Var);
        jw2 b42 = wr1.b();
        b42.o("save_gifs_with_stickers");
        b42.t("saveGifsWithStickers");
        this.a1 = b42.u(zw2Var);
        jw2 b43 = wr1.b();
        b43.o("autoarchive_setting_available");
        b43.t("autoarchiveAvailable");
        this.b1 = b43.u(zw2Var);
        this.c1 = g09.l("groupcall_video_participants_max", "groipCallVideoMaxParticipants", 30, zw2Var);
        this.d1 = g09.l("chat_read_mark_size_threshold", "chatReadMarkSizeThreshold", 100, zw2Var);
        this.e1 = g09.l("chat_read_mark_expire_period", "chatReadMarkExpirePeriod", 604800, zw2Var);
        this.f1 = g09.l("pm_read_date_expire_period", "pmReadDateExpirePeriod", 604800, zw2Var);
        jw2 b44 = wr1.b();
        b44.o("stickers_emoji_suggest_only_api");
        b44.t("suggestStickersApiOnly");
        this.g1 = b44.u(zw2Var);
        this.h1 = g09.l("ringtone_size_max", "ringtoneSizeMax", 102400, zw2Var);
        this.i1 = g09.l("ringtone_duration_max", "ringtoneDurationMax", 5, zw2Var);
        this.j1 = g09.l("saved_gifs_limit_default", "savedGifsLimitDefault", q28.d3, zw2Var);
        this.k1 = g09.l("saved_gifs_limit_premium", "savedGifsLimitPremium", 400, zw2Var);
        this.l1 = g09.l("stickers_faved_limit_default", "stickersFavedLimitDefault", 5, zw2Var);
        this.m1 = g09.l("stickers_faved_limit_premium", "stickersFavedLimitPremium", q28.d3, zw2Var);
        this.n1 = g09.l("pinned_dialogs_count_max_default", "maxPinnedDialogsCountDefault", 5, zw2Var);
        this.o1 = g09.l("pinned_dialogs_count_max_premium", "maxPinnedDialogsCountPremium", 5, zw2Var);
        this.p1 = g09.l("dialog_filters_limit_default", "dialogFiltersLimitDefault", 10, zw2Var);
        this.q1 = g09.l("dialog_filters_limit_premium", "dialogFiltersLimitPremium", 20, zw2Var);
        this.r1 = g09.l("dialog_filters_chats_limit_default", "dialogFiltersChatsLimitDefault", 100, zw2Var);
        this.s1 = g09.l("dialog_filters_chats_limit_premium", "dialogFiltersChatsLimitPremium", q28.d3, zw2Var);
        this.t1 = g09.l("dialog_filters_pinned_limit_default", "dialogFiltersPinnedLimitDefault", 5, zw2Var);
        this.u1 = g09.l("dialog_filters_pinned_limit_premium", "dialogFiltersPinnedLimitPremium", 10, zw2Var);
        this.v1 = g09.l("channels_public_limit_premium", "publicLinksLimitPremium", 20, zw2Var);
        this.w1 = g09.l("caption_length_limit_default", "captionLengthLimitDefault", 1024, zw2Var);
        this.x1 = g09.l("caption_length_limit_premium", "captionLengthLimitPremium", TLObject.FLAG_12, zw2Var);
        this.y1 = g09.l("story_caption_length_limit_default", "storyCaptionLengthLimit", q28.d3, zw2Var);
        this.z1 = g09.l("story_caption_length_limit_premium", "storyCaptionLengthLimitPremium", 2048, zw2Var);
        this.A1 = g09.l("about_length_limit_default", "aboutLengthLimitDefault", 70, zw2Var);
        this.B1 = g09.l("about_length_limit_premium", "aboutLengthLimitPremium", q28.V1, zw2Var);
        this.C1 = g09.l("reactions_user_max_default", "reactionsUserMaxDefault", 1, zw2Var);
        this.D1 = g09.l("reactions_user_max_premium", "reactionsUserMaxPremium", 3, zw2Var);
        sw2 b45 = rw2.b();
        b45.o("reactions_in_chat_max");
        b45.t("reactionsInChatMax");
        b45.w(3);
        b45.v(zw2Var);
        sw2 b46 = rw2.b();
        b46.o("forum_upgrade_participants_min");
        b46.t("forumUpgradeParticipantsMin");
        b46.w(q28.d3);
        this.E1 = b46.v(zw2Var);
        this.F1 = g09.l("topics_pinned_limit", "topicsPinnedLimit", 3, zw2Var);
        this.G1 = g09.l("telegram_antispam_group_size_min", "telegramAntispamGroupSizeMin", 100, zw2Var);
        this.H1 = g09.l("hidden_members_group_size_min", "hiddenMembersGroupSizeMin", 100, zw2Var);
        this.I1 = g09.l("chatlist_update_period", "chatlistUpdatePeriod", 3600, zw2Var);
        sw2 b47 = rw2.b();
        b47.o("android_check_reset_langpack");
        b47.t("checkResetLangpack");
        this.J1 = b47.v(zw2Var);
        this.K1 = g09.l("chatlist_invites_limit_default", "chatlistInvitesLimitDefault", 3, zw2Var);
        this.L1 = g09.l("story_expiring_limit_default", "storyExpiringLimitDefault", 50, zw2Var);
        this.M1 = g09.l("story_expiring_limit_premium", "storyExpiringLimitPremium", 100, zw2Var);
        this.N1 = g09.l("stories_suggested_reactions_limit_default", "storiesSuggestedReactionsLimitDefault", 1, zw2Var);
        this.O1 = g09.l("stories_suggested_reactions_limit_premium", "storiesSuggestedReactionsLimitPremium", 5, zw2Var);
        this.P1 = g09.l("stories_sent_weekly_limit_default", "storiesSentWeeklyLimitDefault", 7, zw2Var);
        this.Q1 = g09.l("stories_sent_weekly_limit_premium", "storiesSentWeeklyLimitPremium", 70, zw2Var);
        this.R1 = g09.l("stories_sent_monthly_limit_default", "storiesSentMonthlyLimitDefault", 30, zw2Var);
        this.S1 = g09.l("stories_sent_monthly_limit_premium", "storiesSentMonthlyLimitPremium", q28.W4, zw2Var);
        this.T1 = g09.l("chatlists_joined_limit_default", "chatlistJoinedLimitDefault", 2, zw2Var);
        this.U1 = g09.l("stargifts_message_length_max", "stargiftsMessageLengthMax", q28.d4, zw2Var);
        jw2 b48 = wr1.b();
        b48.o("bot_fullscreen_blur_disable");
        b48.t("disableBotFullscreenBlur");
        this.V1 = b48.u(zw2Var);
        xw2 f14 = rw2.f();
        f14.o("ton_blockchain_explorer_url");
        f14.t("tonBlockchainExplorerUrl");
        f14.d = "https://tonviewer.com/";
        this.W1 = f14.v(zw2Var);
        vw2 c11 = rw2.c();
        c11.o("stars_paid_message_amount_max");
        c11.t("starsPaidMessageAmountMax");
        c11.d = 10000L;
        this.X1 = c11.u(zw2Var);
        this.Y1 = g09.l("stars_paid_message_commission_permille", "starsPaidMessageCommissionPermille", 850, zw2Var);
        this.Z1 = g09.l("stargifts_pinned_to_top_limit", "stargiftsPinnedToTopLimit", 6, zw2Var);
        jw2 b49 = wr1.b();
        b49.o("stars_paid_messages_available");
        b49.t("starsPaidMessagesAvailable");
        b49.d = true;
        this.a2 = b49.u(zw2Var);
        jw2 b50 = wr1.b();
        b50.o("enable_gifts_in_profile");
        b50.t("enableGiftsInProfile");
        b50.d = true;
        this.b2 = b50.u(zw2Var);
        xw2 f15 = rw2.f();
        f15.o("stories_entities");
        f15.t("storiesEntities");
        f15.d = "premium";
        this.c2 = f15.v(zw2Var);
        jw2 b51 = wr1.b();
        b51.o("stories_export_nopublic_link");
        b51.t("storiesExportNopublicLink");
        b51.u(zw2Var);
        sw2 b52 = rw2.b();
        b52.o("quote_length_max");
        b52.t("quoteLengthMax");
        b52.w(1024);
        this.d2 = b52.v(zw2Var);
        jw2 b53 = wr1.b();
        b53.o("giveaway_gifts_purchase_available");
        b53.t("giveawayGiftsPurchaseAvailable");
        this.e2 = b53.u(zw2Var);
        this.f2 = g09.l("transcribe_audio_trial_duration_max", "transcribeAudioTrialDurationMax", q28.W4, zw2Var);
        this.g2 = g09.l("recommended_channels_limit_default", "recommendedChannelsLimitDefault", 10, zw2Var);
        this.h2 = g09.l("recommended_channels_limit_premium", "recommendedChannelsLimitPremium", 100, zw2Var);
        this.i2 = g09.l("boosts_channel_level_max", "boostsChannelLevelMax", 100, zw2Var);
        this.j2 = g09.l("channel_restrict_sponsored_level_min", "channelRestrictSponsoredLevelMin", 30, zw2Var);
        this.k2 = g09.l("channel_autotranslation_level_min", "channelAutotranslationLevelMin", 3, zw2Var);
        this.l2 = g09.l("channel_bg_icon_level_min", "channelBgIconLevelMin", 1, zw2Var);
        this.m2 = g09.l("channel_profile_bg_icon_level_min", "channelProfileIconLevelMin", 1, zw2Var);
        this.n2 = g09.l("channel_emoji_status_level_min", "channelEmojiStatusLevelMin", 1, zw2Var);
        this.o2 = g09.l("group_custom_wallpaper_level_min", "groupCustomWallpaperLevelMin", 1, zw2Var);
        this.p2 = g09.l("group_transcribe_level_min", "groupTranscribeLevelMin", 1, zw2Var);
        this.q2 = g09.l("quick_replies_limit", "quickRepliesLimit", 10, zw2Var);
        this.r2 = g09.l("group_wallpaper_level_min", "groupWallpaperLevelMin", 1, zw2Var);
        this.s2 = g09.l("group_emoji_status_level_min", "groupEmojiStatusLevelMin", 1, zw2Var);
        this.t2 = g09.l("group_emoji_stickers_level_min", "groupEmojiStickersLevelMin", 1, zw2Var);
        this.u2 = g09.l("group_profile_bg_icon_level_min", "groupProfileBgIconLevelMin", 1, zw2Var);
        this.v2 = g09.l("channel_wallpaper_level_min", "channelWallpaperLevelMin", 1, zw2Var);
        this.w2 = g09.l("channel_custom_wallpaper_level_min", "channelCustomWallpaperLevelMin", 1, zw2Var);
        final byte b54 = 4;
        this.x2 = g09.l("saved_dialogs_pinned_limit_default", "savedDialogsPinnedLimitDefault", 4, zw2Var);
        this.y2 = g09.l("saved_dialogs_pinned_limit_premium", "savedDialogsPinnedLimitPremium", 6, zw2Var);
        this.z2 = g09.l("upload_premium_speedup_notify_period", "uploadPremiumSpeedupNotifyPeriod2", 3600, zw2Var);
        this.A2 = g09.l("intro_title_length_limit", "introTitleLengthLimit", 32, zw2Var);
        this.B2 = g09.l("intro_description_length_limit", "introDescriptionLengthLimit", 72, zw2Var);
        this.C2 = g09.l("business_chat_links_limit", "businessChatLinksLimit", 100, zw2Var);
        jw2 b55 = wr1.b();
        b55.o("new_noncontact_peers_require_premium_without_ownpremium");
        b55.t("newNoncontactPeersRequirePremiumWithoutOwnpremium");
        this.D2 = b55.u(zw2Var);
        xw2 f16 = rw2.f();
        f16.o("premium_manage_subscription_url");
        f16.t("premiumManageSubscriptionUrl");
        a.t();
        f16.d = "https://play.google.com/store/account/subscriptions?sku=telegram_premium&package=org.telegram.messenger";
        this.E2 = f16.v(zw2Var);
        this.F2 = g09.l("stories_pinned_to_top_count_max", "storiesPinnedToTopCountMax", 3, zw2Var);
        vw2 c12 = rw2.c();
        c12.o("stars_revenue_withdrawal_min");
        c12.t("starsRevenueWithdrawalMin");
        c12.d = 1000L;
        this.G2 = c12.u(zw2Var);
        vw2 c13 = rw2.c();
        c13.o("stars_paid_post_amount_max");
        c13.t("starsPaidPostAmountMax");
        c13.d = 10000L;
        this.H2 = c13.u(zw2Var);
        this.I2 = g09.l("bot_preview_medias_max", "botPreviewMediasMax", 10, zw2Var);
        xw2 f17 = rw2.f();
        f17.o("ton_proxy_address");
        f17.t("tonProxyAddress");
        f17.d = "magic.org";
        this.J2 = f17.v(zw2Var);
        xw2 f18 = rw2.f();
        f18.o("weather_search_username");
        f18.t("weatherSearchUsername");
        f18.d = "izweatherbot";
        this.K2 = f18.v(zw2Var);
        jw2 b56 = wr1.b();
        b56.o("story_weather_preload");
        b56.t("storyWeatherPreload");
        b56.d = true;
        this.L2 = b56.u(zw2Var);
        jw2 b57 = wr1.b();
        b57.o("stars_gifts_enabled");
        b57.t("starsGiftsEnabled");
        b57.d = true;
        this.M2 = b57.u(zw2Var);
        jw2 b58 = wr1.b();
        b58.o("stargifts_blocked");
        b58.t("stargiftsBlocked");
        b58.d = true;
        this.N2 = b58.u(zw2Var);
        vw2 c14 = rw2.c();
        c14.o("stars_paid_reaction_amount_max");
        c14.t("starsPaidReactionAmountMax");
        c14.d = 10000L;
        this.O2 = c14.u(zw2Var);
        vw2 c15 = rw2.c();
        c15.o("stars_subscription_amount_max");
        c15.t("starsSubscriptionAmountMax");
        c15.d = 2500L;
        this.P2 = c15.u(zw2Var);
        jw2 b59 = wr1.b();
        b59.o("sponsored_links_inapp_allow");
        b59.t("sponsoredLinksInappAllow");
        this.Q2 = b59.u(zw2Var);
        jw2 b60 = wr1.b();
        b60.o("starref_program_allowed");
        b60.t("starrefProgramAllowed");
        this.R2 = b60.u(zw2Var);
        jw2 b61 = wr1.b();
        b61.o("starref_connect_allowed");
        b61.t("starrefConnectAllowed");
        this.S2 = b61.u(zw2Var);
        this.T2 = g09.l("starref_min_commission_permille", "starrefMinCommissionPermille", 1, zw2Var);
        this.U2 = g09.l("starref_max_commission_permille", "starrefMaxCommissionPermille", 400, zw2Var);
        this.V2 = g09.l("bot_verification_description_length_limit", "botVerificationDescriptionLengthLimit", 70, zw2Var);
        jw2 b62 = wr1.b();
        b62.o("call_requests_disabled");
        b62.t("callRequestsDisabled");
        this.W2 = b62.u(zw2Var);
        this.X2 = g09.l("todo_title_length_max", "todoTitleLengthMax", 32, zw2Var);
        this.Y2 = g09.l("todo_item_length_max", "todoItemLengthMax", 64, zw2Var);
        xw2 f19 = rw2.f();
        f19.o("translations_manual_enabled");
        f19.t("translationsManualEnabled");
        f19.d = "enabled";
        this.Z2 = f19.v(zw2Var);
        xw2 f20 = rw2.f();
        f20.o("translations_auto_enabled");
        f20.t("translationsAutoEnabled");
        f20.d = "enabled";
        this.a3 = f20.v(zw2Var);
        this.b3 = g09.l("stars_groupcall_message_amount_max", "starsGroupcallMessageAmountMax", 10000, zw2Var);
        vw2 c16 = rw2.c();
        c16.o("ton_stakedice_stake_amount_min");
        c16.t("tonStakeddiceStakeAmountMin");
        c16.d = 100000000L;
        this.c3 = c16.u(zw2Var);
        vw2 c17 = rw2.c();
        c17.o("ton_stakedice_stake_amount_max");
        c17.t("tonStakeddiceStakeAmountMax");
        c17.d = 50000000000L;
        this.d3 = c17.u(zw2Var);
        jw2 b63 = wr1.b();
        b63.o("stars_purchase_blocked");
        b63.t("starsLocked");
        b63.d = true;
        b63.n();
        this.e3 = b63.u(zw2Var);
        xw2 f21 = rw2.f();
        f21.o("verify_age_bot_username");
        f21.t("verifyAgeBotUsername");
        f21.n();
        this.f3 = f21.v(zw2Var);
        xw2 f22 = rw2.f();
        f22.o("verify_age_country");
        f22.t("verifyAgeCountry");
        f22.d = "GB";
        f22.n();
        this.g3 = f22.v(zw2Var);
        jw2 b64 = wr1.b();
        b64.o("getfile_experimental_params");
        b64.t("getfileExperimentalParams");
        b64.n();
        this.h3 = b64.u(zw2Var);
        jw2 b65 = wr1.b();
        b65.o("smsjobs_sticky_notification_enabled");
        b65.t("smsjobsStickyNotificationEnabled");
        b65.n();
        b65.u(zw2Var);
        jw2 b66 = wr1.b();
        b66.o("video_ignore_alt_documents");
        b66.t("videoIgnoreAltDocuments");
        b66.n();
        this.i3 = b66.u(zw2Var);
        jw2 b67 = wr1.b();
        b67.o("channel_revenue_withdrawal_enabled");
        b67.t("channelRevenueWithdrawalEnabled");
        b67.n();
        this.j3 = b67.u(zw2Var);
        jw2 b68 = wr1.b();
        b68.o("show_annual_per_month");
        b68.t("showAnnualPerMonth");
        b68.n();
        this.k3 = b68.u(zw2Var);
        jw2 b69 = wr1.b();
        b69.o("can_edit_factcheck");
        b69.t("canEditFactcheck");
        b69.n();
        this.l3 = b69.u(zw2Var);
        sw2 b70 = rw2.b();
        b70.o("factcheck_length_limit");
        b70.t("factcheckLengthLimit");
        b70.w(1024);
        b70.n();
        this.m3 = b70.v(zw2Var);
        vw2 c18 = rw2.c();
        c18.o("freeze_since_date");
        c18.t("freezeSinceDate");
        c18.n();
        this.n3 = c18.u(zw2Var);
        vw2 c19 = rw2.c();
        c19.o("freeze_until_date");
        c19.t("freezeUntilDate");
        c19.n();
        this.o3 = c19.u(zw2Var);
        xw2 f23 = rw2.f();
        f23.o("freeze_appeal_url");
        f23.t("freezeAppealUrl");
        f23.d = "t.me/spambot";
        f23.n();
        this.p3 = f23.v(zw2Var);
        jw2 b71 = wr1.b();
        b71.o("premium_purchase_blocked");
        b71.t("premiumLocked");
        this.q3 = b71.u(zw2Var);
        pw2 d2 = wr1.d();
        d2.o("emojies_animated_zoom");
        d2.t("animatedEmojisZoom");
        d2.d = 0.625f;
        this.r3 = d2.u(zw2Var);
        vw2 c20 = rw2.c();
        c20.o("stories_changelog_user_id");
        c20.d = 777000L;
        this.s3 = c20.u(zw2Var);
        dx2 e9 = rw2.e();
        e9.o("stories_stealth_future_period");
        e9.t("storiesStealthFuturePeriodSec");
        e9.f = timeUnit;
        e9.v(1500L);
        this.t3 = e9.u(zw2Var);
        dx2 e10 = rw2.e();
        e10.o("stories_stealth_past_period");
        e10.t("storiesStealthPastPeriodSec");
        e10.f = timeUnit;
        e10.v(300L);
        e10.u(zw2Var);
        dx2 e11 = rw2.e();
        e11.o("stories_stealth_cooldown_period");
        e11.t("storiesStealthCooldownPeriodSec");
        e11.f = timeUnit;
        e11.v(3600L);
        this.u3 = e11.u(zw2Var);
        this.v3 = g09.l("large_queue_max_active_operations_count", "largeQueueMaxActiveOperations", 2, zw2Var);
        this.w3 = g09.l("small_queue_max_active_operations_count", "smallQueueMaxActiveOperations", 5, zw2Var);
        sw2 b72 = rw2.b();
        b72.o("channels_public_limit_default");
        b72.w(10);
        this.x3 = b72.v(zw2Var);
        dx2 e12 = rw2.e();
        e12.o("authorization_autoconfirm_period");
        e12.t("authorizationAutoconfirmPeriodSec");
        e12.f = timeUnit;
        e12.v(604800L);
        this.y3 = e12.u(zw2Var);
        sw2 b73 = rw2.b();
        b73.o("reactions_uniq_max");
        b73.w(11);
        this.z3 = b73.v(zw2Var);
        jw2 b74 = wr1.b();
        b74.o("android_collect_device_stats");
        b74.n();
        this.A3 = b74.u(zw2Var);
        this.B3 = g09.l("channels_limit_default", "channelsLimitDefault", 500, zw2Var);
        sw2 b75 = rw2.b();
        b75.o("channels_limit_premium");
        b75.t("channelsLimitPremium");
        final byte b76 = 0;
        b75.e = new IntSupplier(this) { // from class: dt
            public final /* synthetic */ ft b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b77 = b76;
                ft ftVar = this.b;
                switch (b77) {
                    case 0:
                        f24 = ftVar.B3.f();
                        break;
                    case 1:
                        f24 = ftVar.D3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.C3 = b75.v(zw2Var);
        this.D3 = g09.l("upload_max_fileparts_default", "uploadMaxFileParts", 4000, zw2Var);
        sw2 b77 = rw2.b();
        b77.o("upload_max_fileparts_premium");
        b77.t("uploadMaxFilePartsPremium");
        b77.e = new IntSupplier(this) { // from class: dt
            public final /* synthetic */ ft b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b772 = b5;
                ft ftVar = this.b;
                switch (b772) {
                    case 0:
                        f24 = ftVar.B3.f();
                        break;
                    case 1:
                        f24 = ftVar.D3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.E3 = b77.v(zw2Var);
        mw2 c21 = wr1.c();
        c21.o("upload_premium_speedup_upload");
        c21.d = 10.0d;
        c21.v(0.01d);
        this.F3 = c21.u(zw2Var);
        mw2 c22 = wr1.c();
        c22.o("upload_premium_speedup_download");
        c22.d = 10.0d;
        c22.v(0.01d);
        this.G3 = c22.u(zw2Var);
        mw2 c23 = wr1.c();
        c23.o("stars_usd_sell_rate_x1000");
        c23.d = 2000.0d;
        c23.v(0.001d);
        this.H3 = c23.u(zw2Var);
        mw2 c24 = wr1.c();
        c24.o("stars_usd_withdraw_rate_x1000");
        c24.d = 1200.0d;
        c24.v(0.001d);
        this.I3 = c24.u(zw2Var);
        sw2 b78 = rw2.b();
        b78.o("chatlist_invites_limit_premium");
        b78.t("chatlistInvitesLimitPremium");
        final byte b79 = 2;
        b78.e = new IntSupplier(this) { // from class: dt
            public final /* synthetic */ ft b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b772 = b79;
                ft ftVar = this.b;
                switch (b772) {
                    case 0:
                        f24 = ftVar.B3.f();
                        break;
                    case 1:
                        f24 = ftVar.D3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.J3 = b78.v(zw2Var);
        sw2 b80 = rw2.b();
        b80.o("chatlists_joined_limit_premium");
        b80.t("chatlistJoinedLimitPremium");
        final byte b81 = 3;
        b80.e = new IntSupplier(this) { // from class: dt
            public final /* synthetic */ ft b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b772 = b81;
                ft ftVar = this.b;
                switch (b772) {
                    case 0:
                        f24 = ftVar.B3.f();
                        break;
                    case 1:
                        f24 = ftVar.D3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.K3 = b80.v(zw2Var);
        dx2 e13 = rw2.e();
        e13.o("stargifts_convert_period_max");
        e13.f = timeUnit;
        e13.e = new LongSupplier() { // from class: et
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return ConnectionsManager.getInstance(ft.this.b).isTestBackend() ? 300L : 7776000L;
            }
        };
        this.L3 = e13.u(zw2Var);
        sw2 b82 = rw2.b();
        b82.o("conference_call_size_limit");
        b82.t("conferenceCallSizeLimit");
        b82.e = new IntSupplier(this) { // from class: dt
            public final /* synthetic */ ft b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b772 = b54;
                ft ftVar = this.b;
                switch (b772) {
                    case 0:
                        f24 = ftVar.B3.f();
                        break;
                    case 1:
                        f24 = ftVar.D3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.M3 = b82.v(zw2Var);
        sw2 b83 = rw2.b();
        b83.o("todo_items_max");
        b83.t("todoItemsMax");
        final byte b84 = 5;
        b83.e = new IntSupplier(this) { // from class: dt
            public final /* synthetic */ ft b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int f24;
                byte b772 = b84;
                ft ftVar = this.b;
                switch (b772) {
                    case 0:
                        f24 = ftVar.B3.f();
                        break;
                    case 1:
                        f24 = ftVar.D3.f();
                        break;
                    case 2:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 3:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 5 : 20;
                    case 4:
                        return !ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 100 : 5;
                    default:
                        return ConnectionsManager.getInstance(ftVar.b).isTestBackend() ? 10 : 30;
                }
                return f24 << 1;
            }
        };
        this.N3 = b83.v(zw2Var);
        jw2 b85 = wr1.b();
        b85.o("keep_alive_service");
        b85.t("keepAliveService");
        this.O3 = b85.u(zw2Var);
        jw2 b86 = wr1.b();
        b86.o("background_connection");
        b86.t("backgroundConnection");
        this.P3 = b86.u(zw2Var);
        xw2 g4 = rw2.g();
        g4.o("premium_playmarket_direct_currency_list");
        g4.t("directPaymentsCurrency");
        this.Q3 = g4.w(zw2Var);
        xw2 g5 = rw2.g();
        g5.o("url_auth_domains");
        g5.t("authDomains");
        this.R3 = g5.w(zw2Var);
        xw2 g6 = rw2.g();
        g6.o("autologin_domains");
        g6.t("autologinDomains");
        this.S3 = g6.w(zw2Var);
        xw2 g7 = rw2.g();
        g7.o("export_regex");
        g7.t("exportUri2");
        g7.d = new HashSet(Arrays.asList("content://(\\d+@)?com\\.whatsapp\\.provider\\.media/export_chat/", "content://(\\d+@)?com\\.whatsapp\\.w4b\\.provider\\.media/export_chat/", "content://jp\\.naver\\.line\\.android\\.line\\.common\\.FileProvider/export-chat/", ".*WhatsApp.*\\.txt$", ".*WhatsApp.*\\.zip$"));
        this.T3 = g7.w(zw2Var);
        xw2 g8 = rw2.g();
        g8.o("export_group_urls");
        g8.t("exportGroupUri");
        g8.d = Collections.singleton("@g.us/");
        this.U3 = g8.w(zw2Var);
        xw2 g9 = rw2.g();
        g9.o("export_private_urls");
        g9.t("exportPrivateUri");
        g9.d = Collections.singleton("@s.whatsapp.net/");
        this.V3 = g9.w(zw2Var);
        this.b = i;
    }

    public static String c(ax2 ax2Var) {
        String str = ax2Var.f;
        return ("visible".equals(str) || "hidden".equals(str)) ? str : "default";
    }

    public final boolean a(SharedPreferences.Editor editor, TLRPC.TL_jsonObject tL_jsonObject) {
        zw2 zw2Var = this.a;
        HashMap hashMap = zw2Var.a;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = tL_jsonObject.value.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_jsonObjectValue tL_jsonObjectValue = tL_jsonObject.value.get(i);
            ow2 ow2Var = (ow2) hashMap.get(tL_jsonObjectValue.key);
            if (ow2Var != null && tL_jsonObjectValue.value != null) {
                hashSet.add(ow2Var);
                if (ow2Var.b(editor, tL_jsonObjectValue.value) && !arrayList.contains(ow2Var)) {
                    arrayList.add(ow2Var);
                }
            }
        }
        for (ow2 ow2Var2 : hashMap.values()) {
            if (!hashSet.contains(ow2Var2) && ow2Var2.c(editor)) {
                arrayList.add(ow2Var2);
            }
        }
        zw2Var.c.addAll(arrayList);
        return !arrayList.isEmpty();
    }

    public final void b() {
        zw2 zw2Var = this.a;
        zw2Var.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = zw2Var.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            linkedHashSet.addAll(((ow2) arrayList.get(i)).c);
        }
        arrayList.clear();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }
}
