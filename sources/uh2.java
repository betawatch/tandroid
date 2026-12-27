// default package

import android.animation.ValueAnimator;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class uh2 extends e implements a38 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public int F0;
    public int G0;
    public final int H;
    public int H0;
    public final boolean I;
    public int I0;
    public final boolean J;
    public int J0;
    public final boolean K;
    public int K0;
    public boolean L;
    public int L0;
    public final boolean M;
    public int M0;
    public float N;
    public int N0;
    public boolean O;
    public int O0;
    public final boolean P;
    public int P0;
    public final TLRPC.TL_chatAdminRights Q;
    public int Q0;
    public final TLRPC.TL_chatAdminRights R;
    public int R0;
    public TLRPC.TL_chatBannedRights S;
    public boolean S0;
    public final TLRPC.TL_chatBannedRights T;
    public int T0;
    public boolean U;
    public int U0;
    public final String V;
    public int V0;
    public String W;
    public int W0;
    public final String X;
    public boolean X0;
    public final boolean Y;
    public int Y0;
    public int Z;
    public int Z0;
    public th2 a;
    public int a0;
    public int a1;
    public cw b;
    public int b0;
    public rh2 b1;
    public yt c;
    public int c0;
    public final String c1;
    public FrameLayout d;
    public int d0;
    public final boolean d1;
    public FrameLayout e;
    public int e0;
    public final boolean e1;
    public ip f;
    public int f0;
    public ValueAnimator f1;
    public int g0;
    public q4b h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r;
    public int r0;
    public long s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final TLRPC.User w;
    public int w0;
    public TLRPC.Chat x;
    public int x0;
    public TLRPC.ChatFull y;
    public int y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh2(long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean z, boolean z2, String str2) {
        super(null);
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        boolean z3;
        boolean z4;
        TLRPC.UserFull c2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
        this.L = false;
        this.N = 0.0f;
        this.O = false;
        this.P = false;
        this.V = "";
        this.d1 = z2;
        this.s = j2;
        TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(j));
        this.w = b2;
        this.H = i;
        this.M = z;
        boolean z5 = true;
        boolean z6 = !z;
        this.X0 = z6;
        this.S0 = z6;
        this.c1 = str2;
        this.x = getMessagesController().O0(Long.valueOf(this.s));
        this.y = getMessagesController().P0(this.s);
        this.Y = b2 != null && b2.bot_guard;
        String str3 = str != null ? str : "";
        this.W = str3;
        this.X = str3;
        this.J = yg2.Y(this.x);
        TLRPC.Chat chat = this.x;
        if (chat != null) {
            this.I = yg2.T(chat) && !this.x.megagroup;
            this.K = yg2.c0(this.x);
            chat = this.x;
            this.R = chat.admin_rights;
        }
        if (this.R == null) {
            this.R = m0(i != 2 || (chat != null && chat.creator));
        }
        if (i == 0 || i == 2) {
            if (i == 2 && (c2 = getMessagesController().c2(j)) != null) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights4 = this.I ? c2.bot_broadcast_admin_rights : c2.bot_group_admin_rights;
                if (tL_chatAdminRights4 != null) {
                    if (tL_chatAdminRights3 == null) {
                        tL_chatAdminRights3 = tL_chatAdminRights4;
                    } else {
                        tL_chatAdminRights3.ban_users = tL_chatAdminRights3.ban_users || tL_chatAdminRights4.ban_users;
                        tL_chatAdminRights3.add_admins = tL_chatAdminRights3.add_admins || tL_chatAdminRights4.add_admins;
                        tL_chatAdminRights3.post_messages = tL_chatAdminRights3.post_messages || tL_chatAdminRights4.post_messages;
                        tL_chatAdminRights3.pin_messages = tL_chatAdminRights3.pin_messages || tL_chatAdminRights4.pin_messages;
                        tL_chatAdminRights3.manage_ranks = tL_chatAdminRights3.manage_ranks || tL_chatAdminRights4.manage_ranks;
                        tL_chatAdminRights3.delete_messages = tL_chatAdminRights3.delete_messages || tL_chatAdminRights4.delete_messages;
                        tL_chatAdminRights3.change_info = tL_chatAdminRights3.change_info || tL_chatAdminRights4.change_info;
                        tL_chatAdminRights3.anonymous = tL_chatAdminRights3.anonymous || tL_chatAdminRights4.anonymous;
                        tL_chatAdminRights3.edit_messages = tL_chatAdminRights3.edit_messages || tL_chatAdminRights4.edit_messages;
                        tL_chatAdminRights3.manage_call = tL_chatAdminRights3.manage_call || tL_chatAdminRights4.manage_call;
                        tL_chatAdminRights3.manage_topics = tL_chatAdminRights3.manage_topics || tL_chatAdminRights4.manage_topics;
                        tL_chatAdminRights3.post_stories = tL_chatAdminRights3.post_stories || tL_chatAdminRights4.post_stories;
                        tL_chatAdminRights3.edit_stories = tL_chatAdminRights3.edit_stories || tL_chatAdminRights4.edit_stories;
                        tL_chatAdminRights3.delete_stories = tL_chatAdminRights3.delete_stories || tL_chatAdminRights4.delete_stories;
                        tL_chatAdminRights3.manage_direct_messages = tL_chatAdminRights3.manage_direct_messages || tL_chatAdminRights4.manage_direct_messages;
                        tL_chatAdminRights3.manage_welcome_messages = tL_chatAdminRights3.manage_welcome_messages || tL_chatAdminRights4.manage_welcome_messages;
                        tL_chatAdminRights3.manage_linked_peers = tL_chatAdminRights3.manage_linked_peers || tL_chatAdminRights4.manage_linked_peers;
                        tL_chatAdminRights3.other = tL_chatAdminRights3.other || tL_chatAdminRights4.other;
                    }
                }
            }
            if (tL_chatAdminRights3 == null) {
                this.P = false;
                if (i == 2) {
                    tL_chatAdminRights2 = m0(false);
                    this.Q = tL_chatAdminRights2;
                    boolean z7 = this.I;
                    this.O = z7;
                    this.N = z7 ? 1.0f : 0.0f;
                    this.e1 = false;
                } else {
                    tL_chatAdminRights2 = new TLRPC.TL_chatAdminRights();
                    this.Q = tL_chatAdminRights2;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights5 = this.R;
                    tL_chatAdminRights2.change_info = tL_chatAdminRights5.change_info;
                    tL_chatAdminRights2.post_messages = tL_chatAdminRights5.post_messages;
                    tL_chatAdminRights2.edit_messages = tL_chatAdminRights5.edit_messages;
                    tL_chatAdminRights2.delete_messages = tL_chatAdminRights5.delete_messages;
                    tL_chatAdminRights2.manage_call = tL_chatAdminRights5.manage_call;
                    tL_chatAdminRights2.ban_users = tL_chatAdminRights5.ban_users;
                    tL_chatAdminRights2.invite_users = tL_chatAdminRights5.invite_users;
                    tL_chatAdminRights2.pin_messages = tL_chatAdminRights5.pin_messages;
                    tL_chatAdminRights2.manage_ranks = tL_chatAdminRights5.manage_ranks;
                    tL_chatAdminRights2.manage_topics = tL_chatAdminRights5.manage_topics;
                    tL_chatAdminRights2.post_stories = tL_chatAdminRights5.post_stories;
                    tL_chatAdminRights2.edit_stories = tL_chatAdminRights5.edit_stories;
                    tL_chatAdminRights2.delete_stories = tL_chatAdminRights5.delete_stories;
                    tL_chatAdminRights2.manage_direct_messages = tL_chatAdminRights5.manage_direct_messages;
                    tL_chatAdminRights2.manage_welcome_messages = tL_chatAdminRights5.manage_welcome_messages;
                    tL_chatAdminRights2.manage_linked_peers = tL_chatAdminRights5.manage_linked_peers;
                    tL_chatAdminRights2.other = tL_chatAdminRights5.other;
                    this.e1 = false;
                }
            } else {
                this.P = true;
                TLRPC.TL_chatAdminRights tL_chatAdminRights6 = new TLRPC.TL_chatAdminRights();
                this.Q = tL_chatAdminRights6;
                boolean z8 = tL_chatAdminRights3.change_info;
                tL_chatAdminRights6.change_info = z8;
                boolean z9 = tL_chatAdminRights3.post_messages;
                tL_chatAdminRights6.post_messages = z9;
                boolean z10 = tL_chatAdminRights3.edit_messages;
                tL_chatAdminRights6.edit_messages = z10;
                boolean z11 = tL_chatAdminRights3.delete_messages;
                tL_chatAdminRights6.delete_messages = z11;
                boolean z12 = tL_chatAdminRights3.manage_call;
                tL_chatAdminRights6.manage_call = z12;
                boolean z13 = tL_chatAdminRights3.ban_users;
                tL_chatAdminRights6.ban_users = z13;
                boolean z14 = tL_chatAdminRights3.invite_users;
                tL_chatAdminRights6.invite_users = z14;
                boolean z15 = tL_chatAdminRights3.pin_messages;
                tL_chatAdminRights6.pin_messages = z15;
                boolean z16 = tL_chatAdminRights3.manage_ranks;
                tL_chatAdminRights6.manage_ranks = z16;
                boolean z17 = tL_chatAdminRights3.manage_topics;
                tL_chatAdminRights6.manage_topics = z17;
                tL_chatAdminRights6.post_stories = tL_chatAdminRights3.post_stories;
                tL_chatAdminRights6.edit_stories = tL_chatAdminRights3.edit_stories;
                tL_chatAdminRights6.delete_stories = tL_chatAdminRights3.delete_stories;
                boolean z18 = tL_chatAdminRights3.manage_direct_messages;
                tL_chatAdminRights6.manage_direct_messages = z18;
                boolean z19 = tL_chatAdminRights3.manage_welcome_messages;
                tL_chatAdminRights6.manage_welcome_messages = z19;
                boolean z20 = tL_chatAdminRights3.manage_linked_peers;
                tL_chatAdminRights6.manage_linked_peers = z20;
                boolean z21 = tL_chatAdminRights3.add_admins;
                tL_chatAdminRights6.add_admins = z21;
                boolean z22 = tL_chatAdminRights3.anonymous;
                tL_chatAdminRights6.anonymous = z22;
                boolean z23 = tL_chatAdminRights3.other;
                tL_chatAdminRights6.other = z23;
                boolean z24 = z8 || z9 || z18 || z19 || z10 || z11 || z13 || z14 || z20 || z15 || z16 || z21 || z12 || z22 || z17 || z23;
                this.e1 = z24;
                if (i == 2) {
                    boolean z25 = this.I || z24;
                    this.O = z25;
                    this.N = z25 ? 1.0f : 0.0f;
                    this.e1 = false;
                }
                tL_chatAdminRights2 = tL_chatAdminRights6;
            }
            TLRPC.Chat chat2 = this.x;
            if (chat2 != null) {
                this.T = chat2.default_banned_rights;
            }
            if (this.T == null) {
                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
                this.T = tL_chatBannedRights4;
                tL_chatBannedRights4.view_messages = false;
                tL_chatBannedRights4.send_media = false;
                tL_chatBannedRights4.send_messages = false;
                tL_chatBannedRights4.embed_links = false;
                tL_chatBannedRights4.send_stickers = false;
                tL_chatBannedRights4.send_gifs = false;
                tL_chatBannedRights4.send_games = false;
                tL_chatBannedRights4.send_inline = false;
                tL_chatBannedRights4.send_polls = false;
                tL_chatBannedRights4.invite_users = false;
                tL_chatBannedRights4.change_info = false;
                tL_chatBannedRights4.pin_messages = false;
                tL_chatBannedRights4.manage_topics = false;
                tL_chatBannedRights4.send_plain = false;
                tL_chatBannedRights4.send_videos = false;
                tL_chatBannedRights4.send_photos = false;
                tL_chatBannedRights4.send_audios = false;
                tL_chatBannedRights4.send_docs = false;
                tL_chatBannedRights4.send_voices = false;
                tL_chatBannedRights4.send_roundvideos = false;
                tL_chatBannedRights4.edit_rank = false;
                tL_chatBannedRights4.send_reactions = false;
            }
            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.T;
            if (tL_chatBannedRights5.change_info || this.I) {
                z3 = true;
            } else {
                z3 = true;
                tL_chatAdminRights2.change_info = true;
            }
            if (!tL_chatBannedRights5.pin_messages) {
                tL_chatAdminRights2.pin_messages = z3;
            }
            z4 = false;
        } else {
            if (i == 1) {
                this.T = tL_chatBannedRights;
                if (tL_chatBannedRights == null) {
                    tL_chatBannedRights3 = new TLRPC.TL_chatBannedRights();
                    this.T = tL_chatBannedRights3;
                    tL_chatBannedRights3.view_messages = false;
                    tL_chatBannedRights3.send_media = false;
                    tL_chatBannedRights3.send_messages = false;
                    tL_chatBannedRights3.embed_links = false;
                    tL_chatBannedRights3.send_stickers = false;
                    tL_chatBannedRights3.send_gifs = false;
                    tL_chatBannedRights3.send_games = false;
                    tL_chatBannedRights3.send_inline = false;
                    tL_chatBannedRights3.send_polls = false;
                    tL_chatBannedRights3.invite_users = false;
                    tL_chatBannedRights3.change_info = false;
                    tL_chatBannedRights3.pin_messages = false;
                    tL_chatBannedRights3.manage_topics = false;
                    tL_chatBannedRights3.send_plain = false;
                    tL_chatBannedRights3.send_videos = false;
                    tL_chatBannedRights3.send_photos = false;
                    tL_chatBannedRights3.send_audios = false;
                    tL_chatBannedRights3.send_docs = false;
                    tL_chatBannedRights3.send_voices = false;
                    tL_chatBannedRights3.send_roundvideos = false;
                    tL_chatBannedRights3.edit_rank = false;
                    tL_chatBannedRights3.send_reactions = false;
                } else {
                    tL_chatBannedRights3 = tL_chatBannedRights;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights6 = new TLRPC.TL_chatBannedRights();
                this.S = tL_chatBannedRights6;
                if (tL_chatBannedRights2 == null) {
                    tL_chatBannedRights6.view_messages = false;
                    tL_chatBannedRights6.send_media = false;
                    tL_chatBannedRights6.send_messages = false;
                    tL_chatBannedRights6.embed_links = false;
                    tL_chatBannedRights6.send_stickers = false;
                    tL_chatBannedRights6.send_gifs = false;
                    tL_chatBannedRights6.send_games = false;
                    tL_chatBannedRights6.send_inline = false;
                    tL_chatBannedRights6.send_polls = false;
                    tL_chatBannedRights6.invite_users = false;
                    tL_chatBannedRights6.change_info = false;
                    tL_chatBannedRights6.pin_messages = false;
                    tL_chatBannedRights6.manage_topics = false;
                    tL_chatBannedRights6.edit_rank = false;
                    tL_chatBannedRights6.send_reactions = false;
                } else {
                    tL_chatBannedRights6.view_messages = tL_chatBannedRights2.view_messages;
                    tL_chatBannedRights6.send_messages = tL_chatBannedRights2.send_messages;
                    tL_chatBannedRights6.send_media = tL_chatBannedRights2.send_media;
                    tL_chatBannedRights6.send_stickers = tL_chatBannedRights2.send_stickers;
                    tL_chatBannedRights6.send_gifs = tL_chatBannedRights2.send_gifs;
                    tL_chatBannedRights6.send_games = tL_chatBannedRights2.send_games;
                    tL_chatBannedRights6.send_inline = tL_chatBannedRights2.send_inline;
                    tL_chatBannedRights6.embed_links = tL_chatBannedRights2.embed_links;
                    tL_chatBannedRights6.send_polls = tL_chatBannedRights2.send_polls;
                    tL_chatBannedRights6.invite_users = tL_chatBannedRights2.invite_users;
                    tL_chatBannedRights6.change_info = tL_chatBannedRights2.change_info;
                    tL_chatBannedRights6.pin_messages = tL_chatBannedRights2.pin_messages;
                    tL_chatBannedRights6.until_date = tL_chatBannedRights2.until_date;
                    tL_chatBannedRights6.manage_topics = tL_chatBannedRights2.manage_topics;
                    tL_chatBannedRights6.send_photos = tL_chatBannedRights2.send_photos;
                    tL_chatBannedRights6.send_videos = tL_chatBannedRights2.send_videos;
                    tL_chatBannedRights6.send_roundvideos = tL_chatBannedRights2.send_roundvideos;
                    tL_chatBannedRights6.send_audios = tL_chatBannedRights2.send_audios;
                    tL_chatBannedRights6.send_voices = tL_chatBannedRights2.send_voices;
                    tL_chatBannedRights6.send_docs = tL_chatBannedRights2.send_docs;
                    tL_chatBannedRights6 = this.S;
                    tL_chatBannedRights6.send_plain = tL_chatBannedRights2.send_plain;
                    tL_chatBannedRights6.edit_rank = tL_chatBannedRights2.edit_rank;
                    tL_chatBannedRights6.send_reactions = tL_chatBannedRights2.send_reactions;
                }
                if (tL_chatBannedRights3.view_messages) {
                    tL_chatBannedRights6.view_messages = true;
                }
                if (tL_chatBannedRights3.send_messages) {
                    tL_chatBannedRights6.send_messages = true;
                }
                if (tL_chatBannedRights3.send_media) {
                    tL_chatBannedRights6.send_media = true;
                }
                if (tL_chatBannedRights3.send_stickers) {
                    tL_chatBannedRights6.send_stickers = true;
                }
                if (tL_chatBannedRights3.send_gifs) {
                    tL_chatBannedRights6.send_gifs = true;
                }
                if (tL_chatBannedRights3.send_games) {
                    tL_chatBannedRights6.send_games = true;
                }
                if (tL_chatBannedRights3.send_inline) {
                    tL_chatBannedRights6.send_inline = true;
                }
                if (tL_chatBannedRights3.embed_links) {
                    tL_chatBannedRights6.embed_links = true;
                }
                if (tL_chatBannedRights3.send_polls) {
                    tL_chatBannedRights6.send_polls = true;
                }
                if (tL_chatBannedRights3.invite_users) {
                    tL_chatBannedRights6.invite_users = true;
                }
                if (tL_chatBannedRights3.change_info) {
                    tL_chatBannedRights6.change_info = true;
                }
                if (tL_chatBannedRights3.pin_messages) {
                    tL_chatBannedRights6.pin_messages = true;
                }
                if (tL_chatBannedRights3.edit_rank) {
                    tL_chatBannedRights6.edit_rank = true;
                }
                if (tL_chatBannedRights3.send_reactions) {
                    tL_chatBannedRights6.send_reactions = true;
                }
                if (tL_chatBannedRights3.manage_topics) {
                    tL_chatBannedRights6.manage_topics = true;
                }
                if (tL_chatBannedRights3.send_photos) {
                    tL_chatBannedRights6.send_photos = true;
                }
                if (tL_chatBannedRights3.send_videos) {
                    tL_chatBannedRights6.send_videos = true;
                }
                if (tL_chatBannedRights3.send_audios) {
                    tL_chatBannedRights6.send_audios = true;
                }
                if (tL_chatBannedRights3.send_docs) {
                    tL_chatBannedRights6.send_docs = true;
                }
                if (tL_chatBannedRights3.send_voices) {
                    tL_chatBannedRights6.send_voices = true;
                }
                if (tL_chatBannedRights3.send_roundvideos) {
                    tL_chatBannedRights6.send_roundvideos = true;
                }
                if (tL_chatBannedRights3.send_plain) {
                    tL_chatBannedRights6.send_plain = true;
                }
                this.V = yg2.D(tL_chatBannedRights6);
                if (tL_chatBannedRights2 != null && tL_chatBannedRights2.view_messages) {
                    z5 = false;
                }
                this.e1 = z5;
            }
            z4 = false;
        }
        A0(z4);
    }

    public static TLRPC.TL_chatAdminRights m0(boolean z) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
        tL_chatAdminRights.manage_linked_peers = z;
        tL_chatAdminRights.manage_ranks = z;
        tL_chatAdminRights.manage_welcome_messages = z;
        tL_chatAdminRights.manage_direct_messages = z;
        tL_chatAdminRights.delete_stories = z;
        tL_chatAdminRights.edit_stories = z;
        tL_chatAdminRights.post_stories = z;
        tL_chatAdminRights.manage_topics = z;
        tL_chatAdminRights.manage_call = z;
        tL_chatAdminRights.add_admins = z;
        tL_chatAdminRights.pin_messages = z;
        tL_chatAdminRights.invite_users = z;
        tL_chatAdminRights.ban_users = z;
        tL_chatAdminRights.delete_messages = z;
        tL_chatAdminRights.edit_messages = z;
        tL_chatAdminRights.post_messages = z;
        tL_chatAdminRights.change_info = z;
        return tL_chatAdminRights;
    }

    public static TLRPC.TL_chatAdminRights x0(TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatAdminRights tL_chatAdminRights2) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = new TLRPC.TL_chatAdminRights();
        boolean z = true;
        tL_chatAdminRights3.change_info = tL_chatAdminRights.change_info || tL_chatAdminRights2.change_info;
        tL_chatAdminRights3.post_messages = tL_chatAdminRights.post_messages || tL_chatAdminRights2.post_messages;
        tL_chatAdminRights3.edit_messages = tL_chatAdminRights.edit_messages || tL_chatAdminRights2.edit_messages;
        tL_chatAdminRights3.delete_messages = tL_chatAdminRights.delete_messages || tL_chatAdminRights2.delete_messages;
        tL_chatAdminRights3.ban_users = tL_chatAdminRights.ban_users || tL_chatAdminRights2.ban_users;
        tL_chatAdminRights3.invite_users = tL_chatAdminRights.invite_users || tL_chatAdminRights2.invite_users;
        tL_chatAdminRights3.pin_messages = tL_chatAdminRights.pin_messages || tL_chatAdminRights2.pin_messages;
        tL_chatAdminRights3.manage_ranks = tL_chatAdminRights.manage_ranks || tL_chatAdminRights2.manage_ranks;
        tL_chatAdminRights3.add_admins = tL_chatAdminRights.add_admins || tL_chatAdminRights2.add_admins;
        tL_chatAdminRights3.manage_call = tL_chatAdminRights.manage_call || tL_chatAdminRights2.manage_call;
        tL_chatAdminRights3.manage_topics = tL_chatAdminRights.manage_topics || tL_chatAdminRights2.manage_topics;
        tL_chatAdminRights3.post_stories = tL_chatAdminRights.post_stories || tL_chatAdminRights2.post_stories;
        tL_chatAdminRights3.edit_stories = tL_chatAdminRights.edit_stories || tL_chatAdminRights2.edit_stories;
        tL_chatAdminRights3.delete_stories = tL_chatAdminRights.delete_stories || tL_chatAdminRights2.delete_stories;
        tL_chatAdminRights3.manage_direct_messages = tL_chatAdminRights.manage_direct_messages || tL_chatAdminRights2.manage_direct_messages;
        tL_chatAdminRights3.manage_welcome_messages = tL_chatAdminRights.manage_welcome_messages || tL_chatAdminRights2.manage_welcome_messages;
        if (!tL_chatAdminRights.manage_linked_peers && !tL_chatAdminRights2.manage_linked_peers) {
            z = false;
        }
        tL_chatAdminRights3.manage_linked_peers = z;
        return tL_chatAdminRights3;
    }

    public final void A0(boolean z) {
        int i;
        int i2;
        int min = Math.min(this.w0, this.x0);
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.C0 = -1;
        this.D0 = -1;
        this.R0 = -1;
        this.T0 = -1;
        this.U0 = -1;
        this.V0 = -1;
        this.W0 = -1;
        this.Y0 = -1;
        this.Z0 = -1;
        this.a1 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.H0 = -1;
        this.I0 = -1;
        this.J0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.P0 = -1;
        this.Q0 = -1;
        this.B0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        int i3 = 3;
        this.Z = 3;
        int i4 = 8;
        boolean z2 = this.J;
        boolean z3 = this.I;
        boolean z4 = this.K;
        int i5 = this.H;
        if (i5 == 0 || i5 == 2) {
            if (z2) {
                this.b0 = 3;
                this.r0 = 4;
                this.h0 = 5;
                this.Z = 7;
                this.j0 = 6;
                i3 = 7;
            } else if (z3) {
                this.b0 = 3;
                this.Z = 5;
                this.R0 = 4;
                if (this.S0) {
                    this.T0 = 5;
                    this.U0 = 6;
                    this.Z = 8;
                    this.V0 = 7;
                } else {
                    i4 = 5;
                }
                int i6 = i4 + 1;
                this.Z = i6;
                this.W0 = i4;
                if (this.X0) {
                    this.Y0 = i6;
                    int i7 = i4 + 3;
                    this.Z0 = i4 + 2;
                    int i8 = i4 + 4;
                    this.Z = i8;
                    this.a1 = i7;
                    i6 = i8;
                }
                this.d0 = i6;
                this.e0 = i6 + 1;
                this.k0 = i6 + 2;
                this.O0 = i6 + 3;
                int i9 = i6 + 5;
                this.h0 = i6 + 4;
                i3 = i6 + 6;
                this.Z = i3;
                this.j0 = i9;
            } else {
                if (i5 == 2) {
                    this.Z = 4;
                    this.a0 = 3;
                    i3 = 4;
                }
                this.b0 = i3;
                this.g0 = i3 + 1;
                this.j0 = i3 + 2;
                this.k0 = i3 + 3;
                int i10 = i3 + 5;
                this.Z = i10;
                this.l0 = i3 + 4;
                if (i5 != 2) {
                    this.Z = i3 + 6;
                    this.m0 = i10;
                }
                if (yg2.T(this.x)) {
                    int i11 = this.Z;
                    int i12 = i11 + 1;
                    this.Z = i12;
                    this.W0 = i11;
                    if (this.X0) {
                        this.Y0 = i12;
                        this.Z0 = i11 + 2;
                        this.Z = i11 + 4;
                        this.a1 = i11 + 3;
                    }
                }
                int i13 = this.Z;
                this.e0 = i13;
                this.O0 = i13 + 1;
                this.h0 = i13 + 2;
                int i14 = i13 + 4;
                this.Z = i14;
                this.i0 = i13 + 3;
                if (z4) {
                    i3 = i13 + 5;
                    this.Z = i3;
                    this.q0 = i14;
                } else {
                    i3 = i14;
                }
                if (this.Y) {
                    int i15 = i3 + 1;
                    this.o0 = i3;
                    i3 += 2;
                    this.Z = i3;
                    this.p0 = i15;
                }
            }
        } else if (i5 == 1) {
            this.C0 = 3;
            this.Z = 5;
            this.D0 = 4;
            if (this.E0) {
                this.F0 = 5;
                this.G0 = 6;
                this.I0 = 7;
                this.H0 = 8;
                this.J0 = 9;
                this.K0 = 10;
                this.L0 = 11;
                this.M0 = 12;
                this.N0 = 13;
                i2 = 15;
                this.Z = 15;
                this.n0 = 14;
            } else {
                i2 = 5;
            }
            this.k0 = i2;
            this.l0 = i2 + 1;
            this.m0 = i2 + 2;
            int i16 = i2 + 4;
            this.Z = i16;
            this.b0 = i2 + 3;
            if (z4) {
                int i17 = i2 + 5;
                this.Z = i17;
                this.q0 = i16;
                i16 = i17;
            }
            this.P0 = i16;
            int i18 = i16 + 2;
            this.Z = i18;
            this.Q0 = i16 + 1;
            i3 = i18;
        }
        boolean z5 = this.M;
        TLRPC.User user = this.w;
        if (z5) {
            if (!z3 && (i5 == 0 || ((i5 == 2 && this.O) || i5 == 1))) {
                this.s0 = i3;
                int i19 = i3 + 2;
                this.z0 = i3 + 1;
                i3 += 3;
                this.Z = i3;
                this.A0 = i19;
            }
            TLRPC.Chat chat = this.x;
            if (chat != null && chat.creator && i5 == 0) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
                if (!z3 ? !(!tL_chatAdminRights.change_info || !tL_chatAdminRights.delete_messages || !tL_chatAdminRights.ban_users || !tL_chatAdminRights.invite_users || !tL_chatAdminRights.pin_messages || !tL_chatAdminRights.manage_ranks || !tL_chatAdminRights.add_admins || !tL_chatAdminRights.manage_call || ((z4 && !tL_chatAdminRights.manage_topics) || !tL_chatAdminRights.manage_welcome_messages)) : !(!tL_chatAdminRights.change_info || !tL_chatAdminRights.post_messages || !tL_chatAdminRights.edit_messages || !tL_chatAdminRights.delete_messages || !tL_chatAdminRights.invite_users || !tL_chatAdminRights.add_admins || !tL_chatAdminRights.manage_call || !tL_chatAdminRights.post_stories || !tL_chatAdminRights.edit_stories || !tL_chatAdminRights.delete_stories || !tL_chatAdminRights.manage_direct_messages || !tL_chatAdminRights.manage_welcome_messages)) {
                    if (!user.bot && !z2) {
                        int i20 = this.s0;
                        if (i20 == -1) {
                            int i21 = i3 + 1;
                            this.Z = i21;
                            this.w0 = i3;
                            i3 = i21;
                        }
                        int i22 = i3 + 1;
                        this.Z = i22;
                        this.x0 = i3;
                        if (i20 != -1) {
                            i3 += 2;
                            this.Z = i3;
                            this.w0 = i22;
                        } else {
                            i3 = i22;
                        }
                    }
                }
            }
            if (this.e1) {
                if (this.s0 == -1) {
                    int i23 = i3 + 1;
                    this.Z = i23;
                    this.s0 = i3;
                    i3 = i23;
                }
                int i24 = i3 + 1;
                this.t0 = i3;
                i3 += 2;
                this.Z = i3;
                this.u0 = i24;
            }
        } else {
            if (i5 != 0) {
                i = i3 + 1;
                this.Z = i;
                this.s0 = i3;
            } else if (z3 || (this.W.isEmpty() && !(this.x.creator && zfe.D(user)))) {
                int i25 = this.Z;
                i = i25 + 1;
                this.Z = i;
                this.v0 = i25;
            } else {
                int i26 = this.Z;
                this.s0 = i26;
                this.Z = i26 + 2;
                this.z0 = i26 + 1;
                if (this.x.creator && zfe.D(user)) {
                    int i27 = this.Z;
                    i = i27 + 1;
                    this.Z = i;
                    this.A0 = i27;
                } else {
                    int i28 = this.Z;
                    i = i28 + 1;
                    this.Z = i;
                    this.v0 = i28;
                }
            }
            i3 = i;
        }
        if (i5 == 2) {
            this.Z = i3 + 1;
            this.B0 = i3;
        }
        if (z) {
            int i29 = this.w0;
            if (min == -1) {
                if (i29 != -1) {
                    this.a.p(Math.min(i29, this.x0), 2);
                }
            } else if (i29 == -1) {
                this.a.q(min, 2);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.y5));
        hashSet.add(Integer.valueOf(ord.x5));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.B6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.j7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        n4b n4bVar = this.simpleActionBar;
        int i2 = this.H;
        if (i2 == 0) {
            n4bVar.setTitle(qo6.M0(2131751255, null));
        } else if (i2 == 2) {
            n4bVar.setTitle(qo6.M0(2131754456, null));
        } else {
            n4bVar.setTitle(qo6.M0(2131743176, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 28));
        if (this.M || (!this.I && this.x.creator && zfe.D(this.w))) {
            this.h = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        }
        xa1 xa1Var = new xa1(this, context, (byte) 1);
        this.fragmentView = xa1Var;
        xa1Var.setFocusableInTouchMode(true);
        cw cwVar = new cw((byte) 12, context, (Object) this);
        this.b = cwVar;
        boolean z = false;
        cwVar.setClipChildren(i2 != 2);
        yt ytVar = new yt((byte) 4, i, z);
        this.c = ytVar;
        ytVar.E = (byte) 100;
        this.b.setLayoutManager(ytVar);
        cw cwVar2 = this.b;
        th2 th2Var = new th2(this, context);
        this.a = th2Var;
        cwVar2.setAdapter(th2Var);
        lh3 lh3Var = new lh3();
        if (i2 == 2) {
            this.b.setResetSelectorOnChanged(false);
        }
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.b.setItemAnimator(lh3Var);
        this.b.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        xa1Var.addView(this.b, tzg.c(-1.0f, -1));
        this.b.z1();
        this.b.setOnScrollListener(new x(this, (byte) 26));
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 10));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            TLRPC.Chat chat = this.x;
            if (chat == null || chatFull.id != chat.id) {
                return;
            }
            this.y = chatFull;
            l0();
            return;
        }
        if (i == e38.A1) {
            if ((-this.s) == ((Long) objArr[0]).longValue()) {
                yw5 yw5Var = this.parentLayout;
                if (yw5Var == null || yw5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 1);
        arrayList.add(new ssd(this.b, 0, new Class[]{kod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.O6));
        arrayList.add(new ssd(this.b, 0, new Class[]{kod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.P6));
        arrayList.add(new ssd(this.b, 262144, new Class[]{or5.class}, new String[]{"textView2"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd(this.b, 0, new Class[]{ife.class}, new String[]{"statusColor"}, (Drawable[]) null, be2Var, ord.s6));
        arrayList.add(new ssd(this.b, 0, new Class[]{ife.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        arrayList.add(new ssd((View) null, 0, new Class[]{jm3.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.k5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.T;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final boolean k0(boolean z) {
        int i = this.H;
        if (i != 2) {
            if (!(i == 1 ? this.V.equals(yg2.D(this.S)) : this.X.equals(this.W))) {
                byte b = 0;
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qo6.M0(2131743175, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(qo6.a0("UserRestrictionsApplyChangesText", null, 2131743174, kq7.w1(this.currentAccount).O0(Long.valueOf(this.s)).title));
                    alertDialog$Builder.j(qo6.M0(2131754169, null), new lh2(this, b));
                    alertDialog$Builder.g(qo6.M0(2131747145, null), new lh2(this, (byte) 4));
                    showDialog(dfVar);
                }
                return false;
            }
        }
        return true;
    }

    public final void l0() {
        boolean z;
        TLRPC.User user;
        int i = this.o0;
        if (i >= 0) {
            kod kodVar = (kod) this.c.m(i);
            if (kodVar == null) {
                this.a.g(this.o0);
                return;
            }
            TLRPC.ChatFull chatFull = this.y;
            if (chatFull != null && (user = this.w) != null) {
                if ((this.r ? this.n : chatFull.guard_bot_id) == user.id) {
                    z = true;
                    kodVar.setChecked(z);
                }
            }
            z = false;
            kodVar.setChecked(z);
        }
    }

    public final void n0(d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getParentActivity() == null) {
            return;
        }
        if (d4cVar != null && !yg2.T(this.x)) {
            kq7.w1(this.currentAccount).R(getParentActivity(), this.s, this, new dg((Object) this, (Object) d4cVar, (Object) twoStepVerificationActivity, (byte) 29), null);
            return;
        }
        jyc jycVar = new jyc();
        if (yg2.T(this.x)) {
            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
            jycVar.channel = tL_inputChannel;
            TLRPC.Chat chat = this.x;
            tL_inputChannel.channel_id = chat.id;
            tL_inputChannel.access_hash = chat.access_hash;
        } else {
            jycVar.channel = new TLRPC.TL_inputChannelEmpty();
        }
        jycVar.password = d4cVar != null ? d4cVar : new c4c();
        jycVar.user_id = getMessagesController().u1(this.w);
        getConnectionsManager().sendRequest(jycVar, new rw0((Object) this, (Object) d4cVar, (Object) twoStepVerificationActivity, (Object) jycVar, (byte) 4));
    }

    public final boolean o0() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
        boolean z = tL_chatAdminRights.change_info;
        boolean z2 = this.K;
        if (z && tL_chatAdminRights.delete_messages && tL_chatAdminRights.ban_users && tL_chatAdminRights.invite_users && tL_chatAdminRights.pin_messages && tL_chatAdminRights.manage_ranks && ((!z2 || tL_chatAdminRights.manage_topics) && tL_chatAdminRights.manage_call && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous)) {
            return true;
        }
        if (z || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || tL_chatAdminRights.pin_messages || tL_chatAdminRights.manage_ranks) {
            return false;
        }
        return ((z2 && tL_chatAdminRights.manage_topics) || tL_chatAdminRights.manage_call || tL_chatAdminRights.add_admins || tL_chatAdminRights.anonymous) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return k0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.A1);
        getNotificationCenter().b(this, e38.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.A1);
        getNotificationCenter().n(this, e38.V);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        th2 th2Var = this.a;
        if (th2Var != null) {
            th2Var.f();
        }
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0(mgf mgfVar, View view) {
        int intValue = ((Integer) view.getTag()).intValue();
        if (intValue == 0) {
            this.S.until_date = 0;
            this.a.g(this.Q0);
        } else if (intValue == 1) {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 86400;
            this.a.g(this.Q0);
        } else if (intValue == 2) {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 604800;
            this.a.g(this.Q0);
        } else if (intValue != 3) {
            byte b = 4;
            if (intValue == 4) {
                Calendar calendar = Calendar.getInstance();
                try {
                    DatePickerDialog datePickerDialog = new DatePickerDialog(getParentActivity(), new DatePickerDialog.OnDateSetListener() { // from class: oh2
                        @Override // android.app.DatePickerDialog.OnDateSetListener
                        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                            final uh2 uh2Var = uh2.this;
                            uh2Var.getClass();
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.clear();
                            calendar2.set(i, i2, i3);
                            final int time = (int) (calendar2.getTime().getTime() / 1000);
                            try {
                                TimePickerDialog timePickerDialog = new TimePickerDialog(uh2Var.getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: qh2
                                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                                    public final void onTimeSet(TimePicker timePicker, int i4, int i5) {
                                        uh2 uh2Var2 = uh2.this;
                                        uh2Var2.S.until_date = (i5 * 60) + (i4 * 3600) + time;
                                        uh2Var2.a.g(uh2Var2.Q0);
                                    }
                                }, 0, 0, true);
                                timePickerDialog.setButton(-1, qo6.M0(2131745106, null), timePickerDialog);
                                timePickerDialog.setButton(-2, qo6.M0(2131752532, null), new ph2());
                                uh2Var.showDialog(timePickerDialog);
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                        }
                    }, calendar.get(1), calendar.get(2), calendar.get(5));
                    DatePicker datePicker = datePickerDialog.getDatePicker();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.set(11, calendar2.getMinimum(11));
                    calendar2.set(12, calendar2.getMinimum(12));
                    calendar2.set(13, calendar2.getMinimum(13));
                    calendar2.set(14, calendar2.getMinimum(14));
                    datePicker.setMinDate(calendar2.getTimeInMillis());
                    calendar2.setTimeInMillis(System.currentTimeMillis() + 31536000000L);
                    calendar2.set(11, calendar2.getMaximum(11));
                    calendar2.set(12, calendar2.getMaximum(12));
                    calendar2.set(13, calendar2.getMaximum(13));
                    calendar2.set(14, calendar2.getMaximum(14));
                    datePicker.setMaxDate(calendar2.getTimeInMillis());
                    datePickerDialog.setButton(-1, qo6.M0(2131745106, null), datePickerDialog);
                    datePickerDialog.setButton(-2, qo6.M0(2131752532, null), new ph2());
                    datePickerDialog.setOnShowListener(new ci(datePicker, b));
                    showDialog(datePickerDialog);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 2592000;
            this.a.g(this.Q0);
        }
        ((d01) mgfVar.b).z0.run();
    }

    public final void q0(long j) {
        TLRPC.ChatFull chatFull = this.y;
        long j2 = chatFull != null ? chatFull.guard_bot_id : 0L;
        TLRPC.User b2 = j2 != 0 ? getMessagesController().b2(Long.valueOf(j2)) : null;
        if (b2 != null && j != 0 && b2.id != j) {
            new zp5(getParentActivity(), this.resourceProvider, b2, this.w, new mh2(this, j, (byte) 0)).show();
            return;
        }
        this.n = j;
        this.r = true;
        l0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:266:0x0481, code lost:
    
        if (r8.change_info != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04d5, code lost:
    
        if (r8.pin_messages != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0503, code lost:
    
        if (r7.creator == false) goto L294;
     */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0760  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(Context context, View view, int i) {
        kod kodVar;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.Chat chat;
        boolean z5;
        boolean z6;
        boolean z7;
        View m;
        boolean z8 = this.M;
        int i2 = this.H;
        if (z8 || (this.x.creator && i2 == 0 && i == this.i0)) {
            if (i == this.D0) {
                if (!(view instanceof kod) || ((kod) view).isEnabled()) {
                    this.E0 = !this.E0;
                    A0(false);
                    this.a.g(this.D0);
                    boolean z9 = this.E0;
                    th2 th2Var = this.a;
                    int i3 = this.D0 + 1;
                    if (z9) {
                        th2Var.p(i3, 10);
                        return;
                    } else {
                        th2Var.q(i3, 10);
                        return;
                    }
                }
                return;
            }
            int i4 = this.R0;
            int i5 = 3;
            if (i == i4) {
                if (!(view instanceof kod) || ((kod) view).isEnabled()) {
                    this.S0 = !this.S0;
                    A0(false);
                    this.a.g(this.R0);
                    boolean z10 = this.S0;
                    th2 th2Var2 = this.a;
                    int i6 = this.R0 + 1;
                    if (z10) {
                        th2Var2.p(i6, 3);
                        return;
                    } else {
                        th2Var2.q(i6, 3);
                        return;
                    }
                }
                return;
            }
            int i7 = this.W0;
            if (i == i7) {
                if (!(view instanceof kod) || ((kod) view).isEnabled()) {
                    this.X0 = !this.X0;
                    A0(false);
                    this.a.g(this.W0);
                    boolean z11 = this.X0;
                    th2 th2Var3 = this.a;
                    int i8 = this.W0 + 1;
                    if (z11) {
                        th2Var3.p(i8, 3);
                        return;
                    } else {
                        th2Var3.q(i8, 3);
                        return;
                    }
                }
                return;
            }
            TLRPC.User user = this.w;
            if (i == 0) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            int i9 = this.t0;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
            if (i == i9) {
                if (i2 == 0) {
                    kq7.w1(this.currentAccount).k5(this.s, this.w, new TLRPC.TL_chatAdminRights(), this.W, this.I, getFragmentForAlert(0), this.d1, false, null, null, null);
                    rh2 rh2Var = this.b1;
                    if (rh2Var != null) {
                        rh2Var.b(0, tL_chatAdminRights, this.S, this.W);
                    }
                    finishFragment();
                    return;
                }
                if (i2 == 1) {
                    this.U = true;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = new TLRPC.TL_chatBannedRights();
                    this.S = tL_chatBannedRights2;
                    tL_chatBannedRights2.view_messages = true;
                    tL_chatBannedRights2.send_media = true;
                    tL_chatBannedRights2.send_messages = true;
                    tL_chatBannedRights2.send_stickers = true;
                    tL_chatBannedRights2.send_gifs = true;
                    tL_chatBannedRights2.send_games = true;
                    tL_chatBannedRights2.send_inline = true;
                    tL_chatBannedRights2.embed_links = true;
                    tL_chatBannedRights2.pin_messages = true;
                    tL_chatBannedRights2.edit_rank = true;
                    tL_chatBannedRights2.send_reactions = true;
                    tL_chatBannedRights2.send_polls = true;
                    tL_chatBannedRights2.invite_users = true;
                    tL_chatBannedRights2.change_info = true;
                    tL_chatBannedRights2.manage_topics = true;
                    tL_chatBannedRights2.until_date = 0;
                    w0(true);
                    return;
                }
                return;
            }
            if (i == this.x0) {
                n0(null, null);
                return;
            }
            if (i == this.Q0) {
                if (getParentActivity() != null) {
                    mgf mgfVar = new mgf(context, (krd) null);
                    Object obj = mgfVar.b;
                    ((d01) obj).w0 = false;
                    LinearLayout j = de9.j(context, 1);
                    or5 or5Var = new or5(context, ord.h5, 23, 15, false, null);
                    or5Var.setHeight(47);
                    or5Var.setText(qo6.M0(2131743163, null));
                    j.addView(or5Var);
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    j.addView(linearLayout, tzg.o(-1, -2));
                    int i10 = 5;
                    xz0[] xz0VarArr = new xz0[5];
                    int i11 = 0;
                    while (i11 < i10) {
                        xz0 xz0Var = new xz0(0, null, context);
                        xz0VarArr[i11] = xz0Var;
                        xz0Var.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
                        xz0VarArr[i11].setTag(Integer.valueOf(i11));
                        xz0VarArr[i11].setBackgroundDrawable(ord.L0(false));
                        xz0VarArr[i11].a(i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != i5 ? qo6.M0(2131743164, null) : qo6.G(1, "Months", new Object[0]) : qo6.G(1, "Weeks", new Object[0]) : qo6.G(1, "Days", new Object[0]) : qo6.M0(2131743133, null), 0, null, false);
                        linearLayout.addView(xz0VarArr[i11], tzg.o(-1, -2));
                        xz0VarArr[i11].setOnClickListener(new pe1((Object) this, (Object) mgfVar, (byte) 19));
                        i11++;
                        i10 = 5;
                        i5 = 3;
                    }
                    d01 d01Var = (d01) obj;
                    d01Var.Q = j;
                    showDialog(d01Var);
                    return;
                }
                return;
            }
            boolean z12 = view instanceof al2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = this.T;
            if (z12) {
                al2 al2Var = (al2) view;
                int i12 = this.T0;
                if (i == i12 || i == this.U0 || i == this.V0) {
                    if (i == i12) {
                        z5 = !tL_chatAdminRights.post_messages;
                        tL_chatAdminRights.post_messages = z5;
                    } else if (i == this.U0) {
                        z5 = !tL_chatAdminRights.edit_messages;
                        tL_chatAdminRights.edit_messages = z5;
                    } else {
                        z5 = !tL_chatAdminRights.delete_messages;
                        tL_chatAdminRights.delete_messages = z5;
                    }
                    this.a.g(i4);
                    al2Var.c(z5, true);
                    return;
                }
                int i13 = this.Y0;
                if (i == i13 || i == this.Z0 || i == this.a1) {
                    if (i == i13) {
                        z6 = !tL_chatAdminRights.post_stories;
                        tL_chatAdminRights.post_stories = z6;
                    } else if (i == this.Z0) {
                        z6 = !tL_chatAdminRights.edit_stories;
                        tL_chatAdminRights.edit_stories = z6;
                    } else {
                        z6 = !tL_chatAdminRights.delete_stories;
                        tL_chatAdminRights.delete_stories = z6;
                    }
                    this.a.g(i7);
                    al2Var.c(z6, true);
                    return;
                }
                if (i2 != 1 || this.S == null) {
                    return;
                }
                al2Var.b();
                if (al2Var.r.b != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = qo6.M0(2131743168, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131743167, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.show();
                        return;
                    }
                    return;
                }
                if (i == this.F0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights4 = this.S;
                    z7 = !tL_chatBannedRights4.send_photos;
                    tL_chatBannedRights4.send_photos = z7;
                } else if (i == this.G0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.S;
                    z7 = !tL_chatBannedRights5.send_videos;
                    tL_chatBannedRights5.send_videos = z7;
                } else if (i == this.H0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights6 = this.S;
                    z7 = !tL_chatBannedRights6.send_audios;
                    tL_chatBannedRights6.send_audios = z7;
                } else if (i == this.n0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights7 = this.S;
                    z7 = !tL_chatBannedRights7.send_reactions;
                    tL_chatBannedRights7.send_reactions = z7;
                } else if (i == this.I0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights8 = this.S;
                    z7 = !tL_chatBannedRights8.send_docs;
                    tL_chatBannedRights8.send_docs = z7;
                } else if (i == this.K0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights9 = this.S;
                    z7 = !tL_chatBannedRights9.send_roundvideos;
                    tL_chatBannedRights9.send_roundvideos = z7;
                } else if (i == this.J0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights10 = this.S;
                    z7 = !tL_chatBannedRights10.send_voices;
                    tL_chatBannedRights10.send_voices = z7;
                } else if (i == this.L0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights11 = this.S;
                    z7 = !tL_chatBannedRights11.send_stickers;
                    tL_chatBannedRights11.send_inline = z7;
                    tL_chatBannedRights11.send_gifs = z7;
                    tL_chatBannedRights11.send_games = z7;
                    tL_chatBannedRights11.send_stickers = z7;
                } else if (i == this.N0) {
                    if ((this.S.send_plain || tL_chatBannedRights3.send_plain) && (m = this.c.m(this.C0)) != null) {
                        an.G3(m);
                        oz0.H.a();
                        return;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights12 = this.S;
                        z7 = !tL_chatBannedRights12.embed_links;
                        tL_chatBannedRights12.embed_links = z7;
                    }
                } else if (i == this.M0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights13 = this.S;
                    z7 = !tL_chatBannedRights13.send_polls;
                    tL_chatBannedRights13.send_polls = z7;
                } else {
                    z7 = false;
                }
                this.a.g(this.D0);
                al2Var.c(!z7, true);
                return;
            }
            if (view instanceof kod) {
                kod kodVar2 = (kod) view;
                Switch r2 = kodVar2.d;
                if (r2.J != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                        String M02 = qo6.M0(2131743168, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = M02;
                        dfVar2.X = qo6.M0(2131743167, null);
                        alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                        dfVar2.show();
                        return;
                    }
                    return;
                }
                if (!kodVar2.isEnabled()) {
                    if (i2 == 2 || i2 == 0) {
                        if ((i != this.b0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.change_info) && ((i != this.l0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.pin_messages) && (i != this.m0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.edit_rank))) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = qo6.M0(2131743168, null);
                        df dfVar3 = alertDialog$Builder3.a;
                        dfVar3.V = M03;
                        dfVar3.X = qo6.M0(2131743166, null);
                        alertDialog$Builder3.j(qo6.M0(2131747396, null), null);
                        dfVar3.show();
                        return;
                    }
                    return;
                }
                if (i2 != 2 && i != this.o0) {
                    kodVar2.setChecked(!r2.h);
                }
                boolean z13 = r2.h;
                if (i == this.a0) {
                    z13 = !this.O;
                    this.O = z13;
                    FrameLayout frameLayout = this.e;
                    if (frameLayout != null) {
                        frameLayout.invalidate();
                    }
                    int childCount = this.b.getChildCount();
                    for (int i14 = 0; i14 < childCount; i14++) {
                        View childAt = this.b.getChildAt(i14);
                        this.b.getClass();
                        int U = RecyclerView.U(childAt);
                        if (childAt instanceof kod) {
                            boolean z14 = this.O;
                            if (z14) {
                                int i15 = this.a0;
                                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = this.R;
                                if (U == i15) {
                                    z4 = tL_chatAdminRights2.add_admins || ((chat = this.x) != null && chat.creator);
                                    z3 = z14;
                                } else if (U == this.b0) {
                                    z3 = tL_chatAdminRights.change_info;
                                    if (tL_chatAdminRights2.change_info) {
                                    }
                                    z4 = false;
                                } else if (U == this.c0) {
                                    z3 = tL_chatAdminRights.post_messages;
                                    z4 = tL_chatAdminRights2.post_messages;
                                } else if (U == this.d0) {
                                    z3 = tL_chatAdminRights.manage_direct_messages;
                                    z4 = tL_chatAdminRights2.manage_direct_messages;
                                } else if (U == this.e0) {
                                    z3 = tL_chatAdminRights.manage_welcome_messages;
                                    z4 = tL_chatAdminRights2.manage_welcome_messages;
                                } else if (U == this.f0) {
                                    z3 = tL_chatAdminRights.edit_messages;
                                    z4 = tL_chatAdminRights2.edit_messages;
                                } else if (U == this.g0) {
                                    z3 = tL_chatAdminRights.delete_messages;
                                    z4 = tL_chatAdminRights2.delete_messages;
                                } else if (U == this.j0) {
                                    z3 = tL_chatAdminRights.ban_users;
                                    z4 = tL_chatAdminRights2.ban_users;
                                } else if (U == this.k0) {
                                    z3 = tL_chatAdminRights.invite_users;
                                    z4 = tL_chatAdminRights2.invite_users;
                                } else if (U == this.l0) {
                                    z3 = tL_chatAdminRights.pin_messages;
                                    if (tL_chatAdminRights2.pin_messages) {
                                    }
                                    z4 = false;
                                } else if (U == this.m0) {
                                    z3 = tL_chatAdminRights.manage_ranks;
                                    z4 = tL_chatAdminRights2.manage_ranks;
                                } else if (U == this.O0) {
                                    z3 = tL_chatAdminRights.manage_call;
                                    z4 = tL_chatAdminRights2.manage_call;
                                } else if (U == this.h0) {
                                    z3 = tL_chatAdminRights.add_admins;
                                    z4 = tL_chatAdminRights2.add_admins;
                                } else {
                                    if (U == this.i0) {
                                        z3 = tL_chatAdminRights.anonymous;
                                        if (!tL_chatAdminRights2.anonymous) {
                                            TLRPC.Chat chat2 = this.x;
                                            if (chat2 != null) {
                                            }
                                        }
                                        z4 = true;
                                    } else if (U == this.q0) {
                                        z3 = tL_chatAdminRights.manage_topics;
                                        z4 = tL_chatAdminRights2.manage_topics;
                                    } else if (U == this.r0) {
                                        z3 = tL_chatAdminRights.manage_linked_peers;
                                        z4 = tL_chatAdminRights2.manage_linked_peers;
                                    } else {
                                        z3 = false;
                                    }
                                    z4 = false;
                                }
                                kod kodVar3 = (kod) childAt;
                                kodVar3.setChecked(z3);
                                kodVar3.b(z4, true);
                            } else if ((U != this.b0 || tL_chatBannedRights3.change_info) && ((U != this.l0 || tL_chatBannedRights3.pin_messages) && (U != this.m0 || tL_chatBannedRights3.edit_rank))) {
                                kod kodVar4 = (kod) childAt;
                                kodVar4.setChecked(false);
                                kodVar4.b(U == this.a0, true);
                            } else {
                                kod kodVar5 = (kod) childAt;
                                kodVar5.setChecked(true);
                                kodVar5.b(false, false);
                            }
                        }
                    }
                    this.a.f();
                    ip ipVar = this.f;
                    if (ipVar != null) {
                        StringBuilder sb = new StringBuilder(qo6.M0(2131754452, null));
                        sb.append(" ");
                        sb.append(qo6.M0(this.O ? 2131754451 : 2131754450, null));
                        ipVar.c(sb.toString(), true, this.O);
                    }
                    ValueAnimator valueAnimator = this.f1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.f1 = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, this.O ? 1.0f : 0.0f);
                    this.f1 = ofFloat;
                    ofFloat.addUpdateListener(new vu1(this, (byte) 11));
                    this.f1.setDuration((long) (Math.abs(this.N - (this.O ? 1.0f : 0.0f)) * 200.0f));
                    this.f1.start();
                } else if (i != this.b0) {
                    if (i != this.c0) {
                        if (i == this.o0) {
                            String t = dm3.t(user);
                            String M04 = qo6.M0(2131754135, null);
                            String M05 = qo6.M0(!z13 ? 2131754144 : 2131754153, null);
                            boolean z15 = this.I;
                            SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, z13 ? z15 ? 2131754146 : 2131754145 : z15 ? 2131754137 : 2131754136, t));
                            mh2 mh2Var = new mh2(this, !z13 ? user.id : 0L, (byte) 1);
                            kodVar = kodVar2;
                            dl.s0(this, M04, X2, M05, false, mh2Var);
                        } else {
                            kodVar = kodVar2;
                            if (i == this.e0) {
                                z13 = !tL_chatAdminRights.manage_welcome_messages;
                                tL_chatAdminRights.manage_welcome_messages = z13;
                            } else if (i == this.d0) {
                                z13 = !tL_chatAdminRights.manage_direct_messages;
                                tL_chatAdminRights.manage_direct_messages = z13;
                            } else if (i == this.f0) {
                                z13 = !tL_chatAdminRights.edit_messages;
                                tL_chatAdminRights.edit_messages = z13;
                            } else if (i == this.g0) {
                                z13 = !tL_chatAdminRights.delete_messages;
                                tL_chatAdminRights.delete_messages = z13;
                            } else if (i == this.h0) {
                                z13 = !tL_chatAdminRights.add_admins;
                                tL_chatAdminRights.add_admins = z13;
                            } else if (i == this.i0) {
                                z13 = !tL_chatAdminRights.anonymous;
                                tL_chatAdminRights.anonymous = z13;
                            } else if (i == this.j0) {
                                z13 = !tL_chatAdminRights.ban_users;
                                tL_chatAdminRights.ban_users = z13;
                            } else if (i == this.O0) {
                                z13 = !tL_chatAdminRights.manage_call;
                                tL_chatAdminRights.manage_call = z13;
                            } else if (i == this.q0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !tL_chatAdminRights.manage_topics;
                                    tL_chatAdminRights.manage_topics = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights14 = this.S;
                                    z13 = !tL_chatBannedRights14.manage_topics;
                                    tL_chatBannedRights14.manage_topics = z13;
                                }
                            } else if (i == this.r0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !tL_chatAdminRights.manage_linked_peers;
                                    tL_chatAdminRights.manage_linked_peers = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights15 = this.S;
                                    z13 = !tL_chatBannedRights15.manage_linked_peers;
                                    tL_chatBannedRights15.manage_linked_peers = z13;
                                }
                            } else if (i == this.k0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !tL_chatAdminRights.invite_users;
                                    tL_chatAdminRights.invite_users = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights16 = this.S;
                                    z13 = !tL_chatBannedRights16.invite_users;
                                    tL_chatBannedRights16.invite_users = z13;
                                }
                            } else if (i == this.l0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !tL_chatAdminRights.pin_messages;
                                    tL_chatAdminRights.pin_messages = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights17 = this.S;
                                    z13 = !tL_chatBannedRights17.pin_messages;
                                    tL_chatBannedRights17.pin_messages = z13;
                                }
                            } else if (i == this.m0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !tL_chatAdminRights.manage_ranks;
                                    tL_chatAdminRights.manage_ranks = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights18 = this.S;
                                    z13 = !tL_chatBannedRights18.edit_rank;
                                    tL_chatBannedRights18.edit_rank = z13;
                                }
                            } else if (i2 == 1 && (tL_chatBannedRights = this.S) != null) {
                                if (i == this.C0) {
                                    z = !tL_chatBannedRights.send_plain;
                                    tL_chatBannedRights.send_plain = z;
                                } else {
                                    z = z13;
                                }
                                if (!z13 || ((tL_chatBannedRights.send_plain && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_inline && tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) || !tL_chatBannedRights.view_messages)) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    tL_chatBannedRights.view_messages = false;
                                }
                                int i16 = this.N0;
                                if (i16 >= 0) {
                                    this.a.g(i16);
                                }
                                int i17 = this.D0;
                                if (i17 >= 0) {
                                    this.a.g(i17);
                                }
                                z13 = z;
                                if (i2 == 2) {
                                    kodVar.setChecked((this.O && z13) ? true : z2);
                                }
                                A0(true);
                            }
                        }
                        z2 = false;
                        if (i2 == 2) {
                        }
                        A0(true);
                    }
                    z13 = !tL_chatAdminRights.post_messages;
                    tL_chatAdminRights.post_messages = z13;
                } else if (i2 == 0 || i2 == 2) {
                    z13 = !tL_chatAdminRights.change_info;
                    tL_chatAdminRights.change_info = z13;
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights19 = this.S;
                    z13 = !tL_chatBannedRights19.change_info;
                    tL_chatBannedRights19.change_info = z13;
                }
                kodVar = kodVar2;
                z2 = false;
                if (i2 == 2) {
                }
                A0(true);
            }
        }
    }

    public final /* synthetic */ void s0(d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity, long j) {
        if (j != 0) {
            this.s = j;
            this.x = kq7.w1(this.currentAccount).O0(Long.valueOf(j));
            n0(d4cVar, twoStepVerificationActivity);
        }
    }

    public final void t0(TLRPC.TL_error tL_error, d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity, jyc jycVar) {
        int i;
        TLRPC.User user = this.w;
        if (tL_error == null) {
            if (d4cVar != null) {
                this.b1.a(user);
                removeSelfFromStack();
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
                return;
            }
            return;
        }
        if (getParentActivity() != null) {
            boolean equals = "PASSWORD_HASH_INVALID".equals(tL_error.text);
            boolean z = this.I;
            byte b = 5;
            if (equals) {
                if (d4cVar == null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    df dfVar = alertDialog$Builder.a;
                    if (z) {
                        dfVar.V = qo6.M0(2131751245, null);
                    } else {
                        dfVar.V = qo6.M0(2131751238, null);
                    }
                    dfVar.X = an.X2(qo6.a0(null, null, 2131751216, this.x.title, zfe.k(user, true)));
                    alertDialog$Builder.j(qo6.M0(2131751219, null), new lh2(this, b));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    showDialog(dfVar);
                    return;
                }
                return;
            }
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new psc(), new jn(this, twoStepVerificationActivity, (byte) 22), 8);
                    return;
                }
                if (!tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                        twoStepVerificationActivity.finishFragment();
                    }
                    dl.e0(tL_error, this, z, this.J, jycVar);
                    return;
                }
                if (getParentActivity() == null || mfe.h(k5.a(this.currentAccount).a).p()) {
                    presentFragment(new d1e(1));
                    return;
                } else {
                    showDialog(new kh6(5, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131751220, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M0;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder2.n(linearLayout);
            TextView textView = new TextView(getParentActivity());
            int i2 = ord.d5;
            qsd.X(textView, i2, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((qo6.a0 ? 5 : 3) | 48);
            if (z) {
                de9.q("EditChannelAdminTransferAlertText", null, 2131751206, new Object[]{zfe.k(user, true)}, textView);
            } else {
                de9.q("EditAdminTransferAlertText", null, 2131751224, new Object[]{zfe.k(user, true)}, textView);
            }
            linearLayout.addView(textView, tzg.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(R.drawable.list_circle);
            imageView.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.s(imageView, i2, null, mode);
            TextView textView2 = new TextView(getParentActivity());
            qsd.X(textView2, i2, null);
            textView2.setTextSize(1, 16.0f);
            textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
            textView2.setText(an.X2(qo6.M0(2131751223, null)));
            if (qo6.a0) {
                linearLayout2.addView(textView2, tzg.o(-1, -2));
                linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, tzg.o(-2, -2));
                linearLayout2.addView(textView2, tzg.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getParentActivity());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getParentActivity());
            imageView2.setImageResource(R.drawable.list_circle);
            imageView2.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
            qsd.s(imageView2, i2, null, mode);
            TextView textView3 = new TextView(getParentActivity());
            qsd.X(textView3, i2, null);
            textView3.setTextSize(1, 16.0f);
            textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
            textView3.setText(an.X2(qo6.M0(2131751222, null)));
            if (qo6.a0) {
                linearLayout3.addView(textView3, tzg.o(-1, -2));
                i = 5;
                linearLayout3.addView(imageView2, tzg.r(-2, -2, 5));
            } else {
                i = 5;
                linearLayout3.addView(imageView2, tzg.o(-2, -2));
                linearLayout3.addView(textView3, tzg.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder2.j(qo6.M0(2131751214, null), new lh2(this, (byte) 6));
                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getParentActivity());
                qsd.X(textView4, i2, null);
                textView4.setTextSize(1, 16.0f);
                de9.p(textView4, (qo6.a0 ? i : 3) | 48, null, 2131751221);
                linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder2.g(qo6.M0(2131747396, null), null);
            }
            showDialog(dfVar2);
        }
    }

    public final void u0(long j) {
        if (j != 0) {
            this.s = j;
            this.x = kq7.w1(this.currentAccount).O0(Long.valueOf(j));
            w0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ boolean v0(TLRPC.TL_error tL_error) {
        y0(false);
        if (tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return true;
        }
        if (!yg2.T(this.x)) {
            kh6 kh6Var = new kh6(11, this.currentAccount, getResourceProvider(), getParentActivity(), this);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.w);
            kh6Var.p1(this.x, arrayList, null, null, null);
            kh6Var.show();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r1.codePointCount(0, r1.length()) > 16) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r0.o0() == false) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0(boolean z) {
        String str;
        uh2 uh2Var = this;
        if (uh2Var.L) {
            return;
        }
        boolean T = yg2.T(uh2Var.x);
        int i = uh2Var.H;
        byte b = 2;
        if (!T) {
            if (i != 1) {
                if (i == 0) {
                    if (uh2Var.o0()) {
                        if (uh2Var.z0 != -1) {
                            String str2 = uh2Var.W;
                        }
                    }
                }
                if (i == 2) {
                    if (uh2Var.W == null) {
                    }
                }
            }
            kq7.w1(uh2Var.currentAccount).R(uh2Var.getParentActivity(), uh2Var.s, uh2Var, new lh2(uh2Var, (byte) 7), null);
            return;
        }
        boolean z2 = uh2Var.J;
        TLRPC.User user = uh2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = uh2Var.Q;
        if (z && z2 && !uh2Var.P && tL_chatAdminRights.manage_linked_peers && tL_chatAdminRights.change_info) {
            dl.s0(uh2Var, qo6.M0(2131751842, null), an.X2(qo6.a0(null, null, 2131751844, dm3.t(user))), qo6.M0(2131751843, null), false, new nh2(uh2Var, r6));
            return;
        }
        if (uh2Var.z0 != -1 && (str = uh2Var.W) != null && str.codePointCount(0, str.length()) > 16) {
            uh2Var.b.E0(uh2Var.z0);
            Vibrator vibrator = (Vibrator) uh2Var.getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            pp9 N = uh2Var.b.N(uh2Var.z0);
            if (N != null) {
                an.E3(N.a);
                return;
            }
            return;
        }
        if (i == 0 || i == 2) {
            boolean z3 = uh2Var.I;
            if (z3) {
                tL_chatAdminRights.pin_messages = false;
                tL_chatAdminRights.manage_ranks = false;
            } else {
                tL_chatAdminRights.edit_messages = false;
                tL_chatAdminRights.post_messages = false;
            }
            if (tL_chatAdminRights.change_info || tL_chatAdminRights.post_messages || tL_chatAdminRights.edit_messages || tL_chatAdminRights.manage_direct_messages || tL_chatAdminRights.manage_welcome_messages || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || ((uh2Var.K && tL_chatAdminRights.manage_topics) || tL_chatAdminRights.pin_messages || tL_chatAdminRights.manage_ranks || tL_chatAdminRights.add_admins || tL_chatAdminRights.anonymous || tL_chatAdminRights.manage_call || (z3 && (tL_chatAdminRights.post_stories || tL_chatAdminRights.edit_stories || tL_chatAdminRights.delete_stories)))) {
                tL_chatAdminRights.other = false;
            } else {
                tL_chatAdminRights.other = true;
            }
        }
        if (i == 0) {
            byte b2 = uh2Var.b1 == null ? (byte) 1 : (byte) 0;
            uh2Var.y0(true);
            kq7.w1(uh2Var.currentAccount).k5(uh2Var.s, uh2Var.w, uh2Var.Q, uh2Var.W, uh2Var.I, uh2Var, (!uh2Var.d1 || z2) ? (byte) 0 : (byte) 1, false, null, new nh2(uh2Var, b), new lh2(uh2Var, (byte) 8));
            uh2Var = uh2Var;
            r6 = b2;
        } else {
            if (i == 1) {
                if (uh2Var.z0 >= 0) {
                    u4d u4dVar = new u4d();
                    u4dVar.peer = kq7.p1(uh2Var.x);
                    u4dVar.participant = kq7.r1(user);
                    String str3 = uh2Var.W;
                    u4dVar.rank = str3 != null ? str3 : "";
                    ConnectionsManager.getInstance(uh2Var.currentAccount).sendRequest(u4dVar, null);
                }
                kq7.w1(uh2Var.currentAccount).h5(uh2Var.s, uh2Var.w, null, uh2Var.S, uh2Var.I, uh2Var.getFragmentForAlert(1), null);
                TLRPC.TL_chatBannedRights tL_chatBannedRights = uh2Var.S;
                if (tL_chatBannedRights.send_messages || tL_chatBannedRights.send_stickers || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_media || tL_chatBannedRights.send_gifs || tL_chatBannedRights.send_games || tL_chatBannedRights.send_inline) {
                    b = 1;
                } else {
                    tL_chatBannedRights.until_date = 0;
                }
                rh2 rh2Var = uh2Var.b1;
                if (rh2Var != null) {
                    rh2Var.b(b, tL_chatAdminRights, tL_chatBannedRights, uh2Var.W);
                }
            } else if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uh2Var.getParentActivity());
                String M0 = uh2Var.O ? qo6.M0(2131754455, null) : qo6.M0(2131754456, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                boolean z4 = yg2.T(uh2Var.x) && !uh2Var.x.megagroup;
                TLRPC.Chat chat = uh2Var.x;
                String str4 = chat != null ? chat.title : "";
                dfVar.X = an.X2(uh2Var.O ? z4 ? qo6.a0(null, null, 2131754449, str4) : qo6.a0(null, null, 2131754448, str4) : qo6.a0(null, null, 2131754392, zfe.r(user), str4));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uh2Var.O ? qo6.M0(2131754459, null) : qo6.M0(2131754456, null), new lh2(uh2Var, r6));
                uh2Var.showDialog(dfVar);
                r6 = 0;
            }
        }
        if (r6 != 0) {
            uh2Var.finishFragment();
        }
    }

    public final void y0(boolean z) {
        this.L = z;
        this.simpleActionBar.getBackButton().setEnabled(!this.L);
        q4b q4bVar = this.h;
        if (q4bVar != null) {
            q4bVar.b(this.L);
        }
    }

    public final void z0(View view) {
        if (view instanceof or5) {
            or5 or5Var = (or5) view;
            String str = this.W;
            int codePointCount = 16 - (str != null ? str.codePointCount(0, str.length()) : 0);
            if (codePointCount > 4.8f) {
                or5Var.setText2("");
                return;
            }
            or5Var.setText2(String.format("%d", Integer.valueOf(codePointCount)));
            i5b textView2 = or5Var.getTextView2();
            int i = codePointCount < 0 ? ord.j7 : ord.u6;
            qsd.W(textView2, i, null);
            textView2.setTag(Integer.valueOf(i));
        }
    }
}
